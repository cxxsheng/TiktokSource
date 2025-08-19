package Y;

import X.C1008460cEz;
import X.C18WK;
import X.C18WL;
import X.C18WP;
import X.C18WR;
import X.C18WZ;
import X.C20709515u6;
import X.C21331818Th;
import X.C21342318Xi;
import X.C21632719ec;
import X.C858760Xfj;
import X.InterfaceC410620Fwf;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.network.SplashDyLiteRealtimeRequest;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.scan.CommercializeScanPresenter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ACallableS27S1100000_44 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        DetailFragment detailFragment = (DetailFragment) aCallableS27S1100000_44.l1;
        detailFragment.g.LJJIJIL(aCallableS27S1100000_44.s0);
        return null;
    }

    public static final Object call$3(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        C858760Xfj c858760Xfj = ((C21632719ec) aCallableS27S1100000_44.l1).LIZJ;
        Intrinsics.checkNotNull(c858760Xfj);
        c858760Xfj.LJJIJIL(aCallableS27S1100000_44.s0);
        return null;
    }

    public static final Object call$1(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        C858760Xfj c858760Xfj = ((ViewPagerFragmentComponent) aCallableS27S1100000_44.l1).e;
        if (c858760Xfj != null) {
            c858760Xfj.LJJIJIL(aCallableS27S1100000_44.s0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$2(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
        Aweme aweme = (Aweme) aCallableS27S1100000_44.l1;
        String str = aCallableS27S1100000_44.s0;
        feedBottomArticleBarHelper.getClass();
        if (aweme != null) {
            FeedBottomArticleBarHelper.LJIJJLI(aweme, str, true);
            return null;
        }
        return null;
    }

    public static final Object call$4(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        IScanView iScanView = ((CommercializeScanPresenter) aCallableS27S1100000_44.l1).LIZIZ;
        if (iScanView != null) {
            iScanView.showLoadingDialog();
        }
        final CommercializeScanPresenter commercializeScanPresenter = (CommercializeScanPresenter) aCallableS27S1100000_44.l1;
        commercializeScanPresenter.LJIIIIZZ.LIZ(new InterfaceC410620Fwf() { // from class: X.199K
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
            @Override // X.InterfaceC410620Fwf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess() {
                /*
                    Method dump skipped, instructions count: 306
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C199K.onSuccess():void");
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                IScanView iScanView2 = commercializeScanPresenter.LIZIZ;
                if (iScanView2 != null) {
                    iScanView2.LLLJL();
                }
                IScanView iScanView3 = commercializeScanPresenter.LIZIZ;
                if (iScanView3 != null) {
                    iScanView3.startScan();
                }
                List<InterfaceC410620Fwf> list = commercializeScanPresenter.LJIIIIZZ.c;
                if (list != null) {
                    ((LinkedList) list).remove(this);
                }
            }
        });
        C20709515u6 c20709515u6 = ((CommercializeScanPresenter) aCallableS27S1100000_44.l1).LJIIIIZZ;
        String materialId = aCallableS27S1100000_44.s0;
        c20709515u6.getClass();
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        C1008460cEz.LIZIZ().LIZ(c20709515u6.a, new ACallableS18S1000000_42(materialId, 2), 0);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        String str;
        JSONArray jSONArray;
        String adStatus = aCallableS27S1100000_44.s0;
        SplashDyLiteRealtimeRequest this$0 = (SplashDyLiteRealtimeRequest) aCallableS27S1100000_44.l1;
        Intrinsics.checkNotNullParameter(adStatus, "$adStatus");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HashMap<String, String> map = new HashMap<>();
        if (adStatus.length() > 0) {
            map.put("ad_status", adStatus);
        }
        C18WP.LIZ().getClass();
        if (this$0.LJFF) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("brand_control", str);
        C18WR c18wrLJII = C18WR.LJII();
        c18wrLJII.getClass();
        try {
            jSONArray = new JSONArray(c18wrLJII.LIZ.getString("splash_bid_last_no_show_cids", ""));
            c18wrLJII.LIZ.erase("splash_bid_last_no_show_cids");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdRepertory", "getBidLastUnShowCid", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONArray = new JSONArray();
        }
        if (jSONArray.length() > 0) {
            map.put("last_unshow_cids", jSONArray.toString());
        }
        return this$0.LJI(C21342318Xi.LJIIZILJ(), map);
    }

    public static final Object call$6(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        C18WK this$0 = (C18WK) aCallableS27S1100000_44.l1;
        String adStatus = aCallableS27S1100000_44.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adStatus, "$adStatus");
        HashMap<String, String> map = new HashMap<>();
        map.putAll(this$0.LJII);
        if (adStatus.length() > 0) {
            map.put("ad_status", adStatus);
        }
        String string = C18WR.LJII().LIZ.getString("key_bytebench_score_settings", null);
        if (string != null) {
            map.put("bytebench_score", string);
        }
        map.putAll(C21331818Th.LIZ());
        return this$0.LJI(C21342318Xi.LJIIZILJ(), map);
    }

    public static final Object call$7(ACallableS27S1100000_44 aCallableS27S1100000_44) {
        String adStatus = aCallableS27S1100000_44.s0;
        C18WL this$0 = (C18WL) aCallableS27S1100000_44.l1;
        Intrinsics.checkNotNullParameter(adStatus, "$adStatus");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HashMap<String, String> map = new HashMap<>();
        int i = 0;
        if (adStatus.length() > 0) {
            map.put("ad_status", adStatus);
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this$0.LJII;
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (i >= C18WZ.LIZLLL().LJI) {
                break;
            }
            sb.append(next);
            sb.append("$$");
            i++;
        }
        if (sb.length() >= 2) {
            sb.delete(sb.length() - 2, sb.length());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sv.toString()");
        map.put("search_words", string);
        String string2 = C18WR.LJII().LIZ.getString("key_bytebench_score_settings", null);
        if (string2 != null) {
            map.put("bytebench_score", string2);
        }
        this$0.LJII.clear();
        map.putAll(C21331818Th.LIZ());
        return this$0.LJI(C21342318Xi.LJIIZILJ(), map);
    }

    public ACallableS27S1100000_44(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
