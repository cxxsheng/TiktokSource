package Y;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdFeedbackModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes40.dex */
public class ACallableS16S0210000_44 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS16S0210000_44 aCallableS16S0210000_44) {
        String string;
        AwemeRawAd awemeRawAdLIZIZ;
        Bundle extras = ((LongPressPanelHardAdFeedbackModule) aCallableS16S0210000_44.l0).LJIL().getExtras();
        if (extras == null || (string = extras.getString("tag")) == null) {
            string = "draw_ad";
        }
        Aweme aweme = ((LongPressPanelHardAdFeedbackModule) aCallableS16S0210000_44.l0).getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return HardAdFeedbackMobHelper.requestAdFeedback$default(awemeRawAdLIZIZ, aCallableS16S0210000_44.z2, (List) aCallableS16S0210000_44.l1, ((LongPressPanelHardAdFeedbackModule) aCallableS16S0210000_44.l0).getAweme(), ((LongPressPanelHardAdFeedbackModule) aCallableS16S0210000_44.l0).LJIL().LIZJ(), string, false, 64, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(9:4|(1:6)|7|(2:11|(3:(1:14)(1:21)|15|(1:19)))|20|29|24|27|28)(1:22)|23|7|(3:9|11|(0))(0)|20|29|24|27|28) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a7, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a8, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.com1.log.fee", "dolferaadbuts", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS16S0210000_44 r9) throws org.json.JSONException {
        /*
            X.1980 r0 = X.AnonymousClass1980.LIZ
            java.lang.Object r6 = r9.l0
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Object r5 = r9.l1
            X.146D r5 = (X.C146D) r5
            boolean r4 = r9.z2
            r0.getClass()
            r9 = 0
            if (r5 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r5.getAweme()
            if (r7 == 0) goto L9c
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
        L1c:
            r8 = 1
            r2 = 0
            if (r3 == 0) goto L2c
            java.lang.String r1 = r3.getPageFrom()
            java.lang.String r0 = "general_search"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L52
        L2c:
            org.json.JSONObject r1 = X.AnonymousClass1980.LJIIL(r6, r7)
            java.lang.String r0 = "button_show"
            X.AnonymousClass1980.onRawAdEvent(r6, r0, r7, r1)
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r1 == 0) goto L52
            if (r3 == 0) goto L99
            java.lang.String r0 = r3.getOpenUrl()
        L41:
            boolean r0 = r1.LLJJIJI(r0)
            if (r0 != r8) goto L52
            X.0qWu r1 = com.ss.android.ugc.aweme.commercialize.anchors.api.AnchorServiceProvider.LIZ()
            if (r1 == 0) goto L52
            java.lang.String r0 = "livesdk_game_promote_user_btn_show"
            r1.logGamePromoteMonitor(r0, r7)
        L52:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "sub_refer"
            java.lang.String r0 = "button_native"
            r3.put(r1, r0)
            java.lang.String r1 = "track_type"
            java.lang.String r0 = "auto"
            r3.put(r1, r0)
            com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService r0 = com.ss.android.ugc.aweme.commercialize.service.AdBaseQuickServiceImpl.LJ()
            boolean r0 = r0.LIZIZ(r5, r8)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "is_scroll_back"
            r3.put(r0, r1)
            com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService r0 = com.ss.android.ugc.aweme.commercialize.service.AdBaseQuickServiceImpl.LJ()
            boolean r0 = r0.LIZJ(r5, r8)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "is_direct_show"
            r3.put(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            java.lang.String r0 = "fail_back_show"
            r3.put(r0, r1)
            java.util.Map r0 = X.AnonymousClass1980.LJIIIZ(r3)
            org.json.JSONObject r5 = X.AnonymousClass1980.LJIILJJIL(r6, r7, r0, r2)
            goto L9f
        L99:
            r0 = r9
            goto L41
        L9b:
            r7 = r9
        L9c:
            r3 = r9
            goto L1c
        L9f:
            java.lang.String r1 = "refer"
            java.lang.String r0 = "button"
            r5.put(r1, r0)     // Catch: org.json.JSONException -> La7
            goto Lb3
        La7:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.log.fee"
            java.lang.String r2 = "dolferaadbuts"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb3:
            java.lang.String r0 = "othershow"
            X.AnonymousClass1980.onRawAdEvent(r6, r0, r7, r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS16S0210000_44.call$0(Y.ACallableS16S0210000_44):java.lang.Object");
    }

    public ACallableS16S0210000_44(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
