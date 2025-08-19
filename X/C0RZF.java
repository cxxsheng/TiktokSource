package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0RZF, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RZF {
    void LIZ(Activity activity, Intent intent);

    void LIZIZ(FragmentActivity fragmentActivity, Intent intent);

    void LIZJ(Context context, Intent intent);

    void LIZLLL(Activity activity, Intent intent, String str, PublishPageAnimation publishPageAnimation);

    void LJ(Activity activity, Intent intent);

    void LJFF(Context context, Intent intent);

    void LJI(Activity activity, Intent intent);

    void LJII(Activity activity, Intent intent, PublishPageAnimation publishPageAnimation);

    void LJIIIIZZ(Context context, Intent intent);

    void LJIIIZ(Context context, Intent intent, boolean z, boolean z2);

    void LJIIJ(Activity activity, Intent intent);

    void LJIIJJI(Activity activity, Intent intent);

    void LJIIL(Activity activity, Intent intent, int i, PublishPageAnimation publishPageAnimation);

    void LJIILIIL(FragmentActivity fragmentActivity, MediaModel mediaModel, ShortVideoCommonParams shortVideoCommonParams);

    void LJIILJJIL(Context context, PublishPageParams publishPageParams);

    void LJIILL(Activity activity, Intent intent);

    void LJIILLIIL(C753190TZq c753190TZq);

    void LJIIZILJ(Context context, Intent intent);

    void LJIJ(Context context, Bundle bundle, Integer num, InterfaceC2276261DwT interfaceC2276261DwT);

    void LJIJI(Activity activity, PublishPageParams publishPageParams);

    void LJIJJ(Context context, Intent intent);

    void LJIJJLI(Context context, Intent intent);

    void LJIL(Activity activity, Intent intent);

    void LJJ(Activity activity, PublishPageParams publishPageParams, Integer num, PublishPageAnimation publishPageAnimation);

    void LJJI(RealStartPublishServiceFrom realStartPublishServiceFrom, FragmentActivity fragmentActivity, Intent intent);

    void LJJIFFI(FragmentActivity fragmentActivity, MediaModel mediaModel, Effect effect, ShortVideoCommonParams shortVideoCommonParams);

    void LJJII(Activity activity, PublishPageParams publishPageParams);

    void LJJIII(Activity activity, Intent intent);

    void LJJIIJ(FragmentActivity fragmentActivity, Intent intent);

    void LJJIIJZLJL(boolean z);

    void LJJIIZ(Activity activity, Intent intent);

    void LJJIIZI(Activity activity, CreationData creationData, String str, int i);

    void LJJIJ(Activity activity, Intent intent);

    void LJJIJIIJI(Activity activity, Intent intent);
}
