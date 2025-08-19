package X;

import android.text.Spannable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06V3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06V3 {
    public final boolean LIZ;
    public final ImageModel LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Spannable LJ;
    public final Spannable LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C06V3)) {
            return false;
        }
        C06V3 c06v3 = (C06V3) obj;
        return this.LIZ == c06v3.LIZ && Intrinsics.areEqual(this.LIZIZ, c06v3.LIZIZ) && this.LIZJ == c06v3.LIZJ && this.LIZLLL == c06v3.LIZLLL && Intrinsics.areEqual(this.LJ, c06v3.LJ) && Intrinsics.areEqual(this.LJFF, c06v3.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        ImageModel imageModel = this.LIZIZ;
        return ((((((((i + (imageModel == null ? 0 : imageModel.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfficialInspectorWidgetConfig(isAnimation=");
        sb.append(this.LIZ);
        sb.append(", actionIcon=");
        sb.append(this.LIZIZ);
        sb.append(", foldDuration=");
        sb.append(this.LIZJ);
        sb.append(", displayDuration=");
        sb.append(this.LIZLLL);
        sb.append(", animTitle=");
        sb.append((Object) this.LJ);
        sb.append(", suffixTitle=");
        sb.append((Object) this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C06V3(boolean z, ImageModel imageModel, int i, int i2, Spannable animTitle, Spannable suffixTitle) {
        Intrinsics.checkNotNullParameter(animTitle, "animTitle");
        Intrinsics.checkNotNullParameter(suffixTitle, "suffixTitle");
        this.LIZ = z;
        this.LIZIZ = imageModel;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = animTitle;
        this.LJFF = suffixTitle;
    }
}
