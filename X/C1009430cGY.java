package X;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.settings.SearchDiggAccessibilityFixSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cGY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009430cGY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, boolean z) {
        int i;
        if (view != null && C2264731Dds.LIZJ() && SearchDiggAccessibilityFixSettings.LIZ()) {
            try {
                Context context = view.getContext();
                if (z) {
                    i = R.string.__res_0x7f110dc8;
                } else {
                    i = R.string.__res_0x7f110dca;
                }
                String string = context.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
                accessibilityEventObtain.setClassName(view.getClass().getName());
                accessibilityEventObtain.setSource(view);
                accessibilityEventObtain.getText().add(string);
                view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sea398", "redigacce", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
