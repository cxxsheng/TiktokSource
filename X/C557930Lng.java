package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557930Lng {
    public final int LIZ;
    public final UrlModel LIZIZ;
    public final UrlModel LIZJ;
    public final ShootTogetherContent LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C557930Lng)) {
            return false;
        }
        C557930Lng c557930Lng = (C557930Lng) obj;
        return this.LIZ == c557930Lng.LIZ && Intrinsics.areEqual(this.LIZIZ, c557930Lng.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c557930Lng.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c557930Lng.LIZLLL) && Intrinsics.areEqual(this.LJ, c557930Lng.LJ) && Intrinsics.areEqual(this.LJFF, c557930Lng.LJFF) && this.LJI == c557930Lng.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode = (i + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        ShootTogetherContent shootTogetherContent = this.LIZLLL;
        return ((((((iHashCode2 + (shootTogetherContent != null ? shootTogetherContent.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherUserData(type=");
        sb.append(this.LIZ);
        sb.append(", picUrl=");
        sb.append(this.LIZIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZJ);
        sb.append(", msgContent=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", fromPanel=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C557930Lng(int i, UrlModel urlModel, UrlModel urlModel2, ShootTogetherContent shootTogetherContent, String enterFrom, String enterMethod, int i2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = i;
        this.LIZIZ = urlModel;
        this.LIZJ = urlModel2;
        this.LIZLLL = shootTogetherContent;
        this.LJ = enterFrom;
        this.LJFF = enterMethod;
        this.LJI = i2;
    }
}
