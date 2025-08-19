package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sXJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634860sXJ {
    public final String LIZ;
    public final IText LIZIZ;
    public final Map<String, ITextPiece> LIZJ;
    public final IBaseUser LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1634860sXJ)) {
            return false;
        }
        C1634860sXJ c1634860sXJ = (C1634860sXJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1634860sXJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1634860sXJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1634860sXJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1634860sXJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1634860sXJ.LJ) && Intrinsics.areEqual(this.LJFF, c1634860sXJ.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IText iText = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iText == null ? 0 : iText.hashCode())) * 31;
        Map<String, ITextPiece> map = this.LIZJ;
        return ((((((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPrivilegeDressInfo(dressId=");
        sb.append(this.LIZ);
        sb.append(", fullText=");
        sb.append(this.LIZIZ);
        sb.append(", templateValues=");
        sb.append(this.LIZJ);
        sb.append(", user=");
        sb.append(this.LIZLLL);
        sb.append(", finishSelfSchema=");
        sb.append(this.LJ);
        sb.append(", trackingMap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1634860sXJ(String dressId, IText iText, Map<String, ? extends ITextPiece> map, IBaseUser user, String finishSelfSchema, Map<String, String> trackingMap) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(finishSelfSchema, "finishSelfSchema");
        Intrinsics.checkNotNullParameter(trackingMap, "trackingMap");
        this.LIZ = dressId;
        this.LIZIZ = iText;
        this.LIZJ = map;
        this.LIZLLL = user;
        this.LJ = finishSelfSchema;
        this.LJFF = trackingMap;
    }
}
