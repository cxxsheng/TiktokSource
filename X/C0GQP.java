package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCCameraActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQP {
    public static final void LIZ(Activity activity, AICreationLoraBusinessParams aICreationLoraBusinessParams, AICreationLoraMobParams aICreationLoraMobParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) AIGCCameraActivity.class);
        intent.putExtra("ai_creation_lora_business_params", aICreationLoraBusinessParams);
        intent.putExtra("ai_creation_lora_mob_params", aICreationLoraMobParams);
        intent.putExtra("sticker_pannel_show", false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 0);
        activity.overridePendingTransition(R.anim.bottom_in, R.anim.activity_no_anim);
        activity.finish();
    }
}
