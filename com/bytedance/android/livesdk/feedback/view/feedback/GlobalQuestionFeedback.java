package com.bytedance.android.livesdk.feedback.view.feedback;

import X.AbstractC915350Zoo;
import X.C0XNL;
import X.C1621630sBy;
import X.C915170ZoW;
import X.C915390Zos;
import X.C915400Zot;
import X.C915430Zow;
import X.InterfaceC915160ZoV;
import X.InterfaceC915560Zp9;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class GlobalQuestionFeedback implements InterfaceC915160ZoV {
    public final Context LIZ;
    public final C915170ZoW LIZIZ;
    public final Function0<Unit> LIZJ;
    public ViewGroup LIZLLL;
    public ViewGroup LJ;
    public ViewGroup LJFF;
    public SimpleDraweeView LJI;
    public SimpleDraweeView LJII;
    public SimpleMediaView LJIIIIZZ;
    public TextView LJIIIZ;
    public TextView LJIIJ;
    public FeedbackCard LJIIJJI;
    public List<Question> LJIIL;
    public AbstractC915350Zoo LJIILIIL;
    public AbstractC915350Zoo LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final GlobalQuestionFeedback$submitListener$1 LJIJJLI;

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void onDestroy() {
    }

    @Override // X.InterfaceC915160ZoV
    public final void n1() {
        SimpleMediaView simpleMediaView = this.LJIIIIZZ;
        if (simpleMediaView != null) {
            simpleMediaView.release();
        }
    }

    public final boolean LIZIZ() {
        List<Question> list;
        Integer num = C915400Zot.LIZ.getValue().LIZLLL;
        if (num == null || num.intValue() != 1 || (list = this.LJIIL) == null || list.size() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC915160ZoV
    public final void onSlide() {
        AbstractC915350Zoo abstractC915350Zoo = this.LJIILIIL;
        if (abstractC915350Zoo != null) {
            abstractC915350Zoo.reset();
        }
        this.LJIILL = false;
        AbstractC915350Zoo abstractC915350Zoo2 = this.LJIILJJIL;
        if (abstractC915350Zoo2 != null) {
            abstractC915350Zoo2.reset();
        }
        this.LJIILLIIL = false;
        LIZLLL();
    }

    public final int LIZJ() {
        int height;
        int screenHeight = ScreenUtils.getScreenHeight() - UtilityKotlinExtentionsKt.LJIIJ(104);
        ViewGroup viewGroup = this.LIZLLL;
        int height2 = 0;
        if (viewGroup != null) {
            height = viewGroup.getHeight();
        } else {
            height = 0;
        }
        int i = screenHeight - height;
        ViewGroup viewGroup2 = this.LJ;
        if (viewGroup2 != null) {
            height2 = viewGroup2.getHeight();
        }
        return (i - height2) / 5;
    }

    public final void LIZLLL() {
        if (this.LJIILIIL != null && this.LJIILL && (this.LJIILJJIL == null || this.LJIILLIIL)) {
            TextView textView = this.LJIIJ;
            if (textView != null) {
                textView.setClickable(true);
            }
            TextView textView2 = this.LJIIJ;
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f28));
            }
            TextView textView3 = this.LJIIJ;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.__res_0x7f0861cd);
                return;
            }
            return;
        }
        TextView textView4 = this.LJIIJ;
        if (textView4 != null) {
            textView4.setClickable(false);
        }
        TextView textView5 = this.LJIIJ;
        if (textView5 != null) {
            textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f29));
        }
        TextView textView6 = this.LJIIJ;
        if (textView6 == null) {
            return;
        }
        textView6.setBackgroundResource(R.drawable.__res_0x7f0861cc);
    }

    @Override // X.InterfaceC915160ZoV
    public final void startRoom() {
        if (this.LJIIZILJ.getValue() == null) {
            return;
        }
        try {
            SimpleMediaView simpleMediaView = this.LJIIIIZZ;
            if (simpleMediaView != null && !simpleMediaView.isPlaying() && ((PlayEntity) this.LJIIZILJ.getValue()) != null) {
                simpleMediaView.setPlayEntity((PlayEntity) this.LJIIZILJ.getValue());
                simpleMediaView.play();
                simpleMediaView.setLoop(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.fee2.glo25", "stro", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.d("FeedbackMediaPlayError", "GlobalQuestion");
        }
    }

    public final void LJ(boolean z) {
        int i = 4;
        if (LIZIZ()) {
            TextView textView = this.LJIIJ;
            if (textView != null) {
                textView.setVisibility(4);
                return;
            }
            return;
        }
        TextView textView2 = this.LJIIJ;
        if (textView2 != null) {
            if (z) {
                i = 0;
            }
            textView2.setVisibility(i);
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void onViewCreated(View view) {
        Integer num;
        int i;
        Integer num2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0e6_res_0x7f0aac32);
        this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_f_res_0x7f0a8bb6);
        this.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_g_res_0x7f0a8bb7);
        this.LJFF = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_k_res_0x7f0a8bbb);
        this.LJI = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bw3);
        this.LJII = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kef);
        this.LJIIIIZZ = (SimpleMediaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qoh);
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.imh);
        TextView textView = this.LJIIJ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.LJIJJLI);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yj2);
        int i2 = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C915390Zos c915390Zos = (C915390Zos) this.LJIJ.getValue();
            if (c915390Zos != null && (num2 = c915390Zos.LIZIZ) != null && num2.intValue() == 1) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        ViewGroup viewGroup = this.LJFF;
        if (viewGroup != null) {
            C915390Zos c915390Zos2 = (C915390Zos) this.LJIJ.getValue();
            if (c915390Zos2 == null || (num = c915390Zos2.LIZ) == null || num.intValue() != 1) {
                i2 = 4;
            }
            viewGroup.setVisibility(i2);
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void rg(FeedbackCard feedbackCard) {
        List<Question> list;
        Question question;
        if (feedbackCard != null && (list = feedbackCard.question) != null && (!list.isEmpty()) && (question = list.get(0)) != null) {
            TextView textView = this.LJIIIZ;
            if (textView != null) {
                String strLJJIII = feedbackCard.title;
                if (strLJJIII == null) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a140);
                }
                textView.setText(strLJJIII);
            }
            this.LJIIJJI = feedbackCard;
            this.LJIIL = feedbackCard.question;
            SimpleDraweeView simpleDraweeView = this.LJI;
            if (simpleDraweeView != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/feedback_bg.webp");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
            SimpleDraweeView simpleDraweeView2 = this.LJII;
            if (simpleDraweeView2 != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/explore_slide_motion.webp");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
                simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
            }
            List<Question> list2 = this.LJIIL;
            if (list2 != null && list2.size() == 1) {
                LJ(true);
                AbstractC915350Zoo abstractC915350ZooLIZIZ = C915430Zow.LIZIZ(question, this.LIZ, (InterfaceC915560Zp9) this.LJIJI.getValue(), false);
                this.LJIILIIL = abstractC915350ZooLIZIZ;
                if ((abstractC915350ZooLIZIZ instanceof View) && abstractC915350ZooLIZIZ != null) {
                    ViewGroup viewGroup = this.LIZLLL;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    ViewGroup viewGroup2 = this.LIZLLL;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(abstractC915350ZooLIZIZ);
                    }
                }
            } else {
                LJ(false);
                AbstractC915350Zoo abstractC915350ZooLIZIZ2 = C915430Zow.LIZIZ(question, this.LIZ, (InterfaceC915560Zp9) this.LJIJI.getValue(), true);
                this.LJIILIIL = abstractC915350ZooLIZIZ2;
                if ((abstractC915350ZooLIZIZ2 instanceof View) && abstractC915350ZooLIZIZ2 != null) {
                    ViewGroup viewGroup3 = this.LIZLLL;
                    if (viewGroup3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
                    }
                    ViewGroup viewGroup4 = this.LIZLLL;
                    if (viewGroup4 != null) {
                        viewGroup4.addView(abstractC915350ZooLIZIZ2);
                    }
                }
            }
            ViewGroup viewGroup5 = this.LIZLLL;
            if (viewGroup5 != null) {
                TimonTransmit.android_view_View_post(viewGroup5, new Runnable() { // from class: X.0Zok
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup6 = this.a.LJFF;
                        if (viewGroup6 != null) {
                            viewGroup6.setTranslationY(r0.LIZJ() - viewGroup6.getY());
                        }
                        ViewGroup viewGroup7 = this.a.LIZLLL;
                        if (viewGroup7 != null) {
                            viewGroup7.setTranslationY(((r0.LIZJ() * 2) + UtilityKotlinExtentionsKt.LJIIIZ(24)) - viewGroup7.getY());
                        }
                    }
                });
            }
            LIZLLL();
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final View qg(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e3f, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.bytedance.android.livesdk.feedback.view.feedback.GlobalQuestionFeedback$submitListener$1] */
    public GlobalQuestionFeedback(Context context, C915170ZoW feedbackContext, Function0<Unit> onSubmit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedbackContext, "feedbackContext");
        Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
        this.LIZ = context;
        this.LIZIZ = feedbackContext;
        this.LIZJ = onSubmit;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 381));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(478));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 382));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(477));
        this.LJIJJLI = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feedback.view.feedback.GlobalQuestionFeedback$submitListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, GlobalQuestionFeedback$submitListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(GlobalQuestionFeedback$submitListener$1 globalQuestionFeedback$submitListener$1, View view) {
                long jLongValue;
                long jLongValue2;
                String str;
                String selectToast;
                String simpleName;
                String recentRoomIds;
                Long l;
                Long l2;
                globalQuestionFeedback$submitListener$1.getClass();
                ArrayList arrayList = new ArrayList();
                AbstractC915350Zoo abstractC915350Zoo = globalQuestionFeedback$submitListener$1.a.LJIILIIL;
                if (abstractC915350Zoo != null) {
                    arrayList.add(abstractC915350Zoo.getSelectResult());
                }
                AbstractC915350Zoo abstractC915350Zoo2 = globalQuestionFeedback$submitListener$1.a.LJIILJJIL;
                if (abstractC915350Zoo2 != null) {
                    arrayList.add(abstractC915350Zoo2.getSelectResult());
                }
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                IFeedbackApi iFeedbackApi = (IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class);
                FeedbackCard feedbackCard = globalQuestionFeedback$submitListener$1.a.LJIIJJI;
                if (feedbackCard != null && (l2 = feedbackCard.feedbackId) != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                FeedbackCard feedbackCard2 = globalQuestionFeedback$submitListener$1.a.LJIIJJI;
                if (feedbackCard2 != null && (l = feedbackCard2.roomId) != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = 0;
                }
                GlobalQuestionFeedback globalQuestionFeedback = globalQuestionFeedback$submitListener$1.a;
                C915170ZoW c915170ZoW = globalQuestionFeedback.LIZIZ;
                String str2 = c915170ZoW.b;
                String str3 = "";
                if (str2 == null) {
                    str = "";
                } else {
                    str = str2;
                }
                String str4 = c915170ZoW.c;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = c915170ZoW.d;
                if (str5 == null) {
                    str5 = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                ILiveFeedbackService iLiveFeedbackService = (ILiveFeedbackService) globalQuestionFeedback.LJIJJ.getValue();
                if (iLiveFeedbackService != null && (recentRoomIds = iLiveFeedbackService.getRecentRoomIds()) != null) {
                    str3 = recentRoomIds;
                }
                IFeedbackApi.CC.feedbackRequest$default(iFeedbackApi, jLongValue, jLongValue2, strJoinToString$default, str, str4, str5, null, str2, str3, 64, null).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(103), 96), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(104), 96));
                globalQuestionFeedback$submitListener$1.a.LIZJ.invoke();
                GlobalQuestionFeedback globalQuestionFeedback2 = globalQuestionFeedback$submitListener$1.a;
                AbstractC915350Zoo abstractC915350Zoo3 = globalQuestionFeedback2.LJIILJJIL;
                if ((abstractC915350Zoo3 == null && (abstractC915350Zoo3 = globalQuestionFeedback2.LJIILIIL) == null) || (selectToast = abstractC915350Zoo3.getSelectToast()) == null) {
                    selectToast = C1621630sBy.LJJIII(R.string.__res_0x7f11a145);
                    Intrinsics.checkNotNullExpressionValue(selectToast, "getString(...)");
                }
                ToastUtil.centerToast(selectToast);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(globalQuestionFeedback$submitListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.fee2.GlobalQuestionFeedback$submitListener$1", "com_bytedance_android_livesdk_feedback_view_feedback_GlobalQuestionFeedback$submitListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }
}
