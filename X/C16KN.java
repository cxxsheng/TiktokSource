package X;

import android.net.Uri;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.ICubeCustomizeInterceptor;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16KN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16KN {
    public final InterfaceC1534000pud LIZ;
    public final InterfaceC2333281GEx LIZIZ;
    public final InterfaceC1516430pSI LIZJ;
    public final ICubeCustomizeInterceptor LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16KN)) {
            return false;
        }
        C16KN c16kn = (C16KN) obj;
        return Intrinsics.areEqual(this.LIZ, c16kn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16kn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16kn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16kn.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        ICubeCustomizeInterceptor iCubeCustomizeInterceptor = this.LIZLLL;
        return iHashCode + (iCubeCustomizeInterceptor == null ? 0 : iCubeCustomizeInterceptor.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CubeEnvInitConfig(cubeHostDependency=");
        sb.append(this.LIZ);
        sb.append(", logger=");
        sb.append(this.LIZIZ);
        sb.append(", bizAbilityService=");
        sb.append(this.LIZJ);
        sb.append(", schemaInterceptor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16KN() {
        C16KO cubeHostDependency = new InterfaceC1534000pud() { // from class: X.16KO
            @Override // X.InterfaceC1534000pud
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJ() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJFF() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJI() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJII() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC1534000pud
            public final void LJIIL() {
            }

            @Override // X.InterfaceC1534000pud
            public final void getABService() {
            }

            @Override // X.InterfaceC1534000pud
            public final void getApmService() {
            }

            @Override // X.InterfaceC1534000pud
            public final void getLocationService() {
            }

            @Override // X.InterfaceC1534000pud
            public final void getSettingsService() {
            }
        };
        C20813616Pz logger = new InterfaceC2333281GEx() { // from class: X.16Pz
            @Override // X.InterfaceC2333281GEx
            public final void LIZ(Object obj) {
                String string;
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                interfaceC1912620zlJLJIIIIZZ.d("Cube", string);
            }

            @Override // X.InterfaceC2333281GEx
            public final void LIZIZ(Object obj) {
                String string;
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                interfaceC1912620zlJLJIIIIZZ.i("Cube", string);
            }

            @Override // X.InterfaceC2333281GEx
            public final void LIZJ(Object obj) {
                String string;
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                interfaceC1912620zlJLJIIIIZZ.e("Cube", string);
            }

            @Override // X.InterfaceC2333281GEx
            public final void LIZLLL(Object obj) {
                String string;
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                interfaceC1912620zlJLJIIIIZZ.w("Cube", string);
            }

            @Override // X.InterfaceC2333281GEx
            public final void LJ(Object obj, Throwable th) {
                String string = null;
                if (th != null) {
                    InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                    if (obj != null) {
                        string = obj.toString();
                    }
                    interfaceC1912620zlJLJIIIIZZ.e("Cube", string, th);
                    return;
                }
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
                if (obj != null) {
                    string = obj.toString();
                }
                interfaceC1912620zlJLJIIIIZZ2.e("Cube", string);
            }
        };
        C1511790pKo bizAbilityService = new InterfaceC1516430pSI() { // from class: X.0pKo
            @Override // X.InterfaceC1516430pSI
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1516430pSI
            public final JSONObject LIZJ(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return HostServiceUtilsKt.LJJJJL().LIZJ(sessionId);
            }

            @Override // X.InterfaceC1516430pSI
            public final Map<String, Object> LJ(Map<String, ? extends Object> map) {
                return HostServiceUtilsKt.LJJIIZI().LJIIJ(map);
            }

            @Override // X.InterfaceC1516430pSI
            public final String LIZ(String key) {
                String str;
                Intrinsics.checkNotNullParameter(key, "key");
                Object objLIZLLL = HostServiceUtilsKt.LJJJJZ().LIZLLL(key);
                if (!(objLIZLLL instanceof String) || (str = (String) objLIZLLL) == null) {
                    return "";
                }
                return str;
            }
        };
        C1917000zsN c1917000zsN = new ICubeCustomizeInterceptor() { // from class: X.0zsN
            @Override // com.bytedance.locallife.cube.api.i.ICubeCustomizeInterceptor
            public final Float getFontScale(CubeConfig cubeConfig) {
                Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
                return HostServiceUtilsKt.LJIL().LIZ(cubeConfig);
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeCustomizeInterceptor
            public final Uri interceptSchema(Uri originSchemaUri) {
                Intrinsics.checkNotNullParameter(originSchemaUri, "originSchemaUri");
                return HostServiceUtilsKt.LJJJJ().interceptSchema(originSchemaUri);
            }

            @Override // com.bytedance.locallife.cube.api.i.ICubeCustomizeInterceptor
            public final String appendCacheUniqueKey(CubeInternalSchemaModel schemaModel, Uri schemaUri) {
                Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
                Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
                return HostServiceUtilsKt.LJJJJ().appendCacheUniqueKey(schemaModel, schemaUri);
            }
        };
        Intrinsics.checkNotNullParameter(cubeHostDependency, "cubeHostDependency");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(bizAbilityService, "bizAbilityService");
        this.LIZ = cubeHostDependency;
        this.LIZIZ = logger;
        this.LIZJ = bizAbilityService;
        this.LIZLLL = c1917000zsN;
    }
}
