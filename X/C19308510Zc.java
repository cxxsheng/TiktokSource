package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.10Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19308510Zc {
    public final C19290610Sf LIZ;
    public final C19348710g6 LIZIZ;
    public final User LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19308510Zc)) {
            return false;
        }
        C19308510Zc c19308510Zc = (C19308510Zc) obj;
        return Intrinsics.areEqual(this.LIZ, c19308510Zc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19308510Zc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19308510Zc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19308510Zc.LIZLLL) && Intrinsics.areEqual(this.LJ, c19308510Zc.LJ) && Intrinsics.areEqual(this.LJFF, c19308510Zc.LJFF);
    }

    public final int hashCode() {
        C19290610Sf c19290610Sf = this.LIZ;
        int iHashCode = (c19290610Sf == null ? 0 : c19290610Sf.hashCode()) * 31;
        C19348710g6 c19348710g6 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19348710g6 == null ? 0 : c19348710g6.hashCode())) * 31;
        User user = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
        JSONObject jSONObject = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileEnterChatProviderContext(pandaFragmentData=");
        sb.append(this.LIZ);
        sb.append(", userProfileData=");
        sb.append(this.LIZIZ);
        sb.append(", user=");
        sb.append(this.LIZJ);
        sb.append(", openPageParamsJson=");
        sb.append(this.LIZLLL);
        sb.append(", liveParams=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19308510Zc(C19290610Sf c19290610Sf, C19348710g6 c19348710g6, User user, JSONObject jSONObject, String str, String str2) {
        this.LIZ = c19290610Sf;
        this.LIZIZ = c19348710g6;
        this.LIZJ = user;
        this.LIZLLL = jSONObject;
        this.LJ = str;
        this.LJFF = str2;
    }
}
