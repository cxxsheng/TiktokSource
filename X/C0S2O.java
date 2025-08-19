package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editpageprepublish.InfiniEditPagePrePublishController;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.HashMap;

/* renamed from: X.0S2O, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0S2O {
    boolean LIZ(CreationData creationData);

    void LIZIZ(VideoPublishEditModel videoPublishEditModel, Object obj);

    boolean LIZJ();

    void LIZLLL();

    void LJ(VideoPublishEditModel videoPublishEditModel, Object obj);

    boolean LJFF(VideoPublishEditModel videoPublishEditModel);

    void LJI(Context context, HashMap map, VideoPublishEditModel videoPublishEditModel);

    void LJII(VideoPublishEditModel videoPublishEditModel);

    void LJIIIIZZ(FragmentActivity fragmentActivity);

    boolean LJIIIZ(CreationData creationData);

    NLEVideoEncodeSettings LJIIJ(BaseShortVideoContext baseShortVideoContext, InfiniPackData infiniPackData, boolean z);

    boolean LJIIJJI(String str);

    void LJIIL(Activity activity, CreationData creationData, int i, int i2);

    void LJIILIIL(Activity activity, VideoPublishEditModel videoPublishEditModel, Object obj);

    void LJIILJJIL(Activity activity, Intent intent);

    void LJIILL(String str);

    void LJIILLIIL(VideoPublishEditModel videoPublishEditModel, String str);

    boolean LJIIZILJ();

    void LJIJ(VideoPublishEditModel videoPublishEditModel);

    void LJIJI(Activity activity, VideoPublishEditModel videoPublishEditModel, Object obj);

    void LJIJJ(FragmentActivity fragmentActivity, VideoPublishEditModel videoPublishEditModel, Object obj);

    InfiniEditPagePrePublishController LJIJJLI(CreationData creationData);

    void LJIL(String str);

    void LJJ(C0S1H c0s1h);

    String publishFromDraft(FragmentActivity fragmentActivity, AwemeDraft awemeDraft);
}
