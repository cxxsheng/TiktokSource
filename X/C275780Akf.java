package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.PublishSubject;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.0Akf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275780Akf implements InterfaceC272830Afu {
    public final C271670Ae2 b;
    public final PublishSubject<Boolean> a = PublishSubject.create();
    public final IHostBusiness c = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC272830Afu
    public final PublishSubject<Boolean> kH0() {
        return this.a;
    }

    @Override // X.InterfaceC272830Afu
    public final void hK0() {
        String name;
        PublishSubject<Boolean> publishSubject = this.a;
        if (publishSubject != null) {
            publishSubject.onNext(Boolean.TRUE);
        }
        InterfaceC272740Afl interfaceC272740Afl = this.b.LIZJ;
        if (interfaceC272740Afl instanceof InterfaceC275820Akj) {
            ((InterfaceC275820Akj) interfaceC272740Afl).LJIJ(new InterfaceC278950Apm<Integer>() { // from class: X.0Ake
                @Override // X.InterfaceC278950Apm
                public final void onError(Throwable th) {
                    PublishSubject<Boolean> publishSubject2 = this.LIZ.a;
                    if (publishSubject2 != null) {
                        publishSubject2.onNext(Boolean.FALSE);
                    }
                    IOverScrollDecor iOverScrollDecor = this.LIZ.b.LJIIIZ;
                    if (iOverScrollDecor != null && !iOverScrollDecor.getRefreshing()) {
                        return;
                    }
                    C271670Ae2 c271670Ae2 = this.LIZ.b;
                    if (c271670Ae2.LJIILLIIL) {
                        c271670Ae2.LJI.setRefreshing(false);
                    } else if (c271670Ae2.LJIILL) {
                        c271670Ae2.LJIIIZ.setRefreshing(false);
                    }
                    if (th instanceof IOException) {
                        ToastUtil.centerToast(R.string.__res_0x7f11ac64);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f11ac65);
                    }
                    LiveTraceLogger.inst().getClass();
                    AbstractC212611182c.LJIILL("InnerFeedRefreshService", "pull to refresh return error.");
                }

                @Override // X.InterfaceC278950Apm
                public final void onSuccess(Integer num) {
                    AbstractC272200Aet abstractC272200Aet;
                    IHostBusiness iHostBusiness;
                    Integer num2 = num;
                    if (num2.intValue() > 0 && (iHostBusiness = this.LIZ.c) != null && iHostBusiness.getReRankWebcastService() != null && this.LIZ.c.getReRankWebcastService().getDelegate() != null) {
                        this.LIZ.c.getReRankWebcastService().getDelegate().onPullToRefresh();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refresh success, result size: ");
                    sb.append(num2);
                    ALogger.i("InnerFeedRefreshService", StringBuilderCache.release(sb));
                    PublishSubject<Boolean> publishSubject2 = this.LIZ.a;
                    if (publishSubject2 != null) {
                        publishSubject2.onNext(Boolean.FALSE);
                    }
                    IOverScrollDecor iOverScrollDecor = this.LIZ.b.LJIIIZ;
                    if (iOverScrollDecor != null && !iOverScrollDecor.getRefreshing()) {
                        return;
                    }
                    C271670Ae2 c271670Ae2 = this.LIZ.b;
                    if (c271670Ae2.LJIILLIIL) {
                        c271670Ae2.LJI.setRefreshing(false);
                    } else if (c271670Ae2.LJIILL) {
                        c271670Ae2.LJIIIZ.setRefreshing(false);
                    }
                    if (num2.intValue() == 0) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a7b4);
                    }
                    C2359291HGy.LIZLLL().sendLog("top_refresh", new C274780Aj3(), Room.class);
                    if (this.LIZ.b.LJ.getCurrentItem() == 0 || (abstractC272200Aet = this.LIZ.b.LIZJ) == null || abstractC272200Aet.size() <= 0) {
                        return;
                    }
                    this.LIZ.b.LJ.setCurrentItem(0);
                }
            }, new InterfaceC277140Amr() { // from class: X.0Akh
                @Override // X.InterfaceC277140Amr
                public final boolean LIZ() {
                    IOverScrollDecor iOverScrollDecor = this.LIZ.b.LJIIIZ;
                    if (iOverScrollDecor != null && !iOverScrollDecor.getRefreshing()) {
                        ALogger.i("LiveRoomPullRefresh", "刷新被打断");
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC277140Amr
                public final void LIZIZ() {
                    if (C1125504Lq.LIZ.getValue().booleanValue() && LIZ() && (this.LIZ.b.LIZJ instanceof DrawRoomListProvider)) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        HashSet hashSet = new HashSet();
                        ((DrawRoomListProvider) this.LIZ.b.LIZJ).LJJLIL(hashSet);
                        if (hashSet.size() > 0) {
                            HashMap map = new HashMap();
                            map.put("room_id", C489401of.LIZ(hashSet));
                            map.put("count", String.valueOf(hashSet.size()));
                            map.put("api_total_cost", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            C2359291HGy.LIZLLL().sendLog("livesdk_refresh_recycle", map, new Object[0]);
                        }
                    }
                }
            });
            return;
        }
        PublishSubject<Boolean> publishSubject2 = this.a;
        if (publishSubject2 != null) {
            publishSubject2.onNext(Boolean.FALSE);
        }
        C271670Ae2 c271670Ae2 = this.b;
        if (c271670Ae2.LJIILLIIL) {
            c271670Ae2.LJI.setRefreshing(false);
        } else if (c271670Ae2.LJIILL) {
            c271670Ae2.LJIIIZ.setRefreshing(false);
        }
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        Object[] objArr = new Object[1];
        AbstractC272200Aet abstractC272200Aet = this.b.LIZJ;
        if (abstractC272200Aet == null) {
            name = "";
        } else {
            name = abstractC272200Aet.getClass().getName();
        }
        objArr[0] = name;
        String str = String.format("support pull, but provider not impl. clazz: %s", objArr);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIILL("InnerFeedRefreshService", str);
    }

    public C275780Akf(C271670Ae2 c271670Ae2) {
        this.b = c271670Ae2;
    }
}
