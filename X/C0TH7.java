package X;

import Y.ACListenerS31S0200000_18;
import Y.ACListenerS545S0100000_18;
import Y.AConsumerS181S0000000_18;
import Y.AContinuationS667S0100000_18;
import Y.AObjectS110S0000000_16;
import Y.AObjectS112S0000000_18;
import Y.AObjectS190S0200000_18;
import Y.AObjectS26S0000000_17;
import Y.AObjectS309S0100000_18;
import Y.AObjectS498S0100000_18;
import Y.ARunnableS155S0200000_18;
import Y.ARunnableS354S0100000_18;
import Y.ARunnableS43S1100000_16;
import Y.ATListenerS624S0100000_18;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.common.collect.Lists;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.extension.PublishExtensionManager;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.feed.ui.HotSpotLabelAb;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommercePostStage;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.PublishLayoutImprove;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch;
import com.ss.android.ugc.aweme.publish.PublishPageWaitCoverTimeConfig;
import com.ss.android.ugc.aweme.publish.SkipExtractCoverPublishPageWaitTimeSwitch;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewFeedComponentsStyleExperiment;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewPageAnimationExperiment;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtensionKt;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.services.publish.PublishComposerBizData;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.settings.SyncToTTXGWaringContentSettings;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.expand.ExpandModule;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.model.PublishPageStayTimer;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.model.CheckResult;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingType;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.BlankDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.BlankNoFocusNoTouchDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishImShareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import com.ss.android.ugc.aweme.shortvideo.ui.RecommendCoverTaskObserver;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.widget.AvDraftPublishView;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tc21.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.PublishDeclareItem;
import com.ss.ugc.aweme.extention.ChapterModelExtKt;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0TH7, reason: invalid class name */
/* loaded from: classes11.dex */
public class C0TH7 extends Fragment implements C0TI7, C0TIG, AVPublishExtensionComponent, C16YZ, IPublishService.IPublishDataContainer, InterfaceC426970Ghw, SceneInterface {
    public static final /* synthetic */ int l4 = 0;
    public View A;
    public ExpandModule B;
    public LinearLayout C;
    public C746760TAx C1;
    public boolean C2;
    public C0T5A C3;
    public CheckBox D;
    public View E;
    public VideoPublishEditModel F;
    public boolean G;
    public boolean G2;
    public boolean G3;
    public boolean H;
    public int H0;
    public final List<C746740TAv> H1;
    public PublishPerfMobHelper H2;
    public int H3;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C0SB5 f2279J;
    public Bitmap K;
    public Dialog L;
    public boolean L0;
    public boolean L1;
    public InterfaceC679930Qey M;

    /* renamed from: O, reason: collision with root package name */
    public final TransmitHandler f2280O;
    public long P;
    public boolean P0;
    public boolean P1;
    public PublishAdvancedSettingsPanelManager P2;
    public final PublishSubject<Boolean> P3;
    public DuxPopupNotice Q;
    public long R;
    public View S;
    public CheckBox T;
    public C0TIH T1;
    public final InterfaceC1080070e6U T2;
    public View U;
    public boolean V;
    public boolean V0;
    public final AtomicBoolean V1;
    public final PublishPageStayTimer V2;
    public final BehaviorSubject<Boolean> V3;
    public final PublishExtensionManager W;

    /* renamed from: X, reason: collision with root package name */
    public int f2281X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f2282Y;
    public MicroAppModel Z;
    public ShareContext b1;
    public MutableLiveData<Boolean> b2;
    public volatile boolean b4;
    public PermissionSettingItem c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public final boolean g1;
    public final boolean g2;
    public CommonItemView h;
    public CommonItemView j;
    public PublishImShareSettingItem k;
    public final CompositeDisposable k4;
    public boolean l;
    public C0THC n;
    public FragmentActivity o;
    public final ATListenerS624S0100000_18 o3;
    public AvDraftPublishView p;
    public boolean p1;
    public boolean p2;
    public TitleModule q;
    public C759290Tjg r;
    public C769960U2d s;

    /* renamed from: t, reason: collision with root package name */
    public C0THO f2284t;
    public SimpleDraweeView u;
    public String u1;
    public ExtensionDataRepo u2;
    public HashTagMentionEditText v;
    public String v1;
    public Bundle v2;
    public DmtTextView w;
    public SimpleDraweeView x;
    public int x1;
    public final C0T92 x2;
    public DmtTextView y;
    public boolean y1;
    public CoCreateModuleNew y2;
    public View z;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Pair<PermissionWrapper, C1FTD>> f2283m = new MutableLiveData<>();
    public final AtomicInteger N = new AtomicInteger(0);

    @Override // X.C16YZ
    public final List<List<String>> Qp() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final int ZF() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final C16YZ dataContainer() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ String getCoverImagePath() {
        return IPublishService.IPublishDataContainer.CC.$default$getCoverImagePath(this);
    }

