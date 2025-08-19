package X;

import android.content.Context;
import androidx.collection.RenamedLruCache;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.debug.api.IModulesCollectorService;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0yeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869750yeA implements InterfaceC1869760yeB {
    public final C1869320ydT LIZ;

    @Override // X.InterfaceC1869760yeB
    public final String LIZJ() {
        return this.LIZ.LJIIJJI;
    }

    @Override // X.InterfaceC1869760yeB
    public final LogMonitor LJFF() {
        return this.LIZ.LJIIIIZZ;
    }

    @Override // X.InterfaceC1869760yeB
    public final PreloadMode LJI() {
        return this.LIZ.LJIIJ;
    }

    @Override // X.InterfaceC1869760yeB
    public final Context getContext() {
        return this.LIZ.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC1869760yeB
    public final C1868900ycn getMetrics() {
        return this.LIZ.LJFF;
    }

    public C1869750yeA(C1869320ydT loadConfig) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        this.LIZ = loadConfig;
    }

    @Override // X.InterfaceC1869760yeB
    public final void LIZ(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ.LIZ.LJIILL, null, null, block, 3, null);
    }

    @Override // X.InterfaceC1869760yeB
    public final void LIZIZ(String expressionStr) {
        Intrinsics.checkNotNullParameter(expressionStr, "expressionStr");
        C1869860yeL.LIZ((C1869860yeL) this.LIZ.LIZ.LJI.getValue(), expressionStr);
    }

    @Override // X.InterfaceC1869760yeB
    public final void LIZLLL(ProtoTree tree) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        TempoEngine tempoEngine = this.LIZ.LIZ;
        tempoEngine.getClass();
        C1869840yeJ c1869840yeJ = tempoEngine.LIZIZ;
        c1869840yeJ.getClass();
        String uniqueID = tree.getUniqueID();
        if (((LinkedHashMap) c1869840yeJ.LJ).get(uniqueID) == null) {
            RenamedLruCache<String, ProtoTree> renamedLruCache = C1869840yeJ.LJFF;
            String uniqueID2 = tree.getUniqueID();
            RenamedLruCache<String, ProtoTree> renamedLruCache2 = C1869840yeJ.LJFF;
            if (renamedLruCache2.get(uniqueID2) == null) {
                renamedLruCache2.put(uniqueID2, tree);
            }
            c1869840yeJ.LJ.put(uniqueID, tree);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0ppp] */
    @Override // X.InterfaceC1869760yeB
    public final void LJ(C1533570ptw loadResult) {
        IModulesCollectorService iModulesCollectorServiceLIZ;
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        this.LIZ.LJIIZILJ = new C1868600ycJ(loadResult.LJ);
        C1869250ydM c1869250ydM = this.LIZ.LJI;
        if (c1869250ydM != null && (iModulesCollectorServiceLIZ = c1869250ydM.LIZ()) != 0) {
            final String str = loadResult.LJFF;
            final String str2 = loadResult.LJI;
            final long j = loadResult.LJII;
            final String str3 = loadResult.LJIIIIZZ;
            final Map<String, Long> map = loadResult.LJIIIZ;
            final boolean z = loadResult.LIZIZ;
            final boolean z2 = loadResult.LIZJ;
            final String str4 = loadResult.LIZLLL;
            if (str4 == null) {
                str4 = "";
            }
            final String str5 = loadResult.LJ;
            iModulesCollectorServiceLIZ.LIZJ(new Object(str, str2, j, str3, map, z, z2, str4, str5) { // from class: X.0ppp
                public final String LIZ;
                public final String LIZIZ;
                public final long LIZJ;
                public final String LIZLLL;
                public final Map<String, Long> LJ;
                public final boolean LJFF;
                public final boolean LJI;
                public final String LJII;
                public final String LJIIIIZZ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C1531020ppp)) {
                        return false;
                    }
                    C1531020ppp c1531020ppp = (C1531020ppp) obj;
                    return Intrinsics.areEqual(this.LIZ, c1531020ppp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1531020ppp.LIZIZ) && this.LIZJ == c1531020ppp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1531020ppp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1531020ppp.LJ) && this.LJFF == c1531020ppp.LJFF && this.LJI == c1531020ppp.LJI && Intrinsics.areEqual(this.LJII, c1531020ppp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1531020ppp.LJIIIIZZ);
                }

                public final int hashCode() {
                    int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                    long j2 = this.LIZJ;
                    int iHashCode2 = (((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
                    Map<String, Long> map2 = this.LJ;
                    return ((((((((iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ResourceInfo(url=");
                    sb.append(this.LIZ);
                    sb.append(", file=");
                    sb.append(this.LIZIZ);
                    sb.append(", size=");
                    sb.append(this.LIZJ);
                    sb.append(", from=");
                    sb.append(this.LIZLLL);
                    sb.append(", performance=");
                    sb.append(this.LJ);
                    sb.append(", isSuccess=");
                    sb.append(this.LJFF);
                    sb.append(", isCache=");
                    sb.append(this.LJI);
                    sb.append(", exceptionReason=");
                    sb.append(this.LJII);
                    sb.append(", version=");
                    sb.append(this.LJIIIIZZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    Intrinsics.checkNotNullParameter(str, "url");
                    Intrinsics.checkNotNullParameter(str2, "file");
                    Intrinsics.checkNotNullParameter(str3, "from");
                    Intrinsics.checkNotNullParameter(str4, "exceptionReason");
                    Intrinsics.checkNotNullParameter(str5, "version");
                    this.LIZ = str;
                    this.LIZIZ = str2;
                    this.LIZJ = j;
                    this.LIZLLL = str3;
                    this.LJ = map;
                    this.LJFF = z;
                    this.LJI = z2;
                    this.LJII = str4;
                    this.LJIIIIZZ = str5;
                }
            });
        }
    }

    @Override // X.InterfaceC1869760yeB
    public final ProtoTree LJII(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        TempoEngine tempoEngine = this.LIZ.LIZ;
        tempoEngine.getClass();
        C1869840yeJ c1869840yeJ = tempoEngine.LIZIZ;
        c1869840yeJ.getClass();
        ProtoTree protoTree = (ProtoTree) ((LinkedHashMap) c1869840yeJ.LJ).get(uuid);
        if (protoTree == null) {
            RenamedLruCache<String, ProtoTree> renamedLruCache = C1869840yeJ.LJFF;
            return C1869840yeJ.LJFF.get(uuid);
        }
        return protoTree;
    }
}
