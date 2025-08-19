package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851420yAb {
    public final CircleImageView LIZ;
    public final RemoteImageView LIZIZ;
    public final String LIZJ;
    public final Context LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final IconInfo LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1851420yAb)) {
            return false;
        }
        C1851420yAb c1851420yAb = (C1851420yAb) obj;
        return Intrinsics.areEqual(this.LIZ, c1851420yAb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1851420yAb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1851420yAb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1851420yAb.LIZLLL) && this.LJ == c1851420yAb.LJ && this.LJFF == c1851420yAb.LJFF && Intrinsics.areEqual(this.LJI, c1851420yAb.LJI);
    }

    public final int hashCode() {
        CircleImageView circleImageView = this.LIZ;
        int iHashCode = (circleImageView == null ? 0 : circleImageView.hashCode()) * 31;
        RemoteImageView remoteImageView = this.LIZIZ;
        int iHashCode2 = (iHashCode + (remoteImageView == null ? 0 : remoteImageView.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        IconInfo iconInfo = this.LJI;
        return iHashCode3 + (iconInfo != null ? iconInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarParams(avatar=");
        sb.append(this.LIZ);
        sb.append(", virtualAvatar=");
        sb.append(this.LIZIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZJ);
        sb.append(", context=");
        sb.append(this.LIZLLL);
        sb.append(", isClick=");
        sb.append(this.LJ);
        sb.append(", isShowSelfAvatar=");
        sb.append(this.LJFF);
        sb.append(", iconInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1851420yAb(CircleImageView circleImageView, RemoteImageView remoteImageView, String str, Context context, boolean z, boolean z2, IconInfo iconInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = circleImageView;
        this.LIZIZ = remoteImageView;
        this.LIZJ = str;
        this.LIZLLL = context;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = iconInfo;
    }
}
