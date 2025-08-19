package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import com.bytedance.sdk.xbridge.cn.auth.PermissionConfigV2Parser;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONObject;

/* renamed from: X.0pbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522170pbY extends AbstractC1522160pbX {
    public static final List<Class<? extends AbstractC1522160pbX>> LJI = CollectionsKt__CollectionsKt.mutableListOf(C1522120pbT.class, C1522130pbU.class);
    public static final List<Class<? extends AbstractC1522160pbX>> LJII = CollectionsKt__CollectionsKt.mutableListOf(C1522110pbS.class, C1522120pbT.class, C1522130pbU.class);
    public final List<AbstractC1522160pbX> LIZIZ;
    public IPermissionConfigProvider LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC1522210pbc LJ;
    public final String LJFF = "PermissionConfigLoaderChain";

    @Override // X.AbstractC1522160pbX
    public final String LIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC1522160pbX
    public final JSONObject LIZIZ() {
        boolean z;
        String strProvideGeckoAccessKey;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.aut.loa.per63", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PermissionConfigLoaderChain: load error, e=");
            String message = th.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            sb.append(message);
            XBridge.LIZ(StringBuilderCache.release(sb));
        }
        for (AbstractC1522160pbX abstractC1522160pbX : this.LIZIZ) {
            JSONObject jSONObjectLIZIZ = abstractC1522160pbX.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PermissionConfigLoaderChain: loaderList size:");
            sb2.append(this.LIZIZ.size());
            sb2.append(" loader=");
            sb2.append(abstractC1522160pbX.LIZ());
            sb2.append(" resp==null: ");
            if (jSONObjectLIZIZ == null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            XBridge.LIZ(StringBuilderCache.release(sb2));
            if (jSONObjectLIZIZ != null) {
                String strLIZ = abstractC1522160pbX.LIZ();
                C1522230pbe.LIZ = C1522220pbd.LIZ;
                IPermissionConfigProvider iPermissionConfigProvider = C1522220pbd.LIZ;
                if (iPermissionConfigProvider != null) {
                    strProvideGeckoAccessKey = iPermissionConfigProvider.provideGeckoAccessKey();
                } else {
                    strProvideGeckoAccessKey = null;
                }
                PermissionConfigV2Parser.LJII(strProvideGeckoAccessKey, strLIZ, this.LIZLLL, jSONObjectLIZIZ);
                C1522530pc8.LIZ.getClass();
                C1522530pc8.LIZIZ();
                InterfaceC1522210pbc interfaceC1522210pbc = this.LJ;
                if (interfaceC1522210pbc != null) {
                    interfaceC1522210pbc.onSuccess();
                    return null;
                }
                return null;
            }
        }
        XBridge.LIZ("PermissionConfigLoaderChain: finalResp is null");
        return null;
    }

    @Override // X.AbstractC1522160pbX
    public final void LIZJ(IPermissionConfigProvider iPermissionConfigProvider) {
        this.LIZJ = iPermissionConfigProvider;
    }

    public C1522170pbY(List list, IPermissionConfigProvider iPermissionConfigProvider, boolean z, InterfaceC1522210pbc interfaceC1522210pbc) {
        this.LIZIZ = list;
        this.LIZJ = iPermissionConfigProvider;
        this.LIZLLL = z;
        this.LJ = interfaceC1522210pbc;
    }
}
