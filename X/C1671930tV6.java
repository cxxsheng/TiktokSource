package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671930tV6 {

    @SerializedName("jx_video_holder_diff_struct_disable_scene")
    public final Set<String> LIZ;

    @SerializedName("jx_video_holder_diff_struct_bottom_scene")
    public final Set<String> LIZIZ;

    @SerializedName("jx_video_holder_diff_struct_enterfrom_blackdic")
    public final Map<String, String[]> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1671930tV6) {
            return CheckNpe.checkEqual(((C1671930tV6) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JXVideoHolderDiffStructConfig:%s,%s,%s", LIZLLL());
    }

    public final Set<String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String[]> LIZIZ() {
        return this.LIZJ;
    }

    public final Set<String> LIZJ() {
        return this.LIZ;
    }

    public C1671930tV6() {
        this(SetsKt__SetsKt.setOf((Object[]) new String[]{"recent_delete", "homepage_follow", "single_song", "flash_mob_topboard", "flash_mob_detail", "creative_inspiration", "livesdk_co_play", "trends_page", "inside_flashback", "message", "mention_feed", "duet_page", "", null}), SetsKt__SetsKt.setOf((Object[]) new String[]{"compilation_play", "video_playlist_play", "chat", "playlet", "trending_page"}), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("personal_homepage", new String[]{"output", "privacy_album", "", null})));
    }

    public C1671930tV6(Set<String> disableSceneList, Set<String> bottomSceneList, Map<String, String[]> disableEntriesMap) {
        Intrinsics.checkNotNullParameter(disableSceneList, "disableSceneList");
        Intrinsics.checkNotNullParameter(bottomSceneList, "bottomSceneList");
        Intrinsics.checkNotNullParameter(disableEntriesMap, "disableEntriesMap");
        this.LIZ = disableSceneList;
        this.LIZIZ = bottomSceneList;
        this.LIZJ = disableEntriesMap;
    }
}
