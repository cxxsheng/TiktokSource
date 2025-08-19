package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18lP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21420018lP {
    public static ChooseMusicDataModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (ChooseMusicDataModel) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(activity).get(ChooseMusicDataModel.class);
    }

    public static ChooseMusicDataModel LIZIZ(FragmentActivity activity, Scene scene) {
        ChooseMusicDataModel chooseMusicDataModel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (scene == null || (chooseMusicDataModel = (ChooseMusicDataModel) C0R63.LIZLLL(scene, activity, null).get(ChooseMusicDataModel.class)) == null) {
            return (ChooseMusicDataModel) ViewModelProviders.of(activity).get(ChooseMusicDataModel.class);
        }
        return chooseMusicDataModel;
    }
}
