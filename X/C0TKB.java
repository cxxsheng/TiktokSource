package X;

import Y.AObjectS308S0100000_17;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.adapter.VideoCoverAdapter;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.OtherPageSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.aweme.tools.infini.advancepanel.AdvancePanelComponent;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.dynamic.ui.DynamicPublishActivity;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0TKB, reason: invalid class name */
/* loaded from: classes11.dex */
public interface C0TKB {
    OtherPageSettingsManager LIZ(AdvancePanelComponent advancePanelComponent, CreationData creationData, C747440TDn c747440TDn);

    InterfaceC744940T3x LIZIZ(BaseShortVideoContext baseShortVideoContext, CreationData creationData);

    void LIZJ(AbstractC758270Ti2 abstractC758270Ti2);

    ITask LIZLLL();

    String LJ();

    Pair<Integer, Integer> LJFF(InfiniPackData infiniPackData);

    void LJI(CreationData creationData, Function1<? super String, Unit> function1);

    C0TTO LJII(String str);

    void LJIIIIZZ(C0TXW c0txw, InfiniPackData infiniPackData, boolean z, Float f);

    int[] LJIIIZ(CreationData creationData, InfiniPackData infiniPackData);

    String LJIIJ(RealStartPublishServiceFrom realStartPublishServiceFrom, AwemeDraft awemeDraft, DynamicPublishActivity dynamicPublishActivity);

    C0TYY LJIIJJI(String str, CreationData creationData, InfiniPackData infiniPackData);

    List LJIIL(CreationData creationData, Context context);

    VideoCoverAdapter LJIILIIL(C02XT c02xt, int i, int i2);

    int[] LJIILJJIL(BaseShortVideoContext baseShortVideoContext);

    InfiniBaseNLECompiler LJIILL(CreationData creationData, InfiniPackData infiniPackData);

    void LJIILLIIL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x);

    InterfaceC744940T3x LJIIZILJ(CreationData creationData, int i);

    void LJIJ(IMEditActivity iMEditActivity, VideoPublishEditModel videoPublishEditModel, AObjectS308S0100000_17 aObjectS308S0100000_17);

    void LJIJI(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x);

    void LJIJJ(String str, String str2, String str3, INLEListenerCompile iNLEListenerCompile);

    Object LJIJJLI(CreationData creationData, boolean z, ContinuationImpl continuationImpl);

    void LJIL(CreationData creationData);

    UploadSaveModel LJJ(UploadSaveModel uploadSaveModel);

    C748080TFz LJJI();

    InterfaceC765860TuH LJJIFFI(boolean z);

    Bitmap LJJII(InfiniPackData infiniPackData, String str);

    C758340Ti9 LJJIII(CreationData creationData, List list, InterfaceC758280Ti3 interfaceC758280Ti3, boolean z);

    C0TMH LJJIIJ(CreationData creationData, InfiniPackData infiniPackData, boolean z, boolean z2);

    PublishModel getPublishModel(String str);
}
