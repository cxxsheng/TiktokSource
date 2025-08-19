package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0S6X, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0S6X {
    void LIZ(Context context, CreationData creationData);

    void LIZIZ(Activity activity);

    void LIZJ(FragmentActivity fragmentActivity, Intent intent, String str, IImPublishShareService.IPublishShareCallBack iPublishShareCallBack);

    void LIZLLL(Context context, VideoPublishEditModel videoPublishEditModel);

    void LJ(FragmentActivity fragmentActivity, Intent intent);

    void LJFF(Activity activity, Function2<? super Integer, ? super ImageEditBean, Boolean> function2, VideoPublishEditModel videoPublishEditModel, IImPublishShareService.IPublishShareCallBack<Boolean> iPublishShareCallBack);

    void LJI(Context context, VideoPublishEditModel videoPublishEditModel, boolean z);

    void LJII(Activity activity, VideoPublishEditModel videoPublishEditModel);

    void LJIIIIZZ(Activity activity, VideoPublishEditModel videoPublishEditModel, C0S8B c0s8b);
}
