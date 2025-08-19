package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0roL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606980roL extends AccessibilityDelegateCompat {
    public final View a;
    public String b;
    public Function0<String> c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public boolean h;
    public boolean i;

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    public C1606980roL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            super.onInitializeAccessibilityNodeInfo(host, info);
            Function0<String> function0 = this.c;
            if (function0 == null || (strInvoke = function0.invoke()) == null) {
                strInvoke = this.b;
            }
            if (strInvoke != null && strInvoke.length() > 0) {
                info.setContentDescription(strInvoke);
            }
            String str = this.d;
            if (str != null && str.length() > 0) {
                info.setRoleDescription(this.d);
            }
            String str2 = this.e;
            if (str2 != null && str2.length() > 0) {
                info.setHintText(this.e);
            }
            CharSequence charSequence = this.f;
            if (charSequence != null) {
                info.setClassName(charSequence);
            }
            if (this.h) {
                info.setSelected(this.g);
            }
            if (this.i) {
                info.setHeading(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv409", "oiniaccnodi", "java/lang/Exception", ProfileManager.VERSION);
            LiveAccessibilityHelper liveAccessibilityHelper = LiveAccessibilityHelper.INSTANCE;
            liveAccessibilityHelper.getClass();
            String str3 = LiveAccessibilityHelper.LIZ;
            ALogger.e(str3, "exception is " + e);
            liveAccessibilityHelper.getClass();
            ALogger.e(str3, "view is " + this.a.getId() + ", content is " + this.b + ", roleDesc is " + this.d);
            liveAccessibilityHelper.getClass();
            SafetyGuard.ensureNotReachHere(str3, "AccessibilityError", e);
        }
    }
}
