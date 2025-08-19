package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.publish.CompilationCollectionListDialog;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20842216aP {
    @JvmStatic
    public static CompilationCollectionListDialog LIZ(FragmentManager fragmentManager, String enterFrom, Aweme aweme, Map map) {
        CompilationCollectionListDialog compilationCollectionListDialog;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("CompilationListDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof CompilationCollectionListDialog) || (compilationCollectionListDialog = (CompilationCollectionListDialog) fragmentFindFragmentByTag) == null) {
            compilationCollectionListDialog = new CompilationCollectionListDialog();
            compilationCollectionListDialog.enterFrom = enterFrom;
            compilationCollectionListDialog.aweme = aweme;
            compilationCollectionListDialog.extraMap = map;
        }
        try {
            if (!compilationCollectionListDialog.isAdded() && fragmentManager != null) {
                C20840716aA.LIZLLL(enterFrom);
                compilationCollectionListDialog.show(fragmentManager, "CompilationListDialog");
                return compilationCollectionListDialog;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pu.com351", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return compilationCollectionListDialog;
    }
}
