package Y;

import X.C0BPN;
import X.C0D4L;
import X.C0D4T;
import X.C0XNL;
import X.C332270Cta;
import X.C335740CzB;
import X.C359090Dvk;
import X.InterfaceC323020Cef;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.SchemaOpenHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.promotion.CommentTagInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHeaderView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTagDialog;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormat;
import com.bytedance.android.shopping.anchorv3.view.AnchorV4QualificationNewDesignView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public class ACListenerS4S1200000_7 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S1200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1200000_7.class.getName());
            LIZ$0(aCListenerS4S1200000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S1200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1200000_7.class.getName());
            LIZ$1(aCListenerS4S1200000_7, view);
        }
    }

    public static final void onClick$2(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S1200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1200000_7.class.getName());
            LIZ$2(aCListenerS4S1200000_7, view);
        }
    }

    public static final void onClick$3(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS4S1200000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1200000_7.class.getName());
            LIZ$3(aCListenerS4S1200000_7, view);
        }
    }

    public static void LIZ$0(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) {
        String simpleName;
        ((CommentHeaderView) aCListenerS4S1200000_7.l1).LIZJ(((C359090Dvk) aCListenerS4S1200000_7.l2).LIZ, false);
        CommentTagInfo ec_comment_gold_card_info = ECSettingKeys.getEC_COMMENT_GOLD_CARD_INFO();
        ec_comment_gold_card_info.setSchema(aCListenerS4S1200000_7.s0);
        Context context = ((CommentHeaderView) aCListenerS4S1200000_7.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommentHeaderView commentHeaderView = (CommentHeaderView) aCListenerS4S1200000_7.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommentTagDialog(context, commentHeaderView.s, commentHeaderView.r, ec_comment_gold_card_info, ((C359090Dvk) aCListenerS4S1200000_7.l2).LIZ));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1200000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHeaderView$bindCommentTagNew$1$2", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHeaderView$bindCommentTagNew$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) {
        String simpleName;
        CommentHeaderView commentHeaderView = (CommentHeaderView) aCListenerS4S1200000_7.l1;
        String str = ((C359090Dvk) aCListenerS4S1200000_7.l2).LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        commentHeaderView.LIZJ(str, false);
        CommentTagInfo ec_comment_gold_card_info = ECSettingKeys.getEC_COMMENT_GOLD_CARD_INFO();
        ec_comment_gold_card_info.setSchema(aCListenerS4S1200000_7.s0);
        Context context = ((CommentHeaderView) aCListenerS4S1200000_7.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommentHeaderView commentHeaderView2 = (CommentHeaderView) aCListenerS4S1200000_7.l1;
        CommentNodeVO commentNodeVO = commentHeaderView2.s;
        int i = commentHeaderView2.r;
        String str3 = ((C359090Dvk) aCListenerS4S1200000_7.l2).LIZ;
        if (str3 != null) {
            str2 = str3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommentTagDialog(context, commentNodeVO, i, ec_comment_gold_card_info, str2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1200000_7.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHeaderView$bindGoldCardCommentTag$1$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHeaderView$bindGoldCardCommentTag$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) {
        aCListenerS4S1200000_7.getClass();
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = ((C0BPN) aCListenerS4S1200000_7.l1).getContext();
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ != null) {
            SchemaOpenHelper.openLiveLynxContainer(aCListenerS4S1200000_7.s0, activityLIZ);
        }
        Integer bannerType = ((PromotionProductBannerStruct) aCListenerS4S1200000_7.l2).getBannerType();
        String simpleName = null;
        if (bannerType != null && bannerType.intValue() == 19) {
            C0D4L.LIZ.getClass();
            C335740CzB.LIZ.getClass();
            if (!C335740CzB.LIZ()) {
                C0D4T c0d4t = new C0D4T();
                c0d4t.a = "product_detail";
                c0d4t.b = "百亿补贴";
                c0d4t.c = "explosive_subsidy";
                c0d4t.post(null, null);
            } else {
                Single.fromCallable(new Callable() { // from class: X.0D4S
                    public final /* synthetic */ String a = "百亿补贴";
                    public final /* synthetic */ String b = "explosive_subsidy";

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C0D4T c0d4t2 = new C0D4T();
                        c0d4t2.a = "product_detail";
                        c0d4t2.b = this.a;
                        c0d4t2.c = this.b;
                        c0d4t2.post(null, null);
                        c0d4t2.buildLogParams();
                        InterfaceC330220CqH.LIZ.getClass();
                        c0d4t2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                        return c0d4t2;
                    }
                }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3ProductBottomBannerLayout$bind$4$1", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3ProductBottomBannerLayout$bind$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS4S1200000_7 aCListenerS4S1200000_7, View view) throws JSONException {
        AnchorV4QualificationNewDesignView anchorV4QualificationNewDesignView = (AnchorV4QualificationNewDesignView) aCListenerS4S1200000_7.l1;
        String simpleName = null;
        if (anchorV4QualificationNewDesignView.l) {
            Context context = anchorV4QualificationNewDesignView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context contextPluginContext = PluginResourcesKt.pluginContext(context, true);
            String certificationUrl = ((ProductFormat) aCListenerS4S1200000_7.l2).getCertificationUrl();
            if (certificationUrl == null) {
                certificationUrl = "";
            }
            ECLiveHybridUtil.LIZLLL(contextPluginContext, certificationUrl, null, false, false);
            AnchorV4QualificationNewDesignView anchorV4QualificationNewDesignView2 = (AnchorV4QualificationNewDesignView) aCListenerS4S1200000_7.l1;
            InterfaceC323020Cef interfaceC323020Cef = anchorV4QualificationNewDesignView2.i;
            if (interfaceC323020Cef != null) {
                interfaceC323020Cef.LIZIZ(anchorV4QualificationNewDesignView2.g, aCListenerS4S1200000_7.s0, ((ProductFormat) aCListenerS4S1200000_7.l2).getType());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1200000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV4QualificationNewDesignView$initAction$1", "com_bytedance_android_shopping_anchorv3_view_AnchorV4QualificationNewDesignView$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S1200000_7(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
