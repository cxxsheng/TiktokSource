package X;

import com.bytedance.android.live.core.resources.AssetPoolConfig;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.CleanOpportunity;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0siP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641740siP implements InterfaceC1610706Cg, C07VH {
    public final C21127317fI a;
    public final InterfaceC1641570si8 b;
    public final C21128117fQ c;
    public final List<InterfaceC1641730siO> d;
    public InterfaceC21141917he e;
    public boolean f;
    public final C1635490sYK g;

    public final long LIZ() {
        InterfaceC1641730siO interfaceC1641730siO;
        List<InterfaceC1641730siO> list = this.d;
        if ((!list.isEmpty()) && (interfaceC1641730siO = (InterfaceC1641730siO) CollectionsKt___CollectionsKt.first((List) list)) != null) {
            return interfaceC1641730siO.LIZJ();
        }
        return 0L;
    }

    @Override // X.C07VH
    public final void onStop() {
        ((InterfaceC1461010o0u) C1486800ogV.LIZ(InterfaceC1461010o0u.class)).LJIL(this.g);
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC1641730siO) it.next()).destroy();
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC21141917he interfaceC21141917heLJFF = C21201217rD.LJFF();
        this.e = interfaceC21141917heLJFF;
        if (interfaceC21141917heLJFF.getEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable is true, ");
            sb.append(this.e.getPoolConfig().size());
            C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
            ((InterfaceC1461010o0u) C1486800ogV.LIZ(InterfaceC1461010o0u.class)).LJIIIIZZ(this.g);
            if (this.e.getEnable()) {
                ((ArrayList) this.d).add(new LRUCleanStrategy(this.a, this.b, this.c));
                Iterator it = ((ArrayList) this.d).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1641730siO) it.next()).init();
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enable is false, ");
        sb2.append(this.e.getPoolConfig().size());
        C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb2), null);
    }

    public final void LIZLLL(List<? extends IAssetsModel> assetList) {
        Intrinsics.checkNotNullParameter(assetList, "assetList");
        if (!this.e.getEnable()) {
            return;
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC1641730siO) it.next()).LJ(assetList);
        }
    }

    public final void LJIIIZ(Map<String, ? extends AssetPoolConfig> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (!this.e.getEnable()) {
            return;
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC1641730siO) it.next()).LIZIZ(map);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0sYK] */
    public C1641740siP(C21127317fI resourceRecordService, InterfaceC1641570si8 assetsService, C21128117fQ resourceFileCacheService) {
        Intrinsics.checkNotNullParameter(resourceRecordService, "resourceRecordService");
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        Intrinsics.checkNotNullParameter(resourceFileCacheService, "resourceFileCacheService");
        this.a = resourceRecordService;
        this.b = assetsService;
        this.c = resourceFileCacheService;
        this.d = new ArrayList();
        this.e = (InterfaceC21141917he) C21248617yr.LIZLLL(InterfaceC21141917he.class);
        this.g = new InterfaceC1457860nvp() { // from class: X.0sYK
            @Override // X.InterfaceC1457860nvp
            public final void LIZ(boolean z) {
                Iterator it = ((ArrayList) this.LIZ.d).iterator();
                while (it.hasNext()) {
                    InterfaceC1641730siO interfaceC1641730siO = (InterfaceC1641730siO) it.next();
                    if (z && !this.LIZ.f) {
                        interfaceC1641730siO.LIZ(CleanOpportunity.EXIT_THE_BACKGROUND, null);
                    } else {
                        interfaceC1641730siO.LIZLLL(CleanOpportunity.EXIT_THE_BACKGROUND);
                    }
                }
            }
        };
    }
}
