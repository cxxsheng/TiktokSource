package com.bytedance.android.ec.core.utils;

import android.view.View;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CStatusBarUtils {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void adjustStatusBar(View view) {
        Companion.adjustStatusBar(view);
    }

    public static final class Companion {
        @JvmStatic
        public final void adjustStatusBar(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(view.getContext());
        }
    }
}
