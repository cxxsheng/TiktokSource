package X;

import Y.AComparatorS89S0000000_39;
import Y.AObjectS278S0000000_39;
import Y.AObjectS517S0100000_39;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IResolutionInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12Ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19759112Ck implements ResolutionInfoContext {
    public boolean LIZ = true;
    public C19757812Bx LIZIZ;
    public IXPlayApiForLive.IResolutionInfo LIZJ;
    public IXPlayApiForLive.IResolutionInfo LIZLLL;
    public final /* synthetic */ C19759612Cp LJ;

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final IXPlayApiForLive.IResolutionInfo getRealResolutionInfo() {
        return this.LJ.LIZLLL();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final IXPlayApiForLive.IResolutionInfo getBigClosestResolutionInfo() {
        C19759612Cp c19759612Cp = this.LJ;
        c19759612Cp.getClass();
        return c19759612Cp.LJJI(new AComparatorS89S0000000_39(1), new AObjectS278S0000000_39(1));
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final IXPlayApiForLive.IResolutionInfo getLowClosestResolutionInfo() {
        C19759612Cp c19759612Cp = this.LJ;
        c19759612Cp.getClass();
        return c19759612Cp.LJJI(new AComparatorS89S0000000_39(0), new AObjectS278S0000000_39(0));
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final int getVirtualType() {
        IXPlayApiForLive.IResolutionInfo currentResolutionInfo = getCurrentResolutionInfo();
        if (currentResolutionInfo instanceof IXPlayApiForLive.VirtualResolutionInfo) {
            return ((IXPlayApiForLive.VirtualResolutionInfo) currentResolutionInfo).getVirtualType();
        }
        return 0;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final IXPlayApiForLive.IResolutionInfo getCurrentResolutionInfo() {
        if (this.LIZ && (this.LIZJ == null || this.LIZLLL != null)) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new C19757812Bx(new AObjectS517S0100000_39(this, 0));
            }
            return this.LIZIZ;
        }
        return this.LJ.LIZLLL();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final List<IXPlayApiForLive.IResolutionInfo> getSupportResolutionInfos() {
        ArrayList arrayList = new ArrayList();
        if (this.LIZ) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new C19757812Bx(new AObjectS517S0100000_39(this, 0));
            }
            arrayList.add(this.LIZIZ);
        }
        List<IXPlayApiForLive.IResolutionInfo> listLJJIFFI = this.LJ.LJJIFFI();
        if (listLJJIFFI != null) {
            arrayList.addAll(listLJJIFFI);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final void setEnableAutoResolution(boolean z) {
        this.LIZ = z;
    }

    public C19759112Ck(C19759612Cp c19759612Cp) {
        this.LJ = c19759612Cp;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext
    public final void switchResolutionInfo(IXPlayApiForLive.IResolutionInfo iResolutionInfo, boolean z) {
        String name;
        IXPlayApiForLive.IResolutionInfo iResolutionInfo2;
        if (this.LJ.LIZLLL) {
            C1EWE.LIZIZ(4, "XplayApiImpl", "switchResolutionInfo, but inStreamDebug");
            return;
        }
        if (z) {
            this.LIZJ = iResolutionInfo;
            if (iResolutionInfo instanceof IXPlayApiForLive.VirtualResolutionInfo) {
                iResolutionInfo2 = iResolutionInfo;
            } else {
                iResolutionInfo2 = null;
            }
            this.LIZLLL = iResolutionInfo2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchResolutionInfo ResolutionInfo = ");
        sb.append(iResolutionInfo.getName());
        sb.append(", manual: ");
        sb.append(z);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        boolean z2 = iResolutionInfo instanceof IXPlayApiForLive.VirtualResolutionInfo;
        if (!z2) {
            C19759612Cp c19759612Cp = this.LJ;
            c19759612Cp.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchResolution target = ");
            sb2.append(iResolutionInfo.getName());
            C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb2));
            List<IResolutionInfo> supportResolutionInfos = c19759612Cp.LIZ.getSupportResolutionInfos();
            if (supportResolutionInfos == null) {
                C1EWE.LIZIZ(6, "XplayApiImpl", "switchResolution list is null");
            } else {
                int i = 0;
                while (true) {
                    if (i < supportResolutionInfos.size()) {
                        String id = supportResolutionInfos.get(i).getId();
                        if (id == null) {
                            C1EWE.LIZIZ(6, "XplayApiImpl", "targetID is null");
                            break;
                        } else {
                            if (id.equals(iResolutionInfo.getId())) {
                                c19759612Cp.LIZ.switchResolution(i);
                                break;
                            }
                            i++;
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("switchResolution not found id = ");
                        sb3.append(iResolutionInfo.getId());
                        C1EWE.LIZIZ(6, "XplayApiImpl", StringBuilderCache.release(sb3));
                        break;
                    }
                }
            }
        }
        C19759612Cp c19759612Cp2 = this.LJ;
        c19759612Cp2.getClass();
        if (!z2) {
            name = iResolutionInfo.getName();
        } else {
            name = "自动";
        }
        c19759612Cp2.addMonitorCommonParams("gcp_definition_level", name);
    }
}
