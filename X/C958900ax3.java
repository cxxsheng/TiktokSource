package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ax3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958900ax3 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958900ax3) {
            return CheckNpe.checkEqual(((C958900ax3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicPickerDiscoveryRefactorConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C958900ax3() {
        this(false, "aweme://lynxview?bundle=search_panel%2Ftemplate.js&channel=camera_music_search_panel&dynamic=1&ab_params=music_picker_new_search_page_config&surl=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fgrowth%2Fluckycat%2Flynx%2Fcamera_music_search_panel%2Fsearch_panel%2Ftemplate.js&enable_prefetch=1&enable_font_scale=1&enable_view_zoom=1");
    }

    public C958900ax3(boolean z, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = z;
        this.LIZIZ = url;
    }
}
