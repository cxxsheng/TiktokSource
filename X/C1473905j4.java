package X;

import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05j4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1473905j4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05j5
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
            }
        });
    }

    public static void LJ(View view, final Function0 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (view == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05NB
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info2) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info2, "info");
                super.onInitializeAccessibilityNodeInfo(host, info2);
                info2.setText(info.invoke());
            }
        });
    }

    public static void LIZ(View view, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (charSequence == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            view.announceForAccessibility(charSequence);
            return;
        }
        if (Intrinsics.areEqual(view.getAccessibilityPaneTitle(), charSequence)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append((char) 8203);
            view.setAccessibilityPaneTitle(StringBuilderCache.release(sb));
            return;
        }
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void LIZJ(View view, final String text, final String isChooseed) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(isChooseed, "isChooseed");
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0LxJ
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setContentDescription(text);
                info.setClassName(Button.class.getName());
                info.setClickable(true);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(final View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 1) {
                    final String str = isChooseed;
                    TimonTransmit.android_view_View_postDelayed(host, new Runnable() { // from class: X.0LxK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1473905j4.LIZ(host, str);
                        }
                    }, 1000L);
                }
                super.onInitializeAccessibilityEvent(host, event);
            }
        });
    }

    public static void LIZLLL(View view, final Function0 checked, final Function0 accessibilityText, final boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(checked, "checked");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05j3
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                Function0<String> function0 = accessibilityText;
                Function0<Boolean> function02 = checked;
                boolean z2 = z;
                info.setText(function0.invoke());
                info.setChecked(function02.invoke().booleanValue());
                info.setCheckable(true);
                if (z2) {
                    info.setClassName(Button.class.getName());
                }
            }
        });
    }
}
