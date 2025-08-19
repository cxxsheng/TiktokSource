package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.Sug;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.180c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212559180c {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sug")
    public final List<Sug> LIZIZ;

    @SerializedName("bottom_text")
    public final String LIZJ;

    @SerializedName("ui_config")
    public final Map<String, C2324531Fs8> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C212559180c)) {
            return false;
        }
        C212559180c c212559180c = (C212559180c) obj;
        return Intrinsics.areEqual(this.LIZ, c212559180c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c212559180c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c212559180c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c212559180c.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Sug> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, C2324531Fs8> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatTryAsking(title=");
        sb.append(this.LIZ);
        sb.append(", sug=");
        sb.append(this.LIZIZ);
        sb.append(", bottomText=");
        sb.append(this.LIZJ);
        sb.append(", uiConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final List<Sug> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Map<String, C2324531Fs8> LIZLLL() {
        return this.LIZLLL;
    }

    public C212559180c() {
        this(null, null, null, null);
    }

    public C212559180c(String str, List<Sug> list, String str2, Map<String, C2324531Fs8> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = map;
    }
}
