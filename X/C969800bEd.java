package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969800bEd implements State {
    public final String a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969800bEd)) {
            return false;
        }
        C969800bEd c969800bEd = (C969800bEd) obj;
        c969800bEd.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.a, c969800bEd.a);
    }

    public final int hashCode() {
        String str = this.a;
        return 0 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveEditToolsState(bindMusic=");
        sb.append((Object) null);
        sb.append(", bindBackground=");
        sb.append((Object) null);
        sb.append(", selectedBackground=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C969800bEd() {
        this(null);
    }

    public C969800bEd(String str) {
        this.a = str;
    }

    public static C969800bEd LIZ(C969800bEd c969800bEd, String str) {
        c969800bEd.getClass();
        c969800bEd.getClass();
        c969800bEd.getClass();
        return new C969800bEd(str);
    }
}
