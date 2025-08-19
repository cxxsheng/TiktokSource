package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.components.album.data.model.MediaType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568730MCe {
    public final MediaType LIZ;
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C568730MCe)) {
            return false;
        }
        C568730MCe c568730MCe = (C568730MCe) obj;
        return this.LIZ == c568730MCe.LIZ && Intrinsics.areEqual(this.LIZIZ, c568730MCe.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String[] strArr = this.LIZIZ;
        return iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryParam(mediaType=");
        sb.append(this.LIZ);
        sb.append(", mimeTypeSelectionArgs=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C568730MCe(MediaType mediaType, String[] strArr) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.LIZ = mediaType;
        this.LIZIZ = strArr;
    }
}
