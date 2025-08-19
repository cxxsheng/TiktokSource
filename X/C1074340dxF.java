package X;

import androidx.core.util.Pair;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeVideoLikeCollectInfoKt;
import com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0dxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1074340dxF extends C821400W3z<AbstractC1074370dxI, h> implements InterfaceC872790Y5q {
    public final String b;
    public final int d;
    public Aweme e;
    public final String c = null;
    public final Map<String, Aweme> f = new HashMap();

    public void LJJJJLI(Pair<String, Integer> pair) {
    }

    @Override // X.InterfaceC872790Y5q
    public /* synthetic */ String LLILLL() {
        return null;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        T t2;
        Pair<String, Integer> pair;
        K k = this.mView;
        if (k != 0 && ((h) k).isViewValid() && (t2 = this.mModel) != 0 && (pair = (Pair) t2.getData()) != null) {
            if (((HashMap) this.f).containsKey(pair.first)) {
                Aweme aweme = (Aweme) ((HashMap) this.f).get(pair.first);
                if (aweme != null && aweme.getForwardItem() != null) {
                    String aid = aweme.getForwardItem().getAid();
                    AwemeService.LJIJI().LIZJ(pair.second.intValue(), aid);
                    C21629419e5 c21629419e5 = new C21629419e5(13, aid);
                    String str = this.b;
                    c21629419e5.LIZJ = str;
                    c21629419e5.LIZLLL = str;
                    EventBusWrapper.post(c21629419e5);
                    ((HashMap) this.f).remove(pair.first);
                }
            }
            String str2 = pair.first;
            AwemeService.LJIJI().LIZJ(pair.second.intValue(), str2);
            C21629419e5 c21629419e52 = new C21629419e5(13, str2);
            String str3 = this.b;
            c21629419e52.LIZJ = str3;
            c21629419e52.LIZLLL = str3;
            EventBusWrapper.post(c21629419e52);
            ((h) this.mView).onItemDiggSuccess(pair);
            LJJJJLI(pair);
            int iIntValue = pair.second.intValue();
            T t3 = this.mModel;
            if (t3 != 0) {
                iIntValue = ((AbstractC1074370dxI) t3).LJIIJJI();
            }
            LJJJJLL(iIntValue, true);
        }
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void LJJ(h hVar) {
        super.LJJ(hVar);
        hVar.setPresenter(this);
    }

    @Subscribe
    public void onFollowFeedDetailEvent(C868690Xvk c868690Xvk) {
        K k = this.mView;
        if (k != 0 && ((h) k).isViewValid()) {
            throw null;
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        int iLJIIJJI;
        K k = this.mView;
        if (k != 0 && ((h) k).isViewValid()) {
            ((h) this.mView).oZ(exc, this.e);
            T t2 = this.mModel;
            if (t2 == 0) {
                iLJIIJJI = 0;
            } else {
                iLJIIJJI = ((AbstractC1074370dxI) t2).LJIIJJI();
            }
            LJJJJLL(iLJIIJJI, false);
        }
    }

    public C1074340dxF(String str, int i) {
        this.b = str;
        this.d = i;
    }

    public final void LJJJJLL(int i, boolean z) {
        boolean z2;
        String str;
        if (this.e != null) {
            int i2 = 0;
            if (i == 1) {
                z2 = true;
                str = "video_digg";
            } else {
                z2 = false;
                str = "video_digg_cancel";
            }
            if (z2 == z) {
                i2 = 1;
            }
            HashMap map = new HashMap();
            map.put("is_digged", Integer.valueOf(i2));
            EventBusWrapper.post(new C889680YoV(this.e.getAid(), str, this.b, new JSONObject(map)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC872790Y5q
    public final void LJJJZ(long j, Aweme aweme) {
        K k = this.mView;
        if (k != 0 && ((h) k).isViewValid()) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                if (((h) this.mView).getContext() != null) {
                    DmtToast.makeNegativeToast(((h) this.mView).getContext(), R.string.network_unavailable).show();
                }
            } else {
                if (aweme.getForwardItem() == null) {
                    return;
                }
                this.e = aweme;
                FollowStatisticsServiceImpl.LJJI().LJIILIIL(this.e, j, this.b, this.d, this.c, "click_double_like");
                T t2 = this.mModel;
                int i = 0;
                if (t2 != 0 && (t2 instanceof C1074380dxJ)) {
                    String str = null;
                    sendRequest(new DiggRequestParams(aweme.getAid(), aweme.isAwemeFromXiGua(), 1, this.b, this.e.getForwardItem().getAid(), i, null == true ? 1 : 0, str, null == true ? 1 : 0, str, 65504));
                } else {
                    sendRequest(this.e.getAid(), this.e.getForwardItem().getAid(), 1, this.b);
                }
                ((HashMap) this.f).put(this.e.getAid(), this.e);
            }
        }
    }

    @Override // X.InterfaceC872790Y5q
    public void LLLLIL(String str, int i, long j, Aweme aweme) {
        P(aweme, i, str, j, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC872790Y5q
    public void P(Aweme aweme, int i, String str, long j, Map<String, String> map) {
        T t2;
        String dcm;
        K k = this.mView;
        if (k != 0 && ((h) k).isViewValid()) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                if (((h) this.mView).getContext() != null) {
                    DmtToast.makeNegativeToast(((h) this.mView).getContext(), R.string.network_unavailable).show();
                    return;
                }
                return;
            }
            this.e = aweme;
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(this.d, this.e);
            if (i == 1) {
                HashMap map2 = new HashMap();
                if (aweme.getDcmInfo() == null) {
                    dcm = "";
                } else {
                    dcm = aweme.getDcmInfo().getDcm();
                }
                map2.put("dcm", dcm);
                if (map != null) {
                    map2.putAll(map);
                }
                FollowStatisticsServiceImpl.LJJI().LJJ(this.e, this.b, this.c, this.d, str, j, map2);
            } else {
                MobClickHelper.onEvent(AppContextManager.INSTANCE.getApplicationContext(), DiggNotCheckLoginExperiment.LIZIZ(), this.b, this.e.getAid(), 0L, jSONObjectLIZ);
                FollowStatisticsServiceImpl.LJJI().LJIIJ(this.e, this.b, this.d, (HashMap) map);
            }
            DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
            int i2 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (aweme != null && (t2 = this.mModel) != 0 && (t2 instanceof C1074380dxJ)) {
                sendRequest(new DiggRequestParams(aweme.getAid(), aweme.isAwemeFromXiGua(), i, this.b, null, i2, objArr2 == true ? 1 : 0, "", objArr == true ? 1 : 0, NearbyLifeVideoLikeCollectInfoKt.LIZIZ(aweme, this.b), 32768));
            } else {
                sendRequest(this.e.getAid(), Integer.valueOf(i), this.b);
            }
        }
    }
}
