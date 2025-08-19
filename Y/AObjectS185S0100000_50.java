package Y;

import X.C05BU;
import X.C0M99;
import X.C0U20;
import X.C1360750lPC;
import X.C1791410wbo;
import X.C1791420wbp;
import X.C19525811Kr;
import X.C19926312r4;
import X.C19926412r5;
import X.C19927012rB;
import X.C1BUH;
import X.C1FCM;
import X.C1FCQ;
import X.C1FCR;
import X.C1FME;
import X.C1FPK;
import X.C1FQ9;
import X.C1FR4;
import X.C1FU3;
import X.C1FU6;
import X.C1FU7;
import X.C1FUA;
import X.C1FUB;
import X.C1GKQ;
import X.C1GL6;
import X.C2301241Evf;
import X.C2301251Evg;
import X.C2301271Evi;
import X.C2301281Evj;
import X.C2306281F9b;
import X.C2309421FLd;
import X.C2309591FLu;
import X.C2309601FLv;
import X.C2310841FQp;
import X.C2334611GKa;
import X.C2334661GKf;
import X.C2334741GKn;
import X.C535900KtF;
import X.C707190Rhq;
import X.C792860Uwj;
import X.C836280WkZ;
import X.C966040b8Z;
import X.HandlerC285110Azi;
import X.InterfaceC2309501FLl;
import X.InterfaceC2334821GKv;
import X.InterfaceC567960M9f;
import X.InterfaceC568420MAz;
import X.InterfaceC964000b5H;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.bargain.BargainCountdownTaskManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.bdplatform.model.AuthCodeResponse;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFHomeTabRecoveryComponent;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.openplatform.entity.Comment;
import com.ss.android.ugc.aweme.openplatform.entity.RiskLevel;
import com.ss.android.ugc.aweme.openplatform.entity.RiskSource;
import com.ss.android.ugc.aweme.openplatform.entity.ScopeInfo;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.network.AwemeAuthorizePlatformDepend;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.LocalAuthorizedScopesManager;
import com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.sticker.image.DefaultTemplates;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.image.TemplatesPanelModel;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.ui.UploadPicStickerLoadingDialog;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.cover.title.RecTitleFragment;
import com.ss.android.ugc.gamora.editor.cover.title.widget.RecTitleView;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS130S1200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class AObjectS185S0100000_50 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
        }
    }

    public AObjectS185S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$12(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        ((C2309421FLd) aObjectS185S0100000_50.l0).LIZ("同城tab单双列切换");
    }

    public static final void onChanged$13(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        if (obj != null) {
            ((C2309421FLd) aObjectS185S0100000_50.l0).LIZ("朋友tab切换");
        }
    }

    public static final void onChanged$14(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        ((C2309421FLd) aObjectS185S0100000_50.l0).LIZ("推荐单双列切换");
    }

    public static final void onChanged$15(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        ((MPFHomeTabRecoveryComponent) aObjectS185S0100000_50.l0).LLFZ(4L);
    }

    public static final void onChanged$16(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        ((MPFHomeTabRecoveryComponent) aObjectS185S0100000_50.l0).LLFZ(2L);
    }

    public static final void onChanged$0(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        C1FR4 c1fr4 = (C1FR4) aObjectS185S0100000_50.l0;
        if (c1fr4.e) {
            if (c1fr4.LIZ()) {
                BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
                BargainCountdownTaskManager.LIZ();
            } else {
                BargainCountdownTaskManager bargainCountdownTaskManager2 = BargainCountdownTaskManager.LIZ;
                BargainCountdownTaskManager.LIZIZ();
            }
        }
    }

    public static final void onChanged$1(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        C1FR4 c1fr4 = (C1FR4) aObjectS185S0100000_50.l0;
        if (c1fr4.e) {
            if (c1fr4.LIZ()) {
                BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
                BargainCountdownTaskManager.LIZ();
            } else {
                BargainCountdownTaskManager bargainCountdownTaskManager2 = BargainCountdownTaskManager.LIZ;
                BargainCountdownTaskManager.LIZIZ();
            }
        }
    }

    public static final void onChanged$36(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        C05BU c05bu = ((RecTitleFragment) aObjectS185S0100000_50.l0).c;
        if (c05bu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recTitleAdapter");
            c05bu = null;
        }
        c05bu.f = -1;
        c05bu.notifyDataSetChanged();
    }

    public static final void onChanged$38(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            ((C2310841FQp) aObjectS185S0100000_50.l0).LIZIZ();
        }
    }

    public static final void onChanged$39(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            ((C2310841FQp) aObjectS185S0100000_50.l0).LIZIZ();
        }
    }

    public static final void onChanged$40(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            ((C2310841FQp) aObjectS185S0100000_50.l0).LIZIZ();
        }
    }

    public static final void onChanged$41(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            ((C2310841FQp) aObjectS185S0100000_50.l0).LIZIZ();
        }
    }

    public static final void onChanged$42(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            ((C2310841FQp) aObjectS185S0100000_50.l0).LJIIIIZZ = true;
        }
    }

    public static final void onChanged$5(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        boolean z;
        List list = (List) obj;
        BaseMaterialSelectionListView baseMaterialSelectionListView = (BaseMaterialSelectionListView) aObjectS185S0100000_50.l0;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        baseMaterialSelectionListView.LJIJJ(z);
    }

    public static final void onChanged$6(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        if (((MaterialSelectedState) ((Pair) obj).getSecond()).isSelected()) {
            final BaseMaterialSelectionListView baseMaterialSelectionListView = (BaseMaterialSelectionListView) aObjectS185S0100000_50.l0;
            TimonTransmit.android_view_View_post(baseMaterialSelectionListView.LJI(), new Runnable() { // from class: X.1FUw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC568420MAz<Object> interfaceC568420MAz = baseMaterialSelectionListView.LJIIJ;
                    if (interfaceC568420MAz != null) {
                        Integer numValueOf = Integer.valueOf(interfaceC568420MAz.SO0());
                        BaseMaterialSelectionListView<Object> baseMaterialSelectionListView2 = baseMaterialSelectionListView;
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue > 0) {
                            baseMaterialSelectionListView2.LJIIZILJ(baseMaterialSelectionListView2.LIZLLL(iIntValue));
                        }
                    }
                }
            });
        }
    }

    public static final void onChanged$7(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        int size;
        List list = (List) obj;
        C1FU3 c1fu3 = (C1FU3) aObjectS185S0100000_50.l0;
        if (c1fu3.LIZLLL) {
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            TextView textView = c1fu3.LJII;
            if (textView != null) {
                textView.setText(c1fu3.LIZJ(size, c1fu3.LJ));
            }
        }
    }

    public static final void onChanged$8(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Boolean bool = (Boolean) obj;
        C1FU3 c1fu3 = (C1FU3) aObjectS185S0100000_50.l0;
        Intrinsics.checkNotNull(bool);
        c1fu3.LJI(bool.booleanValue());
    }

    public static final void onChanged$2(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Triple triple = (Triple) obj;
        if (((C1FR4) aObjectS185S0100000_50.l0).e) {
            if (((Number) triple.getFirst()).intValue() == 0) {
                BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
                BargainCountdownTaskManager.LIZ();
            } else {
                if (((Number) triple.getFirst()).intValue() != 1) {
                    return;
                }
                BargainCountdownTaskManager bargainCountdownTaskManager2 = BargainCountdownTaskManager.LIZ;
                BargainCountdownTaskManager.LIZIZ();
            }
        }
    }

    public static final void onChanged$20(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        C19927012rB c19927012rB = (C19927012rB) obj;
        AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) aObjectS185S0100000_50.l0;
        Intrinsics.checkNotNull(c19927012rB);
        InterfaceC2334821GKv interfaceC2334821GKv = authLevelViewModel.f11479O;
        if (interfaceC2334821GKv != null) {
            if (c19927012rB.LIZIZ) {
                interfaceC2334821GKv.onAuthSuccess(null);
                return;
            }
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = c19927012rB.LIZJ;
            sendAuth$Response.errorMsg = c19927012rB.LIZIZ();
            interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
        }
    }

    public static final void onChanged$25(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        CampaignLogger.INSTANCE.d("newpendant", "top tab change");
        UniversalPendantManager universalPendantManager = (UniversalPendantManager) aObjectS185S0100000_50.l0;
        universalPendantManager.LJI(true, PendantConditionChangeCaller.TOP_TAB_CHANGE);
        if (!universalPendantManager.LJJJJL()) {
            C1FPK c1fpk = universalPendantManager.d;
            if (c1fpk != null) {
                c1fpk.LJIJJLI();
            }
            C1FQ9 c1fq9 = universalPendantManager.f12748t;
            C836280WkZ c836280WkZ = c1fq9.LIZ;
            if (c836280WkZ != null) {
                AnimatorSet animatorSet = c836280WkZ.LJFF;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                Animator animator = c836280WkZ.LJI;
                if (animator != null) {
                    animator.cancel();
                }
                c836280WkZ.LIZJ();
            }
            c1fq9.LIZ = null;
        }
    }

    public static final void onChanged$33(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C1FCM c1fcm = ((UploadPicStickerARPresenter) aObjectS185S0100000_50.l0).V;
            if (c1fcm != null && (true ^ c1fcm.LJIIJJI.isFinishing())) {
                UploadPicStickerLoadingDialog uploadPicStickerLoadingDialog = c1fcm.LJJ;
                if (!uploadPicStickerLoadingDialog.isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uploadPicStickerLoadingDialog);
                    c1fcm.LJJI = false;
                    return;
                }
                return;
            }
            return;
        }
        C1FCM c1fcm2 = ((UploadPicStickerARPresenter) aObjectS185S0100000_50.l0).V;
        if (c1fcm2 == null) {
            return;
        }
        c1fcm2.LJJI = true;
        c1fcm2.LJJ.dismiss();
    }

    public static final void onChanged$35(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C1FCM c1fcm = ((DiyPropUploadPicHandler) aObjectS185S0100000_50.l0).D;
            if (c1fcm != null && (true ^ c1fcm.LJIIJJI.isFinishing())) {
                UploadPicStickerLoadingDialog uploadPicStickerLoadingDialog = c1fcm.LJJ;
                if (!uploadPicStickerLoadingDialog.isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uploadPicStickerLoadingDialog);
                    c1fcm.LJJI = false;
                    return;
                }
                return;
            }
            return;
        }
        C1FCM c1fcm2 = ((DiyPropUploadPicHandler) aObjectS185S0100000_50.l0).D;
        if (c1fcm2 == null) {
            return;
        }
        c1fcm2.LJJI = true;
        c1fcm2.LJJ.dismiss();
    }

    public static final void onChanged$37(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        String str = (String) obj;
        RecTitleView recTitleView = ((RecTitleFragment) aObjectS185S0100000_50.l0).d;
        C05BU c05bu = null;
        if (recTitleView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            recTitleView = null;
        }
        RecyclerView.LayoutManager layoutManager = recTitleView.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            RecTitleFragment recTitleFragment = (RecTitleFragment) aObjectS185S0100000_50.l0;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                C05BU c05bu2 = recTitleFragment.c;
                if (c05bu2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recTitleAdapter");
                } else {
                    c05bu = c05bu2;
                }
                Intrinsics.checkNotNull(str);
                c05bu.LLLLL(str, (StaggeredGridLayoutManager) layoutManager);
            }
        }
    }

    public static final void onChanged$4(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        boolean z;
        TextView textView;
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        View view = ((C1FU6) aObjectS185S0100000_50.l0).LJIILLIIL;
        if (view != null) {
            C0U20.LIZIZ(view, z2);
        }
        C1FU6 c1fu6 = (C1FU6) aObjectS185S0100000_50.l0;
        if (c1fu6.LJIIL.LJIIIIZZ && z && (textView = c1fu6.LJII) != null) {
            textView.setSelected(true);
        }
    }

    public static final void onChanged$10(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        String hintText;
        Pair pair = (Pair) obj;
        if (pair != null) {
            Object category = pair.getFirst();
            ((Number) pair.getSecond()).intValue();
            C1FUA c1fua = (C1FUA) aObjectS185S0100000_50.l0;
            c1fua.getClass();
            Intrinsics.checkNotNullParameter(category, "category");
            C1FUB c1fub = c1fua.LJIIJ;
            if (c1fub.LIZIZ) {
                Function1<? super C0M99, String> function1 = c1fub.LIZJ;
                if (function1 == null || (hintText = function1.invoke(category)) == null) {
                    hintText = c1fub.LIZ;
                }
                Intrinsics.checkNotNullParameter(hintText, "hintText");
                TextView textView = c1fua.LJIIJJI;
                if (textView != null) {
                    textView.setText(hintText);
                }
            }
            C0U20.LIZIZ(c1fua.LIZLLL(), c1fua.LJIIJ.LIZLLL.invoke(category).booleanValue());
        }
    }

    public static final void onChanged$9(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        List list = (List) obj;
        BaseMediaSelectListView baseMediaSelectListView = (BaseMediaSelectListView) aObjectS185S0100000_50.l0;
        Intrinsics.checkNotNull(list);
        baseMediaSelectListView.getClass();
        if (list.size() > baseMediaSelectListView.LJIILJJIL.LJFF) {
            baseMediaSelectListView.LJFF().notifyDataSetChanged();
            return;
        }
        for (Object obj2 : list) {
            InterfaceC567960M9f<DATA> interfaceC567960M9f = baseMediaSelectListView.LJIIL;
            if (interfaceC567960M9f != 0) {
                Integer numValueOf = Integer.valueOf(interfaceC567960M9f.s(obj2));
                if (numValueOf.intValue() >= 0) {
                    baseMediaSelectListView.LJFF().notifyItemChanged(numValueOf.intValue(), C1360750lPC.LIZ);
                }
            }
        }
    }

    public static final void onChanged$11(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        Object objCreateFailure;
        Pair pair = (Pair) obj;
        List<? extends C1FME> list = ((C792860Uwj) aObjectS185S0100000_50.l0).LIZ.LIZLLL;
        if (list != null && list.contains(pair.getSecond())) {
            final C792860Uwj c792860Uwj = (C792860Uwj) aObjectS185S0100000_50.l0;
            final String triggerFrom = (String) pair.getFirst();
            final C1FME trigger = (C1FME) pair.getSecond();
            c792860Uwj.getClass();
            Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            C1BUH c1buh = C1BUH.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startCheck. sceneId:");
            sb.append(c792860Uwj.LIZ.LIZ);
            sb.append(" from:");
            sb.append(triggerFrom);
            sb.append(", trigger:");
            sb.append(trigger.getName());
            c1buh.LIZLLL("HPErrorHandler", StringBuilderCache.release(sb));
            try {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                C2309591FLu c2309591FLu = c792860Uwj.LIZ;
                InterfaceC2309501FLl interfaceC2309501FLl = c2309591FLu.LIZIZ;
                if (interfaceC2309501FLl != null) {
                    interfaceC2309501FLl.LIZ(c2309591FLu.LIZ, trigger, new Function1<C966040b8Z, Unit>() { // from class: com.ss.android.ugc.aweme.errorhandler.HPErrorHandler$startCheck$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C966040b8Z c966040b8Z) throws JSONException {
                            Object objCreateFailure2;
                            C966040b8Z c966040b8Z2 = c966040b8Z;
                            ConcurrentHashSet<String> concurrentHashSet = C2309601FLv.LIZ;
                            C2309601FLv.LIZIZ("checkError", c792860Uwj.LIZ.LIZ, triggerFrom, trigger, SystemClock.elapsedRealtime() - jElapsedRealtime);
                            if (c966040b8Z2 != null && c966040b8Z2.LIZ) {
                                C792860Uwj c792860Uwj2 = c792860Uwj;
                                String str = triggerFrom;
                                C1FME c1fme = trigger;
                                c792860Uwj2.getClass();
                                C1BUH c1buh2 = C1BUH.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onErrorHappen. sceneId:");
                                sb2.append(c792860Uwj2.LIZ.LIZ);
                                sb2.append(" from:");
                                sb2.append(str);
                                sb2.append(", trigger:");
                                sb2.append(c1fme.getName());
                                c1buh2.LIZLLL("HPErrorHandler", StringBuilderCache.release(sb2));
                                try {
                                    String str2 = c792860Uwj2.LIZ.LIZ;
                                    Map<String, Object> mapEmptyMap = c966040b8Z2.LIZJ;
                                    if (mapEmptyMap == null) {
                                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                    }
                                    C2309601FLv.LIZ(str2, str, c1fme, mapEmptyMap);
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                    C2309591FLu c2309591FLu2 = c792860Uwj2.LIZ;
                                    InterfaceC964000b5H interfaceC964000b5H = c2309591FLu2.LIZJ;
                                    if (interfaceC964000b5H != null) {
                                        interfaceC964000b5H.LIZ(c2309591FLu2.LIZ, c966040b8Z2.LIZIZ, new ALambdaS130S1200000_50(c792860Uwj2, str, c1fme, 4));
                                    }
                                    C2309601FLv.LIZIZ("doRecover", c792860Uwj2.LIZ.LIZ, str, c1fme, SystemClock.elapsedRealtime() - jElapsedRealtime2);
                                    objCreateFailure2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.err.hpe", "oerhap1", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C1BUH.LIZIZ.LIZIZ("HPErrorHandler", "doRecover failed. sceneId:" + c792860Uwj2.LIZ.LIZ + " from:" + str + " trigger:" + c1fme.getName(), thM1869exceptionOrNullimpl);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.err.hpe", "stch", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1BUH c1buh2 = C1BUH.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startCheck failed. sceneId:");
                sb2.append(c792860Uwj.LIZ.LIZ);
                sb2.append(" from:");
                sb2.append(triggerFrom);
                sb2.append(" trigger:");
                sb2.append(trigger.getName());
                c1buh2.LIZIZ("HPErrorHandler", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
            }
        }
    }

    public static final void onChanged$21(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        AuthCodeResponse authCodeResponse = (AuthCodeResponse) obj;
        AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) aObjectS185S0100000_50.l0;
        Intrinsics.checkNotNull(authCodeResponse);
        AuthorizationRequest authorizationRequestLJIIJ = authLevelViewModel.cl1().LJIIJ();
        if (authorizationRequestLJIIJ != null) {
            if (authCodeResponse.success) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get auth code success, authCode=");
                sb.append(authCodeResponse.authCode);
                C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                sendAuth$Response.authCode = authCodeResponse.authCode;
                if (!TextUtils.isEmpty(authorizationRequestLJIIJ.state)) {
                    sendAuth$Response.LIZ = authorizationRequestLJIIJ.state;
                }
                String value = authLevelViewModel.k.getValue();
                if (value == null) {
                    value = "";
                }
                sendAuth$Response.grantedPermissions = value;
                sendAuth$Response.errorCode = 0;
                InterfaceC2334821GKv interfaceC2334821GKv = authLevelViewModel.f11479O;
                if (interfaceC2334821GKv != null) {
                    interfaceC2334821GKv.onAuthSuccess(sendAuth$Response);
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get auth code fail, errCode=");
            sb2.append(authCodeResponse.errorCode);
            sb2.append(" errMsg=");
            sb2.append(authCodeResponse.errorMessage);
            C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb2));
            SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
            sendAuth$Response2.errorCode = authCodeResponse.errorCode;
            sendAuth$Response2.errorMsg = authCodeResponse.errorMessage;
            InterfaceC2334821GKv interfaceC2334821GKv2 = authLevelViewModel.f11479O;
            if (interfaceC2334821GKv2 == null) {
                return;
            }
            interfaceC2334821GKv2.onAuthFailed(sendAuth$Response2);
        }
    }

    public static final void onChanged$24(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        AuthCodeResponse authCodeResponse = (AuthCodeResponse) obj;
        AuthSilentViewModel authSilentViewModel = (AuthSilentViewModel) aObjectS185S0100000_50.l0;
        Intrinsics.checkNotNull(authCodeResponse);
        AuthorizationRequest authorizationRequestLJIIJ = authSilentViewModel.cl1().LJIIJ();
        if (authorizationRequestLJIIJ != null) {
            if (authCodeResponse.success) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get auth code success, authCode=");
                sb.append(authCodeResponse.authCode);
                C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb));
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                sendAuth$Response.authCode = authCodeResponse.authCode;
                if (!TextUtils.isEmpty(authorizationRequestLJIIJ.state)) {
                    sendAuth$Response.LIZ = authorizationRequestLJIIJ.state;
                }
                String value = authSilentViewModel.k.getValue();
                if (value == null) {
                    value = "";
                }
                sendAuth$Response.grantedPermissions = value;
                sendAuth$Response.errorCode = 0;
                C1GL6 c1gl6 = authSilentViewModel.x;
                if (c1gl6 != null) {
                    c1gl6.onAuthSuccess(sendAuth$Response);
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get auth code fail, errCode=");
            sb2.append(authCodeResponse.errorCode);
            sb2.append(" errMsg=");
            sb2.append(authCodeResponse.errorMessage);
            C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb2));
            SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
            sendAuth$Response2.errorCode = authCodeResponse.errorCode;
            sendAuth$Response2.errorMsg = authCodeResponse.errorMessage;
            C1GL6 c1gl62 = authSilentViewModel.x;
            if (c1gl62 == null) {
                return;
            }
            c1gl62.onAuthFailed(sendAuth$Response2);
        }
    }

    public static final void onChanged$3(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        int i;
        String strValueOf;
        int i2;
        Triple triple = (Triple) obj;
        final int iIntValue = ((Number) triple.getFirst()).intValue();
        final MaterialSelectedState state = (MaterialSelectedState) triple.getSecond();
        final Object third = triple.getThird();
        C1FU6 c1fu6 = (C1FU6) aObjectS185S0100000_50.l0;
        c1fu6.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        TextView textView = c1fu6.LJIILJJIL;
        if (textView != null) {
            if (state.isSelected()) {
                i2 = c1fu6.LJIIL.LIZ;
            } else {
                i2 = c1fu6.LJIIL.LIZIZ;
            }
            textView.setText(i2);
        }
        if (!c1fu6.LJIIL.LIZLLL && c1fu6.LJIIJJI) {
            if (state.isSelected() && iIntValue >= 0) {
                strValueOf = String.valueOf(iIntValue + 1);
            } else {
                strValueOf = "";
            }
            TextView textView2 = c1fu6.LJIILL;
            if (textView2 != null) {
                textView2.setText(strValueOf);
            }
        }
        C1FU7 c1fu7 = c1fu6.LJIIL;
        if (state.isSelected()) {
            i = c1fu7.LJ;
        } else {
            i = c1fu7.LJFF;
        }
        TextView textView3 = c1fu6.LJIILL;
        if (textView3 != null) {
            textView3.setBackgroundResource(i);
        }
        final C1FU6 c1fu62 = (C1FU6) aObjectS185S0100000_50.l0;
        if (c1fu62.LJIIL.LIZJ) {
            if (!state.isSelected()) {
                InterfaceC568420MAz<DATA> interfaceC568420MAz = c1fu62.LIZJ;
                if (interfaceC568420MAz != 0) {
                    interfaceC568420MAz.gs0(third, new Function1<Boolean, Unit>() { // from class: com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewSelectorView$tryPreCheckValid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            if (bool.booleanValue()) {
                                c1fu62.LJIIJ(state, false);
                            } else {
                                c1fu62.LJIIJ(state, true);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                return;
            }
            c1fu62.LJIIJ(state, true);
        }
    }

    public static final void onChanged$34(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        HandlerC285110Azi handlerC285110Azi;
        String effectId;
        C1FCR c1fcr = (C1FCR) obj;
        if (c1fcr != null) {
            UploadPicStickerARPresenter uploadPicStickerARPresenter = (UploadPicStickerARPresenter) aObjectS185S0100000_50.l0;
            int i = c1fcr.LIZ;
            if (i != 30) {
                if (i == 31) {
                    if (TextUtils.isEmpty(uploadPicStickerARPresenter.f12853Y) || Intrinsics.areEqual(uploadPicStickerARPresenter.f12853Y, c1fcr.LIZIZ)) {
                        C1FCM c1fcm = uploadPicStickerARPresenter.V;
                        if (c1fcm != null) {
                            c1fcm.LJJI = true;
                            c1fcm.LJJ.dismiss();
                        }
                        Function2<Long, String, Unit> function2 = uploadPicStickerARPresenter.l;
                        if (function2 != null) {
                            Long lValueOf = Long.valueOf(System.currentTimeMillis() - uploadPicStickerARPresenter.Z);
                            Effect effect = uploadPicStickerARPresenter.T;
                            if (effect != null) {
                                effectId = effect.getEffectId();
                            } else {
                                effectId = null;
                            }
                            function2.invoke(lValueOf, effectId);
                        }
                        C1FCQ c1fcq = uploadPicStickerARPresenter.i;
                        if (c1fcq != null) {
                            c1fcq.LIZ(false, uploadPicStickerARPresenter.L0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            uploadPicStickerARPresenter.Z = System.currentTimeMillis();
            final C1FCM c1fcm2 = uploadPicStickerARPresenter.V;
            if (c1fcm2 != null && (handlerC285110Azi = uploadPicStickerARPresenter.y2) != null && (!c1fcm2.LJIIJJI.isFinishing()) && !c1fcm2.LJJ.isShowing()) {
                handlerC285110Azi.postDelayed(new Runnable() { // from class: X.1FCP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!c1fcm2.LJIIJJI.isFinishing()) {
                            C1FCM c1fcm3 = c1fcm2;
                            if (c1fcm3.LJJI) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1fcm3.LJJ);
                                    c1fcm2.LJJI = false;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.upl9.ui.UploadPicStickerMattingView$showContactDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }
                    }
                }, 300L);
            }
            uploadPicStickerARPresenter.f12853Y = c1fcr.LIZIZ;
            C1FCQ c1fcq2 = uploadPicStickerARPresenter.i;
            if (c1fcq2 == null) {
                return;
            }
            c1fcq2.LIZ(true, uploadPicStickerARPresenter.L0);
        }
    }

    public static final void onChanged$18(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        RiskLevel riskLevel;
        Integer numLJ;
        String strLIZ;
        String strLIZ2;
        JSONObject jSONObject;
        String strJoinToString$default;
        C19926412r5 c19926412r5LJFF;
        Map<String, String> mapLIZIZ;
        Set<String> setKeySet;
        C19926412r5 c19926412r5LJFF2;
        Map<String, String> mapLIZ;
        Set<String> setKeySet2;
        C19926412r5 c19926412r5LJFF3;
        Map<String, Object> mapLIZLLL;
        C19926412r5 c19926412r5LJFF4;
        Map<String, String> mapLIZJ;
        Set<String> setKeySet3;
        Integer numLJ2;
        C19927012rB c19927012rB = (C19927012rB) obj;
        AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) aObjectS185S0100000_50.l0;
        Intrinsics.checkNotNull(c19927012rB);
        authLevelViewModel.getClass();
        C535900KtF.LJ("AUTH_AuthViewModel", "onQrCodeStateGet");
        if (c19927012rB.LIZIZ) {
            C2334741GKn c2334741GKn = authLevelViewModel.g;
            C19926312r4 c19926312r4LIZ = c19927012rB.LIZ();
            if (c19926312r4LIZ != null && (numLJ2 = c19926312r4LIZ.LJ()) != null && numLJ2.intValue() == 2) {
                riskLevel = RiskLevel.LOW;
            } else {
                C19926312r4 c19926312r4LIZ2 = c19927012rB.LIZ();
                if (c19926312r4LIZ2 != null && (numLJ = c19926312r4LIZ2.LJ()) != null && numLJ.intValue() == 3) {
                    riskLevel = RiskLevel.HIGH;
                } else {
                    riskLevel = RiskLevel.NONE;
                }
            }
            c2334741GKn.LJI(riskLevel);
            C2334741GKn c2334741GKn2 = authLevelViewModel.g;
            RiskSource riskSource = RiskSource.SCAN_QR_CODE;
            c2334741GKn2.getClass();
            C2334741GKn c2334741GKn3 = authLevelViewModel.g;
            C19926312r4 c19926312r4LIZ3 = c19927012rB.LIZ();
            String strJoinToString$default2 = null;
            if (c19926312r4LIZ3 != null) {
                strLIZ = c19926312r4LIZ3.LIZ();
            } else {
                strLIZ = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                C19926312r4 c19926312r4LIZ4 = c19927012rB.LIZ();
                if (c19926312r4LIZ4 != null) {
                    strLIZ2 = c19926312r4LIZ4.LIZ();
                } else {
                    strLIZ2 = null;
                }
            } else {
                strLIZ2 = "未知";
            }
            c2334741GKn3.LJFF(strLIZ2);
            AuthorizationRequest authorizationRequestLJIIJ = authLevelViewModel.cl1().LJIIJ();
            if (authorizationRequestLJIIJ != null) {
                HashSet hashSet = new HashSet();
                C19926312r4 c19926312r4LIZ5 = c19927012rB.LIZ();
                if (c19926312r4LIZ5 != null && (c19926412r5LJFF4 = c19926312r4LIZ5.LJFF()) != null && (mapLIZJ = c19926412r5LJFF4.LIZJ()) != null && (setKeySet3 = mapLIZJ.keySet()) != null) {
                    hashSet.addAll(setKeySet3);
                }
                C19926312r4 c19926312r4LIZ6 = c19927012rB.LIZ();
                if (c19926312r4LIZ6 != null && (c19926412r5LJFF3 = c19926312r4LIZ6.LJFF()) != null && (mapLIZLLL = c19926412r5LJFF3.LIZLLL()) != null) {
                    jSONObject = new JSONObject(mapLIZLLL);
                } else {
                    jSONObject = null;
                }
                Set<String> set = new C19525811Kr(jSONObject).LIZ;
                if (set != null) {
                    hashSet.addAll(set);
                }
                authorizationRequestLJIIJ.scope = CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                C19926312r4 c19926312r4LIZ7 = c19927012rB.LIZ();
                if (c19926312r4LIZ7 != null && (c19926412r5LJFF2 = c19926312r4LIZ7.LJFF()) != null && (mapLIZ = c19926412r5LJFF2.LIZ()) != null && (setKeySet2 = mapLIZ.keySet()) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setKeySet2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                authorizationRequestLJIIJ.optionalScope1 = strJoinToString$default;
                C19926312r4 c19926312r4LIZ8 = c19927012rB.LIZ();
                if (c19926312r4LIZ8 != null && (c19926412r5LJFF = c19926312r4LIZ8.LJFF()) != null && (mapLIZIZ = c19926412r5LJFF.LIZIZ()) != null && (setKeySet = mapLIZIZ.keySet()) != null) {
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(setKeySet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                authorizationRequestLJIIJ.optionalScope0 = strJoinToString$default2;
            }
            authLevelViewModel.Gl1(false);
            return;
        }
        InterfaceC2334821GKv interfaceC2334821GKv = authLevelViewModel.f11479O;
        if (interfaceC2334821GKv == null) {
            return;
        }
        SendAuth$Response sendAuth$Response = new SendAuth$Response();
        sendAuth$Response.errorCode = c19927012rB.LIZJ;
        sendAuth$Response.errorMsg = c19927012rB.LIZIZ();
        interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$26(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        CategoryEffectModel categoryEffectModel;
        List<Effect> effects;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            if (((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJJJZI && (categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ) != null && (effects = categoryEffectModel.getEffects()) != null) {
                BaseStickerSourceManager baseStickerSourceManager = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                int iLJIIL = baseStickerSourceManager.LJIIL();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : effects) {
                    if (!baseStickerSourceManager.LJIIIZ((Effect) obj2)) {
                        arrayList.add(obj2);
                    }
                    if (arrayList.size() >= iLJIIL) {
                        break;
                    }
                }
                ((ArrayList) baseStickerSourceManager.LJJIJ).clear();
                List<C2301281Evj> list = baseStickerSourceManager.LJJIJ;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C2301281Evj((Effect) it.next()));
                }
                ((ArrayList) list).addAll(arrayList2);
                baseStickerSourceManager.LJJJLZIJ = ((ArrayList) baseStickerSourceManager.LJJIJ).isEmpty();
            }
            ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJ();
            if ((!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) && ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZ()) {
                BaseStickerSourceManager baseStickerSourceManager2 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager2.LJJJJZI) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager2, false, false, false, baseStickerSourceManager2.LJJJJZ, false, 55);
                    ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                    return;
                }
                return;
            }
            return;
        }
        if (status == LiveDataWrapper.STATUS.ERROR) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch favorite stickers error, error response: ");
            sb.append(liveDataWrapper.LIZ);
            sb.append(", error msg:");
            sb.append(liveDataWrapper.LIZLLL.getMessage());
            C707190Rhq.LIZ(StringBuilderCache.release(sb));
            if (!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) {
                BaseStickerSourceManager baseStickerSourceManager3 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager3.LJJJJZI) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager3, false, false, false, baseStickerSourceManager3.LJJJJZ, false, 54);
                    ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$28(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        CategoryEffectModel categoryEffectModel;
        List<Effect> effects;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            if (((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJJJZI && (categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ) != null && (effects = categoryEffectModel.getEffects()) != null) {
                BaseStickerSourceManager baseStickerSourceManager = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                int iLJIIL = baseStickerSourceManager.LJIIL();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : effects) {
                    Effect effect = (Effect) obj2;
                    if (!baseStickerSourceManager.LJIIIZ(effect) && !baseStickerSourceManager.LJIIZILJ(effect)) {
                        arrayList.add(obj2);
                    }
                    if (arrayList.size() >= iLJIIL) {
                        break;
                    }
                }
                ((ArrayList) baseStickerSourceManager.LJJIJL).clear();
                List<C2301271Evi> list = baseStickerSourceManager.LJJIJL;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C2301271Evi((Effect) it.next()));
                }
                ((ArrayList) list).addAll(arrayList2);
                baseStickerSourceManager.LJJJZ = ((ArrayList) baseStickerSourceManager.LJJIJL).isEmpty();
            }
            ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJ();
            if ((!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) && ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZIZ()) {
                BaseStickerSourceManager baseStickerSourceManager2 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager2.LJJJJZI) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager2, false, false, false, baseStickerSourceManager2.LJJJJZ, false, 55);
                    ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                    return;
                }
                return;
            }
            return;
        }
        if (status == LiveDataWrapper.STATUS.ERROR) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch recent used stickers error, error response: ");
            sb.append(liveDataWrapper.LIZ);
            sb.append(", error msg:");
            sb.append(liveDataWrapper.LIZLLL.getMessage());
            C707190Rhq.LIZ(StringBuilderCache.release(sb));
            if (!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) {
                BaseStickerSourceManager baseStickerSourceManager3 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager3.LJJJJZI) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager3, false, false, false, baseStickerSourceManager3.LJJJJZ, false, 54);
                    ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$29(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        CategoryEffectModel categoryEffectModel;
        List<Effect> effects;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            if (((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJJJZI && (categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ) != null && (effects = categoryEffectModel.getEffects()) != null) {
                BaseStickerSourceManager baseStickerSourceManager = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                int size = effects.size();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : effects) {
                    if (!baseStickerSourceManager.LJIIIZ((Effect) obj2)) {
                        arrayList.add(obj2);
                    }
                    if (arrayList.size() >= size) {
                        break;
                    }
                }
                ((ArrayList) baseStickerSourceManager.LJJIZ).clear();
                List<C2301251Evg> list = baseStickerSourceManager.LJJIZ;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C2301251Evg((Effect) it.next(), baseStickerSourceManager.LIZJ.LJJIJIIJI.invoke().getSecond()));
                }
                ((ArrayList) list).addAll(arrayList2);
                baseStickerSourceManager.LJJLI = ((ArrayList) baseStickerSourceManager.LJJIZ).isEmpty();
            }
            ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJ();
            if ((!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) && ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZJ()) {
                BaseStickerSourceManager baseStickerSourceManager2 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager2.LJJJJZI) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager2, false, false, false, baseStickerSourceManager2.LJJJJZ, false, 55);
                    ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                    return;
                }
                return;
            }
            return;
        }
        if (status == LiveDataWrapper.STATUS.ERROR) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch recommend for photo stickers error, error response: ");
            sb.append(liveDataWrapper.LIZ);
            sb.append(", error msg:");
            sb.append(liveDataWrapper.LIZLLL.getMessage());
            C707190Rhq.LIZ(StringBuilderCache.release(sb));
            if (!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) {
                BaseStickerSourceManager baseStickerSourceManager3 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager3.LJJJJZI) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager3, false, false, false, baseStickerSourceManager3.LJJJJZ, false, 23);
                    ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$32(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        boolean z;
        TemplatesPanelModel templatesPanelModelLIZ;
        List<TemplateItem> templateItemList;
        List<TemplateItem> templateItemList2;
        String second;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            C2306281F9b c2306281F9b = (C2306281F9b) liveDataWrapper.LIZ;
            if (c2306281F9b != null && (templatesPanelModelLIZ = c2306281F9b.LIZ()) != null) {
                BaseStickerSourceManager baseStickerSourceManager = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager.LJIJJ()) {
                    ((ArrayList) baseStickerSourceManager.LJJIJLIJ).clear();
                    DefaultTemplates defaultTemplates = templatesPanelModelLIZ.getDefaultTemplates();
                    if (defaultTemplates != null && (templateItemList2 = defaultTemplates.getTemplateItemList()) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(templateItemList2, 10));
                        Iterator<T> it = templateItemList2.iterator();
                        while (it.hasNext()) {
                            ImageEffect imageEffect = new ImageEffect((TemplateItem) it.next(), null, 0L, 0L, 0L, 0L, 0L, false);
                            Pair<String, String> pairInvoke = baseStickerSourceManager.LIZJ.LJJ.invoke();
                            if (pairInvoke == null || (second = pairInvoke.getSecond()) == null) {
                                second = "";
                            }
                            arrayList.add(new C2301241Evf(imageEffect, second));
                        }
                        ((ArrayList) baseStickerSourceManager.LJJIJLIJ).addAll(arrayList);
                    }
                    baseStickerSourceManager.LJJL = ((ArrayList) baseStickerSourceManager.LJJIJLIJ).isEmpty();
                } else {
                    ((ArrayList) baseStickerSourceManager.LJJIJIIJI).clear();
                    DefaultTemplates defaultTemplates2 = templatesPanelModelLIZ.getDefaultTemplates();
                    if (defaultTemplates2 != null && (templateItemList = defaultTemplates2.getTemplateItemList()) != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(templateItemList, 10));
                        Iterator<T> it2 = templateItemList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new SlipEffect.SlipHotEffect(new ImageEffect((TemplateItem) it2.next(), null, 0L, 0L, 0L, 0L, 0L, false), baseStickerSourceManager.LIZJ.LJJI.invoke().getSecond()));
                        }
                        ((ArrayList) baseStickerSourceManager.LJJIJIIJI).addAll(arrayList2);
                    }
                }
            }
            ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJ();
            boolean z2 = !((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty();
            if (((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIII()) {
                boolean zLIZLLL = ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZLLL();
                boolean zLIZ = ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZ();
                boolean zLIZIZ = ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZIZ();
                BaseStickerSourceManager baseStickerSourceManager2 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (!baseStickerSourceManager2.LJJJJZI && !baseStickerSourceManager2.LJJJLL) {
                    z = false;
                } else {
                    z = true;
                }
                if (z2 && zLIZLLL && zLIZ && zLIZIZ && z) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager2, false, false, false, baseStickerSourceManager2.LJJJJZ, false, 55);
                    ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                    return;
                }
                return;
            }
            if (!z2) {
                return;
            }
            BaseStickerSourceManager baseStickerSourceManager3 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
            if (!baseStickerSourceManager3.LJJJJZI) {
                return;
            }
            BaseStickerSourceManager.LJIL(baseStickerSourceManager3, false, false, false, baseStickerSourceManager3.LJJJJZ, false, 55);
            ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
            return;
        }
        if (status == LiveDataWrapper.STATUS.ERROR) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch single left stickers error, error response: ");
            sb.append(liveDataWrapper.LIZ);
            sb.append(", error msg:");
            sb.append(liveDataWrapper.LIZLLL.getMessage());
            C707190Rhq.LIZ(StringBuilderCache.release(sb));
            if (((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZIZ.getStateView() == CommonUiState.LOADING) {
                if (!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) {
                    BaseStickerSourceManager baseStickerSourceManager4 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                    if (baseStickerSourceManager4.LJJJJZI) {
                        BaseStickerSourceManager.LJIL(baseStickerSourceManager4, false, false, false, baseStickerSourceManager4.LJJJJZ, false, 54);
                        ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                        return;
                    }
                }
                ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZIZ.changeStateView(CommonUiState.ERROR);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$17(Y.AObjectS185S0100000_50 r11, java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS185S0100000_50.onChanged$17(Y.AObjectS185S0100000_50, java.lang.Object):void");
    }

    public static final void onChanged$19(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) throws Throwable {
        boolean z;
        final AuthorizationRequest authorizationRequestLJIIJ;
        final int i;
        List<Pair<String, String>> list;
        Object next;
        C1GKQ c1gkq;
        ScopeInfo scopeInfo;
        String replaceScope;
        String replaceScope2;
        HashMap<String, ScopeInfo> mapLIZLLL;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334611GKa c2334611GKaLJIIIZ;
        HashMap<String, ScopeInfo> mapLIZLLL2;
        AuthInfoV4Response value;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        Comment commentLIZLLL;
        Integer showCommentStatus;
        Context applicationContext;
        String str = (String) obj;
        final AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) aObjectS185S0100000_50.l0;
        if (authLevelViewModel.pl1()) {
            String string = null;
            if (StringUtilsKt.isNonNullOrEmpty(str) && authLevelViewModel.S && (value = authLevelViewModel.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI2 = value.LJJLIIIJLJLI()) != null && (commentLIZLLL = c2334661GKfLJJLIIIJLJLI2.LIZLLL()) != null && (showCommentStatus = commentLIZLLL.getShowCommentStatus()) != null && showCommentStatus.intValue() == 29002012) {
                FragmentActivity fragmentActivity = authLevelViewModel.e.get();
                if (fragmentActivity != null && (applicationContext = fragmentActivity.getApplicationContext()) != null) {
                    FragmentActivity fragmentActivity2 = authLevelViewModel.e.get();
                    if (fragmentActivity2 != null) {
                        string = fragmentActivity2.getString(R.string.__res_0x7f116500);
                    }
                    DuxToast.showText(applicationContext, string);
                }
                InterfaceC2334821GKv interfaceC2334821GKv = authLevelViewModel.f11479O;
                if (interfaceC2334821GKv != null) {
                    SendAuth$Response sendAuth$Response = new SendAuth$Response();
                    sendAuth$Response.errorCode = 30004;
                    sendAuth$Response.errorMsg = "当前处于预览模式，不可授权";
                    interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
                }
                C535900KtF.LJ("AUTH_AuthViewModel", "scopes is empty, so user cancel grant");
                return;
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    String string2 = StringsKt__StringsKt.trim((CharSequence) it.next()).toString();
                    AuthInfoV4Response value2 = authLevelViewModel.i.getValue();
                    if (value2 != null && (c2334661GKfLJJLIIIJLJLI = value2.LJJLIIIJLJLI()) != null && (c2334611GKaLJIIIZ = c2334661GKfLJJLIIIJLJLI.LJIIIZ()) != null && (mapLIZLLL2 = c2334611GKaLJIIIZ.LIZLLL()) != null) {
                        scopeInfo = mapLIZLLL2.get(string2);
                    } else {
                        scopeInfo = null;
                    }
                    Lazy<HashMap<String, String>> lazy = LocalAuthorizedScopesManager.LIZ;
                    if (C1791420wbp.LIZ().LJ() && (mapLIZLLL = C1791420wbp.LIZ().LIZLLL()) != null && mapLIZLLL.containsKey(string2)) {
                        C1791410wbo.LIZLLL(authLevelViewModel.cl1().LIZJ(), string2, true);
                    } else if (scopeInfo != null && (replaceScope = scopeInfo.getReplaceScope()) != null && replaceScope.length() != 0) {
                        if (scopeInfo == null || (replaceScope2 = scopeInfo.getReplaceScope()) == null) {
                            replaceScope2 = "";
                        }
                        hashSet.add(replaceScope2);
                        hashSet2.add(string2);
                    } else {
                        hashSet.add(string2);
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            if (!hashSet2.isEmpty()) {
                jSONObject.put("replaced_scope", CollectionsKt___CollectionsKt.joinToString$default(hashSet2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            Object obj2 = ((LinkedHashMap) authLevelViewModel.L).get("follow");
            if ((obj2 instanceof C1GKQ) && (c1gkq = (C1GKQ) obj2) != null) {
                jSONObject.put("auth_token", c1gkq.LIZLLL);
                jSONObject.put("commit_follow", c1gkq.LIZ ? 1 : 0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user grant end, selectScopes=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(authLevelViewModel.h, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append(" grantedScopes=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append(" replacedScopes=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(hashSet2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
            AuthLevelViewModel.AUTHFROM authfromLJIILJJIL = authLevelViewModel.cl1().LJIILJJIL();
            AuthLevelViewModel.AUTHFROM authfrom = AuthLevelViewModel.AUTHFROM.QR_CODE;
            if (authfromLJIILJJIL == authfrom) {
                C19927012rB value3 = authLevelViewModel.D.getValue();
                if (value3 != null && (list = value3.LJ) != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((Pair) next).getFirst(), "x-tt-passport-auth-state")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pair pair = (Pair) next;
                    if (pair != null) {
                        string = (String) pair.getSecond();
                    }
                }
                final String strLJIIJJI = authLevelViewModel.cl1().LJIIJJI();
                if (strLJIIJJI == null) {
                    strLJIIJJI = "";
                }
                final String scopes = CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                if (str != null && str.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("confirmQrScan  scopes=");
                sb2.append(scopes);
                sb2.append(" passportAuthState=");
                sb2.append(string);
                C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb2));
                authLevelViewModel.dl1().LJIILIIL("request_confirm_qrcode", StageType.Net);
                final boolean z2 = authLevelViewModel.P;
                Intrinsics.checkNotNullParameter(scopes, "scopes");
                final String str2 = string;
                Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VcQ
                    public final /* synthetic */ String LIZ = "";

                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(final SingleEmitter<C19927012rB> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        HashMap map = new HashMap();
                        map.put("ticket", this.LIZ);
                        map.put("token", strLJIIJJI);
                        map.put("scopes", scopes);
                        map.put("skip_confirm", String.valueOf(z2));
                        map.put("decision", String.valueOf(i));
                        map.put("biz_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        HashMap map2 = new HashMap();
                        String str3 = str2;
                        if (str3 != null) {
                            map2.put("x-tt-passport-auth-state", str3);
                        }
                        BDAccountDelegate.getCommonRequestProxy().LIZ("/passport/open/confirm_qrcode/", map2, map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VcO
                            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                            public final void onResponse(BaseApiResponse baseApiResponse) {
                                JSONObject jSONObject2 = null;
                                if (baseApiResponse != null) {
                                    try {
                                        jSONObject2 = baseApiResponse.result;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.n.PassportAuthApi$confirmQroceAuthorize$1$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    }
                                }
                                C19927012rB c19927012rB = (C19927012rB) GsonUtil.fromJson(String.valueOf(jSONObject2), C19927012rB.class);
                                if (c19927012rB != null) {
                                    emitter.onSuccess(c19927012rB);
                                    return;
                                }
                                emitter.onError(new Exception("parse response error"));
                            }
                        });
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                singleCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C19927012rB>() { // from class: X.12r9
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        String string3;
                        Intrinsics.checkNotNullParameter(e, "e");
                        C19927012rB c19927012rB = new C19927012rB();
                        AuthLevelViewModel authLevelViewModel2 = authLevelViewModel;
                        c19927012rB.LIZJ = -3;
                        FragmentActivity fragmentActivity3 = authLevelViewModel2.e.get();
                        if (fragmentActivity3 == null || (string3 = fragmentActivity3.getString(R.string.__res_0x7f116514)) == null) {
                            string3 = "";
                        }
                        c19927012rB.LIZJ(string3);
                        ((LiveData) authLevelViewModel2.F.getValue()).postValue(c19927012rB);
                        authLevelViewModel.dl1().LJ("request_confirm_qrcode");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(C19927012rB c19927012rB) {
                        String string3;
                        FragmentActivity fragmentActivity3;
                        C19927012rB t2 = c19927012rB;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        boolean zEquals = TextUtils.equals("success", t2.LIZIZ());
                        t2.LIZIZ = zEquals;
                        String str3 = "";
                        if (!zEquals) {
                            C19926312r4 c19926312r4LIZ = t2.LIZ();
                            if (c19926312r4LIZ != null) {
                                AuthLevelViewModel authLevelViewModel2 = authLevelViewModel;
                                t2.LIZJ = c19926312r4LIZ.LIZLLL();
                                String strLIZJ = c19926312r4LIZ.LIZJ();
                                if (strLIZJ != null || ((fragmentActivity3 = authLevelViewModel2.e.get()) != null && (strLIZJ = fragmentActivity3.getString(R.string.__res_0x7f116514)) != null)) {
                                    str3 = strLIZJ;
                                }
                                t2.LIZJ(str3);
                            }
                        } else if (scopes.length() == 0) {
                            t2.LIZIZ = false;
                            t2.LIZJ = -2;
                            FragmentActivity fragmentActivity4 = authLevelViewModel.e.get();
                            if (fragmentActivity4 != null && (string3 = fragmentActivity4.getString(R.string.__res_0x7f11651f)) != null) {
                                str3 = string3;
                            }
                            t2.LIZJ(str3);
                        }
                        authLevelViewModel.dl1().LJ("request_confirm_qrcode");
                        ((LiveData) authLevelViewModel.F.getValue()).postValue(t2);
                    }
                });
                return;
            }
            if (str != null && str.length() != 0) {
                if (authLevelViewModel.cl1().LJIILJJIL() == authfrom || (authorizationRequestLJIIJ = authLevelViewModel.cl1().LJIIJ()) == null) {
                    return;
                }
                final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                final HashMap map = new HashMap();
                map.put("biz_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                authLevelViewModel.dl1().LJIILIIL("request_passport_auth", StageType.Net);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("requestAuthCode, scope=");
                sb3.append(strJoinToString$default);
                C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb3));
                map.put("skip_confirm", String.valueOf(authLevelViewModel.P));
                List<String> list2 = authLevelViewModel.R;
                if (list2 != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("template_ids", CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    map.put("extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
                ((AwemeAuthorizePlatformDepend) authLevelViewModel.q.getValue()).LIZIZ.execute(new Runnable() { // from class: X.1GKj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        if (!map.containsKey("mix_mode")) {
                            map.put("mix_mode", ProfileManager.VERSION);
                        }
                        if (TextUtils.isEmpty(authorizationRequestLJIIJ.getCallerPackage())) {
                            HashMap<String, String> map2 = map;
                            if (authLevelViewModel.cl1().LJIILJJIL() == AuthLevelViewModel.AUTHFROM.QR_CODE) {
                                str3 = "qrcode";
                            } else {
                                str3 = "jsb";
                            }
                            map2.put("source", str3);
                        }
                        AuthCodeResponse authCodeResponseRequestGetAuthCodeV2 = ((C2360051HJw) authLevelViewModel.r.getValue()).requestGetAuthCodeV2(authorizationRequestLJIIJ, strJoinToString$default, "aweme.snssdk.com", null, map);
                        authLevelViewModel.dl1().LJ("request_passport_auth");
                        ((LiveData) authLevelViewModel.f11480m.getValue()).postValue(authCodeResponseRequestGetAuthCodeV2);
                    }
                });
                return;
            }
            InterfaceC2334821GKv interfaceC2334821GKv2 = authLevelViewModel.f11479O;
            if (interfaceC2334821GKv2 != null) {
                SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
                sendAuth$Response2.errorCode = -2;
                FragmentActivity fragmentActivity3 = authLevelViewModel.e.get();
                if (fragmentActivity3 != null) {
                    string = fragmentActivity3.getString(R.string.__res_0x7f11651f);
                }
                sendAuth$Response2.errorMsg = string;
                interfaceC2334821GKv2.onAuthFailed(sendAuth$Response2);
            }
            C535900KtF.LJ("AUTH_AuthViewModel", "scopes is empty, so user cancel grant");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x02a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$22(Y.AObjectS185S0100000_50 r11, java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS185S0100000_50.onChanged$22(Y.AObjectS185S0100000_50, java.lang.Object):void");
    }

    public static final void onChanged$23(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) throws JSONException {
        final AuthorizationRequest authorizationRequestLJIIJ;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334611GKa c2334611GKaLJIIIZ;
        HashMap<String, ScopeInfo> mapLIZLLL;
        ScopeInfo scopeInfo;
        String replaceScope;
        String replaceScope2;
        AuthInfoV4Response value;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        Comment commentLIZLLL;
        Integer showCommentStatus;
        Context applicationContext;
        String str = (String) obj;
        final AuthSilentViewModel authSilentViewModel = (AuthSilentViewModel) aObjectS185S0100000_50.l0;
        Intrinsics.checkNotNull(str);
        if (authSilentViewModel.pl1()) {
            String string = null;
            if (StringUtilsKt.isNonNullOrEmpty(str) && (value = authSilentViewModel.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI2 = value.LJJLIIIJLJLI()) != null && (commentLIZLLL = c2334661GKfLJJLIIIJLJLI2.LIZLLL()) != null && (showCommentStatus = commentLIZLLL.getShowCommentStatus()) != null && showCommentStatus.intValue() == 29002012) {
                FragmentActivity fragmentActivity = authSilentViewModel.e.get();
                if (fragmentActivity != null && (applicationContext = fragmentActivity.getApplicationContext()) != null) {
                    FragmentActivity fragmentActivity2 = authSilentViewModel.e.get();
                    if (fragmentActivity2 != null) {
                        string = fragmentActivity2.getString(R.string.__res_0x7f116500);
                    }
                    DuxToast.showText(applicationContext, string);
                }
                C1GL6 c1gl6 = authSilentViewModel.x;
                if (c1gl6 != null) {
                    SendAuth$Response sendAuth$Response = new SendAuth$Response();
                    sendAuth$Response.errorCode = 30004;
                    sendAuth$Response.errorMsg = "当前处于预览模式，不可授权";
                    c1gl6.onAuthFailed(sendAuth$Response);
                }
                C535900KtF.LJ("AuthSilentViewModel", "scopes is empty, so user cancel grant");
                return;
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            if (str != null && str.length() != 0) {
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    String string2 = StringsKt__StringsKt.trim((CharSequence) it.next()).toString();
                    AuthInfoV4Response value2 = authSilentViewModel.i.getValue();
                    if (value2 != null && (c2334661GKfLJJLIIIJLJLI = value2.LJJLIIIJLJLI()) != null && (c2334611GKaLJIIIZ = c2334661GKfLJJLIIIJLJLI.LJIIIZ()) != null && (mapLIZLLL = c2334611GKaLJIIIZ.LIZLLL()) != null && (scopeInfo = mapLIZLLL.get(string2)) != null && (replaceScope = scopeInfo.getReplaceScope()) != null && replaceScope.length() != 0) {
                        if (scopeInfo == null || (replaceScope2 = scopeInfo.getReplaceScope()) == null) {
                            replaceScope2 = "";
                        }
                        hashSet.add(replaceScope2);
                        hashSet2.add(string2);
                    } else {
                        hashSet.add(string2);
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            if (!hashSet2.isEmpty()) {
                jSONObject.put("replaced_scope", CollectionsKt___CollectionsKt.joinToString$default(hashSet2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user grant end, selectScopes=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(authSilentViewModel.h, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append(" grantedScopes=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append(" replacedScopes=");
            String string3 = null;
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(hashSet2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb));
            if (str != null && str.length() != 0) {
                if (authSilentViewModel.cl1().LJIILJJIL() == AuthLevelViewModel.AUTHFROM.QR_CODE || (authorizationRequestLJIIJ = authSilentViewModel.cl1().LJIIJ()) == null) {
                    return;
                }
                final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                final HashMap map = new HashMap();
                map.put("biz_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                authSilentViewModel.dl1().LJIILIIL("requestAuthCode", StageType.Net);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestAuthCode, scope=");
                sb2.append(strJoinToString$default);
                C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb2));
                map.put("skip_confirm", String.valueOf(authSilentViewModel.y));
                ((AwemeAuthorizePlatformDepend) authSilentViewModel.q.getValue()).LIZIZ.execute(new Runnable() { // from class: X.1GKk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2;
                        if (!map.containsKey("mix_mode")) {
                            map.put("mix_mode", ProfileManager.VERSION);
                        }
                        if (TextUtils.isEmpty(authorizationRequestLJIIJ.getCallerPackage())) {
                            HashMap<String, String> map2 = map;
                            if (authSilentViewModel.cl1().LJIILJJIL() == AuthLevelViewModel.AUTHFROM.QR_CODE) {
                                str2 = "qrcode";
                            } else {
                                str2 = "jsb";
                            }
                            map2.put("source", str2);
                        }
                        AuthCodeResponse authCodeResponseRequestGetAuthCodeV2 = ((C2360051HJw) authSilentViewModel.r.getValue()).requestGetAuthCodeV2(authorizationRequestLJIIJ, strJoinToString$default, "aweme.snssdk.com", null, map);
                        authSilentViewModel.dl1().LJ("requestAuthCode");
                        ((LiveData) authSilentViewModel.f11480m.getValue()).postValue(authCodeResponseRequestGetAuthCodeV2);
                    }
                });
                return;
            }
            C1GL6 c1gl62 = authSilentViewModel.x;
            if (c1gl62 != null) {
                SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
                sendAuth$Response2.errorCode = -2;
                FragmentActivity fragmentActivity3 = authSilentViewModel.e.get();
                if (fragmentActivity3 != null) {
                    string3 = fragmentActivity3.getString(R.string.__res_0x7f11651f);
                }
                sendAuth$Response2.errorMsg = string3;
                c1gl62.onAuthFailed(sendAuth$Response2);
            }
            C535900KtF.LJ("AuthSilentViewModel", "scopes is empty, so user cancel grant");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0309  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$27(Y.AObjectS185S0100000_50 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS185S0100000_50.onChanged$27(Y.AObjectS185S0100000_50, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$30(Y.AObjectS185S0100000_50 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS185S0100000_50.onChanged$30(Y.AObjectS185S0100000_50, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$31(AObjectS185S0100000_50 aObjectS185S0100000_50, Object obj) {
        String str;
        boolean z;
        DataInfos default_data;
        List<CKGenericTemplateModel> template_list;
        Pair pair = (Pair) obj;
        TemplateRequestModel templateRequestModel = (TemplateRequestModel) pair.getFirst();
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) pair.getSecond();
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        boolean z2 = true;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) liveDataWrapper.LIZ;
            if (genericTemplatePanelData != null && (default_data = genericTemplatePanelData.getDefault_data()) != null && (template_list = default_data.getTemplate_list()) != null) {
                BaseStickerSourceManager baseStickerSourceManager = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (baseStickerSourceManager.LJJIIJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch generic template result received, request = ");
                    sb.append(templateRequestModel);
                    sb.append(", response = ");
                    sb.append(template_list);
                    C707190Rhq.LIZ(StringBuilderCache.release(sb));
                    if (!templateRequestModel.getFetchDefaultEffect()) {
                        if ((!((ArrayList) baseStickerSourceManager.LJJIJIIJI).isEmpty()) && baseStickerSourceManager.LJIJI) {
                            C707190Rhq.LIZ("fetch generic template result received, editPageAIRecommendDataTimeOut = true, discard recommend result");
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(template_list, 10));
                        Iterator<T> it = template_list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new GenericTemplate((CKGenericTemplateModel) it.next()));
                        }
                        arrayList.addAll(arrayList2);
                        int iLJIIL = baseStickerSourceManager.LJIIL();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (!baseStickerSourceManager.LJIIIZ((Effect) next)) {
                                arrayList3.add(next);
                            }
                            if (arrayList3.size() >= iLJIIL) {
                                break;
                            }
                        }
                        ((ArrayList) baseStickerSourceManager.LJJJ).clear();
                        List<SlipEffect.SlipHotEffect> list = baseStickerSourceManager.LJJJ;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(new SlipEffect.SlipHotEffect((Effect) it3.next(), baseStickerSourceManager.LIZJ.LJJI.invoke().getSecond()));
                        }
                        ((ArrayList) list).addAll(arrayList4);
                        if (((ArrayList) baseStickerSourceManager.LJJJ).isEmpty()) {
                            C707190Rhq.LIZ("fetch generic template result received, but genericTemplateEffects is empty");
                            return;
                        }
                        if (baseStickerSourceManager.LJIJJLI) {
                            ((ArrayList) baseStickerSourceManager.LJJIJIIJI).clear();
                            ((ArrayList) baseStickerSourceManager.LJJIJIIJI).addAll(baseStickerSourceManager.LJJJ);
                            C707190Rhq.LIZ("recommend result received before panel opened, hotEffects = genericTemplateEffects");
                        } else {
                            List<SlipEffect.SlipHotEffect> list2 = baseStickerSourceManager.LJJIJIIJI;
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            Iterator it4 = ((ArrayList) list2).iterator();
                            while (it4.hasNext()) {
                                arrayList5.add(SlipEffect.SlipHotEffect.LIZ((SlipEffect.SlipHotEffect) it4.next()));
                            }
                            Pair<List<SlipEffect.SlipHotEffect>, List<SlipEffect.SlipHotEffect>> pairLJFF = baseStickerSourceManager.LJFF(arrayList5, baseStickerSourceManager.LJJJ);
                            List<SlipEffect.SlipHotEffect> first = pairLJFF.getFirst();
                            List<SlipEffect.SlipHotEffect> second = pairLJFF.getSecond();
                            ((ArrayList) baseStickerSourceManager.LJJIJIIJI).clear();
                            ((ArrayList) baseStickerSourceManager.LJJIJIIJI).addAll(CollectionsKt___CollectionsKt.plus((Collection) first, (Iterable) second));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("recommend result received after panel opened, hotEffects = realTop(size = ");
                            sb2.append(first.size());
                            sb2.append(") + realGenericTemplate(size = ");
                            sb2.append(second.size());
                            sb2.append(')');
                            C707190Rhq.LIZ(StringBuilderCache.release(sb2));
                        }
                        List<SlipEffect.SlipHotEffect> list3 = baseStickerSourceManager.LJJIJIIJI;
                        if (list3 != null && !((ArrayList) list3).isEmpty() && baseStickerSourceManager.LIZJ.LJJLIIIJJIZ.invoke().intValue() > 0) {
                            int size = ((ArrayList) baseStickerSourceManager.LJJIJIIJI).size();
                            for (int i = 0; i < size && i < baseStickerSourceManager.LIZJ.LJJLIIIJJIZ.invoke().intValue(); i++) {
                                baseStickerSourceManager.LJIJJLI(((SlipEffect.SlipHotEffect) ((ArrayList) baseStickerSourceManager.LJJIJIIJI).get(i)).LIZ);
                            }
                        }
                    } else if (!(!((ArrayList) baseStickerSourceManager.LJJJ).isEmpty()) && baseStickerSourceManager.LJJJJZI) {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(template_list, 10));
                        Iterator<T> it5 = template_list.iterator();
                        while (it5.hasNext()) {
                            arrayList7.add(new GenericTemplate((CKGenericTemplateModel) it5.next()));
                        }
                        arrayList6.addAll(arrayList7);
                        int iLJIIL2 = baseStickerSourceManager.LJIIL();
                        ArrayList arrayList8 = new ArrayList();
                        Iterator it6 = arrayList6.iterator();
                        while (it6.hasNext()) {
                            Object next2 = it6.next();
                            if (!baseStickerSourceManager.LJIIIZ((Effect) next2)) {
                                arrayList8.add(next2);
                            }
                            if (arrayList8.size() >= iLJIIL2) {
                                break;
                            }
                        }
                        ((ArrayList) baseStickerSourceManager.LJJIJIIJI).clear();
                        List<SlipEffect.SlipHotEffect> list4 = baseStickerSourceManager.LJJIJIIJI;
                        ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                        Iterator it7 = arrayList8.iterator();
                        while (it7.hasNext()) {
                            arrayList9.add(new SlipEffect.SlipHotEffect((Effect) it7.next(), baseStickerSourceManager.LIZJ.LJJI.invoke().getSecond()));
                        }
                        ((ArrayList) list4).addAll(arrayList9);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("default effect response received, hotEffect size = ");
                        sb3.append(((ArrayList) baseStickerSourceManager.LJJIJIIJI).size());
                        C707190Rhq.LIZ(StringBuilderCache.release(sb3));
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("default effect response received after mix_sort result, genericTemplateIsNotEmpty = ");
                        sb4.append(!((ArrayList) baseStickerSourceManager.LJJJ).isEmpty());
                        sb4.append(", needRefresh = ");
                        sb4.append(baseStickerSourceManager.LJJJJZI);
                        C707190Rhq.LIZ(StringBuilderCache.release(sb4));
                        return;
                    }
                }
            }
            boolean z3 = !((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty();
            boolean z4 = !((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJJ).isEmpty();
            if (((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIIJ()) {
                boolean zLIZLLL = ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZLLL();
                boolean zLIZ = ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZ();
                boolean zLIZIZ = ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZIZ();
                BaseStickerSourceManager baseStickerSourceManager2 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                if (!baseStickerSourceManager2.LJJJJZI && !baseStickerSourceManager2.LJJJLL) {
                    z = false;
                } else {
                    z = true;
                }
                if ((!z3 && !z4) || !zLIZLLL || !zLIZ || !zLIZIZ || !z) {
                    z2 = false;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("it's time to refresh genericTemplate, canRefresh? : ");
                sb5.append(z2);
                sb5.append(", because: hotIsNotEmpty:");
                sb5.append(z3);
                sb5.append(", genericTemplateIsNotEmpty:");
                sb5.append(z4);
                sb5.append(", singleLeftValid: ");
                sb5.append(zLIZLLL);
                sb5.append(", favoriteValid: ");
                sb5.append(zLIZ);
                sb5.append(", recentValid: ");
                sb5.append(zLIZIZ);
                sb5.append(", refreshLogicValid: ");
                sb5.append(z);
                C707190Rhq.LIZ(StringBuilderCache.release(sb5));
                if (!z2) {
                    return;
                }
                C707190Rhq.LIZ("fetch stickers success, ready to refresh");
                BaseStickerSourceManager baseStickerSourceManager3 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
                BaseStickerSourceManager.LJIL(baseStickerSourceManager3, false, false, false, baseStickerSourceManager3.LJJJJZ, false, 55);
                if (!z4 && ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJI) {
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("enableFetchGenericTemplateData = ");
                sb6.append(((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJI);
                sb6.append(", genericTemplateData is received and refresh done, and then set needRefresh to false ");
                C707190Rhq.LIZ(StringBuilderCache.release(sb6));
                ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                return;
            }
            if (!z3) {
                return;
            }
            BaseStickerSourceManager baseStickerSourceManager4 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
            if (!baseStickerSourceManager4.LJJJJZI) {
                return;
            }
            BaseStickerSourceManager.LJIL(baseStickerSourceManager4, false, false, false, baseStickerSourceManager4.LJJJJZ, false, 55);
            ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
            return;
        }
        if (status != LiveDataWrapper.STATUS.ERROR) {
            return;
        }
        if (templateRequestModel.getFetchDefaultEffect()) {
            str = "default effects";
        } else {
            str = "mix sort generic templates";
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("fetch ");
        sb7.append(str);
        sb7.append(" error, error response: ");
        sb7.append(liveDataWrapper.LIZ);
        sb7.append(", error msg:");
        sb7.append(liveDataWrapper.LIZLLL.getMessage());
        C707190Rhq.LIZ(StringBuilderCache.release(sb7));
        if (((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZIZ.getStateView() != CommonUiState.LOADING) {
            return;
        }
        if (!((ArrayList) ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LJJIJIIJI).isEmpty()) {
            BaseStickerSourceManager baseStickerSourceManager5 = (BaseStickerSourceManager) aObjectS185S0100000_50.l0;
            if (baseStickerSourceManager5.LJJJJZI) {
                BaseStickerSourceManager.LJIL(baseStickerSourceManager5, false, false, false, baseStickerSourceManager5.LJJJJZ, false, 54);
                ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).setNeedRefresh(false);
                return;
            }
        }
        ((BaseStickerSourceManager) aObjectS185S0100000_50.l0).LIZIZ.changeStateView(CommonUiState.ERROR);
    }
}
