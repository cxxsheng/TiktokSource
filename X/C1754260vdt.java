package X;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;

/* renamed from: X.0vdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754260vdt {
    public static void LIZ(boolean z, C394640FSp c394640FSp) {
        Object obj;
        DialogFragment dialogFragment;
        Fragment fragment;
        Activity activity = null;
        parentFragment = null;
        Fragment parentFragment = null;
        if (z) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "group exit block in live fragment", null);
            if (c394640FSp != null && (fragment = c394640FSp.LIZLLL) != null) {
                parentFragment = fragment.getParentFragment();
            }
            if ((parentFragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) parentFragment) != null) {
                dialogFragment.dismiss();
                return;
            }
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "group exit block in activity", null);
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            if (PlatformAbility.LIZIZ.getAwemeMain().isMainActivity((Activity) it.next())) {
                C579310Mh4.LIZJ().getClass();
                C1736950vBy.LJFF();
                return;
            }
        }
        InterfaceC1754250vds legacy = PlatformAbility.LIZIZ.getLegacy();
        if (c394640FSp != null) {
            obj = c394640FSp.LIZ;
        } else {
            obj = null;
        }
        if (obj instanceof Activity) {
            activity = (Activity) obj;
        }
        legacy.LJJIL(activity, "aweme://main");
    }
}
