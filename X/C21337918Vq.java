package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;

/* renamed from: X.18Vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21337918Vq {
    public static void LIZ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(fragment, "homepage_hot", new CleanModeCommand(false, "top_view"));
    }
}
