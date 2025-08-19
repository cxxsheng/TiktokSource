package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iYP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251140iYP implements InterfaceC1254300idV {
    public static final C1251140iYP a = new C1251140iYP();

    @Override // X.InterfaceC1254300idV
    public final boolean LIZJ(Activity activity, Intent newIntent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(newIntent, "newIntent");
        return false;
    }

    @Override // X.InterfaceC1254300idV
    public final void LJIIIIZZ(Activity activity) {
        C1252820ib7 c1252820ib7LJII;
        C1251120iYN c1251120iYN;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1254180idJ.LIZ(activity.getClass().getName()) && (c1252820ib7LJII = RouteMonitorManager.LJIIJJI.LJII(activity)) != null && (c1251120iYN = c1252820ib7LJII.LJJIFFI) != null) {
            Object objLIZJ = c1251120iYN.LIZJ("__route_preload_task_tickets__");
            if (objLIZJ instanceof String) {
                str = (String) objLIZJ;
            } else {
                str = null;
            }
            c1251120iYN.LJIIJ.remove("__route_preload_task_tickets__");
            if (str != null && str.length() != 0) {
                Intent intent = activity.getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                LIZLLL(intent, str);
            }
        }
    }

    public static void LIZLLL(Intent deeplinkActivityIntent, String preloadTickets) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(preloadTickets, "preloadTickets");
        Intrinsics.checkNotNullParameter(deeplinkActivityIntent, "deeplinkActivityIntent");
        String action = deeplinkActivityIntent.getAction();
        if (action != null && StringsKt__StringsKt.indexOf$default((CharSequence) action, "com.ss.android.sdk.", 0, false, 6, (Object) null) == 0 && (stringExtra = deeplinkActivityIntent.getStringExtra("open_url")) != null) {
            if (stringExtra.length() > 0) {
                try {
                    deeplinkActivityIntent.putExtra("open_url", Uri.parse(stringExtra).buildUpon().appendQueryParameter("__route_preload_task_tickets__", preloadTickets).build().toString());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.pus14", "appretic1tdee1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (stringExtra.length() != 0) {
                return;
            }
        }
        Uri data = deeplinkActivityIntent.getData();
        if (data != null) {
            try {
                deeplinkActivityIntent.setDataAndType(data.buildUpon().appendQueryParameter("__route_preload_task_tickets__", preloadTickets).build(), deeplinkActivityIntent.getType());
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.rou1.sdk.pus14", "appretic1tdee1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
