package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABIMMsgFoldConfigSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C582170Mlg {
    @JvmStatic
    public static C582190Mli LIZ(Fragment fragment) {
        String name;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!ABIMMsgFoldConfigSettings.LIZ()) {
            return null;
        }
        if (fragment.getActivity() != null) {
            return (C582190Mli) ViewModelProviders.of(fragment).get(C582190Mli.class);
        }
        IMModuleTag iMModuleTag = IMModuleTag.FOLD_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMsgFoldViewModel inst error: ");
        sb.append(fragment.getClass().getName());
        sb.append(", ");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        sb.append(name);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return null;
    }
}
