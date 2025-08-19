package X;

import android.os.Message;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.16Cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20778216Cj extends C0Z3G<BaseFlowFeed, C20778316Ck> implements Cloneable {
    public String a;
    public boolean b = true;
    public String c = "";

    @Override // X.C0G80
    public boolean checkParams(Object... objArr) {
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public void loadMoreList(Object... objArr) {
    }

    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... objArr) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<BaseFlowFeed> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((C20778316Ck) t2).LIZ;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        if (!super.isDataEmpty() && !this.b) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public boolean isHasMore() {
        T t2 = this.mData;
        if (t2 == 0 || ((C20778316Ck) t2).LIZLLL != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.16Ck] */
    public final Object clone() {
        try {
            C0G80 c0g80 = (C0G80) super.clone();
            c0g80.mData = ((C20778316Ck) this.mData).clone();
            return c0g80;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mo.poi124", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJIJJ(C20778316Ck c20778316Ck) {
        T t2 = this.mData;
        if (((C20778316Ck) t2).LIZJ != 0) {
            ((C20778316Ck) t2).LIZJ = Math.max(((C20778316Ck) t2).LIZJ, c20778316Ck.LIZJ);
        }
        T t3 = this.mData;
        if (((C20778316Ck) t3).LIZIZ != 0) {
            ((C20778316Ck) t3).LIZIZ = Math.max(((C20778316Ck) t3).LIZIZ, c20778316Ck.LIZIZ);
        }
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.what != 65282) {
            Object obj = message.obj;
            if (obj instanceof C20778316Ck) {
                C20778316Ck c20778316Ck = (C20778316Ck) obj;
                if (StringUtils.isEmpty(this.a) || this.a.equalsIgnoreCase(c20778316Ck.LJFF)) {
                    this.mIsLoading = false;
                    Exception exc = c20778316Ck.LJI;
                    if (exc != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
                        if (list != null) {
                            Iterator<InterfaceC410620Fwf> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().onFailed(c20778316Ck.LJI);
                            }
                            return;
                        }
                        return;
                    }
                }
            }
            super.handleMsg(message);
            return;
        }
        Object obj2 = message.obj;
        if (obj2 != null && (obj2 instanceof C20778316Ck)) {
            C20778316Ck c20778316Ck2 = (C20778316Ck) obj2;
            if (StringUtils.isEmpty(this.a) || this.a.equalsIgnoreCase(c20778316Ck2.LJFF)) {
                this.mIsLoading = false;
                Exception exc2 = c20778316Ck2.LJI;
                if (exc2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc2);
                    List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
                    if (list2 != null) {
                        Iterator<InterfaceC410620Fwf> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            it2.next().onFailed(c20778316Ck2.LJI);
                        }
                        return;
                    }
                    return;
                }
                handleData(c20778316Ck2);
                List<InterfaceC410620Fwf> list3 = this.mNotifyListeners;
                if (list3 != null) {
                    Iterator<InterfaceC410620Fwf> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        it3.next().onSuccess();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!checkParams(objArr)) {
            return false;
        }
        this.mIsLoading = true;
        if (isDataEmpty()) {
            this.mListQueryType = 1;
        } else {
            this.mListQueryType = ((Integer) objArr[0]).intValue();
        }
        int i = this.mListQueryType;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 5 && objArr != null && objArr.length == 2) {
                        T t2 = this.mData;
                        long j = 0;
                        if (t2 != 0) {
                            C20778316Ck c20778316Ck = (C20778316Ck) t2;
                            c20778316Ck.LIZJ = 0L;
                            if (!CollectionUtils.isEmpty(c20778316Ck.LIZ)) {
                                ArrayList arrayList = new ArrayList();
                                for (BaseFlowFeed baseFlowFeed : ((C20778316Ck) this.mData).LIZ) {
                                    if (baseFlowFeed instanceof PoiDetail) {
                                        arrayList.add(baseFlowFeed);
                                    }
                                }
                                ((C20778316Ck) this.mData).LIZ.clear();
                                ((C20778316Ck) this.mData).LIZ.addAll(arrayList);
                            }
                        }
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        this.a = strValueOf;
                        C16CH c16ch = (C16CH) objArr[1];
                        String str = c16ch.LIZ;
                        int i2 = c16ch.LIZLLL;
                        long j2 = c16ch.LJ;
                        String str2 = c16ch.LIZIZ;
                        boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
                        PoiFeedApi poiFeedApi = PoiFeedApi.LIZ;
                        if (!CollectionUtils.isEmpty(getItems())) {
                            j = ((C20778316Ck) this.mData).LIZJ;
                        }
                        poiFeedApi.getAwemeList(zIsLocationEnabled ? 1 : 0, str, i2, 20, j, j2, 0L, str2, this.c).continueWith(new C20778416Cl(this.mHandler, 65282, strValueOf), Task.UI_THREAD_EXECUTOR);
                        return true;
                    }
                } else {
                    loadMoreList(objArr);
                    return true;
                }
            } else {
                loadLatestList(objArr);
                return true;
            }
        } else {
            refreshList(objArr);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public final void handleData(C20778316Ck c20778316Ck) {
        if (!TextUtils.isEmpty(c20778316Ck.LJII)) {
            this.c = c20778316Ck.LJII;
        }
        this.mIsNewDataEmpty = false;
        this.b = false;
        if (this.mListQueryType == 2 && !isDataEmpty()) {
            ((C20778316Ck) this.mData).LIZ.clear();
        }
        int size = c20778316Ck.LIZ.size();
        for (int i = 0; i < size; i++) {
            BaseFlowFeed baseFlowFeed = c20778316Ck.LIZ.get(i);
            if (baseFlowFeed != null && baseFlowFeed.getFeedType() == 65280) {
                Aweme aweme = baseFlowFeed.getAweme();
                aweme.appendMobParam("page_poi_id", null);
                aweme.appendMobParam("page_poi_city", null);
                aweme.appendMobParam("page_poi_device_samecity", null);
                aweme.appendMobParam("page_poi_backend_type", null);
                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeLLIIIZ.getAid());
                sb.append(10);
                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), null);
                baseFlowFeed.setAweme(awemeLLIIIZ);
                c20778316Ck.LIZ.set(i, baseFlowFeed);
            }
        }
        if (this.mListQueryType != 1) {
            Iterator<BaseFlowFeed> it = c20778316Ck.LIZ.iterator();
            while (it.hasNext()) {
                BaseFlowFeed next = it.next();
                if (!isDataEmpty() && ((C20778316Ck) this.mData).LIZ.indexOf(next) >= 0) {
                    it.remove();
                }
            }
        }
        int i2 = this.mListQueryType;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 4 || i2 == 5) {
                    ((C20778316Ck) this.mData).LIZ.addAll(c20778316Ck.LIZ);
                    ((C20778316Ck) this.mData).LIZLLL &= c20778316Ck.LIZLLL;
                }
            } else {
                c20778316Ck.LIZ.addAll(getItems());
                ((C20778316Ck) this.mData).LIZ = c20778316Ck.LIZ;
            }
        } else {
            this.mData = c20778316Ck;
        }
        LJIJJ(c20778316Ck);
        for (int i3 = 0; i3 < ((C20778316Ck) this.mData).LIZ.size(); i3++) {
            if (((C20778316Ck) this.mData).LIZ.get(i3).getFeedType() == 65280) {
                ((C20778316Ck) this.mData).LIZ.get(i3).getAweme().setAwemePosition(i3);
            }
        }
    }
}
