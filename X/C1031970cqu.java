package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031970cqu {
    public final CommentRoot<?> LIZ;
    public final Context LIZIZ;
    public final InterfaceC1028790clm LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Fragment LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1031970cqu)) {
            return false;
        }
        C1031970cqu c1031970cqu = (C1031970cqu) obj;
        return Intrinsics.areEqual(this.LIZ, c1031970cqu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1031970cqu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1031970cqu.LIZJ) && this.LIZLLL == c1031970cqu.LIZLLL && Intrinsics.areEqual(this.LJ, c1031970cqu.LJ) && Intrinsics.areEqual(this.LJFF, c1031970cqu.LJFF);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        Context context = this.LIZIZ;
        int iHashCode2 = (iHashCode + (context == null ? 0 : context.hashCode())) * 31;
        InterfaceC1028790clm interfaceC1028790clm = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (interfaceC1028790clm == null ? 0 : interfaceC1028790clm.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Fragment fragment = this.LJFF;
        return iHashCode4 + (fragment != null ? fragment.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAnchorServiceParam(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(", commentParam=");
        sb.append(this.LIZJ);
        sb.append(", isSingleLine=");
        sb.append(this.LIZLLL);
        sb.append(", traceInfo=");
        sb.append(this.LJ);
        sb.append(", fragment=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1031970cqu(CommentRoot commentRoot, FragmentActivity fragmentActivity, InterfaceC1028790clm interfaceC1028790clm, boolean z, String str, Fragment fragment) {
        this.LIZ = commentRoot;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = interfaceC1028790clm;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = fragment;
    }
}
