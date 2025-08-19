package X;

import Y.AComparatorS70S0000000_17;
import Y.AObjectS287S0100000_17;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg;
import com.ss.android.ugc.aweme.property.ToolsLivePhotoName;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarManager;
import com.ss.android.ugc.aweme.toolbar.ToolbarMoreConfig;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimizeEditMaxItemCount;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.prompt.EditPromptConfigHelper;
import com.ss.android.ugc.gamora.editor.sticker.fansinteraction.util.FansInteractionMobUtil;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditSettingsList;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarApiComponent;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarCreator$buildComponentConf$componentConf$1;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarCreator$buildComponentConf$componentConf$2;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarCreator$buildComponentConf$componentConf$3;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarCreator$buildComponentConf$positionProvider$1;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ImageAdjustConfig;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.RedPacketConfig;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ShareMsgConfig;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721840SDb implements C0SE5<OptimizeEditToolbarApiComponent> {
    public static final C721840SDb LIZ = new C721840SDb();
    public static final OptimizeEditToolbarLocalPosition[] LIZIZ = {OptimizeEditToolbarLocalPosition.SETTING, OptimizeEditToolbarLocalPosition.PUBLISH_PRIVATE, OptimizeEditToolbarLocalPosition.SAVE_DRAFT, OptimizeEditToolbarLocalPosition.SAVE_LOCAL};
    public static boolean LIZJ = true;
    public static boolean LIZLLL;
    public static VideoPublishEditModel LJ;

    @Override // X.C0SE5
    public final Object LIZ(ObjectContainer objectContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        return LIZJ(parentScene, objectContainer, null, false, false, true, false, null, null, null, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C0RE3 LIZIZ(final ObjectContainer objectContainer, AbstractC2274651Dts abstractC2274651Dts, boolean z) {
        InterfaceC696430RDi c721890SDg;
        MutableLiveData mutableLiveData = new MutableLiveData();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        mutableLiveData2.setValue(bool);
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        mutableLiveData3.setValue(bool);
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        C696370RDc c696370RDc = new C696370RDc();
        ToolbarMoreConfig toolbarMoreConfig = new ToolbarMoreConfig(abstractC2274651Dts, objectContainer);
        C1353740lDt c1353740lDt = new C1353740lDt(abstractC2274651Dts, objectContainer);
        if (LIZLLL) {
            c721890SDg = new C721870SDe(objectContainer) { // from class: X.0SDi
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(objectContainer, false, null);
                    Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
                }

                @Override // X.C721870SDe, X.InterfaceC696430RDi
                public final int C4(C0RDW id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (!this.LIZ) {
                        return LIZIZ(id);
                    }
                    List listLIZ = OptimizeEditSettingsList.LIZ();
                    if (listLIZ != null && !listLIZ.isEmpty()) {
                        String confName = id.getConfName();
                        if (StringsKt__StringsKt.isBlank(confName)) {
                            return LIZIZ(id);
                        }
                        int iIndexOf = listLIZ.indexOf(confName);
                        if (iIndexOf == -1) {
                            return LIZIZ(id);
                        }
                        return iIndexOf;
                    }
                    return LIZIZ(id);
                }

                public final int LIZIZ(C0RDW c0rdw) {
                    if ((c0rdw instanceof OptimizeEditToolbarLocalPosition) && c0rdw != null) {
                        switch (C721920SDj.LIZ[((OptimizeEditToolbarLocalPosition) c0rdw).ordinal()]) {
                            case 1:
                                return 0;
                            case 2:
                                return 1;
                            case 3:
                                return 2;
                            case 4:
                                return 3;
                            case 5:
                                return 4;
                            case 6:
                                return 5;
                            case 7:
                                return 6;
                            case 8:
                                return 7;
                            default:
                                return 100;
                        }
                    }
                    return super.C4(c0rdw);
                }
            };
        } else {
            c721890SDg = new C721890SDg(objectContainer, C0RDX.LIZ(), new OptimizeEditToolbarCreator$buildComponentConf$positionProvider$1(this));
        }
        C696400RDf c696400RDf = new C696400RDf(C01BJ.LIZ());
        C0RDV c0rdv = new C0RDV();
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(abstractC2274651Dts, 1164);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object objLJII = objectContainer.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        FragmentActivity fragmentActivity = (FragmentActivity) objLJII;
        C2274461DtZ.LIZ(fragmentActivity, new ALambdaS541S0200000_16(objectRef, (Ref.ObjectRef<C1180380giH>) fragmentActivity, (FragmentActivity) 124));
        AbstractC673860QOn abstractC673860QOn = (AbstractC673860QOn) objectRef.element;
        if (abstractC673860QOn != null) {
            C673850QOm c673850QOmLJ = abstractC673860QOn.LJ();
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d02b8, ToolbarOptimizeEditMaxItemCount.LIZ() + 2);
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d034d, 1);
            c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
        }
        long jLIZ = C01BK.LIZ();
        OptimizeEditToolbarCreator$buildComponentConf$componentConf$1 optimizeEditToolbarCreator$buildComponentConf$componentConf$1 = new OptimizeEditToolbarCreator$buildComponentConf$componentConf$1(this);
        OptimizeEditToolbarCreator$buildComponentConf$componentConf$2 optimizeEditToolbarCreator$buildComponentConf$componentConf$2 = new OptimizeEditToolbarCreator$buildComponentConf$componentConf$2(this);
        OptimizeEditToolbarCreator$buildComponentConf$componentConf$3 optimizeEditToolbarCreator$buildComponentConf$componentConf$3 = new OptimizeEditToolbarCreator$buildComponentConf$componentConf$3(this);
        T t2 = objectRef.element;
        Intrinsics.checkNotNull(t2);
        final C0RE3 c0re3 = new C0RE3(mutableLiveData, mutableLiveData2, mutableLiveData3, mutableLiveData4, mutableLiveData5, c0rdv, toolbarMoreConfig, c1353740lDt, c721890SDg, c696400RDf, jLIZ, optimizeEditToolbarCreator$buildComponentConf$componentConf$1, optimizeEditToolbarCreator$buildComponentConf$componentConf$2, optimizeEditToolbarCreator$buildComponentConf$componentConf$3, mutableLiveData6, aLambdaS847S0100000_16, (AbstractC673860QOn) t2, z, null, 1835008);
        ToolbarManager toolbarManager = new ToolbarManager(c0re3);
        C721850SDc c721850SDc = new C721850SDc(objectContainer);
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.RED_PACKET;
        Object objLJII2 = c721850SDc.LIZ.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        Object objLJII3 = c721850SDc.LIZ.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "get(...)");
        c721850SDc.LIZ(new C0T3R((FragmentActivity) objLJII2, null, (VideoPublishEditModel) objLJII3), optimizeEditToolbarLocalPosition);
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition2 = OptimizeEditToolbarLocalPosition.CUSTOM_STICKER;
        Object objLJII4 = c721850SDc.LIZ.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "get(...)");
        final FragmentActivity fragmentActivity2 = (FragmentActivity) objLJII4;
        Object objLJII5 = c721850SDc.LIZ.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII5, "get(...)");
        final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) objLJII5;
        c721850SDc.LIZ(new InterfaceC729590Scs(fragmentActivity2, videoPublishEditModel, c0re3) { // from class: X.0T3Q
            public final FragmentActivity LIZ;
            public final Map<Integer, View> LIZIZ;
            public final VideoPublishEditModel LIZJ;
            public final C0RE3 LIZLLL;
            public InterfaceC1386040m3z LJ;
            public View LJFF;

            @Override // X.InterfaceC729590Scs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC729590Scs
            public final EditPromptConfigHelper.EditPromptConfig getConfig() {
                return EditPromptConfigHelper.EditPromptConfig.CUSTOM_STICKER;
            }

            @Override // X.InterfaceC729590Scs
            public final boolean shouldShow() {
                return !C2268221DjV.LIZ().getAccountService().isChildrenMode();
            }

            @Override // X.InterfaceC729590Scs
            public final void hide() {
                InterfaceC1386040m3z interfaceC1386040m3z = this.LJ;
                if (interfaceC1386040m3z != null) {
                    InterfaceC1386040m3z interfaceC1386040m3z2 = null;
                    if (interfaceC1386040m3z.isShowing()) {
                        InterfaceC1386040m3z interfaceC1386040m3z3 = this.LJ;
                        if (interfaceC1386040m3z3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
                        } else {
                            interfaceC1386040m3z2 = interfaceC1386040m3z3;
                        }
                        interfaceC1386040m3z2.dismiss();
                    }
                }
            }

            @Override // X.InterfaceC729590Scs
            public final void LIZ(View view, Function0<Unit> onShow) {
                int i;
                MutableLiveData<Boolean> mutableLiveData7;
                View view2;
                Intrinsics.checkNotNullParameter(onShow, "onShow");
                Map<Integer, View> map = this.LIZIZ;
                if (map != null && (view2 = map.get(Integer.valueOf(EditPromptConfigHelper.EditPromptConfig.CUSTOM_STICKER.getAnchor()))) != null) {
                    view = view2;
                } else if (view == null) {
                    return;
                }
                InterfaceC1386040m3z interfaceC1386040m3z = null;
                View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d0f48, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                this.LJFF = viewInflate;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ek_res_0x7f0ab8c1);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                C0RE3 c0re32 = this.LIZLLL;
                if (c0re32 != null && (mutableLiveData7 = c0re32.LIZJ) != null && Intrinsics.areEqual(mutableLiveData7.getValue(), Boolean.TRUE)) {
                    View view3 = this.LJFF;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                        view3 = null;
                    }
                    view3.setVisibility(4);
                }
                FragmentActivity fragmentActivity3 = this.LIZ;
                C1386130m48 c1386130m48 = new C1386130m48();
                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                c1386110m46.LIZLLL = false;
                c1386110m46.LJJII = true;
                View view4 = this.LJFF;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    view4 = null;
                }
                c1386130m48.LIZLLL(view4);
                C1386110m46 c1386110m462 = c1386130m48.LIZ;
                c1386110m462.LIZIZ = 4500L;
                c1386110m462.LJ = true;
                this.LJ = CreativeStylePopoverFactory.LIZ(fragmentActivity3, 1004, c1386130m48);
                Intrinsics.checkNotNullParameter(this.LIZJ, "<this>");
                InterfaceC1386040m3z interfaceC1386040m3z2 = this.LJ;
                if (interfaceC1386040m3z2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
                } else {
                    interfaceC1386040m3z = interfaceC1386040m3z2;
                }
                if (C0RKJ.LIZ(this.LIZ)) {
                    i = 5;
                } else {
                    i = 3;
                }
                interfaceC1386040m3z.LJIILIIL(view, i, true);
                VideoEditPageMobHelper.LJJLIIIJILLIZJL(this.LIZJ, "custom_sticker");
                onShow.invoke();
            }

            {
                Intrinsics.checkNotNullParameter(fragmentActivity2, "activity");
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "editModel");
                this.LIZ = fragmentActivity2;
                this.LIZIZ = null;
                this.LIZJ = videoPublishEditModel;
                this.LIZLLL = c0re3;
            }
        }, optimizeEditToolbarLocalPosition2);
        ArrayList arrayList = (ArrayList) c721850SDc.LIZIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS70S0000000_17(35));
        }
        C729570Scq c729570Scq = new C729570Scq(c721850SDc.LIZIZ, c721850SDc.LIZJ, objectContainer, c0re3);
        c0rdv.LIZ = toolbarManager;
        c0rdv.LIZIZ = c729570Scq;
        c0rdv.LIZJ = c696370RDc;
        return c0re3;
    }

    public final OptimizeEditToolbarApiComponent LIZJ(final AbstractC2274651Dts parentScene, final ObjectContainer objectContainer, InterfaceC716890RxU interfaceC716890RxU, boolean z, boolean z2, boolean z3, boolean z4, List list, List list2, Boolean bool, boolean z5, int i) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        LIZJ = zBooleanValue;
        LIZLLL = z5;
        VideoPublishEditModel videoPublishEditModel = null;
        Object objLJII = objectContainer.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        LJ = (VideoPublishEditModel) objLJII;
        if (z5) {
            LIZJ = false;
        }
        C0RE3 c0re3LIZIZ = LIZIZ(objectContainer, parentScene, z4);
        AVPerformance.a.step("av_video_edit_first_frame", "createToolbarComponentEnd");
        InterfaceC1394960mIN interfaceC1394960mIN = c0re3LIZIZ.LJFF.LIZ;
        Intrinsics.checkNotNull(interfaceC1394960mIN);
        C0RDS c0rds = new C0RDS();
        if (!z2) {
            if (z) {
                c0rds.LIZJ(new AbsToolbarItemConfiguration(parentScene, objectContainer) { // from class: X.0SuQ
                    public static final /* synthetic */ KProperty<Object>[] q;

                    /* renamed from: m, reason: collision with root package name */
                    public final LifecycleOwner f2254m;
                    public final ObjectContainer n;
                    public final C680150QfK o;
                    public final Lazy p;

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIIL() {
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIIZI() {
                        return R.string.__res_0x7f1107b3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIJIIJI() {
                        return R.drawable.__res_0x7f083262;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJJ() {
                        return R.string.__res_0x7f1107b3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final C0RDW LJJIJIL() {
                        return OptimizeEditToolbarLocalPosition.FLASH_MOB;
                    }

                    @Override // X.InterfaceC680210QfQ
                    public final ObjectContainer getDiContainer() {
                        return this.n;
                    }

                    public final VideoPublishEditModel LJJJJ() {
                        return (VideoPublishEditModel) this.o.getValue(this, q[0]);
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C740470SuQ.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                        Reflection.property1(propertyReference1Impl);
                        q = new KProperty[]{propertyReference1Impl};
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIJJ() {
                        int i2;
                        String str;
                        FlashMobInfoStruct flashMobInfoStruct;
                        FlashMobMobHelper flashMobMobHelper = FlashMobMobHelper.LIZ;
                        String contentSource = LJJJJ().getEditReportModel().getContentSource();
                        String contentType = LJJJJ().getEditReportModel().getContentType();
                        String creationId = LJJJJ().getEditContextModel().getCreationId();
                        String shootWay = LJJJJ().getEditReportModel().getShootWay();
                        InteractStickerStruct flashMobStruct = LJJJJ().getEditReportModel().getFlashMobStruct();
                        int i3 = 0;
                        if (flashMobStruct != null && FlashMobMobHelper.LIZ(flashMobStruct)) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        int i4 = i2 ^ 1;
                        InteractStickerStruct flashMobStruct2 = LJJJJ().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct2 != null && flashMobStruct2.flashMobInfo != null) {
                            i3 = 1;
                        }
                        InteractStickerStruct flashMobStruct3 = LJJJJ().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct3 != null && (flashMobInfoStruct = flashMobStruct3.flashMobInfo) != null) {
                            str = flashMobInfoStruct.id;
                        } else {
                            str = null;
                        }
                        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(312);
                        flashMobMobHelper.getClass();
                        FlashMobMobHelper.LIZIZ("flash_mob_entrance_show", "video_edit_page", contentSource, contentType, creationId, shootWay, null, i4, i3, str, null, aFLambdaS373S0000000_17);
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final boolean LJJJI() {
                        String shootWay;
                        CommentVideoModel commentVideoModel;
                        if (!C0L8U.LIZ() || VideoPublishEditModelExt.LJJIL(LJJJJ()) || LJJJJ().isImageEditMode() || VideoPublishEditModelExt.LJJIL(LJJJJ()) || LJJJJ().isShowRedPackSticker || C2268221DjV.LIZ().getAccountService().isChildrenMode() || ComplianceServiceProvider.teenModeService().isTeenModeON() || Intrinsics.areEqual(LJJJJ().getEditReportModel().getShootWay(), "shopping_comment") || VideoPublishEditModelExt.LJJIJLIJ(LJJJJ()) || (shootWay = LJJJJ().getEditReportModel().getShootWay()) == null || StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null) || (((commentVideoModel = LJJJJ().commentVideoModel) != null && commentVideoModel.getType() == 5) || VideoPublishEditModelExt.LJJIZ(LJJJJ()))) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void onClick(View view) {
                        boolean zIsLogin;
                        T t2;
                        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
                        InterfaceC739180SsL flashMobStickerEditApi;
                        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
                        InterfaceC739180SsL flashMobStickerEditApi2;
                        InterfaceC497690JWy accountService;
                        super.onClick(view);
                        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                            zIsLogin = accountService.isLogin();
                        } else {
                            zIsLogin = false;
                        }
                        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                        T t3 = 0;
                        if (!zIsLogin) {
                            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", (String) null, 12));
                            t2 = Unit.INSTANCE;
                        } else {
                            t2 = 0;
                        }
                        c420420GTt.LIZJ = t2;
                        if (zIsLogin) {
                            C1G59.LJIILIIL(C418520GMl.LIZIZ, "[ReadText] FlashMobConfig.kt 快速点侧边栏快闪，音色置为空，快闪不自动朗读");
                            C559490LqC.LIZIZ(10L);
                            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.p.getValue();
                            if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf02 = interfaceC730710Seg.hf0()) != null && (flashMobStickerEditApi2 = interfaceC737140Sp3Hf02.getFlashMobStickerEditApi()) != null) {
                                flashMobStickerEditApi2.x80();
                            }
                            InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.p.getValue();
                            if (interfaceC730710Seg2 != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg2.hf0()) != null && (flashMobStickerEditApi = interfaceC737140Sp3Hf0.getFlashMobStickerEditApi()) != null) {
                                flashMobStickerEditApi.yr0(null, new C738790Sri("toolbar", SystemClock.elapsedRealtime()));
                            }
                            FlashMobMobHelper.LIZ.LJ(LJJJJ(), "click_button");
                            t3 = Unit.INSTANCE;
                        }
                        c420420GTt.LIZIZ = t3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIIJ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C690550Qw6.LIZ().LIZJ();
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIZ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C690550Qw6.LIZ().LIZJ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                        Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                        this.f2254m = parentScene;
                        this.n = objectContainer;
                        this.o = C680170QfM.LIZ(objectContainer, VideoPublishEditModel.class);
                        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
                    }
                });
                c0rds.LIZJ(new C0S98(objectContainer, parentScene, interfaceC716890RxU));
                c0rds.LIZJ(new C721830SDa(parentScene, objectContainer));
                c0rds.LIZJ(new C0S5I(parentScene, objectContainer));
                c0rds.LIZJ(new C718570S0m(objectContainer, parentScene));
            } else if (z5) {
                c0rds.LIZJ(new AbsToolbarItemConfiguration(parentScene, objectContainer) { // from class: X.0SuQ
                    public static final /* synthetic */ KProperty<Object>[] q;

                    /* renamed from: m, reason: collision with root package name */
                    public final LifecycleOwner f2254m;
                    public final ObjectContainer n;
                    public final C680150QfK o;
                    public final Lazy p;

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIIL() {
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIIZI() {
                        return R.string.__res_0x7f1107b3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIJIIJI() {
                        return R.drawable.__res_0x7f083262;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJJ() {
                        return R.string.__res_0x7f1107b3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final C0RDW LJJIJIL() {
                        return OptimizeEditToolbarLocalPosition.FLASH_MOB;
                    }

                    @Override // X.InterfaceC680210QfQ
                    public final ObjectContainer getDiContainer() {
                        return this.n;
                    }

                    public final VideoPublishEditModel LJJJJ() {
                        return (VideoPublishEditModel) this.o.getValue(this, q[0]);
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C740470SuQ.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                        Reflection.property1(propertyReference1Impl);
                        q = new KProperty[]{propertyReference1Impl};
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIJJ() {
                        int i2;
                        String str;
                        FlashMobInfoStruct flashMobInfoStruct;
                        FlashMobMobHelper flashMobMobHelper = FlashMobMobHelper.LIZ;
                        String contentSource = LJJJJ().getEditReportModel().getContentSource();
                        String contentType = LJJJJ().getEditReportModel().getContentType();
                        String creationId = LJJJJ().getEditContextModel().getCreationId();
                        String shootWay = LJJJJ().getEditReportModel().getShootWay();
                        InteractStickerStruct flashMobStruct = LJJJJ().getEditReportModel().getFlashMobStruct();
                        int i3 = 0;
                        if (flashMobStruct != null && FlashMobMobHelper.LIZ(flashMobStruct)) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        int i4 = i2 ^ 1;
                        InteractStickerStruct flashMobStruct2 = LJJJJ().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct2 != null && flashMobStruct2.flashMobInfo != null) {
                            i3 = 1;
                        }
                        InteractStickerStruct flashMobStruct3 = LJJJJ().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct3 != null && (flashMobInfoStruct = flashMobStruct3.flashMobInfo) != null) {
                            str = flashMobInfoStruct.id;
                        } else {
                            str = null;
                        }
                        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(312);
                        flashMobMobHelper.getClass();
                        FlashMobMobHelper.LIZIZ("flash_mob_entrance_show", "video_edit_page", contentSource, contentType, creationId, shootWay, null, i4, i3, str, null, aFLambdaS373S0000000_17);
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final boolean LJJJI() {
                        String shootWay;
                        CommentVideoModel commentVideoModel;
                        if (!C0L8U.LIZ() || VideoPublishEditModelExt.LJJIL(LJJJJ()) || LJJJJ().isImageEditMode() || VideoPublishEditModelExt.LJJIL(LJJJJ()) || LJJJJ().isShowRedPackSticker || C2268221DjV.LIZ().getAccountService().isChildrenMode() || ComplianceServiceProvider.teenModeService().isTeenModeON() || Intrinsics.areEqual(LJJJJ().getEditReportModel().getShootWay(), "shopping_comment") || VideoPublishEditModelExt.LJJIJLIJ(LJJJJ()) || (shootWay = LJJJJ().getEditReportModel().getShootWay()) == null || StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null) || (((commentVideoModel = LJJJJ().commentVideoModel) != null && commentVideoModel.getType() == 5) || VideoPublishEditModelExt.LJJIZ(LJJJJ()))) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void onClick(View view) {
                        boolean zIsLogin;
                        T t2;
                        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
                        InterfaceC739180SsL flashMobStickerEditApi;
                        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
                        InterfaceC739180SsL flashMobStickerEditApi2;
                        InterfaceC497690JWy accountService;
                        super.onClick(view);
                        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                            zIsLogin = accountService.isLogin();
                        } else {
                            zIsLogin = false;
                        }
                        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                        T t3 = 0;
                        if (!zIsLogin) {
                            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", (String) null, 12));
                            t2 = Unit.INSTANCE;
                        } else {
                            t2 = 0;
                        }
                        c420420GTt.LIZJ = t2;
                        if (zIsLogin) {
                            C1G59.LJIILIIL(C418520GMl.LIZIZ, "[ReadText] FlashMobConfig.kt 快速点侧边栏快闪，音色置为空，快闪不自动朗读");
                            C559490LqC.LIZIZ(10L);
                            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.p.getValue();
                            if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf02 = interfaceC730710Seg.hf0()) != null && (flashMobStickerEditApi2 = interfaceC737140Sp3Hf02.getFlashMobStickerEditApi()) != null) {
                                flashMobStickerEditApi2.x80();
                            }
                            InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.p.getValue();
                            if (interfaceC730710Seg2 != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg2.hf0()) != null && (flashMobStickerEditApi = interfaceC737140Sp3Hf0.getFlashMobStickerEditApi()) != null) {
                                flashMobStickerEditApi.yr0(null, new C738790Sri("toolbar", SystemClock.elapsedRealtime()));
                            }
                            FlashMobMobHelper.LIZ.LJ(LJJJJ(), "click_button");
                            t3 = Unit.INSTANCE;
                        }
                        c420420GTt.LIZIZ = t3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIIJ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C690550Qw6.LIZ().LIZJ();
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIZ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C690550Qw6.LIZ().LIZJ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                        Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                        this.f2254m = parentScene;
                        this.n = objectContainer;
                        this.o = C680170QfM.LIZ(objectContainer, VideoPublishEditModel.class);
                        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
                    }
                });
                c0rds.LIZJ(new C721830SDa(parentScene, objectContainer));
                c0rds.LIZJ(new C0S5I(parentScene, objectContainer));
                c0rds.LIZJ(new C718570S0m(objectContainer, parentScene));
                c0rds.LIZJ(new C0S5G(parentScene, objectContainer));
                c0rds.LIZJ(new ImageAdjustConfig(objectContainer, parentScene));
            } else {
                c0rds.LIZJ(new AbsToolbarItemConfiguration(parentScene, objectContainer) { // from class: X.0SuQ
                    public static final /* synthetic */ KProperty<Object>[] q;

                    /* renamed from: m, reason: collision with root package name */
                    public final LifecycleOwner f2254m;
                    public final ObjectContainer n;
                    public final C680150QfK o;
                    public final Lazy p;

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIIL() {
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIIZI() {
                        return R.string.__res_0x7f1107b3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIJIIJI() {
                        return R.drawable.__res_0x7f083262;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJJ() {
                        return R.string.__res_0x7f1107b3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final C0RDW LJJIJIL() {
                        return OptimizeEditToolbarLocalPosition.FLASH_MOB;
                    }

                    @Override // X.InterfaceC680210QfQ
                    public final ObjectContainer getDiContainer() {
                        return this.n;
                    }

                    public final VideoPublishEditModel LJJJJ() {
                        return (VideoPublishEditModel) this.o.getValue(this, q[0]);
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C740470SuQ.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                        Reflection.property1(propertyReference1Impl);
                        q = new KProperty[]{propertyReference1Impl};
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIJJ() {
                        int i2;
                        String str;
                        FlashMobInfoStruct flashMobInfoStruct;
                        FlashMobMobHelper flashMobMobHelper = FlashMobMobHelper.LIZ;
                        String contentSource = LJJJJ().getEditReportModel().getContentSource();
                        String contentType = LJJJJ().getEditReportModel().getContentType();
                        String creationId = LJJJJ().getEditContextModel().getCreationId();
                        String shootWay = LJJJJ().getEditReportModel().getShootWay();
                        InteractStickerStruct flashMobStruct = LJJJJ().getEditReportModel().getFlashMobStruct();
                        int i3 = 0;
                        if (flashMobStruct != null && FlashMobMobHelper.LIZ(flashMobStruct)) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        int i4 = i2 ^ 1;
                        InteractStickerStruct flashMobStruct2 = LJJJJ().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct2 != null && flashMobStruct2.flashMobInfo != null) {
                            i3 = 1;
                        }
                        InteractStickerStruct flashMobStruct3 = LJJJJ().getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct3 != null && (flashMobInfoStruct = flashMobStruct3.flashMobInfo) != null) {
                            str = flashMobInfoStruct.id;
                        } else {
                            str = null;
                        }
                        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(312);
                        flashMobMobHelper.getClass();
                        FlashMobMobHelper.LIZIZ("flash_mob_entrance_show", "video_edit_page", contentSource, contentType, creationId, shootWay, null, i4, i3, str, null, aFLambdaS373S0000000_17);
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final boolean LJJJI() {
                        String shootWay;
                        CommentVideoModel commentVideoModel;
                        if (!C0L8U.LIZ() || VideoPublishEditModelExt.LJJIL(LJJJJ()) || LJJJJ().isImageEditMode() || VideoPublishEditModelExt.LJJIL(LJJJJ()) || LJJJJ().isShowRedPackSticker || C2268221DjV.LIZ().getAccountService().isChildrenMode() || ComplianceServiceProvider.teenModeService().isTeenModeON() || Intrinsics.areEqual(LJJJJ().getEditReportModel().getShootWay(), "shopping_comment") || VideoPublishEditModelExt.LJJIJLIJ(LJJJJ()) || (shootWay = LJJJJ().getEditReportModel().getShootWay()) == null || StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null) || (((commentVideoModel = LJJJJ().commentVideoModel) != null && commentVideoModel.getType() == 5) || VideoPublishEditModelExt.LJJIZ(LJJJJ()))) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void onClick(View view) {
                        boolean zIsLogin;
                        T t2;
                        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
                        InterfaceC739180SsL flashMobStickerEditApi;
                        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
                        InterfaceC739180SsL flashMobStickerEditApi2;
                        InterfaceC497690JWy accountService;
                        super.onClick(view);
                        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                            zIsLogin = accountService.isLogin();
                        } else {
                            zIsLogin = false;
                        }
                        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                        T t3 = 0;
                        if (!zIsLogin) {
                            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", (String) null, 12));
                            t2 = Unit.INSTANCE;
                        } else {
                            t2 = 0;
                        }
                        c420420GTt.LIZJ = t2;
                        if (zIsLogin) {
                            C1G59.LJIILIIL(C418520GMl.LIZIZ, "[ReadText] FlashMobConfig.kt 快速点侧边栏快闪，音色置为空，快闪不自动朗读");
                            C559490LqC.LIZIZ(10L);
                            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.p.getValue();
                            if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf02 = interfaceC730710Seg.hf0()) != null && (flashMobStickerEditApi2 = interfaceC737140Sp3Hf02.getFlashMobStickerEditApi()) != null) {
                                flashMobStickerEditApi2.x80();
                            }
                            InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.p.getValue();
                            if (interfaceC730710Seg2 != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg2.hf0()) != null && (flashMobStickerEditApi = interfaceC737140Sp3Hf0.getFlashMobStickerEditApi()) != null) {
                                flashMobStickerEditApi.yr0(null, new C738790Sri("toolbar", SystemClock.elapsedRealtime()));
                            }
                            FlashMobMobHelper.LIZ.LJ(LJJJJ(), "click_button");
                            t3 = Unit.INSTANCE;
                        }
                        c420420GTt.LIZIZ = t3;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIIJ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C690550Qw6.LIZ().LIZJ();
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIZ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C690550Qw6.LIZ().LIZJ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                        Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                        this.f2254m = parentScene;
                        this.n = objectContainer;
                        this.o = C680170QfM.LIZ(objectContainer, VideoPublishEditModel.class);
                        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
                    }
                });
                c0rds.LIZJ(new RedPacketConfig(objectContainer, parentScene));
                c0rds.LIZJ(new C716030Rw6(parentScene, objectContainer));
                c0rds.LIZJ(new C722000SDr(parentScene, objectContainer));
                c0rds.LIZJ(new C719820S5h(objectContainer, parentScene));
                c0rds.LIZJ(new C0S5G(parentScene, objectContainer));
                c0rds.LIZJ(new ChangeMaterialsConfig(parentScene, objectContainer));
                c0rds.LIZJ(new C0SAM(parentScene, objectContainer));
                c0rds.LIZJ(new C715960Rvz(objectContainer, parentScene));
                c0rds.LIZJ(new C0S98(objectContainer, parentScene, interfaceC716890RxU));
                c0rds.LIZJ(new ImageAdjustConfig(objectContainer, parentScene));
                c0rds.LIZJ(new C721400SBj(parentScene, objectContainer));
                c0rds.LIZJ(new C721830SDa(parentScene, objectContainer));
                c0rds.LIZJ(new C0S5I(parentScene, objectContainer));
                if (z3) {
                    c0rds.LIZJ(new AbsToolbarItemConfiguration(parentScene, objectContainer) { // from class: X.0Rw9
                        public static final /* synthetic */ KProperty<Object>[] q;

                        /* renamed from: m, reason: collision with root package name */
                        public final ObjectContainer f2111m;
                        public final LifecycleOwner n;
                        public final C680160QfL o;
                        public final C680150QfK p;

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final boolean LJFF() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final void LJIIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final int LJJIIZI() {
                            return -1;
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final int LJJIJIIJI() {
                            return R.drawable.__res_0x7f082685;
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final int LJJJ() {
                            return -1;
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final boolean LJJJI() {
                            return false;
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final C0RDW LJJIJIL() {
                            return OptimizeEditToolbarLocalPosition.FansInteraction;
                        }

                        @Override // X.InterfaceC680210QfQ
                        public final ObjectContainer getDiContainer() {
                            return this.f2111m;
                        }

                        static {
                            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716060Rw9.class, "api", "getApi()Lcom/ss/android/ugc/gamora/editor/sticker/fansinteraction/FansInteractionStickerPanelApi;", 0);
                            Reflection.property1(propertyReference1Impl);
                            PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716060Rw9.class, "mPublishEditModel", "getMPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                            Reflection.property1(propertyReference1Impl2);
                            q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final void onClick(View view) {
                            C680160QfL c680160QfL = this.o;
                            KProperty<?>[] kPropertyArr = q;
                            InterfaceC719000S2d interfaceC719000S2d = (InterfaceC719000S2d) c680160QfL.getValue(this, kPropertyArr[0]);
                            if (interfaceC719000S2d != null) {
                                new C0R30();
                                interfaceC719000S2d.xu0();
                            }
                            FansInteractionMobUtil.LIZ((VideoPublishEditModel) this.p.getValue(this, kPropertyArr[1]));
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final CharSequence LJJIIJ(int i2, Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            String str = C243500q6.LIZ;
                            if (StringsKt__StringsKt.isBlank(str)) {
                                return "互动";
                            }
                            return str;
                        }

                        @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                        public final CharSequence LJJIZ(int i2, Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            String str = C243500q6.LIZ;
                            if (StringsKt__StringsKt.isBlank(str)) {
                                return "互动";
                            }
                            return str;
                        }

                        {
                            Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                            Intrinsics.checkNotNullParameter(parentScene, "lifecycleOwner");
                            this.f2111m = objectContainer;
                            this.n = parentScene;
                            this.o = C680170QfM.LIZIZ(objectContainer, InterfaceC719000S2d.class);
                            this.p = C680170QfM.LIZ(objectContainer, VideoPublishEditModel.class);
                        }
                    });
                }
                VideoPublishEditModel videoPublishEditModel2 = LJ;
                if (videoPublishEditModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("model");
                } else {
                    videoPublishEditModel = videoPublishEditModel2;
                }
                if (!videoPublishEditModel.isEnableOptimizedRatioMask()) {
                    c0rds.LIZJ(new C716070RwA(parentScene, objectContainer));
                }
                c0rds.LIZJ(new C0S7K(parentScene, objectContainer));
                c0rds.LIZJ(new C718570S0m(objectContainer, parentScene));
                c0rds.LIZJ(new C716230RwQ(parentScene, objectContainer));
                c0rds.LIZJ(new C716040Rw7(parentScene, objectContainer));
                c0rds.LIZJ(new C716200RwN(parentScene, objectContainer));
                c0rds.LIZJ(new C0S4H(parentScene, objectContainer));
                c0rds.LIZJ(new C718510S0g(parentScene, objectContainer));
                c0rds.LIZJ(new C716000Rw3(parentScene, objectContainer));
                c0rds.LIZJ(new C716130RwG(parentScene, objectContainer));
                c0rds.LIZJ(new AbsToolbarItemConfiguration(objectContainer, parentScene) { // from class: X.0RxW
                    public static final /* synthetic */ KProperty<Object>[] r;

                    /* renamed from: m, reason: collision with root package name */
                    public final ObjectContainer f2126m;
                    public final AbstractC2274651Dts n;
                    public final C680150QfK o;
                    public final C680160QfL p;
                    public final C680160QfL q;

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final boolean LJFF() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIIL() {
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIIZI() {
                        return R.string.__res_0x7f118799;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIJIIJI() {
                        return R.drawable.__res_0x7f08344c;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJJ() {
                        return R.string.__res_0x7f118799;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final C0RDW LJJIJIL() {
                        return OptimizeEditToolbarLocalPosition.TAG_STICKER;
                    }

                    @Override // X.InterfaceC680210QfQ
                    public final ObjectContainer getDiContainer() {
                        return this.f2126m;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final boolean LJJJI() {
                        return ((VideoPublishEditModel) this.o.getValue(this, r[0])).isImageEditMode();
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716910RxW.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                        Reflection.property1(propertyReference1Impl);
                        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716910RxW.class, "tagStickerApi", "getTagStickerApi()Lcom/ss/android/ugc/aweme/tag/api/TagStickerApi;", 0);
                        Reflection.property1(propertyReference1Impl2);
                        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C716910RxW.class, "imageSceneAdapter", "getImageSceneAdapter()Lcom/ss/android/ugc/aweme/privewedit/adapter/IImageEditItemSceneAdapter;", 0);
                        Reflection.property1(propertyReference1Impl3);
                        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void onClick(View view) {
                        ImageEditingRootScene imageEditingRootScene;
                        super.onClick(view);
                        C680160QfL c680160QfL = this.p;
                        KProperty<?>[] kPropertyArr = r;
                        InterfaceC719780S5d interfaceC719780S5d = (InterfaceC719780S5d) c680160QfL.getValue(this, kPropertyArr[1]);
                        if (interfaceC719780S5d != null) {
                            interfaceC719780S5d.Vg();
                        }
                        C0S4I c0s4i = (C0S4I) this.q.getValue(this, kPropertyArr[2]);
                        if (c0s4i != null) {
                            c0s4i.LJJJJLL();
                        }
                        AbstractC2274651Dts abstractC2274651Dts = this.n;
                        if ((abstractC2274651Dts instanceof ImageEditingRootScene) && (imageEditingRootScene = (ImageEditingRootScene) abstractC2274651Dts) != null) {
                            VideoEditPageMobHelper.LJJJJLI((VideoPublishEditModel) this.o.getValue(this, kPropertyArr[0]), imageEditingRootScene.C);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                        this.f2126m = objectContainer;
                        this.n = parentScene;
                        this.o = C680170QfM.LIZ(objectContainer, VideoPublishEditModel.class);
                        this.p = C680170QfM.LIZIZ(objectContainer, InterfaceC719780S5d.class);
                        this.q = C680170QfM.LIZIZ(objectContainer, C0S4I.class);
                    }
                });
                if (EditToolbarSupportShareMsg.LIZ()) {
                    c0rds.LIZJ(new ShareMsgConfig(objectContainer, parentScene));
                }
                c0rds.LIZJ(new AbsToolbarItemConfiguration(objectContainer, parentScene) { // from class: X.0Rwc
                    public static final /* synthetic */ KProperty<Object>[] r;

                    /* renamed from: m, reason: collision with root package name */
                    public final ObjectContainer f2123m;
                    public final AbstractC2274651Dts n;
                    public final C680150QfK o;
                    public final C680150QfK p;
                    public final AObjectS287S0100000_17 q;

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final C0RDW LJJIJIL() {
                        return OptimizeEditToolbarLocalPosition.LIVE_PHOTO;
                    }

                    @Override // X.InterfaceC680210QfQ
                    public final ObjectContainer getDiContainer() {
                        return this.f2123m;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final boolean LJJJI() {
                        return C0TWZ.LIZJ(LJJJJI().getLivePhotoDraftModel());
                    }

                    public final InterfaceC716300RwX LJJJJ() {
                        return (InterfaceC716300RwX) this.p.getValue(this, r[1]);
                    }

                    public final VideoPublishEditModel LJJJJI() {
                        return (VideoPublishEditModel) this.o.getValue(this, r[0]);
                    }

                    static {
                        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716350Rwc.class, "model", "getModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
                        Reflection.property1(propertyReference1Impl);
                        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716350Rwc.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
                        Reflection.property1(propertyReference1Impl2);
                        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void LJIIL() {
                        if (LJJJI() && (LJJJJ().sA() instanceof VEVideoEditorLivePhotoImpl)) {
                            VEVideoEditor vEVideoEditorSA = LJJJJ().sA();
                            Intrinsics.checkNotNull(vEVideoEditorSA, "null cannot be cast to non-null type dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl");
                            ((VEVideoEditorLivePhotoImpl) vEVideoEditorSA).LJJIJIIJIL.observe(this.n, this.q);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIIZI() {
                        if (LJJJJI().getLivePhotoDraftModel() == null) {
                            return R.string.__res_0x7f1152c8;
                        }
                        int mode = LJJJJI().getLivePhotoDraftModel().getMode();
                        if (mode != 1) {
                            if (mode != 2) {
                                return R.string.__res_0x7f1152c8;
                            }
                            return R.string.__res_0x7f1152c7;
                        }
                        return R.string.__res_0x7f1152c5;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJIJIIJI() {
                        if (LJJJJI().getLivePhotoDraftModel() == null) {
                            return R.drawable.__res_0x7f082790;
                        }
                        int mode = LJJJJI().getLivePhotoDraftModel().getMode();
                        if (mode != 1) {
                            if (mode != 2) {
                                return R.drawable.__res_0x7f0833a4;
                            }
                            return R.drawable.__res_0x7f08331b;
                        }
                        return R.drawable.__res_0x7f0833a5;
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final int LJJJ() {
                        if (LJJJJI().getLivePhotoDraftModel() == null) {
                            return R.string.__res_0x7f1152c8;
                        }
                        int mode = LJJJJI().getLivePhotoDraftModel().getMode();
                        if (mode != 1) {
                            if (mode != 2) {
                                return R.string.__res_0x7f1152c8;
                            }
                            return R.string.__res_0x7f1152c7;
                        }
                        return R.string.__res_0x7f1152c5;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final void onClick(View view) {
                        super.onClick(view);
                        Integer num = (Integer) this.b.getValue();
                        if ((num == null || num.intValue() != 0) && (LJJJJ().sA() instanceof VEVideoEditorLivePhotoImpl)) {
                            VEVideoEditor vEVideoEditorSA = LJJJJ().sA();
                            Intrinsics.checkNotNull(vEVideoEditorSA, "null cannot be cast to non-null type dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl");
                            VEVideoEditorLivePhotoImpl vEVideoEditorLivePhotoImpl = (VEVideoEditorLivePhotoImpl) vEVideoEditorSA;
                            LivePhotoDraftModel livePhotoDraftModel = vEVideoEditorLivePhotoImpl.LJJIJIIJI;
                            if (livePhotoDraftModel != null) {
                                Intrinsics.checkNotNull(livePhotoDraftModel);
                                int mode = livePhotoDraftModel.getMode();
                                if (mode != 1) {
                                    if (mode != 2) {
                                        if (mode == 3) {
                                            vEVideoEditorLivePhotoImpl.LJJJJI(1, false);
                                            return;
                                        }
                                        return;
                                    }
                                    vEVideoEditorLivePhotoImpl.LJJJJI(3, false);
                                    return;
                                }
                                vEVideoEditorLivePhotoImpl.LJJJJI(2, false);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIIJ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (i2 == R.string.__res_0x7f1152c5) {
                            return ToolsLivePhotoName.LIZ();
                        }
                        return super.LJJIIJ(i2, context);
                    }

                    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
                    public final CharSequence LJJIZ(int i2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (i2 == R.string.__res_0x7f1152c5) {
                            return ToolsLivePhotoName.LIZ();
                        }
                        return super.LJJIIJ(i2, context);
                    }

                    {
                        Intrinsics.checkNotNullParameter(objectContainer, "diContainer");
                        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                        this.f2123m = objectContainer;
                        this.n = parentScene;
                        this.o = C680170QfM.LIZ(objectContainer, VideoPublishEditModel.class);
                        this.p = C680170QfM.LIZ(objectContainer, InterfaceC716300RwX.class);
                        this.q = new AObjectS287S0100000_17(this, 176);
                    }
                });
            }
        }
        c0rds.LIZ(list);
        c0rds.LIZIZ(list2);
        interfaceC1394960mIN.LJI(c0rds.LIZ, true);
        return new OptimizeEditToolbarApiComponent(objectContainer, parentScene, i, c0re3LIZIZ);
    }
}
