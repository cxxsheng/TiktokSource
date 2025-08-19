package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.XplayH5MixConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.mixer.VideoMixer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0POE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0POE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C641740OzZ region, int i) {
        C307970BvU c307970BvU;
        float anchorRegionMixRatio;
        Intrinsics.checkNotNullParameter(region, "region");
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null && (c307970BvU = c307980BvV.LIZIZ) != null && Intrinsics.areEqual(c307970BvU.LIZ("is_xplay_mixing"), Boolean.TRUE)) {
            if (i == 7 || i == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkFitRtcMixRegion, region: width=");
                sb.append(region.LJFF);
                sb.append(", height=");
                sb.append(region.LJI);
                sb.append(", x=");
                sb.append(region.LIZLLL);
                sb.append(", y=");
                sb.append(region.LJ);
                sb.append(", renderMode=");
                sb.append(region.LJIILLIIL);
                sb.append(',');
                ALogger.d("MixerAdapterStreamUtils", StringBuilderCache.release(sb));
                ReadOnlyProperty readOnlyProperty = C0Q6W.p0;
                KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
                XplayH5MixConfig xplayH5MixConfig = (XplayH5MixConfig) ((Map) readOnlyProperty.getValue(null, kPropertyArr[299])).get(Integer.valueOf(i));
                if (xplayH5MixConfig != null) {
                    anchorRegionMixRatio = xplayH5MixConfig.getAnchorRegionMixRatio();
                } else {
                    anchorRegionMixRatio = 1.0f;
                }
                double d = region.LJFF;
                double d2 = anchorRegionMixRatio;
                double d3 = d * d2;
                double d4 = region.LJI;
                double d5 = d2 * d4;
                double d6 = region.LIZLLL + (d - d3);
                double d7 = region.LJ + ((d4 - d5) / 2);
                region.LJFF = d3;
                region.LJI = d5;
                region.LIZLLL = d6;
                region.LJ = d7;
                region.LJIILLIIL = 2;
                if (((Boolean) C0Q6W.LLZLLLL.getValue(null, kPropertyArr[226])).booleanValue()) {
                    InterfaceC304490Bps.O3.getClass();
                    if (C0C8L.LIZ() != null) {
                        InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
                        Intrinsics.checkNotNull(interfaceC304490BpsLIZ);
                        if (interfaceC304490BpsLIZ.getAnchorRtcManager() != null) {
                            InterfaceC309910Byc.n2.getClass();
                            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                            Intrinsics.checkNotNull(interfaceC309910BycLIZ);
                            if (!interfaceC309910BycLIZ.o8()) {
                                InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                                Intrinsics.checkNotNull(interfaceC309910BycLIZ2);
                                interfaceC309910BycLIZ2.W6(true);
                                InterfaceC304490Bps interfaceC304490BpsLIZ2 = C0C8L.LIZ();
                                Intrinsics.checkNotNull(interfaceC304490BpsLIZ2);
                                C0CBI anchorRtcManager = interfaceC304490BpsLIZ2.getAnchorRtcManager();
                                Intrinsics.checkNotNull(anchorRtcManager);
                                anchorRtcManager.LIZLLL();
                            }
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkFitRtcMixRegion, sizeRation: ");
                sb2.append(anchorRegionMixRatio);
                sb2.append(", newRegion: width=");
                sb2.append(region.LJFF);
                sb2.append(", height=");
                sb2.append(region.LJI);
                sb2.append(", x=");
                sb2.append(region.LIZLLL);
                sb2.append(", y=");
                sb2.append(region.LJ);
                sb2.append(", renderMode=");
                sb2.append(region.LJIILLIIL);
                sb2.append(',');
                ALogger.d("MixerAdapterStreamUtils", StringBuilderCache.release(sb2));
            }
        }
    }

    public static void LIZIZ(VideoMixer.VideoMixerDescription layerDescription, boolean z, int i) {
        Intrinsics.checkNotNullParameter(layerDescription, "layerDescription");
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null && c307980BvV.LIZIZ() && z) {
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() != null) {
                if (i == 7 || i == 1) {
                    ALogger.d("MixerAdapterStreamUtils", "setLayerFitOnMixing");
                    layerDescription.setMode(1);
                }
            }
        }
    }
}
