package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960900b0H {
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final UrlModel LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960900b0H) {
            return CheckNpe.checkEqual(((C960900b0H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvatarChangedModel:%s,%s,%s", LIZ());
    }

    public C960900b0H(String uid, UrlModel avatarThumb, UrlModel avatarMedia) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(avatarThumb, "avatarThumb");
        Intrinsics.checkNotNullParameter(avatarMedia, "avatarMedia");
        this.LIZ = uid;
        this.LIZIZ = avatarThumb;
        this.LIZJ = avatarMedia;
    }
}
