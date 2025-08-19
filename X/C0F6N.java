package X;

import Y.AObjectS734S0100000_8;
import Y.AObjectS81S0101000_8;
import Y.AObjectS9S1001000_8;
import androidx.compose.runtime.ComposerImpl;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerDetailPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManageDetailPageComposeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* renamed from: X.0F6N, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6N {
    public static final void LIZ(int i, C0F5S c0f5s, final String param) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(param, "param");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(129826972);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(param)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C0F6L.LIZ(false, null, C0FTM.LIZIZ(composerImplLJIJJLI, 46272491, new Function2<C0F5S, Integer, Unit>() { // from class: X.0F6C
                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(C0F5S c0f5s2, Integer num) {
                    C0F5S c0f5s3 = c0f5s2;
                    if ((num.intValue() & 3) == 2 && c0f5s3.LJIIZILJ()) {
                        c0f5s3.LJIJ();
                    } else {
                        final String str = param;
                        KlayModuleKt.LIZ(null, null, null, null, C0FTM.LIZIZ(c0f5s3, 1171033098, new Function3<InterfaceC387730F2a, C0F5S, Integer, Unit>() { // from class: X.0F6B
                            @Override // kotlin.jvm.functions.Function3
                            public final Unit invoke(InterfaceC387730F2a Klay, C0F5S c0f5s4, Integer num2) {
                                C0F5S c0f5s5 = c0f5s4;
                                int iIntValue = num2.intValue();
                                Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
                                if ((iIntValue & 17) == 16 && c0f5s5.LJIIZILJ()) {
                                    c0f5s5.LJIJ();
                                } else {
                                    Json.Default r2 = Json.Default;
                                    String str2 = str;
                                    r2.getSerializersModule();
                                    CommonSubscribeManageDetailPageComposeKt.LIZ((SubScribeManagerDetailPageEnterParam) r2.decodeFromString(SubScribeManagerDetailPageEnterParam.Companion.serializer(), str2), c0f5s5, 0);
                                }
                                return Unit.INSTANCE;
                            }
                        }), c0f5s3, 24576, 15);
                    }
                    return Unit.INSTANCE;
                }
            }), composerImplLJIJJLI, 384, 3);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS9S1001000_8(param, i, 0);
        }
    }

    public static final void LIZIZ(SubScribeManagerPageEnterParam param, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(param, "param");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1335248971);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(param)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C0F6L.LIZ(false, null, C0FTM.LIZIZ(composerImplLJIJJLI, 1199386948, new AObjectS734S0100000_8(param, 15)), composerImplLJIJJLI, 384, 3);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS81S0101000_8(param, i, 6);
        }
    }
}
