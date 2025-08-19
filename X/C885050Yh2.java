package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.settings.FtStaggerDualColumnLargeFont;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;

/* renamed from: X.0Yh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885050Yh2 {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ() {
        int i = C775300UMr.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                return 0.0f;
            }
            return C938603ev.LIZ(10);
        }
        return C938603ev.LIZ(4);
    }

    public static void LIZJ(int i, TextView textView) {
        if (!FtStaggerDualColumnLargeFont.LIZ() || textView == null) {
            return;
        }
        int i2 = C775300UMr.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                AnonymousClass0852.LIZIZ(textView, i, FeedFontMode.SCALE_130.getValue());
                return;
            }
            return;
        }
        AnonymousClass0852.LIZIZ(textView, i, FeedFontMode.SCALE_115.getValue());
    }

    public static void LIZIZ(int i, int i2, View view) {
        ViewGroup.LayoutParams layoutParams;
        if (!FtStaggerDualColumnLargeFont.LIZ() || view == null) {
            return;
        }
        if (C775300UMr.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()] == 2 && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = DuxUnitExtensionKt.dp2px(i);
            layoutParams.height = DuxUnitExtensionKt.dp2px(i2);
        }
    }

    public static void LIZLLL(int i, int i2, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        if (!FtStaggerDualColumnLargeFont.LIZ() || viewGroup == null) {
            return;
        }
        int i3 = C775300UMr.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i3 != 1) {
            if (i3 == 2 && (layoutParams = viewGroup.getLayoutParams()) != null) {
                layoutParams.height = DuxUnitExtensionKt.dp2px(i2);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.height = DuxUnitExtensionKt.dp2px(i);
    }
}
