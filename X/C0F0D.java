package X;

import androidx.compose.ui.platform.InspectableValueKt;
import com.bytedance.kmp.live.ug.livetab.base.modifier.ModifierUtilsKt$throttleClick$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F0D, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0D {
    public static final InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Function0 onClick, C0F5S c0f5s) {
        Intrinsics.checkNotNullParameter(interfaceC387190Ezy, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        c0f5s.LJIILJJIL(1240606713);
        InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = interfaceC387190Ezy.LJIIIZ(new C387090Ezo(InspectableValueKt.LIZ, new ModifierUtilsKt$throttleClick$1(500L, onClick)));
        c0f5s.LJJIJIIJI();
        return interfaceC387190EzyLJIIIZ;
    }
}
