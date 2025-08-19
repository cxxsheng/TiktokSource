package X;

import X.C08HT;
import X.C0XNL;
import X.C1316930kGW;
import X.C1317060kGj;
import X.C1985107jK;
import Y.ACListenerS31S1100000_4;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kGE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316750kGE {
    public static final C1316730kGC LIZIZ(Activity activity, C1318000kIF c1318000kIF, RemindEvent event) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZIZ = null;
        if (c1318000kIF != null) {
            strLIZJ = c1318000kIF.LIZJ();
            strLIZIZ = c1318000kIF.LIZIZ();
        } else {
            strLIZJ = null;
        }
        return LIZ(activity, event, strLIZJ, strLIZIZ);
    }

    public static final C1316730kGC LIZ(final Activity activity, final RemindEvent event, final String str, final String str2) {
        final String str3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(event, "event");
        int iLJIIIZ = event.LJIIIZ();
        if (iLJIIIZ != 2 && iLJIIIZ != 3) {
            if (iLJIIIZ != 4) {
                if (iLJIIIZ != 5 && iLJIIIZ != 16) {
                    str3 = "";
                } else {
                    str3 = "sleep_notice";
                }
            } else {
                str3 = "rest_notice";
            }
        } else {
            str3 = "auto_notice";
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            return new C1316730kGC(event, str, str2, str3) { // from class: X.0kGB
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.utils.ConfigButtonStyle$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ConfigButtonStyle$1.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ConfigButtonStyle$1 configButtonStyle$1, View view) {
                            String simpleName;
                            configButtonStyle$1.getClass();
                            Activity topActivity = ActivityStack.getTopActivity();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("open config button schema: ");
                            sb.append(str);
                            sb.append(" to ");
                            sb.append(str2);
                            sb.append(", activity: ");
                            sb.append(topActivity);
                            C1316930kGW.LJ(StringBuilderCache.release(sb));
                            if (topActivity != null) {
                                C1985107jK.LIZ(topActivity, str3, new ALambdaS181S1100000_4(view, str2, 17));
                                C08HT.LIZ("anti_addiction_notice_click", MapsKt__MapsKt.mapOf(TuplesKt.to("action", "manage_alert"), TuplesKt.to("notice_type", C1317060kGj.LIZ(event))));
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(configButtonStyle$1.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.v2.ut.ConfigButtonStyle$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_v2_utils_ConfigButtonStyle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, new C1316700kG9(str2, str3));
                    Intrinsics.checkNotNullParameter(str, "text");
                    Intrinsics.checkNotNullParameter(str2, "schema");
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(str3, "enterFrom");
                }
            };
        }
        return new C1316730kGC(activity, event, str3) { // from class: X.0kGD
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(activity, "context");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(str3, "enterFrom");
                String string = activity.getString(R.string.__res_0x7f111e0e);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                super(string, new ACListenerS31S1100000_4(event, str3, 5), null);
            }
        };
    }
}
