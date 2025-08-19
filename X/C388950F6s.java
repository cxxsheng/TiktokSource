package X;

import androidx.compose.ui.graphics.BlockGraphicsLayerElement;
import androidx.compose.ui.graphics.GraphicsLayerElement;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0F6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388950F6s {
    public static final InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Function1<? super InterfaceC389360F8h, Unit> function1) {
        return interfaceC387190Ezy.LJIIIZ(new BlockGraphicsLayerElement(function1));
    }

    public static InterfaceC387190Ezy LIZIZ(InterfaceC387190Ezy interfaceC387190Ezy, float f, float f2, float f3, float f4, InterfaceC388400F4p interfaceC388400F4p, boolean z, int i, int i2) {
        float f5;
        long j;
        long j2;
        long j3;
        int i3 = i;
        boolean z2 = z;
        float f6 = f2;
        InterfaceC388400F4p interfaceC388400F4p2 = interfaceC388400F4p;
        float f7 = f4;
        float f8 = f3;
        float f9 = f;
        if ((i2 & 1) != 0) {
            f9 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f6 = 1.0f;
        }
        if ((i2 & 4) != 0) {
            f8 = 1.0f;
        }
        if ((i2 & 256) != 0) {
            f7 = 0.0f;
        }
        if ((i2 & 512) != 0) {
            f5 = 8.0f;
        } else {
            f5 = 0.0f;
        }
        if ((i2 & 1024) != 0) {
            j = C0F73.LIZIZ;
        } else {
            j = 0;
        }
        if ((i2 & 2048) != 0) {
            interfaceC388400F4p2 = C0F40.LIZ;
        }
        if ((i2 & 4096) != 0) {
            z2 = false;
        }
        if ((i2 & 16384) != 0) {
            j2 = C0F5Q.LIZ;
        } else {
            j2 = 0;
        }
        if ((32768 & i2) != 0) {
            j3 = C0F5Q.LIZ;
        } else {
            j3 = 0;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            i3 = 0;
        }
        return interfaceC387190Ezy.LJIIIZ(new GraphicsLayerElement(f9, f6, f8, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f7, f5, j, interfaceC388400F4p2, z2, null, j2, j3, i3));
    }
}
