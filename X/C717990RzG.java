package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717990RzG {
    public static Intent LIZ(Activity activity, VideoPublishEditModel videoPublishEditModel, CreationData creationData, String str) {
        Intent intent = new Intent(activity, (Class<?>) ImagesChooseCoverActivity.class);
        intent.addFlags(603979776);
        if (((videoPublishEditModel instanceof Serializable) && videoPublishEditModel != null && intent.putExtra("KEY_IMAGE_PUBLISH_EDIT_MODEL", (Serializable) videoPublishEditModel) != null) || (creationData != null && intent.putExtra("KEY_CREATION_DATA", (Parcelable) creationData) != null)) {
            intent.putExtra("enter_from", str);
            return intent;
        }
        "Neither VideoPublishEditModel nor CreationData is valid.".toString();
        throw new IllegalStateException("Neither VideoPublishEditModel nor CreationData is valid.");
    }

    public static void LIZIZ(Activity activity, CreationData creationData, String str, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intent intentLIZ = LIZ(activity, null, creationData, str);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
            largeTransaction.getClass();
            LargeTransaction.LJIIJ(i, activity, intentLIZ, editBigIntentOpt);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentLIZ, i);
        }
        activity.overridePendingTransition(R.anim.bottom_in, R.anim.bottom_out);
    }
}
