package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593770NAm {
    public String LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final int LIZLLL;
    public final Map<String, IDLXBridgeMethod> LJ;
    public final String LJFF;
    public final Long LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final List<String> LJIIJ;
    public final Map<String, Object> LJIIJJI;
    public final Map<String, Object> LJIIL;
    public final Map<String, Object> LJIILIIL;
    public final Uri LJIILJJIL;
    public final C593900NAz LJIILL;
    public final List<Object> LJIILLIIL;
    public final boolean LJIIZILJ;
    public final C592370N5c LJIJ;
    public final boolean LJIJI;
    public final Map<String, Integer> LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593770NAm)) {
            return false;
        }
        C593770NAm c593770NAm = (C593770NAm) obj;
        return Intrinsics.areEqual(this.LIZ, c593770NAm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c593770NAm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c593770NAm.LIZJ) && this.LIZLLL == c593770NAm.LIZLLL && Intrinsics.areEqual(this.LJ, c593770NAm.LJ) && Intrinsics.areEqual(this.LJFF, c593770NAm.LJFF) && Intrinsics.areEqual(this.LJI, c593770NAm.LJI) && Intrinsics.areEqual(this.LJII, c593770NAm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c593770NAm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c593770NAm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c593770NAm.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c593770NAm.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c593770NAm.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c593770NAm.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c593770NAm.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c593770NAm.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c593770NAm.LJIILLIIL) && this.LJIIZILJ == c593770NAm.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c593770NAm.LJIJ) && this.LJIJI == c593770NAm.LJIJI && Intrinsics.areEqual(this.LJIJJ, c593770NAm.LJIJJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        Map<String, IDLXBridgeMethod> map = this.LJ;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Long l = this.LJI;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map2 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, Object> map4 = this.LJIILIIL;
        int iHashCode10 = (((iHashCode9 + (map4 == null ? 0 : map4.hashCode())) * 31) + this.LJIILJJIL.hashCode()) * 31;
        C593900NAz c593900NAz = this.LJIILL;
        int iHashCode11 = (iHashCode10 + (c593900NAz == null ? 0 : c593900NAz.hashCode())) * 31;
        List<Object> list2 = this.LJIILLIIL;
        int iHashCode12 = (((iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        C592370N5c c592370N5c = this.LJIJ;
        int iHashCode13 = (((iHashCode12 + (c592370N5c == null ? 0 : c592370N5c.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        Map<String, Integer> map5 = this.LJIJJ;
        return iHashCode13 + (map5 != null ? map5.hashCode() : 0);
    }

    public final String toString() {
        return "LynxCardCacheNeedParams(schema=" + this.LIZ + ", sceneId=" + this.LIZIZ + ", context=" + this.LIZJ + ", itemType=" + this.LIZLLL + ", ecBridgeMap=" + this.LJ + ", bid=" + this.LJFF + ", timeoutThreshold=" + this.LJI + ", presetHeightSpec=" + this.LJII + ", presetWidthSpec=" + this.LJIIIIZZ + ", initData=" + this.LJIIIZ + ", initDataStrings=" + this.LJIIJ + ", appendData=" + this.LJIIJJI + ", rootGlobalProps=" + this.LJIIL + ", ecGlobalProps=" + this.LJIILIIL + ", schemaUri=" + this.LJIILJJIL + ", ecLoadSession=" + this.LJIILL + ", behaviors=" + this.LJIILLIIL + ", enableSyncFlush=" + this.LJIIZILJ + ", lynxCardGroupParams=" + this.LJIJ + ", lynxLoopAsync=" + this.LJIJI + ", threadStrategy=" + this.LJIJJ + ')';
    }

    public C593770NAm(String schema, String sceneId, Context context, int i, String bid, Long l, String str, Map map, Map map2, Map map3, Uri schemaUri, C593900NAz c593900NAz, List list, C592370N5c c592370N5c, boolean z, Map map4) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        this.LIZ = schema;
        this.LIZIZ = sceneId;
        this.LIZJ = context;
        this.LIZLLL = i;
        this.LJ = null;
        this.LJFF = bid;
        this.LJI = l;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = str;
        this.LJIIJ = null;
        this.LJIIJJI = map;
        this.LJIIL = map2;
        this.LJIILIIL = map3;
        this.LJIILJJIL = schemaUri;
        this.LJIILL = c593900NAz;
        this.LJIILLIIL = list;
        this.LJIIZILJ = false;
        this.LJIJ = c592370N5c;
        this.LJIJI = z;
        this.LJIJJ = map4;
    }
}
