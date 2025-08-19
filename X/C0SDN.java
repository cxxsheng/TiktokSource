package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.task.SyntheticImageTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Triple;

/* renamed from: X.0SDN, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0SDN {
    @Deprecated(message = "")
    void LIZ(int i, String str, String str2);

    void LIZIZ(List<String> list, String str, ArrayList<Triple<String, String, String>> arrayList, List<? extends MediaModel> list2, VideoPublishEditModel videoPublishEditModel);

    String LIZJ();

    void LIZLLL();

    void LJ(Activity activity, VideoPublishEditModel videoPublishEditModel, String str);

    void LJFF(String str, List<String> list);

    void LJI(String str, String str2, String str3);

    void LJII(VideoPublishEditModel videoPublishEditModel, List<Triple<String, String, String>> list);

    boolean LJIIIIZZ(ImageEditBean imageEditBean, ImageEditBean imageEditBean2);

    C0SD9 LJIIIZ(String str, boolean z);

    void LJIIJ(Context context, AwemeDraft awemeDraft, BaseShortVideoContext baseShortVideoContext, int i);

    void LJIIJJI(String str);

    SyntheticImageTask LJIIL(String str, C0SZY c0szy, C502030Jfi c502030Jfi, VideoPublishEditModel videoPublishEditModel, ImageEditBean imageEditBean, int i, TransmitHandler transmitHandler, Object obj, List list, List list2, int i2, boolean z, boolean z2, boolean z3);

    boolean LJIILIIL(String str);

    C0SDB LJIILJJIL(String str);

    void LJIILL(String str);

    void LJIILLIIL(FragmentActivity fragmentActivity, Intent intent);

    void LJIIZILJ(String str, List<String> list);

    List<InteractStickerStruct> LJIJ(MainBusinessContext mainBusinessContext, VideoPublishEditModel videoPublishEditModel);

    void LJIJI(C0SD9 c0sd9);

    void LJIJJ(Activity activity, Intent intent);

    void LJIJJLI(String str, List<String> list);

    Class<? extends FragmentActivity> getImageEditActivityClass();
}
