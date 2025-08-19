package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580440Mit {
    public final C579520MhP<ShareMergeContent> LIZ;
    public final List<C580420Mir> LIZIZ;
    public final C580470Miw LIZJ;
    public final Throwable LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C580440Mit)) {
            return false;
        }
        C580440Mit c580440Mit = (C580440Mit) obj;
        return Intrinsics.areEqual(this.LIZ, c580440Mit.LIZ) && Intrinsics.areEqual(this.LIZIZ, c580440Mit.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c580440Mit.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c580440Mit.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C580470Miw c580470Miw = this.LIZJ;
        int iHashCode2 = (iHashCode + (c580470Miw == null ? 0 : c580470Miw.hashCode())) * 31;
        Throwable th = this.LIZLLL;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMergeContentData(originContent=");
        sb.append(this.LIZ);
        sb.append(", messageSenders=");
        sb.append(this.LIZIZ);
        sb.append(", mergeRes=");
        sb.append(this.LIZJ);
        sb.append(", exception=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C580440Mit(C579520MhP<ShareMergeContent> originContent, List<C580420Mir> messageSenders, C580470Miw c580470Miw, Throwable th) {
        Intrinsics.checkNotNullParameter(originContent, "originContent");
        Intrinsics.checkNotNullParameter(messageSenders, "messageSenders");
        this.LIZ = originContent;
        this.LIZIZ = messageSenders;
        this.LIZJ = c580470Miw;
        this.LIZLLL = th;
    }
}
