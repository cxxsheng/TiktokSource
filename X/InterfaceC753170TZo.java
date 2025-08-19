package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEditParams;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.tools.infini.compile.InfiniComposerCompileHelper;
import com.ss.android.ugc.aweme.tools.infini.datadiff.InfiniDataDiffServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelComponent;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;

/* renamed from: X.0TZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC753170TZo {
    void LIZ(Context context, CreationData creationData, int i);

    @Deprecated(message = "接口废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.shortvideo.navigation.CameraClientNavigator.openEditPage", imports = {}))
    void LIZIZ(Activity activity, InfiniComposer infiniComposer, CreationData creationData);

    String LIZJ(String str);

    void LIZLLL(FragmentActivity fragmentActivity, NewMomentEnterEditParam newMomentEnterEditParam, ShortVideoContext shortVideoContext);

    C2273661DsH LJ(Activity activity, CreationData creationData, String str, String str2, String str3, String str4, boolean z, ReeditData reeditData, String str5, String str6);

    InfiniEditTextPanelComponent LJFF(int i, ObjectContainer objectContainer, AbstractC2274651Dts abstractC2274651Dts);

    File LJI(String str, DraftResourceType draftResourceType);

    String LJII(String str);

    boolean LJIIIIZZ(Activity activity, AbstractC2274651Dts abstractC2274651Dts);

    List LJIIIZ(CreationData creationData, AwemeDraft awemeDraft);

    InfiniDataDiffServiceImpl LJIIJ(CreationData creationData);

    void LJIIJJI(Activity activity, InfiniComposer infiniComposer, CreationData creationData, VideoQualityParams videoQualityParams);

    String LJIIL(String str);

    boolean LJIILIIL(InterfaceC744940T3x interfaceC744940T3x, CreationData creationData);

    @Deprecated(message = "数据模型统一的调用api，暂时实验已经关闭了，后续再探索")
    void LJIILJJIL(Activity activity, String str, long j, Integer num);

    @Deprecated(message = "接口废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.shortvideo.navigation.CameraClientNavigator.openEditPage", imports = {}))
    void LJIILL(Activity activity, InfiniComposer infiniComposer, CreationData creationData, VideoQualityParams videoQualityParams);

    String LJIILLIIL(String str);

    File LJIIZILJ(String str);

    List<InterfaceC545290LKa> LJIJ(CreationData creationData);

    String LJIJI(InfiniPackData infiniPackData, boolean z);

    void LJIJJ(Activity activity, InfiniComposer infiniComposer, CreationData creationData, StartPublishPageFrom startPublishPageFrom);

    InfiniComposerCompileHelper LJIJJLI(InfiniComposer infiniComposer, List list);

    void LJIL(PackComposer packComposer, InfiniPackData infiniPackData);

    boolean LJJ();

    void LJJI(Activity activity, InfiniComposer infiniComposer, VideoQualityParams videoQualityParams);

    Pair<Integer, Integer> LJJIFFI();

    boolean LJJII(InfiniPackData infiniPackData);

    boolean LJJIII(Context context, AwemeDraft awemeDraft, DraftLoadFrom draftLoadFrom, String str);

    List<InterfaceC418260GLl> LJJIIJ(CreationData creationData);

    void LJJIIJZLJL(Activity activity, InfiniComposer infiniComposer, CreationData creationData);

    Map<Integer, String> LJJIIZ();

    C0SIZ LJJIIZI(InfiniPackData infiniPackData);

    InterfaceC744940T3x LJJIJ(CreationData creationData, int i);

    File LJJIJIIJI(String str);

    void LJJIJIIJIL(Activity activity, InfiniSelectFrameEditParams infiniSelectFrameEditParams, Integer num);

    String LJJIJIL(String str, DraftResourceType draftResourceType);

    String LJJIJL(InfiniPackData infiniPackData, String str, boolean z, CreationData creationData);

    void LJJIJLIJ(Activity activity, InfiniComposer infiniComposer, CreationData creationData);

    @Deprecated(message = "数据模型统一的调用api，暂时实验已经关闭了，后续再探索")
    void LJJIL(Activity activity, String str, long j, Integer num);

    String LJJIZ(String str);

    String LJJJ(String str);

    InterfaceC744940T3x LJJJI(VideoPublishEditModel videoPublishEditModel, CreationData creationData);

    @Deprecated(message = "数据模型统一的调用api，暂时实验已经关闭了，后续再探索")
    void LJJJIL(Activity activity, String str, long j, Integer num);

    void addNitaView();

    File getPublishFileDirPathWithCover(String str);
}
