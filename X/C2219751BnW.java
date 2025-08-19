package X;

import android.app.Activity;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.api.IDuxComponentService;
import com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.CommonSubscribeLandscapePanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219751BnW {
    public static final String LIZ(ComposableLambdaImpl content, C0FTL dialogSpec) {
        Activity activity;
        DialogFragment commonSubscribeLandscapePanel;
        Intrinsics.checkNotNullParameter(dialogSpec, "dialogSpec");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android_compose_dialog_unique_id_");
        sb.append(System.currentTimeMillis());
        String composeId = StringBuilderCache.release(sb);
        IDuxComponentService iDuxComponentServiceLIZ = DuxComponentServiceImpl.LIZ();
        if (iDuxComponentServiceLIZ != null && (activity = iDuxComponentServiceLIZ.getActivity()) != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(composeId);
            if (!(fragmentFindFragmentByTag instanceof DialogFragment) || (commonSubscribeLandscapePanel = (DialogFragment) fragmentFindFragmentByTag) == null) {
                commonSubscribeLandscapePanel = new CommonSubscribeLandscapePanel(content, dialogSpec);
            }
            commonSubscribeLandscapePanel.show(fragmentActivity.getSupportFragmentManager(), composeId);
            Intrinsics.checkNotNullParameter(composeId, "composeId");
            C0KFL.LIZ.put(composeId, new WeakReference<>(commonSubscribeLandscapePanel));
            return composeId;
        }
        return "";
    }
}
