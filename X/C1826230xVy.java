package X;

import Y.AObjectS288S0100000_18;
import Y.AObjectS290S0100000_36;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.FollowPixelSupportChangeTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelStates;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.model.GenericEffectPanelRecommendEvent;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.preview.ScaleFrom;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.InfiniGenericEffectPanelScene;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.InfiniSlideGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelHotCategoryId;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyPreviewFPSMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericEffectPanelSupportTemplateEdit;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0xVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826230xVy extends UIStateComponent<InterfaceC1386560m4p, GenericEffectPanelStates, GenericEffectPanelActions> implements InterfaceC1386560m4p, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g1;
    public static final int p1;
    public final Map<String, GenericEffectCategoryModel> A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public C731310Sfe H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f3780J;
    public final Lazy K;
    public final C1826060xVh L;
    public C767190TwQ L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f3781O;
    public final Lazy P;
    public final C0U8D P0;
    public final String Q;
    public final Function0<GenericEffectPanelStates> R;
    public final Lazy S;
    public final Function0<GenericEffectPanelActions> T;
    public GenericEffectCategoryModel U;
    public final Lazy V;
    public final Lazy V0;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public Float f3782X;

    /* renamed from: Y, reason: collision with root package name */
    public final Function1<Effect, Boolean> f3783Y;
    public final AObjectS288S0100000_18 Z;
    public final AppCompatActivity a;
    public final int b;
    public final AObjectS290S0100000_36 b1;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final String e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f3784m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final Lazy r;
    public C2312821FYf s;

    /* renamed from: t, reason: collision with root package name */
    public Effect f3785t;
    public C0RVK<?> u;
    public C700680RTr v;
    public GenericEffectSearchModel w;
    public boolean x;
    public final Set<Effect> y;
    public final Lazy z;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<GenericEffectPanelStates> getDefaultStates() {
        return this.R;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.Q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<GenericEffectPanelActions> getSceneActions() {
        return this.T;
    }

    public final IGenericEffectDataManager A0() {
        return (IGenericEffectDataManager) this.K.getValue();
    }

    public final IGenericEffectRepository B0() {
        return (IGenericEffectRepository) this.F.getValue();
    }

    public final IGenericEffectSource D0() {
        return (IGenericEffectSource) this.E.getValue();
    }

    public final C1826370xWC E0() {
        return (C1826370xWC) this.p.getValue(this, g1[10]);
    }

    public final IGenericEffectViewMob F0() {
        return (IGenericEffectViewMob) this.I.getValue();
    }

    @Override // X.InterfaceC1386560m4p
    public final void LJJ() {
        D0().LJ(true, true);
    }

    @Override // X.InterfaceC1386560m4p
    public final Effect LLJZ() {
        Effect effect;
        C700680RTr c700680RTr = this.v;
        if (c700680RTr != null) {
            effect = c700680RTr.LIZ;
        } else {
            effect = null;
        }
        if (!(effect instanceof Effect)) {
            return null;
        }
        return effect;
    }

    public final GenericEffectPanelInfoData M31() {
        return (GenericEffectPanelInfoData) this.z.getValue();
    }

    public final InfiniGenericEffectPanelScene N0() {
        return (InfiniGenericEffectPanelScene) this.C.getValue();
    }

    public final InterfaceC708950Rkg Q0() {
        return (InterfaceC708950Rkg) this.H.getValue();
    }

    public final InterfaceC740260Su5 T0() {
        return (InterfaceC740260Su5) this.n.getValue(this, g1[8]);
    }

    public final InfiniWindowsPreviewApi U0() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, g1[0]);
    }

    public final GenericEffectPanelActions V0() {
        return (GenericEffectPanelActions) this.S.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InfiniSlideSlipBottomStickerComponent X0() {
        API_COMPONENT api_componentFindReadyComponent = findReadyComponent(this, EditSlideSlipBottomStickerApi.class);
        if (api_componentFindReadyComponent instanceof InfiniSlideSlipBottomStickerComponent) {
            return (InfiniSlideSlipBottomStickerComponent) api_componentFindReadyComponent;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InfiniSlideGroupComponent Z0() {
        API_COMPONENT api_componentFindReadyComponent = findReadyComponent(this, C0U8H.class);
        if (api_componentFindReadyComponent instanceof InfiniSlideGroupComponent) {
            return (InfiniSlideGroupComponent) api_componentFindReadyComponent;
        }
        return null;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, g1[1]);
    }

    public final C1374820llt x0() {
        return (C1374820llt) this.W.getValue();
    }

    public final boolean z0() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1386560m4p
    public final void Eg() {
        final IGenericEffectViewMob iGenericEffectViewMobF0 = F0();
        InterfaceC691960QyN interfaceC691960QyNO0 = O0();
        if (interfaceC691960QyNO0 != null) {
            interfaceC691960QyNO0.LIZ(new InterfaceC692370Qz2(iGenericEffectViewMobF0) { // from class: X.0RTq
                public final IStickerMob LIZ;

                {
                    Intrinsics.checkNotNullParameter(iGenericEffectViewMobF0, "stickerMobHelper");
                    this.LIZ = iGenericEffectViewMobF0;
                }

                @Override // X.InterfaceC692370Qz2
                public final <T> InterceptResult LIZ(C0RVK<T> request) {
                    Bundle bundle;
                    String str;
                    Intrinsics.checkNotNullParameter(request, "request");
                    if (request instanceof C700680RTr) {
                        C700680RTr c700680RTr = (C700680RTr) request;
                        if (c700680RTr.LIZJ == RequestSource.UI_CLICK && c700680RTr.LJIIIZ) {
                            Effect effect = c700680RTr.LIZ;
                            int i = c700680RTr.LJII;
                            String strValueOf = "";
                            if (i != Integer.MIN_VALUE) {
                                str = c700680RTr.LJIIIIZZ;
                                if (str == null) {
                                    str = "main_panel";
                                }
                                bundle = c700680RTr.LJ;
                                if (bundle == null) {
                                    bundle = new Bundle();
                                }
                                if (i >= 0) {
                                    strValueOf = String.valueOf(i);
                                }
                                bundle.putString("prop_tab_order", strValueOf);
                                bundle.putString("prop_tab_name", str);
                            } else {
                                bundle = c700680RTr.LJ;
                                str = "";
                            }
                            if (bundle != null) {
                                String string = bundle.getString("click_method");
                                if (string != null && string.length() != 0) {
                                    if (bundle != null) {
                                        bundle.putBoolean("is_edit_panel", true);
                                    }
                                } else if (bundle != null) {
                                    bundle.putString("click_method", "click");
                                    bundle.putBoolean("is_edit_panel", true);
                                }
                            }
                            Bundle bundle2 = c700680RTr.LJ;
                            if (bundle2 != null) {
                                bundle2.putAll(bundle);
                            }
                            this.LIZ.LJIIJ(effect, false, str, "click_main_panel", c700680RTr.LIZIZ, false, bundle);
                        }
                    }
                    return new InterceptResult(false, null);
                }
            });
        }
    }

    @Override // X.InterfaceC1386560m4p
    public final void LJLJI() {
        U0().xd("generic_effect_panel", false, false);
        if (this.c.isAdded(N0())) {
            this.c.hide(N0());
        }
    }

    public final void t0() {
        if (ExtensionKt.LJIIJ()) {
            int i = BaseSticker.H;
            BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    public final InterfaceC691960QyN O0() {
        if (z0()) {
            C0U8H c0u8h = (C0U8H) findReadyComponent(this, C0U8H.class);
            if (c0u8h == null) {
                return null;
            }
            return c0u8h.LP();
        }
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0 = X0();
        if (infiniSlideSlipBottomStickerComponentX0 == null) {
            return null;
        }
        return infiniSlideSlipBottomStickerComponentX0.z();
    }

    public final IStickerRepository P0() {
        InterfaceC700130RRo interfaceC700130RRoB;
        InterfaceC700130RRo interfaceC700130RRoK0;
        if (z0()) {
            InfiniSlideGroupComponent infiniSlideGroupComponentZ0 = Z0();
            if (infiniSlideGroupComponentZ0 == null || (interfaceC700130RRoK0 = infiniSlideGroupComponentZ0.K0()) == null) {
                return null;
            }
            return interfaceC700130RRoK0.LJJIJIIJIL();
        }
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0 = X0();
        if (infiniSlideSlipBottomStickerComponentX0 == null || (interfaceC700130RRoB = infiniSlideSlipBottomStickerComponentX0.B()) == null) {
            return null;
        }
        return interfaceC700130RRoB.LJJIJIIJIL();
    }

    public final void show() throws Resources.NotFoundException {
        if (!this.c.isAdded(N0())) {
            this.c.add(this.b, N0(), this.e);
        } else {
            if (this.c.isShowing(N0())) {
                return;
            }
            this.c.show(N0());
        }
    }

    public final Pair<GenericEffectPanelModel, GenericEffectCategoryModel> u0() {
        GenericEffectPanelModel currentEffect = A0().getCurrentEffect();
        Object obj = null;
        if (currentEffect == null) {
            return new Pair<>(null, null);
        }
        Object obj2 = ((LinkedHashMap) this.A).get(currentEffect.getEffectId());
        if (obj2 == null) {
            List<GenericEffectCategoryModel> categoryList = A0().getCategoryList();
            if (categoryList != null) {
                Iterator<T> it = categoryList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Long id = ((GenericEffectCategoryModel) next).getId();
                    long jLIZ = EditGenericEffectPanelHotCategoryId.LIZ();
                    if (id != null && id.longValue() == jLIZ) {
                        obj = next;
                        break;
                    }
                }
            }
        } else {
            obj = obj2;
        }
        return new Pair<>(currentEffect, obj);
    }

    static {
        int i;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1826230xVy.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1826230xVy.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1826230xVy.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1826230xVy.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1826230xVy.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1826230xVy.class, "genericEffectApi", "getGenericEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/panel/InfiniGenericEffectApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C1826230xVy.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C1826230xVy.class, "effectApplyFeatureAdaptApi", "getEffectApplyFeatureAdaptApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/adapt/EffectApplyFeatureAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C1826230xVy.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C1826230xVy.class, "conflictApi", "getConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C1826230xVy.class, "genericEffectViewConfigure", "getGenericEffectViewConfigure()Lcom/ss/android/ugc/aweme/sticker/panel/StickerViewConfigure;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C1826230xVy.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        g1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
        if (C422910GbO.LIZ()) {
            i = 312;
        } else {
            i = 308;
        }
        p1 = i;
    }

    public final String I0() {
        boolean z;
        ArrayList<Asset> arrayListGN0;
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0;
        InfiniSlideGroupComponent infiniSlideGroupComponentZ0;
        C694510R5y<Boolean> c694510R5y;
        C694510R5y<Boolean> c694510R5y2;
        CreationData creationData = getCreationData();
        if (!CreationReviewerExtKt.LLZLL(creationData) && !C0TWZ.LIZJ(creationData.getLivePhotoModel()) && !CreationReviewerExtKt.LLIFFJFJJ(creationData) && !C0TMU.LIZ(creationData) && !CreationReviewerExtKt.LLLFF(creationData) && !CreationReviewerExtKt.LLJL(creationData) && !CreationReviewerExtKt.LLLLJI(creationData) && ((!CreationReviewerExtKt.LLII(creationData) || FollowPixelSupportChangeTemplate.getEnable()) && (((infiniSlideSlipBottomStickerComponentX0 = X0()) == null || (c694510R5y2 = infiniSlideSlipBottomStickerComponentX0.v4) == null || !Intrinsics.areEqual(c694510R5y2.LIZLLL(), Boolean.TRUE)) && ((infiniSlideGroupComponentZ0 = Z0()) == null || (c694510R5y = infiniSlideGroupComponentZ0.x) == null || !Intrinsics.areEqual(c694510R5y.LIZLLL(), Boolean.TRUE))))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        if (z0()) {
            InfiniSlideGroupComponent infiniSlideGroupComponentZ02 = Z0();
            if (infiniSlideGroupComponentZ02 == null) {
                return null;
            }
            arrayListGN0 = infiniSlideGroupComponentZ02.gN0();
        } else {
            InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX02 = X0();
            if (infiniSlideSlipBottomStickerComponentX02 == null) {
                return null;
            }
            arrayListGN0 = (ArrayList) infiniSlideSlipBottomStickerComponentX02.H2.getValue();
        }
        if (arrayListGN0 == null || arrayListGN0.isEmpty()) {
            return null;
        }
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListGN0, 10));
        Iterator<Asset> it = arrayListGN0.iterator();
        while (it.hasNext()) {
            C1876340yon c1876340yon = new C1876340yon(it.next());
            c1876340yon.LJFF();
            arrayList.add(c1876340yon.LIZIZ);
        }
        return GsonProtectorUtils.toJson(instance, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cancel() {
        /*
            r5 = this;
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r5.f3785t
            r4 = 0
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r1 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.toGenericEffectPanelModel(r0)
        L9:
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r5.A0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = r0.getCurrentEffect()
            if (r1 != 0) goto Lab
            if (r0 == 0) goto L6b
            r1 = r4
        L16:
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.getEffectId()
        L1c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6b
            com.ss.android.ugc.aweme.tools.infini.effect.panel.InfiniGenericEffectPanelScene r0 = r5.N0()
            com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView r0 = r0.LLJJIJIL()
            r0.hideSearchKeyboard()
            android.content.Context r3 = X.C2274291DtI.LJFF(r5)
            X.1DRD r2 = new X.1DRD
            r2.<init>()
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.1DSc r1 = r2.LIZ
            r1.LJFF = r0
            java.lang.String r0 = "编辑效果将不被保存"
            r1.LIZIZ = r0
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            X.1DSc r0 = r2.LIZ
            r0.LJFF = r1
            Y.ACListenerS558S0100000_36 r1 = new Y.ACListenerS558S0100000_36
            r0 = 21
            r1.<init>(r5, r0)
            java.lang.String r0 = "确认退出"
            r2.LIZIZ(r0, r1)
            X.0xW3 r1 = new android.content.DialogInterface.OnClickListener() { // from class: X.0xW3
                static {
                    /*
                        X.0xW3 r0 = new X.0xW3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0xW3) X.0xW3.a X.0xW3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1826280xW3.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1826280xW3.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1826280xW3.onClick(android.content.DialogInterface, int):void");
                }
            }
            java.lang.String r0 = "继续编辑"
            r2.LIZ(r0, r1)
            r0 = 4005(0xfa5, float:5.612E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r3, r0, r2)
            r0.show()
        L68:
            return
        L69:
            r0 = r4
            goto L1c
        L6b:
            r5.hidePanel()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3 = r5.getCreationData()
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r5.A0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = r0.getCurrentEffect()
            if (r0 == 0) goto La9
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getEffect(r0)
        L80:
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r5.A0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel r0 = r0.getCurrentCategoryModel()
            if (r0 == 0) goto La7
            java.lang.String r1 = r0.getName()
        L8e:
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob.LIZIZ(r2, r3, r1, r0)
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r5.A0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = r0.getCurrentEffect()
            if (r0 != 0) goto L68
            X.0QyN r0 = r5.O0()
            if (r0 == 0) goto L68
            r0.LIZLLL(r4)
            return
        La7:
            r1 = r4
            goto L8e
        La9:
            r2 = r4
            goto L80
        Lab:
            java.lang.String r1 = r1.getEffectId()
            goto L16
        Lb1:
            r1 = r4
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1826230xVy.cancel():void");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y<TaskStatus> c694510R5yEO;
        super.onCreate();
        C1826240xVz c1826240xVz = E0().LJIIJJI.LJJIIZ;
        c1826240xVz.LIZ = x0().LIZJ();
        c1826240xVz.LIZLLL = C706770RhA.LIZJ(this.a) * x0().LJFF();
        c1826240xVz.LIZJ = C706770RhA.LIZJ(this.a) * x0().LIZLLL();
        c1826240xVz.LJ = x0().LIZ();
        c1826240xVz.LIZIZ = x0().LIZIZ();
        c1826240xVz.LJFF = new ALambdaS920S0100000_36(this, 540);
        c1826240xVz.LJI = x0().LJ();
        c1826240xVz.LJII = x0().LJII();
        U0().Yh().observe(this, new C03HF(new ALambdaS920S0100000_36(this, 533)));
        if (this.d.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.d, EditSlideSlipBottomStickerApi.class, new ALambdaS920S0100000_36(this, 530));
        }
        if (this.d.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.d, C0U8H.class, new ALambdaS920S0100000_36(this, 531));
        }
        InterfaceC740260Su5 interfaceC740260Su5T0 = T0();
        if (interfaceC740260Su5T0 != null && (c694510R5yEO = interfaceC740260Su5T0.eO()) != null) {
            c694510R5yEO.observe(this, new AObjectS290S0100000_36(this, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hidePanel() {
        InterfaceC726790SWc interfaceC726790SWc;
        InterfaceC740260Su5 interfaceC740260Su5T0;
        C0U93 c0u93LIZLLL;
        C680160QfL c680160QfL = this.j;
        KProperty<?>[] kPropertyArr = g1;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.GenericEffectPanel);
        }
        C0U8O c0u8o = (C0U8O) this.k.getValue(this, kPropertyArr[5]);
        if (c0u8o != null) {
            c0u8o.Ui0();
        }
        InfiniSlideGroupComponent infiniSlideGroupComponentZ0 = Z0();
        if (infiniSlideGroupComponentZ0 != null) {
            infiniSlideGroupComponentZ0.v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason.GENERIC_EFFECT_PANEL);
        }
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0 = X0();
        if (infiniSlideSlipBottomStickerComponentX0 != null) {
            infiniSlideSlipBottomStickerComponentX0.v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason.GENERIC_EFFECT_PANEL);
        }
        if (this.c.isAdded(N0())) {
            this.c.hide(N0());
        }
        N0().LLJJIJIL().hideSearchKeyboard();
        A0().getNeedUpdatePanelList().clear();
        U0().xd("generic_effect_panel", false, false);
        U0().h90(this.P0);
        this.H0 = null;
        this.x = false;
        float f = 0.0f;
        U0().rL(null, new C767190TwQ(true, f, f, 0L, null, false, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, ScaleFrom.GENERIC_EFFECT_PANEL, 196600), true, null);
        this.L0 = null;
        if (x0().LIZJ() && (interfaceC740260Su5T0 = T0()) != null) {
            interfaceC740260Su5T0.TD0(0.0f, 0.0f);
        }
        if (!GenericEffectPanelSupportTemplateEdit.LIZ()) {
            ((InfiniGesturesApi) this.h.getValue(this, kPropertyArr[2])).Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        }
        ((InterfaceC429780GmT) this.i.getValue(this, kPropertyArr[3])).zo0().LIZJ((InterfaceC429660GmH) this.V.getValue());
        M31().resetData();
        if (GenericEffectPanelSupportTemplateEdit.LIZ()) {
            getCreationData().getUiConfigData().setShowGenericTemplatePanel(false);
            C2312821FYf c2312821FYf = this.s;
            if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.r.getValue()) != null) {
                interfaceC726790SWc.LIZ(c2312821FYf);
            }
            this.s = null;
            if (ExtensionKt.LJIIJ()) {
                BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            InfiniSlideGroupComponent infiniSlideGroupComponentZ02 = Z0();
            if (infiniSlideGroupComponentZ02 != null) {
                infiniSlideGroupComponentZ02.LLJJ(true);
            }
        }
    }

    @Override // X.InterfaceC1386560m4p
    public final void H3(C0RVK<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.u = request;
    }

    @Override // X.InterfaceC1386560m4p
    public final void l6(UIAreaManagerReason uIAreaManagerReason) throws Resources.NotFoundException {
        InterfaceC767530Twy interfaceC767530Twy;
        C0U93 c0u93LIZLLL;
        U0().xd("generic_effect_panel", true, false);
        if (uIAreaManagerReason != null && (interfaceC767530Twy = (InterfaceC767530Twy) this.j.getValue(this, g1[4])) != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, uIAreaManagerReason);
        }
        t0();
        show();
    }

    public final void s0(HashMap<String, Object> map) {
        InterfaceC428450GkK interfaceC428450GkK = (InterfaceC428450GkK) this.d.LJIILIIL(null, InterfaceC428450GkK.class);
        if (interfaceC428450GkK != null && interfaceC428450GkK.T60()) {
            map.put("shield_template", GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf("aigc")));
        }
    }

    public final boolean x4(Effect effect) {
        IStickerDownloader iStickerDownloaderLJIJI;
        IGenericTemplateResourceDownloader iGenericTemplateResourceDownloaderLJJII;
        if (effect == null) {
            return false;
        }
        if (effect instanceof GenericTemplate) {
            IStickerRepository iStickerRepositoryP0 = P0();
            if (iStickerRepositoryP0 == null || (iGenericTemplateResourceDownloaderLJJII = iStickerRepositoryP0.LJJII()) == null) {
                return false;
            }
            return iGenericTemplateResourceDownloaderLJJII.isGenericTemplateReady((GenericTemplate) effect);
        }
        IStickerRepository iStickerRepositoryP02 = P0();
        if (iStickerRepositoryP02 == null || (iStickerDownloaderLJIJI = iStickerRepositoryP02.LJIJI()) == null) {
            return false;
        }
        return IStickerDownloader.DefaultImpls.checkEffectDownloaded$default(iStickerDownloaderLJIJI, effect, false, false, 6, null);
    }

    @Override // X.InterfaceC1386560m4p
    public final void Ug(GenericEffectPanelRecommendEvent event) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(event, "event");
        List<SlipEffect> recommendData = event.getRecommendData();
        ArrayList arrayList2 = null;
        boolean z = true;
        if (recommendData != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : recommendData) {
                if ((obj instanceof C0QNC) && !(obj instanceof SlipEffect.SlipUnusableEffect)) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(GenericEffectPanelModelKt.toGenericEffectPanelModel(C2306291F9c.LIZ((SlipEffect) it.next())));
            }
        } else {
            arrayList = null;
        }
        if (!event.getSuccess() || arrayList == null || !(!arrayList.isEmpty())) {
            z = false;
        }
        IGenericEffectRepository iGenericEffectRepositoryB0 = B0();
        if (z) {
            arrayList2 = arrayList;
        }
        iGenericEffectRepositoryB0.setHotGategoryList(z, arrayList2);
        if (z) {
            C1825720xV9.LIZ(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1(C700680RTr c700680RTr) {
        Effect effect;
        CreativeRecommendEffectMobModel effectRecommendModel;
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        CreativeRecommendEffectMobModel effectRecommendModel2;
        String template_id2;
        String bizExtra;
        MutableLiveData<CKGenericTemplateModel> mutableLiveDataQI;
        CKGenericTemplateModel genericTemplateModel3;
        CKGenericTemplateModel genericTemplateModel4;
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitor;
        String strLJIIIIZZ;
        Float fValueOf;
        C0T5S c0t5s;
        CKGenericTemplateModel genericTemplateModel5;
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorQ0;
        String strLJIIIIZZ2;
        Float fValueOf2;
        C0T5S c0t5s2;
        CKGenericTemplateModel genericTemplateModel6;
        Effect effect2 = c700680RTr.LIZ;
        boolean zX4 = x4(effect2);
        EditSlideGenericPerfMonitor.LJIJ(System.currentTimeMillis(), effect2, zX4);
        GenericEffectPanelModel currentEffect = A0().getCurrentEffect();
        String bizExtra2 = null;
        CKGenericTemplateModel genericTemplateModel7 = null;
        bizExtra2 = null;
        if (currentEffect != null) {
            effect = GenericEffectPanelModelKt.getEffect(currentEffect);
        } else {
            effect = null;
        }
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0 = X0();
        if (infiniSlideSlipBottomStickerComponentX0 != null && (editEffectPanelPerfMonitorQ0 = infiniSlideSlipBottomStickerComponentX0.Q0()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ApplyEffectConfig applyEffectConfig = new ApplyEffectConfig("main_panel", "click", c700680RTr.LIZIZ, false, 0L, 0, false, 192);
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(c700680RTr.LIZ);
            if (genericTemplate != null && (genericTemplateModel6 = genericTemplate.getGenericTemplateModel()) != null) {
                strLJIIIIZZ2 = C0U83.LJIIIIZZ(genericTemplateModel6);
            } else {
                strLJIIIIZZ2 = null;
            }
            if (EnableEditSlideApplyPreviewFPSMonitor.LIZ() && (c0t5s2 = (C0T5S) U0().oP0().getValue()) != null) {
                fValueOf2 = Float.valueOf(c0t5s2.LIZ);
            } else {
                fValueOf2 = null;
            }
            editEffectPanelPerfMonitorQ0.LJIILLIIL(effect2, jCurrentTimeMillis, applyEffectConfig, effect, zX4, null, strLJIIIIZZ2, fValueOf2, null);
        }
        InfiniSlideGroupComponent infiniSlideGroupComponentZ0 = Z0();
        if (infiniSlideGroupComponentZ0 != null && (editEffectPanelPerfMonitor = (EditEffectPanelPerfMonitor) infiniSlideGroupComponentZ0.o.getValue()) != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ApplyEffectConfig applyEffectConfig2 = new ApplyEffectConfig("main_panel", "click", c700680RTr.LIZIZ, false, 0L, 0, false, 192);
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(c700680RTr.LIZ);
            if (genericTemplate2 != null && (genericTemplateModel5 = genericTemplate2.getGenericTemplateModel()) != null) {
                strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel5);
            } else {
                strLJIIIIZZ = null;
            }
            if (EnableEditSlideApplyPreviewFPSMonitor.LIZ() && (c0t5s = (C0T5S) U0().oP0().getValue()) != null) {
                fValueOf = Float.valueOf(c0t5s.LIZ);
            } else {
                fValueOf = null;
            }
            editEffectPanelPerfMonitor.LJIILLIIL(effect2, jCurrentTimeMillis2, applyEffectConfig2, effect, zX4, null, strLJIIIIZZ, fValueOf, U0().r5().getEditor().LJIJJ.invoke().LJ().LJJIJIL());
        }
        boolean zIsTemplateTypeOfGeneric = GenericTemplateExtKt.isTemplateTypeOfGeneric(effect2);
        if (zIsTemplateTypeOfGeneric) {
            CreativeRecommendMobModel creativeRecommendmobModel = getCreationData().getEditReportModel().getCreativeRecommendmobModel();
            if (creativeRecommendmobModel != null) {
                effectRecommendModel2 = creativeRecommendmobModel.getEffectRecommendModel();
            } else {
                effectRecommendModel2 = null;
            }
            GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect2);
            if (genericTemplate3 != null && (genericTemplateModel4 = genericTemplate3.getGenericTemplateModel()) != null) {
                template_id2 = genericTemplateModel4.getTemplate_id();
            } else {
                template_id2 = null;
            }
            GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect2);
            if (genericTemplate4 != null && (genericTemplateModel3 = genericTemplate4.getGenericTemplateModel()) != null) {
                bizExtra = genericTemplateModel3.getBizExtra();
            } else {
                bizExtra = null;
            }
            C425330GfI.LIZJ(template_id2, bizExtra, effectRecommendModel2);
            InterfaceC771110U6o interfaceC771110U6o = (InterfaceC771110U6o) this.f3784m.getValue(this, g1[7]);
            if (interfaceC771110U6o != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.Q);
                sb.append(" submitSelectRequest");
                interfaceC771110U6o.hI(StringBuilderCache.release(sb), false);
            }
            C0U7G c0u7g = (C0U7G) findReadyComponent(this, C0U7G.class);
            if (c0u7g != null && (mutableLiveDataQI = c0u7g.qI()) != null) {
                GenericTemplate genericTemplate5 = GenericTemplateExtKt.toGenericTemplate(effect2);
                if (genericTemplate5 != null) {
                    genericTemplateModel7 = genericTemplate5.getGenericTemplateModel();
                }
                mutableLiveDataQI.postValue(genericTemplateModel7);
            }
        } else {
            CreativeRecommendMobModel creativeRecommendmobModel2 = getCreationData().getEditReportModel().getCreativeRecommendmobModel();
            if (creativeRecommendmobModel2 != null) {
                effectRecommendModel = creativeRecommendmobModel2.getEffectRecommendModel();
            } else {
                effectRecommendModel = null;
            }
            GenericTemplate genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect2);
            if (genericTemplate6 != null && (genericTemplateModel2 = genericTemplate6.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            } else {
                template_id = null;
            }
            GenericTemplate genericTemplate7 = GenericTemplateExtKt.toGenericTemplate(effect2);
            if (genericTemplate7 != null && (genericTemplateModel = genericTemplate7.getGenericTemplateModel()) != null) {
                bizExtra2 = genericTemplateModel.getBizExtra();
            }
            C425330GfI.LIZIZ(template_id, bizExtra2, effectRecommendModel);
            InterfaceC771110U6o interfaceC771110U6o2 = (InterfaceC771110U6o) this.f3784m.getValue(this, g1[7]);
            if (interfaceC771110U6o2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.Q);
                sb2.append(" submitSelectRequest");
                interfaceC771110U6o2.hI(StringBuilderCache.release(sb2), true);
            }
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = U0().r5();
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.o.getValue(this, g1[9]);
        if (interfaceC761440Tn9 != null) {
            interfaceC761440Tn9.VU0(!zIsTemplateTypeOfGeneric, interfaceC741680SwNR5, new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("特效")));
        }
        InterfaceC691960QyN interfaceC691960QyNO0 = O0();
        if (interfaceC691960QyNO0 != null) {
            interfaceC691960QyNO0.LJFF(c700680RTr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028f  */
    @Override // X.InterfaceC1386560m4p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c9(java.lang.String r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1826230xVy.c9(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(Float f, boolean z) {
        float fDip2Px;
        long j;
        InterfaceC740260Su5 interfaceC740260Su5T0;
        float fDip2Px2 = (int) UIUtils.dip2Px(this.a, 52.0f);
        if (f != null) {
            fDip2Px = f.floatValue();
        } else {
            fDip2Px = (int) UIUtils.dip2Px(this.a, p1);
        }
        boolean z2 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        if (z) {
            j = 300;
        } else {
            j = 0;
        }
        float f2 = 0.0f;
        C767190TwQ c767190TwQ = new C767190TwQ(z2, fDip2Px2, fDip2Px, j, null, objArr8 == true ? 1 : 0, f2, objArr7 == true ? 1 : 0, f2, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, ScaleFrom.GENERIC_EFFECT_PANEL, 196592);
        this.L0 = C767190TwQ.LIZ(c767190TwQ, false, 0.0f, 0L, 262143);
        U0().rL(null, c767190TwQ, true, null);
        if (x0().LIZJ() && (interfaceC740260Su5T0 = T0()) != null) {
            interfaceC740260Su5T0.TD0(fDip2Px, fDip2Px2);
        }
        if (!GenericEffectPanelSupportTemplateEdit.LIZ()) {
            ((InfiniGesturesApi) this.h.getValue(this, g1[2])).Kv(InfiniGesturesApi.GesturesMode.DEALER_VIEW_ONLY);
        }
    }

    /* JADX WARN: Type inference failed for: r0v64, types: [X.0xVh] */
    /* JADX WARN: Type inference failed for: r0v88, types: [X.0U8D] */
    public C1826230xVy(AppCompatActivity activity, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = R.id.oh3;
        this.c = parentScene;
        this.d = diContainer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(C1826230xVy.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.e = StringBuilderCache.release(sb);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0U8O.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC771550U8g.class);
        this.f3784m = C680170QfM.LIZIZ(diContainer, InterfaceC771110U6o.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.p = C680170QfM.LIZ(diContainer, C1826370xWC.class);
        this.q = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 512));
        this.y = new LinkedHashSet();
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(807));
        this.A = new LinkedHashMap();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(787));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 909));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 902));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 462));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 460));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1010));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 906));
        this.f3780J = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 901));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 457));
        this.L = new C0RVP() { // from class: X.0xVh
            @Override // X.C0RVP
            public final void onDownloading(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.Q0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOADING, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.y.remove(effect);
                this.a.Q0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOAD_SUCCESS, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.y.remove(effect);
                this.a.Q0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOAD_FAILED, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect, int i, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.y.add(effect);
                this.a.Q0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOADING, Integer.valueOf(i), bundle), true);
            }
        };
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 911));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 905));
        this.f3781O = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 904));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 901));
        this.Q = "InfiniGenericEffectPanelComponent";
        this.R = AFLambdaS327S0000000_29.get$arr$(649);
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 899));
        this.T = new ALambdaS867S0100000_36(this, 910);
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 907));
        this.W = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(650));
        this.f3783Y = new ALambdaS920S0100000_36(this, 543);
        this.Z = new AObjectS288S0100000_18(this, 50);
        this.P0 = new InterfaceC767380Twj() { // from class: X.0U8D
            @Override // X.InterfaceC767380Twj
            public final void onPlayerEnd(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerPause(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerReleased(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerStart(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerPrepared(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                C731310Sfe c731310Sfe = this.a.H0;
                if (c731310Sfe != null) {
                    INLEMediaRuntime iNLEMediaRuntimeLJ = pack.getEditor().LJIJJ.invoke().LJ();
                    float f = c731310Sfe.LIZLLL;
                    iNLEMediaRuntimeLJ.LJJIIZ(f, f, 0.0f, 0, c731310Sfe.LJIIJ);
                }
            }
        };
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 908));
        this.b1 = new AObjectS290S0100000_36(this, 2);
    }
}
