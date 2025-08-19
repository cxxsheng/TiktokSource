package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.NewTemplateViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769580U0r {
    public static NewTemplateViewModel LIZ(FragmentActivity activity, Scene scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return (NewTemplateViewModel) C0R63.LIZLLL(scene, activity, null).get(NewTemplateViewModel.class);
    }
}
