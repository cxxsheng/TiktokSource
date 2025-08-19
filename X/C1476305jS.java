package X;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1476305jS extends AccessibilityDelegateCompat {
    public final /* synthetic */ AbstractC1432160nGN a;

    public C1476305jS(AbstractC1432160nGN abstractC1432160nGN) {
        this.a = abstractC1432160nGN;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        boolean z = true;
        info.setCheckable(true);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.itemView, R.id.b3b).getVisibility() != 0) {
            z = false;
        }
        info.setChecked(z);
        info.setClassName(RadioButton.class.getName());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.itemView, R.id.tv_name);
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        info.setContentDescription(text);
    }
}
