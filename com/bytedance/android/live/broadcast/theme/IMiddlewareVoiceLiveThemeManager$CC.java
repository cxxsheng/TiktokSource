package com.bytedance.android.live.broadcast.theme;

import X.C0Q7B;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import kotlin.jvm.functions.Function2;

/* renamed from: com.bytedance.android.live.broadcast.theme.IMiddlewareVoiceLiveThemeManager$-CC, reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class IMiddlewareVoiceLiveThemeManager$CC {
    public static void $default$updateThemeList(C0Q7B c0q7b, int i) {
    }

    public static /* synthetic */ IVoiceLiveTheme currentTheme$default(C0Q7B c0q7b, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 2;
            }
            return c0q7b.LJIIIZ(i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: currentTheme");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestThemeList$default(C0Q7B c0q7b, int i, Function2 function2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 2;
            }
            if ((i2 & 2) != 0) {
                function2 = null;
            }
            c0q7b.LJIILJJIL(i, function2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestThemeList");
    }

    public static /* synthetic */ void selectTheme$default(C0Q7B c0q7b, long j, IVoiceLiveTheme iVoiceLiveTheme, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                i = 2;
            }
            c0q7b.LJIIIIZZ(j, iVoiceLiveTheme, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectTheme");
    }
}
