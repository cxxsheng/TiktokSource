package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1407000mbn {
    public final NotesInfo LIZ;
    public final boolean LIZIZ;

    public C1407000mbn() {
        this((NotesInfo) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1407000mbn)) {
            return false;
        }
        C1407000mbn c1407000mbn = (C1407000mbn) obj;
        return Intrinsics.areEqual(this.LIZ, c1407000mbn.LIZ) && this.LIZIZ == c1407000mbn.LIZIZ;
    }

    public final int hashCode() {
        NotesInfo notesInfo = this.LIZ;
        return ((notesInfo == null ? 0 : notesInfo.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotesQueryStruct(notesInfo=");
        sb.append(this.LIZ);
        sb.append(", isDataNotInited=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1407000mbn(NotesInfo notesInfo, int i) {
        this((i & 1) != 0 ? null : notesInfo, false);
    }

    public C1407000mbn(NotesInfo notesInfo, boolean z) {
        this.LIZ = notesInfo;
        this.LIZIZ = z;
    }
}
