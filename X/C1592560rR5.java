package X;

import android.text.Spanned;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592560rR5 {
    public static final C1592560rR5 LIZ = new C1592560rR5();

    public static void LIZ(Spanned spanned, View view, AbstractC1587520rIx abstractC1587520rIx) {
        final String string;
        final boolean z;
        String str;
        if (view == null || spanned == null) {
            return;
        }
        C1596990rYE[] c1596990rYEArr = (C1596990rYE[]) C1594530rUG.LIZ(spanned.length(), spanned, C1596990rYE.class);
        final boolean z2 = true;
        if (c1596990rYEArr != null && c1596990rYEArr.length != 0) {
            String strRelease = "";
            int i = 0;
            int i2 = 0;
            int spanStart = 0;
            int spanEnd = 0;
            String strRelease2 = "";
            while (i < spanned.length()) {
                if (i2 < c1596990rYEArr.length) {
                    spanStart = spanned.getSpanStart(c1596990rYEArr[i2]);
                    spanEnd = spanned.getSpanEnd(c1596990rYEArr[i2]);
                }
                if (spanStart <= i && i < spanEnd) {
                    C961640b1T c961640b1T = c1596990rYEArr[i2].n;
                    if (c961640b1T != null && (str = c961640b1T.LIZ) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease2);
                        sb.append(str);
                        strRelease2 = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append((Object) spanned.subSequence(spanStart, spanEnd));
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    i2++;
                    i = spanEnd;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(spanned.charAt(i));
                    strRelease = StringBuilderCache.release(sb3);
                    i++;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(strRelease2);
            string = StringBuilderCache.release(sb4);
        } else {
            string = spanned.toString();
        }
        if (abstractC1587520rIx != null && new SettingKey<Boolean>() { // from class: X.082C
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (abstractC1587520rIx.LJJIFFI() != null) {
                z = true;
            } else {
                z = false;
            }
            if (abstractC1587520rIx.LJJIFFI() == null) {
                z2 = false;
            }
            LiveAccessibilityHelper.LIZLLL(view, new AccessibilityDelegateCompat() { // from class: X.0rTs
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    boolean z3 = z;
                    boolean z4 = z2;
                    String str2 = string;
                    if (!z3) {
                        info.setClickable(false);
                        info.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                    }
                    if (!z4) {
                        info.setLongClickable(false);
                        info.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_LONG_CLICK);
                    }
                    if (str2.length() > 0) {
                        info.setContentDescription(str2);
                    }
                }
            });
            return;
        }
        LiveAccessibilityHelper.LIZ(view, string);
    }
}
