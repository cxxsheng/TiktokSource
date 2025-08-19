package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZB {

    @SerializedName("name")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Map<String, String> LIZIZ;

    @SerializedName("icon")
    public Map<String, String> LIZJ;

    @SerializedName("sort_operations")
    public Map<String, C407020Fqr> LIZLLL;

    @SerializedName("need_channel_list")
    public String LJ;

    @SerializedName("ui_mode")
    public Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZB)) {
            return false;
        }
        C0CZB c0czb = (C0CZB) obj;
        return Intrinsics.areEqual(this.LIZ, c0czb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0czb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0czb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0czb.LIZLLL) && Intrinsics.areEqual(this.LJ, c0czb.LJ) && Intrinsics.areEqual(this.LJFF, c0czb.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelDesc(name=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", sortOperations=");
        sb.append(this.LIZLLL);
        sb.append(", needChannelList=");
        sb.append(this.LJ);
        sb.append(", uiMode=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Map<String, C407020Fqr> LIZLLL() {
        return this.LIZLLL;
    }

    public final Map<String, String> LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    public C0CZB() {
        this("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
    }

    public C0CZB(String name, Map<String, String> title, Map<String, String> icon, Map<String, C407020Fqr> sortOperations, String str, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(sortOperations, "sortOperations");
        this.LIZ = name;
        this.LIZIZ = title;
        this.LIZJ = icon;
        this.LIZLLL = sortOperations;
        this.LJ = str;
        this.LJFF = num;
    }
}