    @Override // X.C16YZ
    public final Triple<String, Integer, Integer> getPublishCover() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ int getPublishType() {
        return IPublishService.IPublishDataContainer.CC.$default$getPublishType(this);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/ui/VideoPublishFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoPublishFragment";
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ List getTitleTags() {
        return IPublishService.IPublishDataContainer.CC.$default$getTitleTags(this);
    }

    @Override // X.C16YZ
    public final String getTitleText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ String getVideoPath() {
        return IPublishService.IPublishDataContainer.CC.$default$getVideoPath(this);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final boolean hJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final double[] mg(String str) {
        return new double[2];
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadEnd() {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadStart() {
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ void updateTitle(String str) {
        IPublishService.IPublishDataContainer.CC.$default$updateTitle(this, str);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final void xT() {
    }

    @Override // X.C16YZ
    public final String yI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final Context getComponentContext() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final IAVMentionEditText mentionEditText() {
        return this.v;
    }

    @Override // X.InterfaceC426970Ghw
    public final void nk() {
        LLLJL();
    }

    @Override // X.C16YZ
    public final BaseShortVideoContext sE() {
        return this.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x02a7, code lost:
    
        if (X.C752070TVi.LIZJ(r7) != 1) goto L175;
     */
    /* JADX WARN: Removed duplicated region for block: B:179:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02a9  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r24, android.os.Bundle r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TH7.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C16YZ
    public final void GK() {
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null) {
            videoPublishEditModel.microAppModel = null;
        }
    }

    @Override // X.C16YZ
    public final CommerceModel getCommerceModel() {
        return C0TRM.LIZIZ(this.F);
    }

    @Override // X.C16YZ
    public final String getContentText() {
        return this.q.LJI();
    }

    @Override // X.C16YZ
    public final String getContributionHotSpot() {
        return this.F.contributionHotSpot;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final List<String> getFilePaths() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final List<Triple<String, String, String>> getImageInfo() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final int getItemType() {
        return ICommonFeedService.ItemTypeForAnchor.VIDEO.getRpcValue();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getPublishTitleString() {
        return this.q.LJI();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getTitleTagString() {
        return this.q.LJ();
    }

    @Override // X.C16YZ
    public final String xb() {
        return C718420Rzx.LIZ(this.F);
    }

    @Override // X.C16YZ
    public final void Eq() {
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null) {
            videoPublishEditModel.getEditReportModel().setNonCommerceAnchor(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getRecommendTagString() {
        FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = this.s.f2316t;
        if (fakeHorizontalHashTagListModule != null) {
            return fakeHorizontalHashTagListModule.LIZ();
        }
        return "";
    }

    @Override // X.C16YZ
    public final VideoBindMaterial getVideoBindMaterial() {
        return C0TSP.LIZIZ(this.F, this.v);
    }

    public final void CV() {
        Intent intent = new Intent();
        intent.putExtra("publish result", "PublishActivity success");
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    public final String getContentType() {
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null && videoPublishEditModel.isImageEditMode()) {
            return "multi_photo";
        }
        return VideoPublishEditModelExtKt.LJIL(this.F);
    }

    @Override // X.C16YZ
    public final boolean yB() {
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null) {
            if ((!TextUtils.isEmpty(videoPublishEditModel.microAppId) || this.F.microAppModel != null) && this.F.poiIndirect == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean EV() {
        int intExtra;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            intExtra = activity.getIntent().getIntExtra("fromDraft", 0);
        } else {
            intExtra = 0;
        }
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel == null || !videoPublishEditModel.fromDraft() || intExtra == 0) {
            return false;
        }
        return true;
    }

    public final void LLLJL() {
        Dialog dialog;
        if (this.N.decrementAndGet() == 0 && (dialog = this.L) != null && dialog.isShowing() && getActivity() != null && !getActivity().isFinishing()) {
            this.L.dismiss();
        }
    }

    public final boolean NV() {
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null && videoPublishEditModel.getPublishModel().getChargeInfo() != null) {
            return !this.F.getPublishModel().getChargeInfo().getProductTitle().isEmpty();
        }
        return false;
    }

    public final Boolean RV() {
        AVMusic aVMusic;
        boolean z;
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null && videoPublishEditModel.hasOriginalSound()) {
            return Boolean.TRUE;
        }
        VideoPublishEditModel videoPublishEditModel2 = this.F;
        if (videoPublishEditModel2 != null) {
            aVMusic = videoPublishEditModel2.music;
        } else {
            aVMusic = C701690RXo.LJ().LIZ;
        }
        if (aVMusic != null && aVMusic.isOriginalSound()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final void WV() {
        C759290Tjg c759290Tjg;
        TimonTransmit.android_view_View_post(this.S, new Runnable() { // from class: X.0THT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.B.LJIILJJIL(false);
            }
        });
        if (PublishVideoTitleExperiment.INSTANCE.isOpen() && !this.F.isImageEditMode() && (c759290Tjg = this.r) != null) {
            c759290Tjg.LJ(false);
        }
    }

    public final void eW() {
        VideoPublishEditModel videoPublishEditModel;
        if (RecommendCoverExperiment2.INSTANCE.isOpen() && C0TRM.LJI() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && (videoPublishEditModel = this.F) != null && !videoPublishEditModel.isImageEditMode()) {
            getLifecycle().addObserver(new RecommendCoverTaskObserver(this.F, new AObjectS26S0000000_17(4), new AObjectS309S0100000_18(this, 25)));
        }
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getEmbeddingUri() {
        String value = this.u2.getEmbeddingUri().getValue();
        if (value == null || value == "") {
            Map<String, String> map = C738390Sr4.LIZ;
            if (((LinkedHashMap) map).get("embedding_uri") == null) {
                return "";
            }
            return (String) ((LinkedHashMap) map).get("embedding_uri");
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getZipUri() {
        String value = this.u2.getZipUrl().getValue();
        if (value == null || value == "") {
            Map<String, String> map = C738390Sr4.LIZ;
            if (((LinkedHashMap) map).get("server_zip_uri") == null) {
                return "";
            }
            return (String) ((LinkedHashMap) map).get("server_zip_uri");
        }
        return value;
    }

    public final void hW() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.F.getEditContextModel().isSkipEditExtractCover()) {
            this.C3 = new C0T5A();
        } else {
            this.C3 = null;
        }
        C750700TQb.LIZ(this.F, new C0TIC(this, jCurrentTimeMillis), true, getActivity());
    }

    public final void nW() {
        VideoPublishEditModel videoPublishEditModel = this.F;
        videoPublishEditModel.setMainBusinessData(MainBusinessContext.updateSDKShareContextWhenSaveOrPost(videoPublishEditModel.fromDraft(), this.F.getMainBusinessData()));
        this.b1 = (ShareContext) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, MainBusinessContext.getShareContext(this.F.getMainBusinessContext()), ShareContext.class);
    }

    public final void oW() {
        FragmentActivity activity;
        VideoSyncModel.INSTANCE.videoSyncStatusLog("init_fragment", ">>> updateVideoSyncItemModel ");
        if (PrivacyPermissionService.LIZIZ.publishAdvancedSettingsExperimentIsEnabled()) {
            XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
            VideoPublishEditModel videoPublishEditModel = this.F;
            xiguaVideoSyncHelper.getClass();
            if (XiguaVideoSyncHelper.LJIILIIL(videoPublishEditModel) && (activity = getActivity()) != null) {
                C746760TAx c746760TAx = this.C1;
                CommonItemView commonItemView = this.e;
                VideoPublishEditModel videoPublishEditModel2 = this.F;
                c746760TAx.getClass();
                C746760TAx.LIZJ(activity, commonItemView, videoPublishEditModel2);
                this.e.LJIILJJIL(R.drawable.__res_0x7f08345e, XiguaVideoSyncHelper.LIZJ(activity, this.F));
            }
        }
    }

    public final void onBackPressed() {
        this.W.LIZLLL(C0TES.LIZ(this.F));
        if (!this.P0) {
            if (EditPagePrePublishController.LJ()) {
                this.V0 = true;
            } else {
                C749650TMa c749650TMa = C749650TMa.LIZ;
                boolean zLJ = PublishExtKt.LJ(this.F);
                c749650TMa.getClass();
                C749650TMa.LIZ("onBackPressed", null, zLJ, false);
            }
        }
        C0TKI.LIZIZ(this.F, AnchorStage.START_EDIT, "lose", null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (this.p.getClickPublishTime() != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.p.getClickPublishTime();
            if (jCurrentTimeMillis < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                C679850Qeq.LIZ(jCurrentTimeMillis, "click_publish");
            }
            this.p.setClickPublishTime(-1L);
        }
    }

    public final boolean uV() {
        boolean zLJFF = EditPagePrePublishController.LJFF();
        boolean zLIZ = C3154014b.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canUsePitaya prePublishPeriodEnable: ");
        sb.append(zLIZ);
        sb.append(" pitayaPrePublishEnable: ");
        sb.append(zLIZ);
        log(StringBuilderCache.release(sb));
        if (!zLJFF && zLIZ) {
            return true;
        }
        return false;
    }

    public final void vV() {
        KV(getString(R.string.__res_0x7f11854f), true);
        PublicationExamineController.LIZIZ(getActivity(), this.F, false, new AObjectS498S0100000_18(this, 33), new AObjectS498S0100000_18(this, 34));
    }

    public final void BV() {
        Bitmap cover = PublishScheduler.getCover(this.F, 1080, 1920);
        this.f2279J = new C0SB5();
        getLifecycle().addObserver(this.f2279J);
        C0SB5 c0sb5 = this.f2279J;
        Bitmap bitmap = this.K;
        if (bitmap != null) {
            cover = bitmap;
        }
        c0sb5.getClass();
        C0SB5.a = cover;
        VEVideoPublishPreviewActivity.a4(getActivity(), 7, this.u, this.A, this.F, (String) PublishPreviewFeedComponentsStyleExperiment.LIZIZ(new AObjectS498S0100000_18(this, 32), false), PublishPreviewPageAnimationExperiment.LIZ());
        this.H = true;
        PublishMobHelper.LJIIIZ(this.F, 0, "video_post_page");
    }

    @Override // X.C16YZ
    public final List<PoiStruct> Ne() {
        if (getActivity() != null && this.u2.getUpdateAnchor().getValue() != null) {
            return new ArrayList();
        }
        InteractStickerTracksContext interactStickerTracksContextLJIIL = C0TMS.LJIIL(this.F.getMainBusinessContext());
        if (interactStickerTracksContextLJIIL == null) {
            return null;
        }
        List<InteractStickerStruct> stickerStructsByPage = interactStickerTracksContextLJIIL.getStickerStructsByPage(InteractTrackPage.TRACK_PAGE_EDIT);
        ArrayList arrayList = new ArrayList();
        if (!CollectionUtils.isEmpty(stickerStructsByPage)) {
            for (InteractStickerStruct interactStickerStruct : stickerStructsByPage) {
                PoiStruct poiStruct = new PoiStruct();
                if (interactStickerStruct.getPoiStruct() != null) {
                    poiStruct = interactStickerStruct.getPoiStruct();
                }
                if (!TextUtils.isEmpty(poiStruct.poiId) && !TextUtils.isEmpty(poiStruct.poiName)) {
                    arrayList.add(poiStruct);
                }
                if (arrayList.size() == 3) {
                    break;
                }
            }
        }
        return arrayList;
    }

    public final void OV() {
        if (getActivity().getIntent().getBooleanExtra("is_from_sys_share", false)) {
            CreativeMonitorExperiment.LJII("login_notify", new AObjectS112S0000000_18(2));
        }
        String string = getString(R.string.__res_0x7f116b69);
        C749650TMa c749650TMa = C749650TMa.LIZ;
        boolean zLJ = PublishExtKt.LJ(this.F);
        c749650TMa.getClass();
        C749650TMa.LIZ("Login", null, zLJ, false);
        C430840GoB c430840GoBLIZ = C0TD5.LIZ(string);
        c430840GoBLIZ.LIZ.putString("shoot_way", this.F.getEditReportModel().getShootWay());
        c430840GoBLIZ.LIZ.putString("content_source", VideoPublishEditModelExtKt.LJIJJ(this.F));
        c430840GoBLIZ.LIZ.putString("content_type", VideoPublishEditModelExtKt.LJIL(this.F));
        CreativeLoginDSLKt.LIZ(new AObjectS190S0200000_18(this, c430840GoBLIZ.LIZ, 4));
    }

    public final void kW() {
        VideoPublishEditModel videoPublishEditModel;
        AwemePaasTargetUtilsKt.call(new AObjectS309S0100000_18(this, 32));
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS112S0000000_18(1))).booleanValue() && this.p != null && (videoPublishEditModel = this.F) != null && videoPublishEditModel.getEditPermissionModel() != null && this.F.getEditReportModel() != null && this.F.getEditReportModel().getHtsStickerInspireModel() != null) {
            final AvDraftPublishView avDraftPublishView = this.p;
            String buttonIcon = this.F.getEditReportModel().getHtsStickerInspireModel().getButtonIcon();
            String buttonText = this.F.getEditReportModel().getHtsStickerInspireModel().getButtonText();
            avDraftPublishView.getClass();
            if (buttonText != null) {
                if (buttonIcon != null) {
                    Lighten.load(buttonIcon).loadBitmap(new DummyImageLoadListener() { // from class: X.0TJG
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap == null) {
                                return;
                            }
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(avDraftPublishView.getResources(), bitmap);
                            Context context = avDraftPublishView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
                            Context context2 = avDraftPublishView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            bitmapDrawable.setBounds(0, 0, iDip2Px, (int) UIUtils.dip2Px(context2, 16.0f));
                            avDraftPublishView.d.setCompoundDrawables(bitmapDrawable, null, null, null);
                            AvDraftPublishView avDraftPublishView2 = avDraftPublishView;
                            TextView textView = avDraftPublishView2.d;
                            Context context3 = avDraftPublishView2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            textView.setCompoundDrawablePadding((int) UIUtils.dip2Px(context3, 4.0f));
                        }
                    });
                }
                avDraftPublishView.d.setText(buttonText);
                avDraftPublishView.d.setContentDescription(buttonText);
            }
        }
    }

    public C0TH7() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "VideoPublishFragment_<init>_mHandler");
        this.f2280O = transmitHandler;
        this.V = true;
        this.W = new PublishExtensionManager(AVPublishContentType.Video, null);
        this.g1 = true;
        this.v1 = "";
        this.x1 = -1;
        this.H1 = new ArrayList();
        this.L1 = false;
        this.P1 = false;
        this.V1 = new AtomicBoolean(false);
        this.b2 = null;
        this.g2 = PrivacyPermissionService.LIZIZ.publishPackSyncExperimentIsEnabled();
        this.x2 = new C0T92();
        this.y2 = null;
        this.C2 = false;
        this.G2 = false;
        this.T2 = C2268221DjV.LIZ().LJJZ();
        this.V2 = new PublishPageStayTimer();
        this.o3 = new ATListenerS624S0100000_18(this, 3);
        this.C3 = null;
        this.G3 = false;
        this.H3 = 1;
        this.P3 = PublishSubject.create();
        this.V3 = BehaviorSubject.create();
        this.b4 = false;
        this.k4 = new CompositeDisposable();
    }

    public final void XV() {
        boolean z;
        if (!this.F.fromDraft()) {
            return;
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        String string = getString(R.string.__res_0x7f117668);
        if (ABManager.getInstance().getIntValue(true, "publish_page_animation", 31744, 0) != 0) {
            z = true;
        } else {
            z = false;
        }
        KV(string, z);
        C2317371Fga.LJ();
        ArrayList<EffectPointModel> arrayList = this.F.mEffectList;
        if (arrayList != null && !arrayList.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator<EffectPointModel> it = this.F.mEffectList.iterator();
            while (it.hasNext()) {
                EffectPointModel next = it.next();
                if (!FileUtils.LIZJ(next.getResDir())) {
                    hashSet.add(next.getKey());
                }
            }
            if (!hashSet.isEmpty()) {
                C0GU1 c0gu1LIZ = EffectPlatformExtension.LIZ(getActivity());
                c0gu1LIZ.LJI(this);
                c0gu1LIZ.LIZJ(new ArrayList(hashSet), true, null, new IFetchEffectListListener() { // from class: X.0Jgf
                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(List<Effect> list) {
                        C1G59.LJIILIIL(C0GHI.LIZIZ, "uniformFetchList onSuccess");
                        taskCompletionSource.trySetResult(null);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        C0GHI c0ghi = C0GHI.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("uniformFetchList fail : ");
                        sb.append(exceptionResult.toString());
                        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                        taskCompletionSource.trySetResult(null);
                    }
                });
            } else {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "All effects needn't download");
                taskCompletionSource.trySetResult(null);
            }
        } else {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "ignore fetch specialfilter because of empty effects");
            taskCompletionSource.trySetResult(null);
        }
        Task taskForResult = Task.forResult(null);
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (!this.F.fromDraft()) {
            C765300TtN c765300TtN = new C765300TtN();
            c765300TtN.LIZIZ();
            c765300TtN.LIZ(new IFoundationAVService.IFetchResourcesListener() { // from class: X.0TI8
                @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                public final void onFailed(Exception exc) {
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchRequirement fail : ");
                    sb.append(exc.toString());
                    C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                    taskCompletionSource2.trySetResult(null);
                }

                @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                public final void onSuccess(String[] strArr) {
                    C1G59.LJIILIIL(C0GHI.LIZIZ, "fetchRequirement onSuccess");
                    List requirement = Arrays.asList(strArr);
                    Intrinsics.checkNotNullParameter(requirement, "requirement");
                    ((ArrayList) C0TI9.LIZ).addAll(requirement);
                    taskCompletionSource2.trySetResult(null);
                }
            });
        } else {
            taskCompletionSource2.trySetResult(null);
        }
        Task.whenAll(Lists.LIZ(taskForResult, taskCompletionSource.getTask(), taskCompletionSource2.getTask())).continueWith(new AContinuationS667S0100000_18(this, 0), Task.UI_THREAD_EXECUTOR);
    }

    public final void aW() {
        LiveModel liveModel;
        C0T5A c0t5a = this.C3;
        if (c0t5a != null) {
            long publish = ((PublishPageWaitCoverTimeConfig) SkipExtractCoverPublishPageWaitTimeSwitch.LIZIZ.getValue()).getPublish();
            if (!c0t5a.LIZIZ && System.currentTimeMillis() - c0t5a.LIZ <= publish) {
                return;
            }
        }
        if (HashTagCountLimitLevelExperiment.LIZIZ()) {
            HashTagCountLimitLevelExperiment.LJFF(getContext(), this.F.getEditReportModel(), this.F.getEditContextModel().getCreationId());
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        if (getActivity().getCurrentFocus() != null && inputMethodManager.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 0)) {
            this.G2 = true;
        }
        CreativeMonitorExperiment.LJII("performance_publish_click", new AObjectS309S0100000_18(this, 21));
        PublishPerfMobHelper publishPerfMobHelper = this.H2;
        if (publishPerfMobHelper != null) {
            publishPerfMobHelper.LIZ("video_publish");
        }
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null && (liveModel = videoPublishEditModel.livePublishModel) != null && EnterInfiniBlockUtil.LIVE_HIGHLIGHT.equals(liveModel.getLiveType())) {
            C2268221DjV.LIZ().LJJLL();
            C0TQ4.LIZ.LIZLLL(videoPublishEditModel.livePublishModel.getTrackExtras());
        }
        getLifecycle().addObserver(C0TLT.c);
        C545560LLb.LIZJ.LJIIJ("VideoPublishFragment init extensionManager.runWithModel");
        this.W.LJIIIIZZ(PoiPublishModel.class, new AObjectS309S0100000_18(this, 5));
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishDurationMonitor MANUAL_START");
        CreativeLoginDSLKt.LIZ(new AObjectS309S0100000_18(this, 18));
        ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
        if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
            CommercePostStage commercePostStage = CommercePostStage.PUBLISH_START;
            iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.onPageReady(commercePostStage, C746190T8s.LIZ(this.F, commercePostStage));
        }
    }

    public final void fW() {
        this.q.LJIJ();
        this.q.LIZIZ.removeStarAtlas();
        this.F.getPublishModel().setText(this.q.LJI());
        List<TextExtraStruct> listLJFF = this.q.LJFF();
        if (listLJFF != null) {
            this.F.getPublishModel().setTextExtra(listLJFF);
        }
        if (this.r != null) {
            this.F.getPublishModel().setTitle(this.r.LIZJ());
        }
        if (this.f2283m.getValue() != null) {
            C747830TFa.LIZ(this.f2283m.getValue().getFirst().getPermission());
            this.F.getEditPermissionModel().update(this.f2283m.getValue().getFirst(), this.f2283m.getValue().getSecond());
        }
        this.F.setChallenges(null);
        this.W.LJIIIIZZ(PoiPublishModel.class, new AObjectS309S0100000_18(this, 29));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        DuxPopupNotice duxPopupNotice;
        jW(getView(), null);
        C746780TAz.LIZ.clear();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessPublish DestroyPublishFragment isPublish:");
        sb.append(this.P0);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (!this.P0 && !this.V0) {
            C749650TMa c749650TMa = C749650TMa.LIZ;
            boolean zLJ = PublishExtKt.LJ(this.F);
            c749650TMa.getClass();
            C749650TMa.LIZ("FragmentDestroy", null, zLJ, false);
        }
        if (getActivity() != null && (duxPopupNotice = this.Q) != null) {
            duxPopupNotice.hide();
            this.Q = null;
        }
        PublishCheck.LJIIIIZZ = null;
        C0TB4.LIZ = null;
        this.T1.getClass();
        C428370GkC.LIZJ(this);
        super.onDestroyView();
        TitleSensitivityChecker titleSensitivityChecker = this.q.LJIIJJI;
        if (titleSensitivityChecker != null) {
            Disposable disposable = titleSensitivityChecker.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = titleSensitivityChecker.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        this.W.LJ();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.publishService().startCacheTask();
        }
        QmiHandler.removeCallbacksAndMessages2(this.f2280O, null);
        this.k4.dispose();
        C0THO c0tho = this.f2284t;
        if (c0tho != null) {
            EventCenter.unregisterJsEventSubscriber("event_user_type_changed", c0tho.LIZIZ);
        }
        C2268221DjV.LIZ().LJIIZILJ().LJJIZ(this.F.getEditContextModel().getCreationId());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!this.G3) {
            this.G3 = true;
            this.f2280O.postDelayed(new ARunnableS354S0100000_18(this, 7), 100L);
        }
        if (this.x1 != 0) {
            IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
            String creationId = this.F.getEditContextModel().getCreationId();
            String enterFrom = this.F.getEditReportModel().getEnterFrom();
            String shootWay = this.F.getEditReportModel().getShootWay();
            CommerceModel commerceModel = this.F.getCommerceModel();
            VideoPublishEditModel videoPublishEditModel = this.F;
            iAVPublishServicePublishService.anchorMonitoringMob(creationId, enterFrom, shootWay, commerceModel, videoPublishEditModel.microAppModel, videoPublishEditModel.getPOIModel(), this.F.getEditReportModel().getNonCommerceAnchor(), "enter_publish_video");
        } else {
            this.W.LJFF();
            IAVPublishService iAVPublishServicePublishService2 = AVExternalServiceImpl.LIZ().publishService();
            String creationId2 = this.F.getEditContextModel().getCreationId();
            String enterFrom2 = this.F.getEditReportModel().getEnterFrom();
            String shootWay2 = this.F.getEditReportModel().getShootWay();
            CommerceModel commerceModel2 = this.F.getCommerceModel();
            VideoPublishEditModel videoPublishEditModel2 = this.F;
            iAVPublishServicePublishService2.anchorMonitoringMob(creationId2, enterFrom2, shootWay2, commerceModel2, videoPublishEditModel2.microAppModel, videoPublishEditModel2.getPOIModel(), this.F.getEditReportModel().getNonCommerceAnchor(), "enter_publish_video");
        }
        PublicationExamineController.LJIIL(this.F);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", new AObjectS110S0000000_16(5));
    }

    public final void YV() {
        PermissionWrapper first;
        if (C017S.LIZ(this.F.getEditReportModel().getShootWay()) && !this.V1.get() && !C682360Qit.LIZIZ(Keva.getRepo("activity").getLong("last_show_time_festival_poi", -1L)) && getContext() != null) {
            Context context = getContext();
            C1DRD c1drd = new C1DRD();
            String string = getContext().getString(R.string.__res_0x7f1187ee);
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZ = string;
            c2260271DSc.LJIIZILJ = true;
            c1drd.LIZ.LIZIZ = getContext().getString(R.string.__res_0x7f1187f1);
            c1drd.LIZ(getContext().getString(R.string.__res_0x7f1187ed), null);
            c1drd.LIZIZ(getContext().getString(R.string.__res_0x7f1187ef), new ACListenerS545S0100000_18(this, 14));
            CreativeStyleDialogFactory.LIZ(context, 1815, c1drd).show();
            Keva.getRepo("activity").storeLong("last_show_time_festival_poi", System.currentTimeMillis());
            return;
        }
        if ((this.L1 && MV("Publish")) || C746300T9d.LIZ(SyncToTTXGWaringContentSettings.LIZ(), getContext(), this.F, new Runnable() { // from class: X.0T9F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.YV();
            }
        })) {
            return;
        }
        if (C2317371Fga.LJIJI.isTeenModeOn()) {
            RuntimeBehaviorManager.LIZ("TE");
            CreativeStyleToastFactory.LIZJ(getContext(), getString(R.string.__res_0x7f1188ca));
            return;
        }
        this.q.LJIIJ();
        if (this.f2283m.getValue() != null && (first = this.f2283m.getValue().getFirst()) != null) {
            TitleSensitivityChecker titleSensitivityCheckerLJII = this.q.LJII(first.getPermission(), C2317371Fga.LJIJI.getCurrentUser().isSecret());
            C0TKF.LIZIZ = null;
            if (titleSensitivityCheckerLJII != null) {
                titleSensitivityCheckerLJII.LIZJ(this.q.LIZIZ.getText().toString());
                titleSensitivityCheckerLJII.LIZIZ();
            } else {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "TitleSensitivity checkPrivacyConfirmation() checker is null");
            }
            this.T1.LIZIZ(new AObjectS498S0100000_18(this, 14));
        }
    }

    public final Unit wV() {
        String creationId;
        if (this.F == null) {
            return Unit.INSTANCE;
        }
        if (InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch.LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f115792, getActivity());
            return Unit.INSTANCE;
        }
        if (this.F.getPublishModel().getChargeInfo() != null && !this.F.getPublishModel().getChargeInfo().getProductTitle().isEmpty() && this.F.getPublishModel().getChargeInfo().getMusicCheckResult() != null && this.F.getPublishModel().getChargeInfo().getMusicCheckResult().equals(CheckResult.NO_PASS.getValue())) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116655, getContext());
            return Unit.INSTANCE;
        }
        this.F.getPublishSafeModel().setClickPublishBtnTime(Long.valueOf(System.currentTimeMillis()));
        this.T2.LIZ(this.F, false);
        if (this.F.getEditContextModel().getCreationId() == null) {
            creationId = "";
        } else {
            creationId = this.F.getEditContextModel().getCreationId();
        }
        C748950TJi.LIZIZ.LIZIZ(creationId, false);
        if (this.F.isAvatarStory() && !this.F.fromDraft()) {
            String string = getString(R.string.__res_0x7f110840);
            if (getActivity() != null && !getActivity().isFinishing()) {
                if (this.M == null) {
                    FragmentActivity activity = getActivity();
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                    creativeStyleProgressBuilder.LIZ.LIZJ = string;
                    this.M = CreativeStyleProgressFactory.LIZ(activity, 1220, creativeStyleProgressBuilder);
                }
                if (!this.M.isShowing()) {
                    this.M.show();
                }
            }
            C428370GkC.LIZ(new C539610KzE("video_post_page"));
        } else {
            aW();
        }
        return Unit.INSTANCE;
    }

    @Override // X.C0TI7
    public final void yT(TitleModule titleModule) {
        this.G = true;
    }

    public static void VV(String str) {
        C748350THa.LIZJ.LJIIJ(str);
    }

    @Override // X.InterfaceC426970Ghw
    public final Dialog fC(String str) {
        KV(str, false);
        return this.L;
    }

    public static String GV(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext != null && baseShortVideoContext.getEditReportModel() != null) {
            return baseShortVideoContext.getEditReportModel().getContentSource();
        }
        return null;
    }

    public final void PV(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.P;
        CreativeMonitorExperiment.LJII("leave_post_page", new Function1() { // from class: X.0T47
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C0TH7 c0th7 = this.a;
                String str2 = str;
                long j = jCurrentTimeMillis;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                c0th7.getClass();
                eventMapBuilder.appendParam("enter_from", "video_post_page");
                eventMapBuilder.appendParam("shoot_way", c0th7.F.getEditReportModel().getShootWay());
                eventMapBuilder.appendParam("creation_id", c0th7.F.getEditContextModel().getCreationId());
                eventMapBuilder.appendParam("leave_action", str2);
                eventMapBuilder.appendParam("is_enter_cover", c0th7.I ? 1 : 0);
                eventMapBuilder.appendParam("is_enter_preview", c0th7.H ? 1 : 0);
                eventMapBuilder.appendParam("is_content_modified", c0th7.G ? 1 : 0);
                eventMapBuilder.appendParam("duration", j);
                eventMapBuilder.appendParam("publish_action_trace_id", c0th7.v1);
                eventMapBuilder.appendParam("is_draft", c0th7.F.fromDraft() ? 1 : 0);
                eventMapBuilder.appendParam("enter_method", c0th7.F.fromDraft() ? 1 : 0);
                return null;
            }
        });
    }

    public final void log(String str) {
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPublishFragment >>> ");
        sb.append(str);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
    }

    public final String FV(PublishDeclareModel publishDeclareModel) {
        PublishDeclareItem publishDeclareItem = this.F.getPublishModel().getPublishDeclareItem();
        if (publishDeclareItem == null) {
            publishDeclareItem = new PublishDeclareItem();
            this.F.getPublishModel().setPublishDeclareItem(publishDeclareItem);
        }
        if (publishDeclareModel == null || publishDeclareModel.getData() == null || publishDeclareItem.getSelectedIndex() > 0 || TextUtils.isEmpty(publishDeclareModel.getDeclareTip())) {
            return "";
        }
        return publishDeclareModel.getDeclareTip();
    }

    public final boolean MV(String str) {
        String strConcat = "DoubleManualFinishPublish ".concat(str);
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJI(c0ghi, strConcat);
        Throwable th = new Throwable();
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, strConcat);
        if (SettingsManager.getInstance().getBooleanValue("is_block_double_manual_finish_publish", true)) {
            C1G59.LJI(c0ghi, "BlockDoubleManualFinishPublish");
            return true;
        }
        return false;
    }

    @Override // X.C0TIG
    public final void fp(List<TextExtraStruct> list) {
        if (list == null) {
            return;
        }
        boolean z = true;
        if (this.p2 && this.n.LIZ() != 1) {
            z = false;
        }
        IHashTagService iHashTagService = C2317371Fga.LJIIIZ;
        Iterator<TextExtraStruct> it = list.iterator();
        while (it.hasNext()) {
            iHashTagService.LIZ(it.next().getHashTagName(), z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.n.LIZJ(bundle);
        this.W.LJII(bundle);
        bundle.putBoolean("contentModified", this.G);
        bundle.putString("publish_id", this.u1);
        bundle.putString("publish_action_trace_id", this.v1);
    }

    public static String xV(String str) throws NumberFormatException {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String[] strArrSplit = str.split(";");
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArrSplit) {
                int i = Integer.parseInt(str3);
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            str2 = "";
                        } else {
                            str2 = "duoshan";
                        }
                    } else {
                        str2 = "toutiao";
                    }
                } else {
                    str2 = "huoshan";
                }
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            String string = sb.toString();
            if (string.endsWith(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                return string.substring(0, string.length() - 1);
            }
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid12", "con1sypla20", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final void AV(final Bundle bundle) {
        VV("draftPrePublish");
        if (EV()) {
            C1301720jrz.LIZJ(new ARunnableS155S0200000_18(this, bundle, 1));
            return;
        }
        this.b4 = true;
        C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft");
        final Context context = getContext();
        if (context == null) {
            return;
        }
        if (C416000GCt.LIZ()) {
            DraftFuncKt.LIZ(this.F, DraftSaveFrom.PRE_PUBLISH, null, true, new Function1() { // from class: X.0TH4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C0TH7 c0th7 = this.a;
                    Bundle bundle2 = bundle;
                    Context context2 = context;
                    AwemeDraft awemeDraft = (AwemeDraft) obj;
                    c0th7.getClass();
                    C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft success");
                    PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle2);
                    VideoPublishEditModel videoPublishEditModelLIZLLL = PublishExtKt.LIZLLL(awemeDraft, c0th7.F, "VideoPublishFragment");
                    c0th7.F = videoPublishEditModelLIZLLL;
                    if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(c0th7.F, false)) {
                        videoPublishEditModelLIZLLL = C428310Gk6.LIZ(c0th7.F);
                        C2268221DjV.LIZ().LJIIZILJ().LJJJJI(context2, videoPublishEditModelLIZLLL);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reAssign mModel 2 >>> onDraftSaveSuccess >>> mModel = ");
                    sb.append(c0th7.F);
                    c0th7.log(StringBuilderCache.release(sb));
                    c0th7.oW();
                    publishModelLIZIZ.setEditModel(videoPublishEditModelLIZLLL);
                    publishModelLIZIZ.setDraft(awemeDraft);
                    PublishScheduler.prestartOnePublsihTask(PreStartPublishServiceFrom.PUBLISH_PAGE, publishModelLIZIZ, "publishPage");
                    C1301720jrz.LIZ(new ARunnableS354S0100000_18(c0th7, 8));
                    c0th7.b4 = false;
                    c0th7.P3.onNext(Boolean.valueOf(c0th7.b4));
                    c0th7.V2.LJ(Long.valueOf(System.currentTimeMillis()));
                    return null;
                }
            }, new AObjectS309S0100000_18(this, 33), new AObjectS309S0100000_18(this, 3));
            return;
        }
        final AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(this.F, "to_publish");
        PublishExtKt.LJIIIZ(awemeDraftLIZIZ, this.F);
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.LJIL(false, new C426320Ggt<>(DraftSaveFrom.PRE_PUBLISH, awemeDraftLIZIZ, this.F, null), null, new IDraftSaveCallback() { // from class: X.0TH5
            @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
            public final void onDraftSaveSuccess() {
                C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft success");
                PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle);
                C0TH7 c0th7 = this.LIZJ;
                c0th7.F = PublishExtKt.LIZLLL(awemeDraftLIZIZ, c0th7.F, "VideoPublishFragment");
                VideoPublishEditModel videoPublishEditModelLIZ = this.LIZJ.F;
                if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(this.LIZJ.F, false)) {
                    videoPublishEditModelLIZ = C428310Gk6.LIZ(this.LIZJ.F);
                    C2268221DjV.LIZ().LJIIZILJ().LJJJJI(this.LIZJ.getContext(), videoPublishEditModelLIZ);
                }
                C0TH7 c0th72 = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reAssign mModel 2 >>> onDraftSaveSuccess >>> mModel = ");
                sb.append(this.LIZJ.F);
                c0th72.log(StringBuilderCache.release(sb));
                this.LIZJ.oW();
                publishModelLIZIZ.setEditModel(videoPublishEditModelLIZ);
                publishModelLIZIZ.setDraft(awemeDraftLIZIZ);
                PublishScheduler.prestartOnePublsihTask(PreStartPublishServiceFrom.PUBLISH_PAGE, publishModelLIZIZ, "publishPage");
                C0TH7 c0th73 = this.LIZJ;
                c0th73.getClass();
                C1301720jrz.LIZ(new ARunnableS354S0100000_18(c0th73, 8));
                this.LIZJ.b4 = false;
                C0TH7 c0th74 = this.LIZJ;
                c0th74.P3.onNext(Boolean.valueOf(c0th74.b4));
                this.LIZJ.V2.LJ(Long.valueOf(System.currentTimeMillis()));
            }

            @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
            public final void onDraftSaveFailed(String str) {
                C0TH7 c0th7 = this.LIZJ;
                c0th7.getClass();
                C1301720jrz.LIZ(new ARunnableS354S0100000_18(c0th7, 8));
                C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft failed");
                this.LIZJ.b4 = false;
                C0TH7 c0th72 = this.LIZJ;
                c0th72.P3.onNext(Boolean.valueOf(c0th72.b4));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final void addTopicToPublish(List<TopicData> list) {
        if (list == null) {
            return;
        }
        for (TopicData topicData : list) {
            if (HashTagCountLimitLevelExperiment.LIZJ()) {
                return;
            }
            if (!C0TYL.LIZIZ(topicData.getName(), this.q.LIZIZ.getText().toString(), this.q.LIZIZ.getExternalHashTagList())) {
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = topicData.getName();
                this.q.LIZIZ(aVChallenge);
            }
        }
    }

    public final void cW(Chapter chapter) {
        CommonItemView commonItemView = this.g;
        if (commonItemView == null) {
            return;
        }
        if (ChapterModelExtKt.LIZ(chapter)) {
            commonItemView.setLeftText(getContext().getString(R.string.__res_0x7f118ca1));
            commonItemView.setRightText("");
        } else {
            commonItemView.setLeftText(getContext().getString(R.string.__res_0x7f118ca3));
            commonItemView.setRightText(getContext().getString(R.string.__res_0x7f118ca6, Integer.valueOf(chapter.getChapterDetails().size())));
        }
    }

    public final void gW(Boolean bool) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (PublishSelectedCoverOptExperiment.LIZJ() && !this.F.isImageEditMode()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.djj);
            this.B.LJIILL(C0TEI.LIZJ(bool.booleanValue()));
            if (!PublishVideoTitleExperiment.INSTANCE.isOpen()) {
                int iLIZLLL = (int) (C0TEI.LIZLLL(bool.booleanValue()) + com.bytedance.common.utility.UIUtils.dip2Px(getContext(), 16.0f));
                ViewGroup.LayoutParams layoutParams = this.B.r.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.rightMargin = iLIZLLL;
                }
            }
            if (bool.booleanValue()) {
                C0TEI.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
            } else {
                C0TEI.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
            }
        }
    }

    @Subscribe(priority = 100)
    public void onAvatarUploadComplete(C748490THo c748490THo) throws JSONException {
        EventBus.getDefault().cancelEventDelivery(c748490THo);
        InterfaceC679930Qey interfaceC679930Qey = this.M;
        if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
            try {
                this.M.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid12", "disupavdi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (c748490THo.LIZ) {
            VideoPublishEditModelExt.LJJLI(this.F, c748490THo.LIZIZ);
            aW();
        } else if (TextUtils.isEmpty(c748490THo.LIZJ)) {
            CreativeStyleToastFactory.LIZJ(getActivity(), getString(R.string.__res_0x7f110830));
        } else {
            CreativeStyleToastFactory.LIZJ(getActivity(), c748490THo.LIZJ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_publish_first_frame", "VideoPublishFragment#onActivityCreatedStart");
        this.P = System.currentTimeMillis();
        boolean z = false;
        this.P0 = false;
        C428370GkC.LIZIZ(this);
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishDurationMonitor VideoPublishFragment onActivityCreated");
        if (C019Q.LIZ()) {
            getActivity().findViewById(R.id._4h__res_0x7f0ac5f8);
            C019Q.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoPublish tryPrePublishPredict canUsePitaya: ");
        sb.append(uV());
        PublishPitayaHelper.LIZ(StringBuilderCache.release(sb));
        if (EditPagePrePublishController.LJ()) {
            PublishPitayaHelper.LIZ("InEditPagePrePublish,do not predit");
        } else if (uV()) {
            PublishPitayaHelper.LIZIZ(new C0TEQ(this.F).LIZ(), "video_publish", new AObjectS309S0100000_18(this, 6));
        }
        if (bundle == null) {
            int iVideoWidth = this.F.videoWidth();
            int iVideoHeight = this.F.videoHeight();
            float fLJIIIIZZ = C704590Rde.LJIIIIZZ();
            if (SettingsManager.getInstance().getIntValue("use_synthetic_hardcode", 0) == 1) {
                z = true;
            }
            CreativeMonitorExperiment.LJIIJ("aweme_video_record_info", new AObjectS309S0100000_18(new C751140TRt(fLJIIIIZZ, iVideoWidth, iVideoHeight, z), 38));
        }
        aVPerformance.step("av_video_publish_first_frame", "VideoPublishFragment#onActivityCreatedEnd");
    }

    @Override // X.C16YZ
    public final void setCommerceModel(CommerceModel commerceModel) {
        VideoPublishEditModel videoPublishEditModel = this.F;
        if (videoPublishEditModel != null) {
            videoPublishEditModel.setCommerceModel(commerceModel);
            C0TKI.LIZIZ(this.F, AnchorStage.ON_PUBLISH, "mixCommerce", null);
            IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
            String creationId = this.F.getEditContextModel().getCreationId();
            String enterFrom = this.F.getEditReportModel().getEnterFrom();
            String shootWay = this.F.getEditReportModel().getShootWay();
            CommerceModel commerceModel2 = this.F.getCommerceModel();
            VideoPublishEditModel videoPublishEditModel2 = this.F;
            iAVPublishServicePublishService.anchorMonitoringMob(creationId, enterFrom, shootWay, commerceModel2, videoPublishEditModel2.microAppModel, videoPublishEditModel2.getPOIModel(), this.F.getEditReportModel().getNonCommerceAnchor(), "change_anchor_video");
            Anchor anchor = this.F.getCommerceModel().getAnchor();
            if (anchor != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PublishOpt VideoPublishFragment setPublishData commerceModel = ");
                sb.append(anchor);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            }
            if (this.q != null && HotSpotLabelAb.LIZ()) {
                this.q.LJIILIIL(commerceModel.getRelatedHotSentence(), commerceModel.getSentenceId());
            }
        }
    }

    public final Bundle zV(boolean z) {
        AVRecommendHashTagResponse aVRecommendHashTagResponseQh;
        boolean z2 = false;
        this.F.getPublishModel().setSaveModel(C749400TLb.LIZ(this.F.getPublishModel().getSaveModel(), 0, z));
        if (this.F.getPublishModel().getSaveModel() != null) {
            this.F.getPublishModel().getSaveModel().setSaveToAlbum(C0TCX.LIZIZ(getContext(), this.F));
            this.F.getPublishModel().getSaveModel().setSaveLocal(C0TCX.LIZIZ(getContext(), this.F));
        }
        C702490RaG.LIZJ(C701730RXs.LIZJ(this.F), new C0TL4(this.F), Scene.PUBLISH, Scene.SEND_REQUEST);
        this.F.userClickPublishTime = this.R;
        if (!z && C2268221DjV.LIZ().LJIIZILJ().LJJJJ(this.F, false)) {
            C2268221DjV.LIZ().LJIIZILJ().LJJJJI(getContext(), this.F);
        }
        if (C2317371Fga.LIZLLL != null && getActivity() != null) {
            aVRecommendHashTagResponseQh = C2317371Fga.LIZLLL.LIZ(this).Qh();
        } else {
            aVRecommendHashTagResponseQh = null;
        }
        InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(this.F);
        interfaceC746200T8tLIZ.LIZJ(this.f2282Y, this.f2281X, this.p1, false, false);
        MicroAppModel microAppModel = this.Z;
        int i = this.H0;
        VideoPublishEditModel videoPublishEditModel = this.F;
        interfaceC746200T8tLIZ.LIZLLL(microAppModel, i, videoPublishEditModel.miniAppShareBgm, videoPublishEditModel.miniAppShareBgmStatusCode, videoPublishEditModel.getEditGameModel());
        interfaceC746200T8tLIZ.LIZIZ("publish_directly_finish", this.F.isFromCreatorWeekly);
        if (this.F.getPrivateType() == 1) {
            z2 = true;
        }
        interfaceC746200T8tLIZ.LIZIZ("extra_privateType", z2);
        interfaceC746200T8tLIZ.LIZ(aVRecommendHashTagResponseQh);
        return interfaceC746200T8tLIZ.build();
    }

    public final void mW(final boolean z) {
        PublishTask prestartPublishTask;
        AwemeDraft draft;
        String creationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStartPrePublish isActivityCreated：");
        sb.append(z);
        VV(StringBuilderCache.release(sb));
        PublishTask prestartPublishTask2 = PublishScheduler.getPrestartPublishTask();
        if (prestartPublishTask2 != null) {
            VideoPublishEditModel videoPublishEditModel = this.F;
            if (videoPublishEditModel != null) {
                creationId = videoPublishEditModel.getEditContextModel().getCreationId();
            } else {
                creationId = null;
            }
            boolean zEquals = TextUtils.equals(prestartPublishTask2.a.getCreationId(), creationId);
            if ((prestartPublishTask2.a.isEditPrePublish() && prestartPublishTask2.a.getDraft() == null) || !zEquals) {
                PublishScheduler.cancelPrePublish();
            }
        }
        if (EditPagePrePublishController.LJ()) {
            EditPagePrePublishController.LJI("InEditPagePrePublish");
            PublishPitayaHelper.LIZ("InEditPagePrePublish");
            this.x2.LIZ(this.F);
            if (!VideoPublishEditModelExtKt.LJLIL(this.F) && (prestartPublishTask = PublishScheduler.getPrestartPublishTask()) != null && (draft = prestartPublishTask.a.getDraft()) != null) {
                this.F = PublishExtKt.LIZLLL(draft, this.F, "VideoPublishFragment");
            }
            JV(this.v2, true);
            this.W.LJFF();
            return;
        }
        if (this.x1 == -1) {
            this.x1 = C749200TKh.LIZ(getContext(), this.F);
        }
        boolean zLJFF = EditPagePrePublishController.LJFF();
        boolean zLIZ = C3154014b.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("prePublishPeriodEnable: ");
        sb2.append(zLJFF);
        sb2.append(" pitayaPrePublishEnable: ");
        sb2.append(zLIZ);
        VV(StringBuilderCache.release(sb2));
        if (zLIZ) {
            zLJFF = true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("realTryStartPrePublish isActivityCreated: ");
        sb3.append(z);
        sb3.append(" publishType: ");
        sb3.append(this.x1);
        sb3.append(" canStart: ");
        sb3.append(zLJFF);
        VV(StringBuilderCache.release(sb3));
        if (this.x1 != 0 && zLJFF) {
            VV("canStartPrePublish");
            this.x2.LIZ(this.F);
            Intent intent = new Intent();
            final Bundle bundleZV = zV(true);
            bundleZV.putInt("pre_publish_type", this.x1);
            intent.putExtra("publish_bundle", bundleZV);
            this.u1 = "";
            int publishTaskListSize = PublishScheduler.getPublishTaskListSize();
            boolean zLIZLLL = AutoRetryController.LIZLLL();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("taskSize: ");
            sb4.append(publishTaskListSize);
            sb4.append(" hasWaitRetry: ");
            sb4.append(zLIZLLL);
            VV(StringBuilderCache.release(sb4));
            if (publishTaskListSize == 0 && !zLIZLLL) {
                if (z) {
                    PublishPitayaHelper.LIZ("realTryStartPrePublish ActivityCreated");
                    if (uV()) {
                        PublishPitayaHelper.LIZ("realTryStartPrePublish canUsePitaya");
                        this.k4.add(this.V3.observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0TH6
                            @Override // io.reactivex.functions.Consumer
                            public final void accept(Object obj) {
                                C0TH7 c0th7 = this.a;
                                Bundle bundle = bundleZV;
                                boolean z2 = z;
                                Boolean bool = (Boolean) obj;
                                c0th7.getClass();
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("videoPublish page pitaya judge:  ");
                                sb5.append(bool);
                                PublishPitayaHelper.LIZ(StringBuilderCache.release(sb5));
                                if (bool.booleanValue()) {
                                    c0th7.AV(bundle);
                                } else {
                                    c0th7.JV(c0th7.v2, z2);
                                }
                                bool.booleanValue();
                            }
                        }, new AConsumerS181S0000000_18(0)));
                        return;
                    } else {
                        AV(bundleZV);
                        return;
                    }
                }
                return;
            }
            VV("start pre publish failed, already has task");
            JV(this.v2, z);
            this.W.LJFF();
            return;
        }
        VV("start pre publish failed");
        JV(this.v2, z);
    }

    public final boolean pW(VideoPublishEditModel videoPublishEditModel, String str) {
        C2268221DjV.LIZ().LJJIIZ();
        boolean zLJIILLIIL = DraftServiceOld.LIZ.LJIILLIIL(videoPublishEditModel);
        if (zLJIILLIIL) {
            IExternalService.Companion.getOrDefault().draftService().consumeReShootGuideIfAny(str);
        }
        return zLJIILLIIL;
    }

    public final void JV(final Bundle bundle, final boolean z) {
        if (CreativeLoginDSLKt.LJIIIIZZ()) {
            return;
        }
        int i = this.x1;
        if (i != 1 && i != 2) {
            this.f2280O.postDelayed(new Runnable() { // from class: X.0THQ
                @Override // java.lang.Runnable
                public final void run() {
                    C0TH7 c0th7 = this.a;
                    c0th7.ZV(bundle, z);
                    c0th7.W.LJFF();
                }
            }, 300L);
        } else {
            ZV(bundle, z);
        }
        for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, stackTraceElement.toString());
        }
    }

    public final void jW(View view, View.OnTouchListener onTouchListener) {
        if ((view instanceof ExpandableLinearLayout) || view.getId() == R.id.kik) {
            return;
        }
        if (!(view instanceof EditText)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, onTouchListener);
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i < viewGroup.getChildCount()) {
                    jW(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), onTouchListener);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void lW(DraftSaveFrom draftSaveFrom, boolean z) {
        VideoPublishEditModel videoPublishEditModel;
        if (draftSaveFrom == DraftSaveFrom.PUBLISH_ELIGIBLE_CHECK) {
            Application application = C2317371Fga.LIZ;
            CreativeStyleToastFactory.LIZJ(application, application.getString(R.string.__res_0x7f110de7));
        } else {
            if (!z) {
                return;
            }
            if (this.p1 && (videoPublishEditModel = this.F) != null && videoPublishEditModel.publishFromLiveScreenCapture()) {
                return;
            }
            Application application2 = C2317371Fga.LIZ;
            CreativeStyleToastFactory.LIZJ(application2, application2.getString(R.string.__res_0x7f117741));
        }
    }

    public final void KV(String str, boolean z) {
        this.N.incrementAndGet();
        if (this.L == null && getActivity() != null && !getActivity().isFinishing()) {
            if (!z) {
                this.L = BlankNoFocusNoTouchDialog.show(getActivity());
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoPublish prepareEffectPlatformImpl:");
                sb.append(this.L);
                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                return;
            }
            this.L = BlankDialog.show(getActivity());
            this.f2280O.postDelayed(new ARunnableS43S1100000_16(this, str, 0), 500L);
        }
    }

    public final void SV(int i, Intent intent) throws JSONException {
        String recommendCoverTimestamp;
        JSONObject jSONObject;
        if (this.y1) {
            mW(false);
        }
        if (i == -1 && intent != null && intent.getSerializableExtra("KEY_VIDEO_COVER_CHOOSE_RESULT") != null) {
            if (this.F.getNleCoverEditDraftModel().getNewCoverMobParams() != null) {
                recommendCoverTimestamp = this.F.getNleCoverEditDraftModel().getNewCoverMobParams().getRecommendCoverTimestamp();
            } else {
                recommendCoverTimestamp = "";
            }
            EditPermissionModel editPermissionModel = this.F.getEditPermissionModel();
            EditShareModel shareModel = this.F.getShareModel();
            ArrayList<ImportVideoInfo> arrayList = this.F.importInfoList;
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) intent.getSerializableExtra("KEY_VIDEO_COVER_CHOOSE_RESULT");
            this.F = videoPublishEditModel;
            videoPublishEditModel.setEditPermissionModel(editPermissionModel, AwemePermissionModifierTag.OLD_BACK_FROM_CHOOSE_COVER_FOR_PASS);
            this.F.setShareModel(shareModel);
            VideoPublishEditModel videoPublishEditModel2 = this.F;
            videoPublishEditModel2.importInfoList = arrayList;
            PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager = this.P2;
            if (publishAdvancedSettingsPanelManager != null) {
                publishAdvancedSettingsPanelManager.LJ(videoPublishEditModel2);
            }
            NewCoverMobParams newCoverMobParams = this.F.getNleCoverEditDraftModel().getNewCoverMobParams();
            if (newCoverMobParams != null) {
                newCoverMobParams.setRecommendCoverTimestamp(recommendCoverTimestamp);
                try {
                    String coverToolsInfo = this.F.getPublishModel().getCoverToolsInfo();
                    if (TextUtils.isEmpty(coverToolsInfo)) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(coverToolsInfo);
                    }
                    if (!TextUtils.isEmpty(newCoverMobParams.getRecommendCoverTimestamp())) {
                        jSONObject.put("recommend_timestamp", newCoverMobParams.getRecommendCoverTimestamp());
                    }
                    if (newCoverMobParams.getRecommendCoverIndex() != null && newCoverMobParams.getRecommendCoverIndex().intValue() >= 0) {
                        jSONObject.put("recommend_index", newCoverMobParams.getRecommendCoverIndex());
                    }
                    if (!TextUtils.isEmpty(newCoverMobParams.getCoverTimestamp())) {
                        jSONObject.put("cover_timestamp", newCoverMobParams.getCoverTimestamp());
                    }
                    if (!TextUtils.isEmpty(this.F.getNleCoverEditDraftModel().getVideoCoverSource())) {
                        jSONObject.put("video_cover_source", this.F.getNleCoverEditDraftModel().getVideoCoverSource());
                    } else {
                        jSONObject.put("video_cover_source", "pic_adjust");
                    }
                    this.F.getPublishModel().setCoverToolsInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid12", "obacfchocov", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            hW();
            oW();
        }
    }

    public final void TV(int i, Intent intent) throws JSONException {
        VideoPublishEditModel videoPublishEditModel;
        String recommendCoverTimestamp;
        JSONObject jSONObject;
        boolean z;
        if (i == -1 && intent != null && (intent.getSerializableExtra("intent_publish_edit_model") instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) intent.getSerializableExtra("intent_publish_edit_model")) != null) {
            EditPermissionModel editPermissionModel = this.F.getEditPermissionModel();
            EditShareModel shareModel = this.F.getShareModel();
            VideoPublishEditModel videoPublishEditModel2 = this.F;
            ArrayList<ImportVideoInfo> arrayList = videoPublishEditModel2.importInfoList;
            if (videoPublishEditModel2.getNleCoverEditDraftModel().getNewCoverMobParams() != null) {
                recommendCoverTimestamp = this.F.getNleCoverEditDraftModel().getNewCoverMobParams().getRecommendCoverTimestamp();
            } else {
                recommendCoverTimestamp = "";
            }
            this.F = videoPublishEditModel;
            NewCoverMobParams newCoverMobParams = videoPublishEditModel.getNleCoverEditDraftModel().getNewCoverMobParams();
            if (newCoverMobParams != null) {
                newCoverMobParams.setRecommendCoverTimestamp(recommendCoverTimestamp);
                try {
                    String coverToolsInfo = this.F.getPublishModel().getCoverToolsInfo();
                    if (TextUtils.isEmpty(coverToolsInfo)) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(coverToolsInfo);
                    }
                    if (jSONObject.optInt("cover_width") > jSONObject.optInt("cover_height")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gW(Boolean.valueOf(z));
                    if (!TextUtils.isEmpty(newCoverMobParams.getRecommendCoverTimestamp())) {
                        jSONObject.put("recommend_timestamp", newCoverMobParams.getRecommendCoverTimestamp());
                    }
                    if (newCoverMobParams.getRecommendCoverIndex() != null && newCoverMobParams.getRecommendCoverIndex().intValue() >= 0) {
                        jSONObject.put("recommend_index", newCoverMobParams.getRecommendCoverIndex());
                    }
                    if (!TextUtils.isEmpty(newCoverMobParams.getCoverTimestamp())) {
                        jSONObject.put("cover_timestamp", newCoverMobParams.getCoverTimestamp());
                    }
                    if (!TextUtils.isEmpty(this.F.getNleCoverEditDraftModel().getVideoCoverSource())) {
                        jSONObject.put("video_cover_source", this.F.getNleCoverEditDraftModel().getVideoCoverSource());
                    } else {
                        jSONObject.put("video_cover_source", "pic_adjust");
                    }
                    this.F.getPublishModel().setCoverToolsInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid12", "obacfnechocov", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            this.F.setEditPermissionModel(editPermissionModel, AwemePermissionModifierTag.OLD_BACK_FROM_NEW_CHOOSE_COVER_FOR_PASS);
            this.F.setShareModel(shareModel);
            VideoPublishEditModel videoPublishEditModel3 = this.F;
            videoPublishEditModel3.importInfoList = arrayList;
            PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager = this.P2;
            if (publishAdvancedSettingsPanelManager != null) {
                publishAdvancedSettingsPanelManager.LJ(videoPublishEditModel3);
            }
            if (this.F.getPublishModel().isCoverImageEdited()) {
                this.w.setText(getString(R.string.__res_0x7f11b922));
            }
            hW();
            oW();
        }
    }

    public final void ZV(Bundle bundle, boolean z) {
        PublishComposerBizData publishComposerBizData;
        int publishChannel;
        if (z) {
            Boolean bool = Boolean.FALSE;
            List<InteractStickerStruct> listLJIILJJIL = C0TMS.LJIILJJIL(this.F.getMainBusinessData(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (listLJIILJJIL != null) {
                Iterator<InteractStickerStruct> it = listLJIILJJIL.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next().getType() == 11) {
                        bool = Boolean.TRUE;
                        break;
                    }
                }
            }
            if (this.F.getCreation() != null) {
                publishComposerBizData = IAVPublishExtensionKt.toPublishComposerBizData(this.F.getCreation());
            } else {
                publishComposerBizData = null;
            }
            PublishExtensionManager publishExtensionManager = this.W;
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.S, R.id.h4w);
            PublishOutput publishOutputLIZ = C0TES.LIZ(this.F);
            VideoPublishEditModel videoPublishEditModel = this.F;
            String str = videoPublishEditModel.poiData;
            DefaultSelectStickerPoi defaultSelectStickerPoi = videoPublishEditModel.defaultSelectStickerPoi;
            POIModel pOIModel = videoPublishEditModel.getPOIModel();
            VideoPublishEditModel videoPublishEditModel2 = this.F;
            MicroAppModel microAppModel = videoPublishEditModel2.microAppModel;
            ExtensionDataRepo extensionDataRepo = this.u2;
            MobParam mobParam = new MobParam("video_post_page", videoPublishEditModel2.getEditReportModel().getShootWay(), this.F.getEditContextModel().getCreationId(), VideoPublishEditModelExtKt.LJIJJ(this.F), String.valueOf(new VideoPublishChapterEditData(this.F).getVideoDurationMS()), this.F.getVideoResolution(), EditPageModelExtension.LJ(this.F), this.F.getEditReportModel().getEnterFrom());
            boolean zLJJLIL = VideoPublishEditModelExtKt.LJJLIL(this.F);
            Integer numValueOf = Integer.valueOf(this.F.getType());
            Boolean boolValueOf = Boolean.valueOf(this.F.fromDraft());
            boolean zLIZ = C017S.LIZ(this.F.getEditReportModel().getShootWay());
            VideoPublishEditModel videoPublishEditModel3 = this.F;
            if (videoPublishEditModel3.livePublishModel != null && !videoPublishEditModel3.fromDraft()) {
                publishChannel = this.F.livePublishModel.getPublishChannel();
            } else {
                publishChannel = 0;
            }
            publishExtensionManager.LIZJ(this, linearLayout, bundle, publishOutputLIZ, new ExtensionMisc(str, defaultSelectStickerPoi, pOIModel, microAppModel, this, extensionDataRepo, mobParam, zLJJLIL, numValueOf, boolValueOf, zLIZ, publishChannel, this.F.getEditReportModel().getActivityExtraJson(), false, VideoPublishEditModelExtKt.LJJJLZIJ(this.F), VideoPublishEditModelExtKt.LJIL(this.F), 0, new IExtensionEditModelDelegate() { // from class: X.0THf
                @Override // com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate
                public final BaseShortVideoContext getEditModel() {
                    return this.LIZ.F;
                }
            }, -1, false, false, "", this.F.microAppExtraInfo, bool.booleanValue(), publishComposerBizData, this), new IAVPublishExtension.Callback() { // from class: X.0TEj
                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void hideLayer() {
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onPrepared() {
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onContentModified() {
                    this.LIZ.G = true;
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void onLiveRecordChannelChange(int i) {
                    C0TH7 c0th7 = this.LIZ;
                    c0th7.getClass();
                    if (i != 0 && i != 1) {
                        if (i == 2) {
                            c0th7.f2283m.setValue(new Pair<>(new PermissionWrapper(0), new C1FTD(AwemePermissionModifierTag.OLD_VIDEO_ON_LIVE_RECORD_CHANNEL_CHANGE, C0TDB.LJIILIIL(c0th7.F).LIZ, null)));
                            c0th7.c.setAlpha(0.4f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0th7.c, null);
                            return;
                        }
                        return;
                    }
                    c0th7.c.setAlpha(1.0f);
                    PermissionSettingItem permissionSettingItem = c0th7.c;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionSettingItem, permissionSettingItem);
                }

                @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                public final void showLayer(View view) {
                    FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = this.LIZ.s.f2316t;
                    if (fakeHorizontalHashTagListModule != null) {
                        fakeHorizontalHashTagListModule.LIZJ(false);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    C0TH7 c0th7 = this.LIZ;
                    ViewGroup viewGroup = (ViewGroup) c0th7.getActivity().findViewById(android.R.id.content);
                    Context context = c0th7.getContext();
                    Intrinsics.checkNotNullParameter(context, "context");
                    final C04AA c04aa = new C04AA(context);
                    c04aa.setTargetViews(arrayList);
                    viewGroup.addView(c04aa, new FrameLayout.LayoutParams(-1, -1));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c04aa, new ACListenerS31S0200000_18(c0th7, c04aa, 5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0TEk
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            C04AA c04aa2 = c04aa;
                            if (c04aa2.getVisibility() == 0) {
                                c04aa2.invalidate();
                            }
                        }
                    });
                    ImmersionBar immersionBarWith = ImmersionBar.with(c0th7.getActivity());
                    immersionBarWith.statusBarColorInt(RedPacketUtils.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0th7.getContext(), R.color.__res_0x7f061bd2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0th7.getContext(), R.color.__res_0x7f061718)));
                    immersionBarWith.init();
                    RedPacketUtils.LIZIZ(c0th7.F);
                }
            });
        }
    }

    public final void HV(DraftSaveFrom draftSaveFrom, String str, boolean z) {
        if (z) {
            if (DraftCopyException.isDiskFull(str)) {
                CreativeStyleToastFactory.LIZJ(C2317371Fga.LIZ, getString(R.string.__res_0x7f112673));
            } else {
                CreativeStyleToastFactory.LIZJ(C2317371Fga.LIZ, getString(R.string.__res_0x7f112674));
            }
            this.L1 = false;
        }
        if (draftSaveFrom == DraftSaveFrom.PUBLISH_ELIGIBLE_CHECK) {
            IV(null, draftSaveFrom, z);
        }
    }

    public final void dW(CommonItemView commonItemView, String str, String str2) {
        PublishDeclareItem publishDeclareItem = this.F.getPublishModel().getPublishDeclareItem();
        if (publishDeclareItem == null) {
            publishDeclareItem = new PublishDeclareItem();
            this.F.getPublishModel().setPublishDeclareItem(publishDeclareItem);
        }
        if (publishDeclareItem.getText() != null && publishDeclareItem.getSelectedIndex() > 0) {
            commonItemView.setLeftText(publishDeclareItem.getText());
            commonItemView.getTvwLeft().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f061651));
            if (!TextUtils.isEmpty(str2)) {
                commonItemView.setLeftIconImageUrl(str2);
                return;
            } else {
                if (TextUtils.isEmpty(publishDeclareItem.getChooseIcon())) {
                    return;
                }
                commonItemView.setLeftIconImageUrl(publishDeclareItem.getChooseIcon());
                return;
            }
        }
        commonItemView.setLeftText(str);
        commonItemView.getTvwLeft().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0616ee));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AVPerformance.a.step("av_video_publish_first_frame", "VideoPublishFragment#onCreateViewStart");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = PublishLayoutImprove.LIZ;
        if (PublishLayoutImprove.LIZIZ && (requireActivity() instanceof C0QLV)) {
            C1G59.LIZJ(C0GHI.LIZIZ, "VideoPublishFragment onCreateView x2c inflate");
            this.S = ((C0QLV) requireActivity()).getInflater().LIZ(R.layout.__res_0x7f0d12c3);
        } else {
            C1G59.LIZJ(C0GHI.LIZIZ, "VideoPublishFragment onCreateView origin inflate");
            this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d12c3, viewGroup, false);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPublishFragment onCreateView duration:");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb));
        return this.S;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IV(com.ss.android.ugc.aweme.draft.model.AwemeDraft r10, com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TH7.IV(com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.draft.model.DraftSaveFrom, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        CoCreateModuleNew coCreateModuleNew;
        VideoPublishEditModel videoPublishEditModel;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i2 == 9) {
            this.P1 = true;
            wV();
        }
        if (i == 1) {
            this.G = true;
        }
        if (i == 2) {
            if (i2 == -1 && intent != null) {
                UV(intent.getIntExtra("extra.PERMISSION", 0), -1, 0, null);
                this.f2283m.setValue(new Pair<>(new PermissionWrapper(intent.getIntExtra("extra.PERMISSION", 0)), new C1FTD(AwemePermissionModifierTag.OLD_VIDEO_PUBLISH_FRAGMENT_CODE_PERMISSION_REQUEST, C0TDB.LJIILIIL(this.F).LIZ, null)));
                this.G = true;
            }
        } else if (i == 3) {
            if (i2 == -1) {
                this.q.LJIIJJI(intent);
                this.G = true;
            }
        } else if (i == 4) {
            SV(i2, intent);
        } else if (i == 11) {
            TV(i2, intent);
        } else if (i == 7) {
            if (intent != null) {
                int intExtra = intent.getIntExtra("key_trans_request_code", -1);
                if (intExtra == 4) {
                    SV(i2, intent);
                } else if (intExtra == 11) {
                    TV(i2, intent);
                }
            }
        } else if (i == 2333) {
            this.T1.LIZJ();
        } else if (i == 10 && i2 == -1 && C019U.LIZ() && (coCreateModuleNew = this.y2) != null) {
            coCreateModuleNew.LJFF(intent);
        }
        if (i == RequestToken.PAYMENT_SETTING_PAGE.getUniqueCode() && i2 == -1 && intent != null && intent.hasExtra("payment_setting")) {
            ChargeContentModel chargeContentModel = (ChargeContentModel) intent.getParcelableExtra("payment_setting");
            if (chargeContentModel != null && !TextUtils.isEmpty(chargeContentModel.getProductTitle())) {
                this.u2.getPayTypeVideoTypeChanged().setValue(chargeContentModel.isSubscribeContent());
            } else {
                this.u2.getPayTypeVideoTypeChanged().setValue(-1);
            }
            this.F.getPublishModel().setChargeInfo(chargeContentModel);
            if (NV()) {
                VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
                videoSyncModel.setIsOpenSync(false);
                CoCreateModuleNew coCreateModuleNew2 = this.y2;
                if (coCreateModuleNew2 != null) {
                    coCreateModuleNew2.LIZLLL();
                    if (this.F.getPublishModel().getCoCreatorModel() != null) {
                        this.F.getPublishModel().getCoCreatorModel().clear();
                    }
                }
                this.f2283m.setValue(new Pair<>(new PermissionWrapper(0), new C1FTD(AwemePermissionModifierTag.OLD_VIDEO_PUBLISH_FRAGMENT_PAYMENT_SETTING_PAGE_REQUEST, C0TDB.LJIILIIL(this.F).LIZ, null)));
                videoSyncModel.setPublic(true);
                XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
                VideoPublishEditModel videoPublishEditModel2 = this.F;
                xiguaVideoSyncHelper.getClass();
                XiguaVideoSyncHelper.LJIIJ(videoPublishEditModel2);
            } else {
                CoCreateModuleNew coCreateModuleNew3 = this.y2;
                if (coCreateModuleNew3 != null) {
                    coCreateModuleNew3.LJIIL();
                    this.y2.LJIIIIZZ();
                }
            }
            this.C1.LJ();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                CommonItemView commonItemView = this.e;
                XiguaVideoSyncHelper xiguaVideoSyncHelper2 = XiguaVideoSyncHelper.LIZ;
                VideoPublishEditModel videoPublishEditModel3 = this.F;
                xiguaVideoSyncHelper2.getClass();
                commonItemView.LJIILJJIL(R.drawable.__res_0x7f08345e, XiguaVideoSyncHelper.LIZJ(activity, videoPublishEditModel3));
            }
        }
        if (i == 12 && i2 == -1 && intent != null && intent.hasExtra("edit_model") && (videoPublishEditModel = (VideoPublishEditModel) intent.getParcelableExtra("edit_model")) != null) {
            Chapter draftChapter = videoPublishEditModel.getDraftChapter();
            cW(draftChapter);
            if (ChapterModelExtKt.LIZ(draftChapter)) {
                C746740TAv c746740TAv = new C746740TAv(PublishSettingType.CHAPTER, getContext().getString(R.string.__res_0x7f118ca1), "", R.drawable.__res_0x7f082a1e, false, new AObjectS112S0000000_18(4));
                C746760TAx c746760TAx = this.C1;
                c746760TAx.getClass();
                PublishSettingPanel publishSettingPanel = c746760TAx.LIZ;
                if (publishSettingPanel != null) {
                    publishSettingPanel.onSettingsChanged(c746740TAv);
                }
            } else {
                C746740TAv c746740TAv2 = new C746740TAv(PublishSettingType.CHAPTER, getContext().getString(R.string.__res_0x7f118ca3), getContext().getString(R.string.__res_0x7f118ca6, Integer.valueOf(draftChapter.getChapterDetails().size())), R.drawable.__res_0x7f082a1e, false, new AObjectS112S0000000_18(4));
                C746760TAx c746760TAx2 = this.C1;
                c746760TAx2.getClass();
                PublishSettingPanel publishSettingPanel2 = c746760TAx2.LIZ;
                if (publishSettingPanel2 != null) {
                    publishSettingPanel2.onSettingsChanged(c746740TAv2);
                }
            }
            this.F.setDraftChapter(draftChapter);
        }
        WV();
        SceneContextTracker.pop(zPush);
    }

    public final void UV(int i, int i2, int i3, String str) {
        if (!TextUtils.equals(str, "click_confirm") && !TextUtils.equals(str, "auto")) {
            return;
        }
        PublishMobHelper.LJIJJLI(i, this.F, "video_post_page", i2, str, i3);
    }
}
