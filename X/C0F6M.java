package X;

import com.bytedance.dux.compose.basic.DuxThemeColorMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0F6M, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6M {
    public static final MutableStateFlow<C0F5G> LIZ;
    public static final MutableStateFlow LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0F7g] */
    static {
        C385940Exx c385940Exx = C0F7Y.LIZ;
        C0F7J newValue = C0F7J.LIZ;
        MutableStateFlow<C0F5G> MutableStateFlow = StateFlowKt.MutableStateFlow(newValue);
        LIZ = MutableStateFlow;
        LIZIZ = MutableStateFlow;
        int iLJJJLL = C921403c9.LIZ().LJJJLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateColorScheme ,colorMode = ");
        sb.append(DuxThemeColorMode.values()[iLJJJLL]);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C384910EwI.LIZIZ.LJ("DuxCompose", msg, false);
        if (iLJJJLL == DuxThemeColorMode.DARK.getThemeColorMode()) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            MutableStateFlow.setValue(newValue);
        } else if (iLJJJLL == DuxThemeColorMode.LIGHT.getThemeColorMode()) {
            C0F7K newValue2 = C0F7K.LIZ;
            Intrinsics.checkNotNullParameter(newValue2, "newValue");
            MutableStateFlow.setValue(newValue2);
        }
        C921403c9.LIZ().LJJIIZI(new Object() { // from class: X.0F7g
        });
    }
}
