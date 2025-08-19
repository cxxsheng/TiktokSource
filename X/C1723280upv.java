package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.util.List;
import java.util.Map;

/* renamed from: X.0upv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723280upv {
    public static final /* synthetic */ int LJIIJ = 0;

    @SerializedName("aweType")
    public final Integer LIZ;

    @SerializedName("tips")
    public final String LIZIZ;

    @SerializedName("template")
    public final List<SystemContent.Key> LIZJ;

    @SerializedName("delete_after_quit")
    public final boolean LIZLLL;

    @SerializedName("delete_after_reply")
    public final boolean LJ;

    @SerializedName("show_position")
    public final Integer LJFF;

    @SerializedName("exit_strategy")
    public final Integer LJI;

    @SerializedName("show_times")
    public final Integer LJII;

    @SerializedName("pre_check_msg_count")
    public final Integer LJIIIIZZ;

    @SerializedName("ext")
    public final Map<String, String> LJIIIZ;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJIIIZ;
    }

    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    public final Integer LJI() {
        return this.LJII;
    }

    public final List<SystemContent.Key> LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public C1723280upv() {
        this(null, "", null, false, false, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{aweType:");
        sb.append(this.LIZ);
        sb.append(", tips:");
        sb.append(this.LIZIZ);
        sb.append(", template: ");
        sb.append(this.LIZJ);
        sb.append(", deleteAfterQuite:");
        sb.append(this.LIZLLL);
        sb.append(", deleteAfterReply:");
        sb.append(this.LJ);
        sb.append("}, exitStrategy");
        sb.append(this.LJI);
        sb.append(", showTimes");
        sb.append(this.LJII);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public C1723280upv(Integer num, String str, List<SystemContent.Key> list, boolean z, boolean z2, Integer num2, Integer num3, Integer num4, Integer num5, Map<String, String> map) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = num4;
        this.LJIIIIZZ = num5;
        this.LJIIIZ = map;
    }
}
