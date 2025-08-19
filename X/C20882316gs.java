package X;

import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20882316gs {
    public final InterfaceC20901816k1 LIZ;

    public final String LIZ() {
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1702406ep<C20871616f9> interfaceC1702406epGC0;
        C20871616f9 value;
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        IPkAudienceLoadService.LoadType loadType;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20882216grLLLLLLLLL = interfaceC20901816k1.LLLLLLLLL()) != null && (loadType = interfaceC20882216grLLLLLLLLL.getLoadType()) != null) {
            return loadType.getType();
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 == null || (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k12.LLLLLLZZ()) == null || (interfaceC1702406epGC0 = interfaceC20893416ifLLLLLLZZ.gC0()) == null || (value = interfaceC1702406epGC0.getValue()) == null) {
            return null;
        }
        return value.LIZIZ.LIZ;
    }

    public final String LIZIZ() {
        C20867916eY c20867916eYLLJJJJ;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20867916eYLLJJJJ = interfaceC20901816k1.LLJJJJ()) != null) {
            int iLIZ = c20867916eYLLJJJJ.LIZ();
            if (iLIZ != 0) {
                if (iLIZ != 2) {
                    if (iLIZ != 4) {
                        if (iLIZ != 8) {
                            if (iLIZ != 32) {
                                if (iLIZ != 64) {
                                    if (iLIZ != 128) {
                                        if (iLIZ != 256) {
                                            if (C20863616dr.LIZ(iLIZ, 2)) {
                                                if (C20863616dr.LIZ(iLIZ, 4)) {
                                                    return "pk_and_interact_audience";
                                                }
                                                if (C20863616dr.LIZ(iLIZ, 64)) {
                                                    return "multi_anchor_interact_audience";
                                                }
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("mode:");
                                                sb.append(iLIZ);
                                                return StringBuilderCache.release(sb);
                                            }
                                            if (C20863616dr.LIZ(iLIZ, 32)) {
                                                if (C20863616dr.LIZ(iLIZ, 4)) {
                                                    return "pk_with_audience";
                                                }
                                                if (C20863616dr.LIZ(iLIZ, 64)) {
                                                    return "multi_anchor_with_audience";
                                                }
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("mode:");
                                                sb2.append(iLIZ);
                                                return StringBuilderCache.release(sb2);
                                            }
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("mode:");
                                            sb3.append(iLIZ);
                                            return StringBuilderCache.release(sb3);
                                        }
                                        return "media_multi_anchor";
                                    }
                                    return "screen_live";
                                }
                                return "multi_anchor";
                            }
                            return "video_talk";
                        }
                        return "audio_talk";
                    }
                    return "cross_room";
                }
                return "video_audience";
            }
            return "none";
        }
        return "null";
    }

    public C20882316gs(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }
}
