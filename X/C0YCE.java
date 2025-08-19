package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YCE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YCE implements QModel, InterfaceC863880Xnz {
    public C0YQ7 a;
    public int b;
    public ItemMobParam c;
    public final CachalotContext d;
    public final C0ZHL e;
    public Function1<? super String, Unit> f;

    public C0YCE() {
        this(null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0YCE)) {
            return false;
        }
        C0YCE c0yce = (C0YCE) obj;
        return Intrinsics.areEqual(this.a, c0yce.a) && this.b == c0yce.b && Intrinsics.areEqual(this.c, c0yce.c) && Intrinsics.areEqual(this.d, c0yce.d) && Intrinsics.areEqual(this.e, c0yce.e) && Intrinsics.areEqual(this.f, c0yce.f);
    }

    public final int hashCode() {
        C0YQ7 c0yq7 = this.a;
        int iHashCode = (((c0yq7 == null ? 0 : c0yq7.hashCode()) * 31) + this.b) * 31;
        ItemMobParam itemMobParam = this.c;
        int iHashCode2 = (iHashCode + (itemMobParam == null ? 0 : itemMobParam.hashCode())) * 31;
        CachalotContext cachalotContext = this.d;
        int iHashCode3 = (iHashCode2 + (cachalotContext == null ? 0 : cachalotContext.hashCode())) * 31;
        C0ZHL c0zhl = this.e;
        int iHashCode4 = (iHashCode3 + (c0zhl == null ? 0 : c0zhl.hashCode())) * 31;
        Function1<? super String, Unit> function1 = this.f;
        return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return -1;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscussParams(data=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", itemMobParam=");
        sb.append(this.c);
        sb.append(", cachalotContext=");
        sb.append(this.d);
        sb.append(", moduleContext=");
        sb.append(this.e);
        sb.append(", resultClickMobCallback=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC863880Xnz
    public final Comment getComment() {
        C0YQ7 c0yq7 = this.a;
        if (c0yq7 != null) {
            return c0yq7.LIZ();
        }
        return null;
    }

    public C0YCE(CachalotContext cachalotContext, C0ZHL c0zhl, int i) {
        int i2;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        cachalotContext = (i & 8) != 0 ? null : cachalotContext;
        c0zhl = (i & 16) != 0 ? null : c0zhl;
        this.a = null;
        this.b = i2;
        this.c = null;
        this.d = cachalotContext;
        this.e = c0zhl;
        this.f = null;
    }
}
