package X;

import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.ss.avframework.mixer.VideoMixer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0POF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0POF {
    public static void LIZ(C641740OzZ region) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(region, "region");
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        boolean z = false;
        if (interfaceC309910BycLIZ != null && interfaceC309910BycLIZ.isLinkCasting()) {
            InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
            Intrinsics.checkNotNull(interfaceC309910BycLIZ2);
            C0POG c0pogN4 = interfaceC309910BycLIZ2.N4();
            JSONObject jSONObject = new JSONObject();
            if (c0pogN4 == null) {
                z = true;
            }
            jSONObject.put("is_config_null", String.valueOf(z));
            float f4 = 0.0f;
            if (c0pogN4 != null) {
                f = c0pogN4.LIZ;
            } else {
                f = 0.0f;
            }
            jSONObject.put("left_margin", String.valueOf(f));
            if (c0pogN4 != null) {
                f2 = c0pogN4.LIZIZ;
            } else {
                f2 = 0.0f;
            }
            jSONObject.put("top_margin", String.valueOf(f2));
            if (c0pogN4 != null) {
                f3 = c0pogN4.LIZJ;
            } else {
                f3 = 0.0f;
            }
            jSONObject.put("width_ratio", String.valueOf(f3));
            if (c0pogN4 != null) {
                f4 = c0pogN4.LIZLLL;
            }
            jSONObject.put("height_ratio", String.valueOf(f4));
            C0CKT.LJIJJ(LinkMonitorData.LinkCastAnchorAdjustRtcMixLayout, jSONObject, 0, null, false, 28);
            if (c0pogN4 != null) {
                double d = c0pogN4.LIZJ;
                double d2 = c0pogN4.LIZLLL;
                region.LJFF = d;
                region.LJI = d2;
                double d3 = c0pogN4.LIZ;
                double d4 = c0pogN4.LIZIZ;
                region.LIZLLL = d3;
                region.LJ = d4;
                region.LJIILLIIL = 2;
                if (((Boolean) C0Q6W.LLZLLLL.getValue(null, C0Q6W.LIZ[226])).booleanValue()) {
                    InterfaceC304490Bps.O3.getClass();
                    if (C0C8L.LIZ() != null) {
                        InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
                        Intrinsics.checkNotNull(interfaceC304490BpsLIZ);
                        if (interfaceC304490BpsLIZ.getAnchorRtcManager() != null) {
                            InterfaceC309910Byc interfaceC309910BycLIZ3 = C313420CAf.LIZ();
                            Intrinsics.checkNotNull(interfaceC309910BycLIZ3);
                            if (!interfaceC309910BycLIZ3.o8()) {
                                InterfaceC309910Byc interfaceC309910BycLIZ4 = C313420CAf.LIZ();
                                Intrinsics.checkNotNull(interfaceC309910BycLIZ4);
                                interfaceC309910BycLIZ4.W6(true);
                                InterfaceC304490Bps interfaceC304490BpsLIZ2 = C0C8L.LIZ();
                                Intrinsics.checkNotNull(interfaceC304490BpsLIZ2);
                                C0CBI anchorRtcManager = interfaceC304490BpsLIZ2.getAnchorRtcManager();
                                Intrinsics.checkNotNull(anchorRtcManager);
                                anchorRtcManager.LIZLLL();
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LIZIZ(VideoMixer.VideoMixerDescription layerDescription, boolean z, int i) {
        Intrinsics.checkNotNullParameter(layerDescription, "layerDescription");
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ == null || !interfaceC309910BycLIZ.isLinkCasting()) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isLinkCasting()) {
                return;
            }
        }
        if (z && i != 7) {
            layerDescription.setMode(1);
        }
    }
}
