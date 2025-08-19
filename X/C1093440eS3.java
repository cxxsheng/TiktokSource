package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eS3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093440eS3 {
    @JvmStatic
    public static RevisitAutoPlayViewModel LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            return (RevisitAutoPlayViewModel) ViewModelProviders.of((FragmentActivity) context).get(RevisitAutoPlayViewModel.class);
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZIZ(String str, String str2) {
        boolean z;
        RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ;
        QLiveData<Boolean> qLiveDataYk1;
        boolean zLIZJ = FollowUpPlaybackSequenceSwitchExperiment.LIZJ(str, str2);
        if (Intrinsics.areEqual(str, "homepage_mediumvideo") && C1092630eQk.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if ((!zLIZJ && !z) || (revisitAutoPlayViewModelLIZ = LIZ(ActivityUtil.INSTANCE.LIZJ())) == null || (qLiveDataYk1 = revisitAutoPlayViewModelLIZ.Yk1()) == null) {
            return false;
        }
        return Intrinsics.areEqual(qLiveDataYk1.getValue(), Boolean.TRUE);
    }
}
