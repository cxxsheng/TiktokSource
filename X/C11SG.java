package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11SG, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11SG {

    @SerializedName("page_list")
    public final List<String> LIZ;

    @SerializedName("download_manage_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11SG)) {
            return false;
        }
        C11SG c11sg = (C11SG) obj;
        return Intrinsics.areEqual(this.LIZ, c11sg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11sg.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCPDownloadPausePageConfig(pageList=");
        sb.append(this.LIZ);
        sb.append(", downloadManageUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C11SG() {
        this(CollectionsKt__CollectionsKt.arrayListOf("promote_detail", "game_ad", "search", "comment_detail", "strategy_detail", "game_benefit_detail", "platform_benefit_detail", "floating_window", "quit_end", "recruit_page"), "https://apps.bytesfield.com/app/download?from_scene=dygame_pause_dialog");
    }

    public C11SG(List<String> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
