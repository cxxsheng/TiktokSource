package X;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXP extends AccessibilityDelegateCompat {
    public final /* synthetic */ boolean a;

    public C1BXP(boolean z) {
        this.a = z;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void sendAccessibilityEvent(View host, int i) {
        TextView tabCountDot;
        Intrinsics.checkNotNullParameter(host, "host");
        if (i == 1 || !(host instanceof C2210251BVs)) {
            return;
        }
        C2210251BVs c2210251BVs = (C2210251BVs) host;
        Boolean boolValueOf = Boolean.valueOf(this.a);
        String strRelease = "";
        if (c2210251BVs != null) {
            String tabDesc = c2210251BVs.getTabDesc();
            if (c2210251BVs.getBadgeStyle() == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tabDesc);
                sb.append("，有新消息，按钮");
                strRelease = StringBuilderCache.release(sb);
            } else {
                if (!boolValueOf.booleanValue() && (tabCountDot = c2210251BVs.getTabCountDot()) != null && tabCountDot.getText() != null) {
                    strRelease = tabCountDot.getText().toString();
                }
                if (strRelease.length() <= 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(tabDesc);
                    sb2.append("，按钮");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(tabDesc);
                    sb3.append("，");
                    sb3.append(strRelease);
                    sb3.append("条未读消息，按钮");
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
        }
        c2210251BVs.setContentDescription(strRelease);
        super.sendAccessibilityEvent(host, i);
    }
}
