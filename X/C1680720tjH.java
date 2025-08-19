package X;

import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680720tjH {
    public final InterfaceC1659530tB6 LIZ;
    public final Aweme LIZIZ;
    public final DirectPlayCloudGameInfo LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1680720tjH)) {
            return false;
        }
        C1680720tjH c1680720tjH = (C1680720tjH) obj;
        return Intrinsics.areEqual(this.LIZ, c1680720tjH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1680720tjH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1680720tjH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1680720tjH.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameFeedPlayContext(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", cgInfo=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1680720tjH(InterfaceC1659530tB6 context, Aweme aweme, DirectPlayCloudGameInfo cgInfo, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cgInfo, "cgInfo");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = cgInfo;
        this.LIZLLL = str;
    }
}
