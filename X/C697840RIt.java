package X;

import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697840RIt extends AccessibilityDelegateCompat {
    public final /* synthetic */ View a;

    public C697840RIt(C1369710lde c1369710lde) {
        this.a = c1369710lde;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.setText(this.a.getContext().getString(R.string.__res_0x7f11012b));
        info.setClassName(Button.class.getName());
    }
}
