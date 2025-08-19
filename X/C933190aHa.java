package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933190aHa {
    public final List<FeedItem> LIZ;
    public final FeedExtra LIZIZ;
    public final C0APH LIZJ;
    public final boolean LIZLLL;

    public C933190aHa() {
        this(false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C933190aHa)) {
            return false;
        }
        C933190aHa c933190aHa = (C933190aHa) obj;
        return Intrinsics.areEqual(this.LIZ, c933190aHa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c933190aHa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c933190aHa.LIZJ) && this.LIZLLL == c933190aHa.LIZLLL;
    }

    public final int hashCode() {
        List<FeedItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FeedExtra feedExtra = this.LIZIZ;
        int iHashCode2 = (iHashCode + (feedExtra == null ? 0 : feedExtra.hashCode())) * 31;
        C0APH c0aph = this.LIZJ;
        return ((iHashCode2 + (c0aph != null ? c0aph.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalPreviewData(previewDataList=");
        sb.append(this.LIZ);
        sb.append(", previewDataExtra=");
        sb.append(this.LIZIZ);
        sb.append(", refreshWithTabItem=");
        sb.append(this.LIZJ);
        sb.append(", isFirstRequest=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C933190aHa(boolean z, int i) {
        this(null, null, null, (i & 8) != 0 ? false : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C933190aHa(List<? extends FeedItem> list, FeedExtra feedExtra, C0APH c0aph, boolean z) {
        this.LIZ = list;
        this.LIZIZ = feedExtra;
        this.LIZJ = c0aph;
        this.LIZLLL = z;
    }
}
