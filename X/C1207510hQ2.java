package X;

import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207510hQ2 {
    public final FeedStructModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C1204030hKQ LIZLLL;
    public final C1200480hEh LJ;
    public final Boolean LJFF;
    public final Map<String, Object> LJI;
    public final LogPbBean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207510hQ2)) {
            return false;
        }
        C1207510hQ2 c1207510hQ2 = (C1207510hQ2) obj;
        return Intrinsics.areEqual(this.LIZ, c1207510hQ2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1207510hQ2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1207510hQ2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1207510hQ2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1207510hQ2.LJ) && Intrinsics.areEqual(this.LJFF, c1207510hQ2.LJFF) && Intrinsics.areEqual(this.LJI, c1207510hQ2.LJI) && Intrinsics.areEqual(this.LJII, c1207510hQ2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1207510hQ2.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1207510hQ2.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1207510hQ2.LJIIJ);
    }

    public final int hashCode() {
        FeedStructModel feedStructModel = this.LIZ;
        int iHashCode = (feedStructModel == null ? 0 : feedStructModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1204030hKQ c1204030hKQ = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1204030hKQ == null ? 0 : c1204030hKQ.hashCode())) * 31;
        C1200480hEh c1200480hEh = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1200480hEh == null ? 0 : c1200480hEh.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Object> map = this.LJI;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        LogPbBean logPbBean = this.LJII;
        return ((((((iHashCode7 + (logPbBean != null ? logPbBean.hashCode() : 0)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "ParentSearchDataHolder(rootStructModel=" + this.LIZ + ", parentSearchId=" + this.LIZIZ + ", alaSrc=" + this.LIZJ + ", copilotTextData=" + this.LIZLLL + ", copilotImageData=" + this.LJ + ", isDeepMode=" + this.LJFF + ", realTimeReq=" + this.LJI + ", logPbBean=" + this.LJII + ", textClickSchema=" + this.LJIIIIZZ + ", styleId=" + this.LJIIIZ + ", jumpSchema=" + this.LJIIJ + ')';
    }

    public C1207510hQ2() {
        this(null, null, null, null, null, Boolean.FALSE, null, null, "", "", "");
    }

    public C1207510hQ2(FeedStructModel feedStructModel, String str, String str2, C1204030hKQ c1204030hKQ, C1200480hEh c1200480hEh, Boolean bool, Map<String, ? extends Object> map, LogPbBean logPbBean, String textClickSchema, String styleId, String jumpSchema) {
        Intrinsics.checkNotNullParameter(textClickSchema, "textClickSchema");
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        this.LIZ = feedStructModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c1204030hKQ;
        this.LJ = c1200480hEh;
        this.LJFF = bool;
        this.LJI = map;
        this.LJII = logPbBean;
        this.LJIIIIZZ = textClickSchema;
        this.LJIIIZ = styleId;
        this.LJIIJ = jumpSchema;
    }
}
