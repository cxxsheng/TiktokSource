package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMG {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Function1<Creation, Creation> LJ;
    public final Function1<Function0<Unit>, Unit> LJFF;

    public C0GMG() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GMG)) {
            return false;
        }
        C0GMG c0gmg = (C0GMG) obj;
        return Intrinsics.areEqual(this.LIZ, c0gmg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gmg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gmg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gmg.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gmg.LJ) && Intrinsics.areEqual(this.LJFF, c0gmg.LJFF);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Function1<Creation, Creation> function1 = this.LJ;
        return ((iHashCode2 + (function1 != null ? function1.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCRecordServiceJumperBizData(aweme=");
        sb.append(this.LIZ);
        sb.append(", aiEnterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", loraInspireCoverUrl=");
        sb.append(this.LIZJ);
        sb.append(", featuresParams=");
        sb.append(this.LIZLLL);
        sb.append(", tryMergeSocialCameraCreation=");
        sb.append(this.LJ);
        sb.append(", interceptEnterAlbum=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GMG(Aweme aweme, String aiEnterFrom, List loraInspireCoverUrl, Map map, Function1 function1, Function1 interceptEnterAlbum, int i) {
        aweme = (i & 1) != 0 ? null : aweme;
        loraInspireCoverUrl = (i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : loraInspireCoverUrl;
        map = (i & 8) != 0 ? null : map;
        function1 = (i & 16) != 0 ? null : function1;
        interceptEnterAlbum = (i & 32) != 0 ? AFLambdaS362S0000000_9.get$arr$(604) : interceptEnterAlbum;
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(loraInspireCoverUrl, "loraInspireCoverUrl");
        Intrinsics.checkNotNullParameter(interceptEnterAlbum, "interceptEnterAlbum");
        this.LIZ = aweme;
        this.LIZIZ = aiEnterFrom;
        this.LIZJ = loraInspireCoverUrl;
        this.LIZLLL = map;
        this.LJ = function1;
        this.LJFF = interceptEnterAlbum;
    }
}
