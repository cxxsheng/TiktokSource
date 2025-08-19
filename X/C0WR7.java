package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WR7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WR7 implements QModel {
    public final Aweme a;
    public final String b;
    public final String c;
    public final String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WR7)) {
            return false;
        }
        C0WR7 c0wr7 = (C0WR7) obj;
        return Intrinsics.areEqual(this.a, c0wr7.a) && Intrinsics.areEqual(this.b, c0wr7.b) && Intrinsics.areEqual(this.c, c0wr7.c) && Intrinsics.areEqual(this.d, c0wr7.d);
    }

    public final int hashCode() {
        Aweme aweme = this.a;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuSettingPanelParams(aweme=");
        sb.append(this.a);
        sb.append(", enterFrom=");
        sb.append(this.b);
        sb.append(", previousPage=");
        sb.append(this.c);
        sb.append(", accountType=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0WR7(Aweme aweme, String str, String str2, String str3) {
        this.a = aweme;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }
}
