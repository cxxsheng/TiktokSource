package X;

import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.Behavior;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562610qem implements IKitInitParam {
    public LynxGroup LIZIZ;
    public String LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public C593960NBf LJII;
    public Function1<? super LynxViewBuilder, Unit> LJIIIIZZ;
    public InterfaceC831960Wdb LJIIIZ;
    public HybridSchemaParam LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final Map<String, Object> LJIILLIIL;
    public final List<LynxViewClient> LJIIZILJ;
    public final Map<String, C1563380qg1> LJIJ = null;
    public List<Behavior> LJIJI = null;
    public C617200O2p LJIJJ = null;
    public C617440O3n LJIJJLI = null;
    public String LJIL = null;
    public Uri LJJ = null;
    public final HybridKitType LIZ = HybridKitType.LYNX;
    public Integer LJFF = -1;
    public Integer LJI = -1;
    public boolean LJIIL = true;

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridSchemaParam LIZLLL() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Uri getLoadUri() {
        return this.LJJ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridKitType getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Map<String, Object> LJIIL() {
        Map<String, Object> globalProps = this.LJIILLIIL;
        Intrinsics.checkExpressionValueIsNotNull(globalProps, "globalProps");
        return globalProps;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final boolean LIZJ() {
        HybridSchemaParam hybridSchemaParam = this.LJIIJ;
        if (hybridSchemaParam != null) {
            return hybridSchemaParam.getUseForest();
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        Map<String, C1563380qg1> map = this.LJIJ;
        int iHashCode6 = 0;
        if (map != null) {
            iHashCode = map.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<Behavior> list = this.LJIJI;
        if (list != null) {
            iHashCode2 = list.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        C617200O2p c617200O2p = this.LJIJJ;
        if (c617200O2p != null) {
            iHashCode3 = c617200O2p.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        C617440O3n c617440O3n = this.LJIJJLI;
        if (c617440O3n != null) {
            iHashCode4 = c617440O3n.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str = this.LJIL;
        if (str != null) {
            iHashCode5 = str.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        Uri uri = this.LJJ;
        if (uri != null) {
            iHashCode6 = uri.hashCode();
        }
        return i5 + iHashCode6;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxKitInitParams(lynxModules=");
        sb.append(this.LJIJ);
        sb.append(", lynxBehaviors=");
        sb.append(this.LJIJI);
        sb.append(", initData=");
        sb.append(this.LJIJJ);
        sb.append(", asyncLayoutParam=");
        sb.append(this.LJIJJLI);
        sb.append(", preloadFonts=");
        sb.append(this.LJIL);
        sb.append(", loadUri=");
        sb.append(this.LJJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    /* JADX WARN: Type inference failed for: r0v38 */
    public C1562610qem() {
        ?? IsPowerSaveMode;
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        LynxEnv lynxEnvInst = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst, "LynxEnv.inst()");
        mapSynchronizedMap.put("lynxSdkVersion", lynxEnvInst.getLynxVersion());
        mapSynchronizedMap.put("screenWidth", Integer.valueOf(C1562630qeo.LJFF(C1562990qfO.LIZ(), C1562630qeo.LIZLLL(C1562990qfO.LIZ(), this.LJIILJJIL))));
        mapSynchronizedMap.put("screenHeight", Integer.valueOf(C1562630qeo.LJFF(C1562990qfO.LIZ(), C1562630qeo.LIZIZ(C1562990qfO.LIZ(), this.LJIILJJIL))));
        mapSynchronizedMap.put("statusBarHeight", Integer.valueOf(C1562630qeo.LJFF(C1562990qfO.LIZ(), C1562630qeo.LJ(C1562990qfO.LIZ()))));
        String str = Build.MODEL;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.MODEL");
        mapSynchronizedMap.put("deviceModel", str);
        mapSynchronizedMap.put("os", "android");
        String str2 = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str2, "Build.VERSION.RELEASE");
        mapSynchronizedMap.put("osVersion", str2);
        mapSynchronizedMap.put("language", C1562630qeo.LIZ());
        Object systemService = C1562990qfO.LIZ().getSystemService("power");
        PowerManager powerManager = (PowerManager) (systemService instanceof PowerManager ? systemService : null);
        if (powerManager != null) {
            IsPowerSaveMode = powerManager.isPowerSaveMode();
        } else {
            IsPowerSaveMode = 0;
        }
        mapSynchronizedMap.put("isLowPowerMode", Integer.valueOf((int) IsPowerSaveMode));
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null) {
            mapSynchronizedMap.putAll(baseInfoConfig);
        }
        this.LJIILLIIL = mapSynchronizedMap;
        this.LJIIZILJ = new ArrayList();
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setLoadUri(Uri uri) {
        this.LJJ = uri;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setGlobalProps(Map<String, ? extends Object> map) {
        if (map != null) {
            this.LJIILLIIL.putAll(map);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1562610qem) {
                C1562610qem c1562610qem = (C1562610qem) obj;
                if (Intrinsics.areEqual(this.LJIJ, c1562610qem.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1562610qem.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1562610qem.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1562610qem.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1562610qem.LJIL) && Intrinsics.areEqual(this.LJJ, c1562610qem.LJJ)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
