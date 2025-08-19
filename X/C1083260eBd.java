package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083260eBd {
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1083260eBd)) {
            return false;
        }
        C1083260eBd c1083260eBd = (C1083260eBd) obj;
        return Intrinsics.areEqual(this.LIZ, c1083260eBd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1083260eBd.LIZIZ) && this.LIZJ == c1083260eBd.LIZJ && this.LIZLLL == c1083260eBd.LIZLLL;
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        return ((((((urlModel == null ? 0 : urlModel.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptionDescV2(avatarUrl=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", drawableRightRes=");
        sb.append(this.LIZJ);
        sb.append(", avatarRes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1083260eBd(UrlModel urlModel, String text, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = urlModel;
        this.LIZIZ = text;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }

    public /* synthetic */ C1083260eBd(UrlModel urlModel, String str, int i, int i2, int i3) {
        this(urlModel, str, 0, (i2 & 8) != 0 ? 0 : i);
    }
}
