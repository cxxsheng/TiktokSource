package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848430y5m {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewGroup LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1848430y5m)) {
            return false;
        }
        C1848430y5m c1848430y5m = (C1848430y5m) obj;
        return Intrinsics.areEqual(this.LIZ, c1848430y5m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1848430y5m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1848430y5m.LIZJ) && this.LIZLLL == c1848430y5m.LIZLLL && Intrinsics.areEqual(this.LJ, c1848430y5m.LJ) && Intrinsics.areEqual(this.LJFF, c1848430y5m.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        ViewGroup viewGroup = this.LIZJ;
        int iHashCode2 = (((iHashCode + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyFriendsPushGuideShowParams(context=");
        sb.append(this.LIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZIZ);
        sb.append(", anchorView=");
        sb.append(this.LIZJ);
        sb.append(", backgroundColorRes=");
        sb.append(this.LIZLLL);
        sb.append(", leftTittle=");
        sb.append(this.LJ);
        sb.append(", rightAction=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1848430y5m(Context context, ImFastReplyFragment lifecycleOwner, ViewGroup viewGroup, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = viewGroup;
        this.LIZLLL = R.drawable.im_bgprimary_corners_12dp;
        this.LJ = str;
        this.LJFF = str2;
    }
}
