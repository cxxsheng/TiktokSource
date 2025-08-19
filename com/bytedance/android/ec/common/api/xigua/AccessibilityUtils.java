package com.bytedance.android.ec.common.api.xigua;

import X.C564290Lxw;
import android.view.View;
import android.widget.Button;
import androidx.core.view.ViewCompat;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AccessibilityUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new AccessibilityUtils();
    }

    @JvmStatic
    public static final void setContentDescriptionWithButtonType(View view, String str) {
        if (!Intrinsics.areEqual((Object) null, Boolean.FALSE) && view != null) {
            ViewCompat.setAccessibilityDelegate(view, new C564290Lxw(str, Button.class.getName()));
        }
    }
}
