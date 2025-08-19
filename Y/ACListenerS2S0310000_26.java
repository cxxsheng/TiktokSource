package Y;

import X.C0KOO;
import X.C0XNL;
import X.C0YXW;
import X.C1197920hAZ;
import X.C1197930hAa;
import X.C1200530hEm;
import X.C1200900hFN;
import X.C1201570hGS;
import X.C1202560hI3;
import X.C1206030hNe;
import X.C1206220hNx;
import X.C2226908hE;
import X.InterfaceC1206070hNi;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.gallery.SearchAiImageGalleryDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryVideoBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryImagePresenter;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard;
import com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACListenerS2S0310000_26 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S0310000_26 aCListenerS2S0310000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0310000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0310000_26.class.getName());
            LIZ$0(aCListenerS2S0310000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS2S0310000_26 aCListenerS2S0310000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S0310000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0310000_26.class.getName());
            LIZ$1(aCListenerS2S0310000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS2S0310000_26 aCListenerS2S0310000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S0310000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0310000_26.class.getName());
            LIZ$2(aCListenerS2S0310000_26, view);
        }
    }

    public static void LIZ$1(ACListenerS2S0310000_26 aCListenerS2S0310000_26, View view) {
        MutableLiveData<Integer> mutableLiveData;
        String simpleName = null;
        if (!((CropImagesCard.CropImageView) aCListenerS2S0310000_26.l0).LJFF && !NoDoubleClickUtils.isDoubleClick(view)) {
            C1197930hAa c1197930hAa = (C1197930hAa) aCListenerS2S0310000_26.l1;
            if (c1197930hAa != null) {
                ((CropImagesCard) aCListenerS2S0310000_26.l2).LIZJ(c1197930hAa, Integer.valueOf(((CropImagesCard.CropImageView) aCListenerS2S0310000_26.l0).LJI), "switch_entity", null);
            } else if (aCListenerS2S0310000_26.z3) {
                CropImagesCard.CropImageView cropImageView = (CropImagesCard.CropImageView) aCListenerS2S0310000_26.l0;
                int i = cropImageView.LJI;
                CropImagesCard cropImagesCard = (CropImagesCard) aCListenerS2S0310000_26.l2;
                cropImagesCard.LIZLLL(Integer.valueOf(i), cropImagesCard.j, cropImageView.LJIIJ, cropImageView.LJIIIZ, cropImageView.LJIIJJI, cropImageView.LJIIIIZZ, cropImagesCard.k, "switch_entity", null);
            } else {
                CropImagesCard cropImagesCard2 = (CropImagesCard) aCListenerS2S0310000_26.l2;
                CropImagesCard.CropImageView cropImageView2 = (CropImagesCard.CropImageView) aCListenerS2S0310000_26.l0;
                cropImagesCard2.LIZIZ(cropImageView2.LJIIIIZZ, Integer.valueOf(cropImageView2.LJI), "switch_entity", null);
                C1197920hAZ c1197920hAZ = ((CropImagesCard) aCListenerS2S0310000_26.l2).c;
                if (c1197920hAZ != null && (mutableLiveData = c1197920hAZ.a) != null) {
                    mutableLiveData.setValue(Integer.valueOf(((CropImagesCard.CropImageView) aCListenerS2S0310000_26.l0).LJI));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0310000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.con4.car.CropImagesCard$addCropImageView$3", "com_ss_android_ugc_aweme_search_vision_result_content_card_CropImagesCard$addCropImageView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S0310000_26 aCListenerS2S0310000_26, View view) {
        String str;
        String str2;
        MutableLiveData<Integer> mutableLiveData;
        String simpleName = null;
        if (!((CropImagesCardV1.CropImageViewV1) aCListenerS2S0310000_26.l0).LJFF && !NoDoubleClickUtils.isDoubleClick(view)) {
            C1197930hAa c1197930hAa = (C1197930hAa) aCListenerS2S0310000_26.l1;
            if (c1197930hAa != null) {
                ((CropImagesCardV1) aCListenerS2S0310000_26.l2).LIZJ(c1197930hAa, Integer.valueOf(((CropImagesCardV1.CropImageViewV1) aCListenerS2S0310000_26.l0).LJI), "switch_entity", null);
            } else {
                CropImagesCardV1 cropImagesCardV1 = (CropImagesCardV1) aCListenerS2S0310000_26.l2;
                if (aCListenerS2S0310000_26.z3) {
                    str = null;
                } else {
                    str = ((CropImagesCardV1.CropImageViewV1) aCListenerS2S0310000_26.l0).LJIIIIZZ;
                }
                Integer numValueOf = Integer.valueOf(((CropImagesCardV1.CropImageViewV1) aCListenerS2S0310000_26.l0).LJI);
                if (aCListenerS2S0310000_26.z3) {
                    str2 = ((CropImagesCardV1.CropImageViewV1) aCListenerS2S0310000_26.l0).LJIIIZ;
                } else {
                    str2 = null;
                }
                CropImagesCardV1.LIZIZ(cropImagesCardV1, str, numValueOf, "switch_entity", null, str2, 8);
                C1197920hAZ c1197920hAZ = ((CropImagesCardV1) aCListenerS2S0310000_26.l2).c;
                if (c1197920hAZ != null && (mutableLiveData = c1197920hAZ.a) != null) {
                    mutableLiveData.setValue(Integer.valueOf(((CropImagesCardV1.CropImageViewV1) aCListenerS2S0310000_26.l0).LJI));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0310000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.CropImagesCardV1$addCropImageView$3", "com_ss_android_ugc_aweme_search_vision_result_v1_CropImagesCardV1$addCropImageView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS2S0310000_26 aCListenerS2S0310000_26, View view) {
        AiQueryBoundingBox boundingBox;
        AiQueryBubbleInfo bubbleInfo;
        AiQueryVideoBubbleInfo videoInfo;
        String videoId;
        C1202560hI3 c1202560hI3Yk1;
        String enterFrom;
        String enterFromSecond;
        String str;
        String enterMethod;
        EnterMobParams enterMobParams;
        C1201570hGS c1201570hGSLJJIIJZLJL;
        EnterMobParams enterMobParams2;
        EnterMobParams enterMobParams3;
        C1200530hEm c1200530hEmLIZLLL;
        aCListenerS2S0310000_26.getClass();
        String simpleName = null;
        if (!C0KOO.LIZ()) {
            if (aCListenerS2S0310000_26.z3) {
                C1206220hNx c1206220hNxA0 = ((QueryImagePresenter) aCListenerS2S0310000_26.l0).a0();
                if (c1206220hNxA0 != null && (bubbleInfo = ((SearchAiQueryData) aCListenerS2S0310000_26.l1).getBubbleInfo()) != null && (videoInfo = bubbleInfo.getVideoInfo()) != null && (videoId = videoInfo.getVideoId()) != null && videoId.length() != 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("id", videoId);
                    bundle.putString("enter_from", "search_result");
                    bundle.putString("is_fullscreen", ProfileManager.VERSION);
                    HashMap map = new HashMap();
                    map.put("enter_from", "search_result");
                    map.put("token_type", "ai_video_bring");
                    bundle.putString("search_params", GsonUtil.toJson(map));
                    C0YXW c0yxwLIZIZ = SearchRouter.LIZIZ(SearchRouter.LIZ, c1206220hNxA0.LIZ);
                    c0yxwLIZIZ.LIZIZ(bundle);
                    c0yxwLIZIZ.LIZ();
                    InterfaceC1206070hNi interfaceC1206070hNi = c1206220hNxA0.LIZIZ;
                    if (interfaceC1206070hNi != null && (c1200530hEmLIZLLL = interfaceC1206070hNi.LIZLLL()) != null) {
                        c1202560hI3Yk1 = c1200530hEmLIZLLL.Yk1();
                    } else {
                        c1202560hI3Yk1 = null;
                    }
                    SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
                    searchAiPageClickEvent.LJLJL("click_video_bring");
                    if (c1202560hI3Yk1 != null && (enterMobParams3 = c1202560hI3Yk1.LIZ) != null) {
                        enterFrom = enterMobParams3.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    searchAiPageClickEvent.LJJIJIIJI(enterFrom);
                    if (c1202560hI3Yk1 != null && (enterMobParams2 = c1202560hI3Yk1.LIZ) != null) {
                        enterFromSecond = enterMobParams2.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    searchAiPageClickEvent.LJJJLL(enterFromSecond);
                    searchAiPageClickEvent.LJLJLLL("ai_chat");
                    InterfaceC1206070hNi interfaceC1206070hNi2 = c1206220hNxA0.LIZIZ;
                    if (interfaceC1206070hNi2 != null && (c1201570hGSLJJIIJZLJL = interfaceC1206070hNi2.LJJIIJZLJL()) != null) {
                        str = c1201570hGSLJJIIJZLJL.c;
                    } else {
                        str = null;
                    }
                    searchAiPageClickEvent.LJJZ(str);
                    if (c1202560hI3Yk1 != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                        enterMethod = enterMobParams.getEnterMethod();
                    } else {
                        enterMethod = null;
                    }
                    searchAiPageClickEvent.LJJJLZIJ(enterMethod);
                    searchAiPageClickEvent.post();
                }
            } else if (((C2226908hE) aCListenerS2S0310000_26.l2) != null) {
                AiQueryBubbleInfo bubbleInfo2 = ((SearchAiQueryData) aCListenerS2S0310000_26.l1).getBubbleInfo();
                if (bubbleInfo2 != null && (boundingBox = bubbleInfo2.getBoundingBox()) != null) {
                    C1206030hNe c1206030hNeZ = ((QueryImagePresenter) aCListenerS2S0310000_26.l0).Z();
                    if (c1206030hNeZ != null) {
                        c1206030hNeZ.LIZ((C2226908hE) aCListenerS2S0310000_26.l2, boundingBox, null);
                    }
                } else {
                    C1200900hFN c1200900hFN = SearchAiImageGalleryDialog.Companion;
                    Context context = ((QueryImagePresenter) aCListenerS2S0310000_26.l0).getContext();
                    C2226908hE c2226908hE = (C2226908hE) aCListenerS2S0310000_26.l2;
                    c1200900hFN.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SearchAiImageGalleryDialog(context, c2226908hE, null, null));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0310000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.que1.v2.pre.QueryImagePresenter$updateImage$3$onComplete$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_query_v2_presenter_QueryImagePresenter$updateImage$3$onComplete$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S0310000_26(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.z3 = z;
    }
}
