package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088970eKq {
    public static final C1088970eKq LIZ = new C1088970eKq();

    public final void LIZIZ(TextView originView, String className, List viewList) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        Intrinsics.checkNotNullParameter(originView, "originView");
        Intrinsics.checkNotNullParameter(className, "className");
        String string = originView.getText().toString();
        Iterator it = viewList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                LIZ(this, view, string, className, null, 4);
            }
        }
    }

    public static void LIZ(C1088970eKq c1088970eKq, View view, final String content, final String className, final Function1 function1, int i) {
        if ((i & 2) != 0) {
            className = DmtTextView.class.getName();
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        c1088970eKq.getClass();
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(className, "className");
        view.setClickable(true);
        view.setImportantForAccessibility(1);
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0Lwf
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                host.setContentDescription(content);
                info.setClassName(className);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                Function1<AccessibilityEvent, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(event);
                }
            }
        });
    }
}
