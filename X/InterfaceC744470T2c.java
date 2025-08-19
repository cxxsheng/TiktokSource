package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarScene;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import com.ss.android.ugc.aweme.videoquality.processor2.EditStageAllSceneVideoSizeProcessor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper;
import com.ss.android.ugc.gamora.editor.text.util.OriginTextSyntheticTask;
import com.ss.android.vesdk.VEUtils;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;

/* renamed from: X.0T2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC744470T2c {
    VideoPublishEditModel LIZ(Intent intent, String str);

    void LIZIZ();

    void LIZJ(Context context, Intent intent);

    void LIZLLL(Context context, String str, CreationData creationData, InterfaceC765180TtB interfaceC765180TtB);

    void LJ(CreationData creationData, String str);

    void LJFF(C712410RqG c712410RqG, Context context, VideoPublishEditModel videoPublishEditModel, AbstractMap abstractMap);

    String LJI(List<InfiniPackData> list);

    C0T0S LJII();

    void LJIIIIZZ(List<Bitmap> list, float f, Function1<? super RectF, Unit> function1);

    void LJIIIZ(BaseShortVideoContext baseShortVideoContext, String str);

    void LJIIJ(Context context, String str, VideoPublishEditModel videoPublishEditModel, InterfaceC765180TtB interfaceC765180TtB);

    void LJIIJJI(VideoPublishEditModel videoPublishEditModel);

    AwemeDraft LJIIL(VideoPublishEditModel videoPublishEditModel, String str, String str2);

    void LJIILIIL(int i, FragmentActivity fragmentActivity);

    OriginTextSyntheticTask LJIILJJIL(String str, C0SZY c0szy, C502030Jfi c502030Jfi, VideoPublishEditModel videoPublishEditModel, ImageEditBean imageEditBean, int i, TransmitHandler transmitHandler, Object obj, List list, List list2, int i2, boolean z);

    void LJIILL(CreationData creationData);

    void LJIILLIIL(AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, Function1 function1);

    void LJIIZILJ(VideoPublishEditModel videoPublishEditModel, String str);

    void LJIJ(VideoPublishEditModel videoPublishEditModel, String str);

    String LJIJI(List<ImageEditBean> list);

    boolean LJIJJ(BaseShortVideoContext baseShortVideoContext);

    void LJIJJLI(int i, VideoPublishEditModel videoPublishEditModel, VEUtils.VEVideoFileInfo vEVideoFileInfo, String str, C0SFV c0sfv);

    boolean LJIL(VideoPublishEditModel videoPublishEditModel);

    boolean LJJ(BaseShortVideoContext baseShortVideoContext);

    void LJJI(Scene scene);

    void LJJIFFI(VideoPublishEditModel videoPublishEditModel, int i);

    boolean LJJII(CreationData creationData);

    void LJJIII(int i, InterfaceC744940T3x interfaceC744940T3x, Intent intent, VEUtils.VEVideoFileInfo vEVideoFileInfo, String str);

    HashMap<String, StickerItemModel> LJJIIJ();

    EditStageAllSceneVideoSizeProcessor LJJIIJZLJL(VideoPublishEditModel videoPublishEditModel, boolean z);

    void LJJIIZ(CreationData creationData);

    void LJJIIZI(INLEMediaSession iNLEMediaSession, LifecycleOwner lifecycleOwner, int i, int i2, int i3, String str, Function0<Unit> function0, Function2<? super Boolean, ? super RecommendCoverBean, Unit> function2);

    boolean LJJIJ(FragmentActivity fragmentActivity);

    void LJJIJIIJI(FragmentActivity fragmentActivity, Intent intent);

    void LJJIJIIJIL(VideoPublishEditModel videoPublishEditModel, JSONArray jSONArray);

    void LJJIJIL();

    void LJJIJL(CreationData creationData, JSONArray jSONArray);

    void LJJIJLIJ(long j, String str, EditMusicStruct editMusicStruct, EditOriginalAudioStruct editOriginalAudioStruct, int i, Function1<? super BaseResponse, Unit> function1, Function1<? super Throwable, Unit> function12);

    void LJJIL(Scene scene);

    void LJJIZ(String str);

    Class<? extends FragmentActivity> LJJJ(Integer num);

    VideoPublishEditModel LJJJI(AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, String str);

    boolean LJJJIL(VideoPublishEditModel videoPublishEditModel, IFamiliarToolsServiceProxy iFamiliarToolsServiceProxy);

    boolean LJJJJ(VideoPublishEditModel videoPublishEditModel, boolean z);

    void LJJJJI(Context context, VideoPublishEditModel videoPublishEditModel);

    HashMap<Integer, StickerItemModel> LJJJJIZL();

    void LJJJJJ(CreationData creationData);

    void LJJJJJL();

    ImagesProgressBarScene LJJJJL(AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, boolean z, boolean z2, VideoPublishEditModel videoPublishEditModel);

    NLECloudCompilerHelper LJJJJLI();

    void LJJJJLL(Activity activity, Intent intent, String str);

    List<C715470RvC> LJJJJZ(VideoPublishEditModel videoPublishEditModel);

    void LJJJJZI(VideoPublishEditModel videoPublishEditModel);

    void LJJJLIIL(CreationData creationData);

    void LJJJLL(String str, String str2);

    AtFriendsViewModel LJJJLZIJ();

    InterfaceC727310SYc ce();

    Class<? extends FragmentActivity> getVideoEditActivityClass();
}
