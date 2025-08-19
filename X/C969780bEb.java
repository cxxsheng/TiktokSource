package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969780bEb implements State {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final Map<String, Object> d;
    public final boolean e;
    public final int f;
    public final String g;
    public final String h;
    public final String i;

    public C969780bEb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969780bEb)) {
            return false;
        }
        C969780bEb c969780bEb = (C969780bEb) obj;
        return this.a == c969780bEb.a && this.b == c969780bEb.b && Intrinsics.areEqual(this.c, c969780bEb.c) && Intrinsics.areEqual(this.d, c969780bEb.d) && this.e == c969780bEb.e && this.f == c969780bEb.f && Intrinsics.areEqual(this.g, c969780bEb.g) && Intrinsics.areEqual(this.h, c969780bEb.h) && Intrinsics.areEqual(this.i, c969780bEb.i);
    }

    public final int hashCode() {
        int i = (((this.a ? 1231 : 1237) * 31) + (this.b ? 1231 : 1237)) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.d;
        int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + (this.e ? 1231 : 1237)) * 31) + this.f) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveComponentContentPlayerState(coverCardVisible=");
        sb.append(this.a);
        sb.append(", coverCardAnim=");
        sb.append(this.b);
        sb.append(", coverCardSchema=");
        sb.append(this.c);
        sb.append(", coverCardContent=");
        sb.append(this.d);
        sb.append(", openingChatVisible=");
        sb.append(this.e);
        sb.append(", openingChatTextAreaVisible=");
        sb.append(this.f);
        sb.append(", openingChatText=");
        sb.append(this.g);
        sb.append(", openingChatAvatarUri=");
        sb.append(this.h);
        sb.append(", openingChatNickName=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C969780bEb(int i) {
        this(false, false, null, null, false, 0, null, null, null);
    }

    public static C969780bEb LIZ(C969780bEb c969780bEb, boolean z, boolean z2, Map map, int i) {
        String str;
        boolean z3;
        int i2;
        String str2;
        String str3;
        Map map2 = map;
        boolean z4 = z2;
        boolean z5 = z;
        if ((i & 1) != 0) {
            z5 = c969780bEb.a;
        }
        if ((i & 2) != 0) {
            z4 = c969780bEb.b;
        }
        String str4 = null;
        if ((i & 4) != 0) {
            str = c969780bEb.c;
        } else {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = c969780bEb.d;
        }
        if ((i & 16) != 0) {
            z3 = c969780bEb.e;
        } else {
            z3 = false;
        }
        if ((i & 32) != 0) {
            i2 = c969780bEb.f;
        } else {
            i2 = 0;
        }
        if ((i & 64) != 0) {
            str2 = c969780bEb.g;
        } else {
            str2 = null;
        }
        if ((i & 128) != 0) {
            str3 = c969780bEb.h;
        } else {
            str3 = null;
        }
        if ((i & 256) != 0) {
            str4 = c969780bEb.i;
        }
        c969780bEb.getClass();
        return new C969780bEb(z5, z4, str, map2, z3, i2, str2, str3, str4);
    }

    public C969780bEb(boolean z, boolean z2, String str, Map<String, ? extends Object> map, boolean z3, int i, String str2, String str3, String str4) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = map;
        this.e = z3;
        this.f = i;
        this.g = str2;
        this.h = str3;
        this.i = str4;
    }
}
