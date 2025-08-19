package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.asve.recorder.media.VEMediaController;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEGetFrameSettings$IGetFrameCallback$CC;
import com.ss.android.vesdk.VESize;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759680vmd {
    public static final void LIZ(VEMediaController vEMediaController, TEFrameSizei tEFrameSizei, boolean z, boolean z2, boolean z3, final Function2<? super VEFrame, ? super Integer, Unit> function2, final Function2<? super Bitmap, ? super Integer, Unit> function22, final InterfaceC1759540vmP interfaceC1759540vmP, final Function0<Unit> function0, boolean z4, int i) {
        VEGetFrameSettings.VEGetFrameType vEGetFrameType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get hd frame: ");
        sb.append(!z3);
        StringBuilderCache.release(sb);
        C1759690vme c1759690vme = new C1759690vme();
        if (z) {
            VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
            VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
            vEGetFrameSettings.LJ = vEGetFrameEffectType;
            vEGetFrameSettings.LJIIIZ = new InterfaceC1756540vhZ() { // from class: X.0vmH
                @Override // X.InterfaceC1756540vhZ
                public final void LIZ(VEFrame vEFrame, int i2) {
                    Function2<VEFrame, Integer, Unit> function23 = function2;
                    if (function23 != null) {
                        function23.invoke(vEFrame, Integer.valueOf(i2));
                    }
                }
            };
            vEGetFrameSettings.LJFF = false;
        } else {
            VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType2 = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
            VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
            vEGetFrameSettings2.LJ = vEGetFrameEffectType2;
            vEGetFrameSettings2.LJFF = true;
        }
        VEGetFrameSettings vEGetFrameSettings3 = c1759690vme.LIZ;
        vEGetFrameSettings3.LJIILJJIL = i;
        vEGetFrameSettings3.LJIILL = z2;
        if (z3) {
            vEGetFrameType = VEGetFrameSettings.VEGetFrameType.HD_GET_FRAME_MODE;
        } else {
            vEGetFrameType = VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE;
        }
        vEGetFrameSettings3.LIZ = vEGetFrameType;
        vEGetFrameSettings3.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
        VESize vESizeLJJLIL = vEMediaController.LJJLIL(i, tEFrameSizei.a, tEFrameSizei.b);
        VEGetFrameSettings vEGetFrameSettings4 = c1759690vme.LIZ;
        vEGetFrameSettings4.LIZIZ = vESizeLJJLIL;
        vEGetFrameSettings4.LJIIJ = new InterfaceC1756380vhJ() { // from class: X.0vmS
            @Override // X.InterfaceC1756380vhJ
            public final void LIZ(HashMap<String, String> map) {
                InterfaceC1759540vmP interfaceC1759540vmP2 = interfaceC1759540vmP;
                if (interfaceC1759540vmP2 != null) {
                    Intrinsics.checkNotNull(map);
                    interfaceC1759540vmP2.LIZ(map);
                }
            }
        };
        vEGetFrameSettings4.LJII = new InterfaceC1756390vhK() { // from class: X.0RLx
            @Override // X.InterfaceC1756390vhK
            public final /* synthetic */ void LIZ(VEFrame vEFrame, int i2) {
                VEGetFrameSettings$IGetFrameCallback$CC.$default$onResult(this, vEFrame, i2);
            }

            @Override // X.InterfaceC1756390vhK
            public final void onResult(int[] data, int i2, int i3) {
                Intrinsics.checkNotNullParameter(data, "data");
                function22.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(data, i2, i3, Bitmap.Config.ARGB_8888), 0);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
        vEGetFrameSettings4.LJIL = z4;
        vEMediaController.LIZ.LJ(vEGetFrameSettings4);
    }
}
