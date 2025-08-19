package X;

import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550080Lb1 {
    public static final /* synthetic */ int LJFF = 0;
    public View LIZ;
    public boolean LIZIZ;
    public final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("top_entrance_repo", 1);
    public C550100Lb3 LIZLLL = new C550100Lb3(null, null, null, null, null, null, null, null, 0, 0, 0, 0, false);
    public C550100Lb3 LJ = new C550100Lb3(null, null, null, null, null, null, null, null, 1, 0, 0, 0, false);

    public static String LIZLLL(C550100Lb3 c550100Lb3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c550100Lb3.LJI());
        sb.append('_');
        sb.append(c550100Lb3.LJIIJJI());
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LIZJ("tab_top_button_show", this.LIZLLL, actionType);
        LIZJ("tab_top_button_show", this.LJ, actionType);
    }

    public final boolean LJ(C550100Lb3 c550100Lb3) {
        int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / 1000) - c550100Lb3.LJI()) / 86400);
        int iLJIIJJI = c550100Lb3.LJIIJJI();
        if (iLJIIJJI != 0) {
            if (iLJIIJJI == 1 && iCurrentTimeMillis >= 0 && iCurrentTimeMillis < 7) {
                String string = this.LIZJ.getString("right_btn_dot_click", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!Intrinsics.areEqual(string, LIZLLL(c550100Lb3))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (iCurrentTimeMillis >= 0 && iCurrentTimeMillis < 2) {
            String string2 = this.LIZJ.getString("left_btn_dot_click", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!Intrinsics.areEqual(string2, LIZLLL(c550100Lb3))) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.ml.video.channel.network.response.MLTopEntranceResponse r19) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C550080Lb1.LIZ(com.ss.android.ugc.aweme.ml.video.channel.network.response.MLTopEntranceResponse):void");
    }

    public static void LIZJ(String event, C550100Lb3 btnData, String actionType) {
        String strValueOf;
        String strValueOf2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(btnData, "btnData");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        int iLJIIJJI = btnData.LJIIJJI();
        if (iLJIIJJI != 0) {
            if (iLJIIJJI != 1) {
                strValueOf = String.valueOf(btnData.LJIIJJI());
            } else {
                strValueOf = "selected_phase_month";
            }
        } else {
            strValueOf = "selected_phase_week";
        }
        if (btnData.LJIIJJI() == 0) {
            strValueOf2 = String.valueOf(btnData.LJII());
            str = "selected_phase_week_number";
        } else if (btnData.LJIIJJI() == 1) {
            strValueOf2 = String.valueOf(btnData.LJFF());
            str = "selected_phase_month_number";
        } else {
            strValueOf2 = "";
            str = "";
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "homepage_mediumvideo");
        bundle.putString("button_name", strValueOf);
        bundle.putString(str, strValueOf2);
        if (btnData.LJIIL) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        bundle.putString("has_dot", str2);
        bundle.putString("action_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, bundle, "com.ss.android.ugc.aweme.ml.video.channel.utils.MLTopEntranceUtils", "com.ss.android.ugc.aweme.ml.video.channel.utils.MLTopEntranceUtils", "emitTopEntranceEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/ml/video/channel/network/response/TopEntrance;Ljava/lang/String;)V", "0");
    }
}
