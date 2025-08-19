package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716730ufM {
    public final String LIZ;
    public final ArrayList<RichTextInfo> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716730ufM)) {
            return false;
        }
        C1716730ufM c1716730ufM = (C1716730ufM) obj;
        return Intrinsics.areEqual(this.LIZ, c1716730ufM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1716730ufM.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<RichTextInfo> arrayList = this.LIZIZ;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextEditInfo(text=");
        sb.append(this.LIZ);
        sb.append(", richTextInfos=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1716730ufM(String str, ArrayList<RichTextInfo> arrayList) {
        this.LIZ = str;
        this.LIZIZ = arrayList;
    }
}
