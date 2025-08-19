package X;

import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0Bwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308730Bwi implements InterfaceC2359281HGx {
    public static final C308730Bwi a = new C308730Bwi();
    public static WeakReference<View> b;

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    public static void LIZ(Map map) {
        View topActivity;
        try {
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            Unit unit = null;
            if (iMiddlewareHostBusiness != null) {
                WeakReference<View> weakReference = b;
                if (weakReference == null || (topActivity = weakReference.get()) == null) {
                    IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
                    if (iMiddlewareHostApp != null) {
                        topActivity = iMiddlewareHostApp.getTopActivity();
                    } else {
                        topActivity = null;
                    }
                }
                Map<String, Object> mapCreateReportParams = iMiddlewareHostBusiness.createReportParams("c0.d0", topActivity);
                if (mapCreateReportParams != null) {
                    for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            map.put(entry.getKey(), entry.getValue().toString());
                        }
                    }
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.log.fi.eco22", "crpar15", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d0  */
    @Override // X.InterfaceC2359281HGx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f9(java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3) {
        /*
            r1 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1837102167: goto L23;
                case -1122536402: goto L2c;
                case -1115849514: goto L35;
                case -804282046: goto L3e;
                case -597919004: goto L47;
                case -546689387: goto Lc8;
                case -505186085: goto L50;
                case 21313630: goto L59;
                case 479193863: goto L62;
                case 516631638: goto L6b;
                case 516908681: goto L74;
                case 525059201: goto L7d;
                case 868621731: goto L86;
                case 1499179894: goto L8f;
                case 1499265855: goto Laa;
                case 1744840954: goto Lb4;
                case 2041791848: goto Lbe;
                default: goto L11;
            }
        L11:
            com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM r0 = new com.bytedance.android.live.core.setting.SettingKey<java.util.List<? extends java.lang.String>>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM
                static {
                    /*
                        com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM r0 = new com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM) com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM.INSTANCE com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r3.<init>()
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r2.<init>()
                        java.lang.String r1 = "live_ec_event_add_btm_param"
                        java.lang.String r0 = "电商埋点加btm参数"
                        r4.<init>(r1, r0, r3, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_EC_EVENT_ADD_BTM_PARAM.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L22
            LIZ(r3)
        L22:
            return
        L23:
            java.lang.String r0 = "livesdk_fans_club_join_success"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L2c:
            java.lang.String r0 = "livesdk_share"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L35:
            java.lang.String r0 = "livesdk_live_duration"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L3e:
            java.lang.String r0 = "livesdk_follow"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L47:
            java.lang.String r0 = "livesdk_live_click_user"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L50:
            java.lang.String r0 = "livesdk_unfollow"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L59:
            java.lang.String r0 = "livesdk_audience_live_message"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L62:
            java.lang.String r0 = "livesdk_rec_live_play"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L6b:
            java.lang.String r0 = "livesdk_send_gift"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L74:
            java.lang.String r0 = "livesdk_send_prop"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L7d:
            java.lang.String r0 = "livesdk_redpackage_send"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L86:
            java.lang.String r0 = "livesdk_live_dislike"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        L8f:
            java.lang.String r0 = "livesdk_live_play"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM
                static {
                    /*
                        com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM r0 = new com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM) com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM.INSTANCE com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "livesdk_live_play埋点使用BTM统一参数"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_play_param_add_btm"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAY_PARAM_ADD_BTM.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L11
            LIZ(r3)
            goto L11
        Laa:
            java.lang.String r0 = "livesdk_live_show"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        Lb4:
            java.lang.String r0 = "livesdk_send_barrage"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        Lbe:
            java.lang.String r0 = "livesdk_like"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld0
            goto L11
        Lc8:
            java.lang.String r0 = "livesdk_live_user_report_submit_success"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
        Ld0:
            LIZ(r3)
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308730Bwi.f9(java.lang.String, java.util.Map):void");
    }
}
