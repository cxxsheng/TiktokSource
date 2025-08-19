package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.SubtitleKV;
import kotlin.Lazy;

/* renamed from: X.0SS0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SS0 {
    public static C425560Gff LIZ;

    public static boolean LIZ() {
        Lazy lazy = SubtitleKV.LIZ;
        if (((Keva) lazy.getValue()).getBoolean("subtitle_guide_show_for_this_creation", false)) {
            return true;
        }
        return ((Keva) lazy.getValue()).getBoolean("subtitle_clicked", false);
    }
}
