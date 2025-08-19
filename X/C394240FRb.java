package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394240FRb implements C0FSH {
    public final IMUser LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C394240FRb) {
            return CheckNpe.checkEqual(((C394240FRb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIDetailInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // X.C0FSH
    public final String getId() {
        return this.LJI;
    }

    public C394240FRb(IMUser user, String conversationId, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = user;
        this.LIZIZ = conversationId;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIDetailInfo_");
        sb.append(user.getUid());
        this.LJI = StringBuilderCache.release(sb);
    }
}
