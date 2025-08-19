package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.GuideShowLimits;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8C, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8C {

    @SerializedName("danmaku_key")
    public final String LIZ;

    @SerializedName("show_limits")
    public final GuideShowLimits LIZIZ;

    @SerializedName("enter")
    public final C281370Atg LIZJ;

    @SerializedName("exit")
    public final C0X8A LIZLLL;

    @SerializedName("content_list")
    public final List<C0X8D> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X8C)) {
            return false;
        }
        C0X8C c0x8c = (C0X8C) obj;
        return Intrinsics.areEqual(this.LIZ, c0x8c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0x8c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x8c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0x8c.LIZLLL) && Intrinsics.areEqual(this.LJ, c0x8c.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideDanmakuBean(key=");
        sb.append(this.LIZ);
        sb.append(", showLimits=");
        sb.append(this.LIZIZ);
        sb.append(", enter=");
        sb.append(this.LIZJ);
        sb.append(", exit=");
        sb.append(this.LIZLLL);
        sb.append(", contentList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0X8D> LIZ() {
        return this.LJ;
    }

    public final C281370Atg LIZIZ() {
        return this.LIZJ;
    }

    public final C0X8A LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final GuideShowLimits LJ() {
        return this.LIZIZ;
    }

    public C0X8C(String str, GuideShowLimits showLimits, C281370Atg enter, C0X8A exit, List<C0X8D> contentList) {
        Intrinsics.checkNotNullParameter(showLimits, "showLimits");
        Intrinsics.checkNotNullParameter(enter, "enter");
        Intrinsics.checkNotNullParameter(exit, "exit");
        Intrinsics.checkNotNullParameter(contentList, "contentList");
        this.LIZ = str;
        this.LIZIZ = showLimits;
        this.LIZJ = enter;
        this.LIZLLL = exit;
        this.LJ = contentList;
    }
}
