package com.bytedance.android.livesdk.feedback.view.feedback;

import X.C0C7G;
import X.C0ZP5;
import X.C0ZTC;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C283020AwL;
import X.C284040Axz;
import X.C915170ZoW;
import X.C915180ZoX;
import X.C915390Zos;
import X.C915400Zot;
import X.InterfaceC915160ZoV;
import X.InterfaceC915410Zou;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RoomQuestionFeedback implements InterfaceC915160ZoV {
    public final Context LIZ;
    public final C915170ZoW LIZIZ;
    public final Function0<Unit> LIZJ;
    public ViewGroup LIZLLL;
    public FrameLayout LJ;
    public TextView LJFF;
    public HSImageView LJI;
    public SimpleDraweeView LJII;
    public SimpleDraweeView LJIIIIZZ;
    public SimpleMediaView LJIIIZ;
    public TextView LJIIJ;
    public TextView LJIIJJI;
    public ViewGroup LJIIL;
    public FeedbackCard LJIILIIL;
    public Question LJIILJJIL;
    public LivePlayerView LJIILL;
    public ILivePlayerClient LJIILLIIL;
    public InterfaceC915410Zou LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Function0<Unit> LJJ;
    public final ACListenerS40S0100000_2 LJJI;

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void onDestroy() {
    }

    @Override // X.InterfaceC915160ZoV
    public final void onSlide() {
        InterfaceC915410Zou interfaceC915410Zou = this.LJIIZILJ;
        if (interfaceC915410Zou != null) {
            interfaceC915410Zou.reset();
        }
        this.LJIIZILJ = null;
        LJ(false);
    }

    public final void LIZLLL() {
        ViewGroup viewGroup;
        LivePlayerView livePlayerView = this.LJIILL;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(8);
            ViewParent parent = livePlayerView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJIILL);
            }
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void n1() {
        ILivePlayerClient iLivePlayerClient = this.LJIILLIIL;
        if (iLivePlayerClient != null && iLivePlayerClient.isPlaying()) {
            iLivePlayerClient.stopAndRelease(this.LIZ);
            HSImageView hSImageView = this.LJI;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
        }
        SimpleMediaView simpleMediaView = this.LJIIIZ;
        if (simpleMediaView != null) {
            simpleMediaView.release();
        }
    }

    public final boolean LIZJ() {
        Question question;
        Long l;
        Integer num = C915400Zot.LIZ.getValue().LIZLLL;
        if (num == null || num.intValue() != 1 || (question = this.LJIILJJIL) == null || (l = question.type) == null || l.longValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC915160ZoV
    public final void startRoom() {
        Room room;
        try {
            SimpleMediaView simpleMediaView = this.LJIIIZ;
            if (simpleMediaView != null && !simpleMediaView.isPlaying() && ((PlayEntity) this.LJIJJLI.getValue()) != null) {
                simpleMediaView.setPlayEntity((PlayEntity) this.LJIJJLI.getValue());
                simpleMediaView.play();
                simpleMediaView.setLoop(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.fee2.roo21", "stro", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.d("FeedbackMediaPlayError", "RoomQuestion");
        }
        FeedbackCard feedbackCard = this.LJIILIIL;
        if (feedbackCard != null && (room = feedbackCard.room) != null) {
            try {
                FrameLayout frameLayout = this.LJ;
                if (frameLayout != null) {
                    LIZIZ(this.LIZ, room);
                    if (frameLayout.indexOfChild(this.LJIILL) < 0) {
                        LIZLLL();
                        LivePlayerView livePlayerView = this.LJIILL;
                        if (livePlayerView != null) {
                            livePlayerView.setVisibility(0);
                        }
                        frameLayout.addView(this.LJIILL);
                    }
                    LiveRequest.Builder builder = new LiveRequest.Builder();
                    String multiStreamData = room.getMultiStreamData();
                    Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
                    builder.streamData(multiStreamData);
                    String resolution = C283020AwL.LIZ(room);
                    builder.getClass();
                    Intrinsics.checkNotNullParameter(resolution, "resolution");
                    builder.LIZIZ = resolution;
                    LiveMode streamType = room.getStreamType();
                    Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                    builder.LIZJ(C0ZTC.LIZ(streamType));
                    builder.LJI = true;
                    builder.mute(true);
                    LiveRequest liveRequestBuild = builder.build();
                    ILivePlayerClient iLivePlayerClient = this.LJIILLIIL;
                    if (iLivePlayerClient != null) {
                        iLivePlayerClient.stream(liveRequestBuild, new ALambdaS906S0100000_22(this, 222));
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.fee2.v.fee2.roo21", "innpl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJ(boolean z) {
        if (z) {
            TextView textView = this.LJFF;
            if (textView != null) {
                textView.setClickable(true);
            }
            TextView textView2 = this.LJFF;
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f28));
            }
            TextView textView3 = this.LJFF;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.__res_0x7f0861cd);
                return;
            }
            return;
        }
        TextView textView4 = this.LJFF;
        if (textView4 != null) {
            textView4.setClickable(false);
        }
        TextView textView5 = this.LJFF;
        if (textView5 != null) {
            textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f29));
        }
        TextView textView6 = this.LJFF;
        if (textView6 == null) {
            return;
        }
        textView6.setBackgroundResource(R.drawable.__res_0x7f0861cc);
    }

    @Override // X.InterfaceC915160ZoV
    public final void onViewCreated(View view) {
        Integer num;
        int i;
        Integer num2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_e_res_0x7f0a8bb5);
        this.LJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uho);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0e6_res_0x7f0aac32);
        this.LJI = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhu);
        this.LJII = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bw3);
        this.LJIIIIZZ = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kef);
        TextView textView = this.LJFF;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.LJJI);
        }
        this.LJIIIZ = (SimpleMediaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qoh);
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.imh);
        this.LJIIJJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yj2);
        this.LJIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_k_res_0x7f0a8bbb);
        TextView textView2 = this.LJIIJJI;
        int i2 = 0;
        if (textView2 != null) {
            C915390Zos c915390Zos = (C915390Zos) this.LJIJI.getValue();
            if (c915390Zos != null && (num2 = c915390Zos.LIZIZ) != null && num2.intValue() == 1) {
                i = 0;
            } else {
                i = 8;
            }
            textView2.setVisibility(i);
        }
        ViewGroup viewGroup = this.LJIIL;
        if (viewGroup != null) {
            C915390Zos c915390Zos2 = (C915390Zos) this.LJIJI.getValue();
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
        String str;
        String str2;
        String idString;
        String string;
        String string2;
        String logInfo;
        Integer num;
        Integer index;
        Long l;
        int i;
        Room room;
        View view;
        if (feedbackCard != null && (list = feedbackCard.question) != null) {
            ImageModel cover = null;
            if ((!list.isEmpty()) && (question = list.get(0)) != null) {
                TextView textView = this.LJIIJ;
                if (textView != null) {
                    String strLJJIII = feedbackCard.title;
                    if (strLJJIII == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a140);
                    }
                    textView.setText(strLJJIII);
                }
                this.LJIILIIL = feedbackCard;
                this.LJIILJJIL = question;
                Object obj = (InterfaceC915410Zou) this.LJIJ.getValue();
                if ((obj instanceof View) && (view = (View) obj) != null) {
                    ViewGroup viewGroup = this.LIZLLL;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    ViewGroup viewGroup2 = this.LIZLLL;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(view);
                    }
                }
                HSImageView hSImageView = this.LJI;
                FeedbackCard feedbackCard2 = this.LJIILIIL;
                if (feedbackCard2 != null && (room = feedbackCard2.room) != null) {
                    cover = room.getCover();
                }
                ImageLoader.LJFF(hSImageView, cover);
                SimpleDraweeView simpleDraweeView = this.LJII;
                if (simpleDraweeView != null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/feedback_bg.webp");
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                }
                SimpleDraweeView simpleDraweeView2 = this.LJIIIIZZ;
                if (simpleDraweeView2 != null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/explore_slide_motion.webp");
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
                    simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
                }
                LJ(false);
                TextView textView2 = this.LJFF;
                if (textView2 != null) {
                    if (LIZJ()) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    textView2.setVisibility(i);
                }
                Room room2 = feedbackCard.room;
                if (room2 != null) {
                    long id = room2.getId();
                    Long l2 = this.LIZIZ.f;
                    if (l2 == null || id != l2.longValue()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C915170ZoW c915170ZoWLIZ = C915180ZoX.LIZ(hashCode());
                        String str3 = "";
                        if (c915170ZoWLIZ == null || (str = c915170ZoWLIZ.c) == null) {
                            str = "";
                        }
                        linkedHashMap.put("enter_from_merge", str);
                        C915170ZoW c915170ZoWLIZ2 = C915180ZoX.LIZ(hashCode());
                        if (c915170ZoWLIZ2 == null || (str2 = c915170ZoWLIZ2.d) == null) {
                            str2 = "";
                        }
                        linkedHashMap.put("enter_method", str2);
                        String strValueOf = String.valueOf(room2.getId());
                        if (strValueOf == null) {
                            strValueOf = "";
                        }
                        linkedHashMap.put("room_id", strValueOf);
                        User owner = room2.getOwner();
                        if (owner == null || (idString = owner.getIdString()) == null) {
                            idString = "";
                        }
                        linkedHashMap.put("anchor_id", idString);
                        String str4 = this.LIZIZ.b;
                        if (str4 == null) {
                            str4 = "";
                        }
                        linkedHashMap.put("request_id", str4);
                        FeedbackCard feedbackCard3 = this.LIZIZ.e;
                        if (feedbackCard3 == null || (l = feedbackCard3.feedbackId) == null || (string = l.toString()) == null) {
                            string = "";
                        }
                        linkedHashMap.put("feedback_id", string);
                        FeedbackCard feedbackCard4 = this.LIZIZ.e;
                        if (feedbackCard4 == null || (index = feedbackCard4.getIndex()) == null || (string2 = index.toString()) == null) {
                            string2 = "";
                        }
                        linkedHashMap.put("draw_order", string2);
                        linkedHashMap.put("flow_type", "internal_flow");
                        FeedbackCard feedbackCard5 = this.LIZIZ.e;
                        if (feedbackCard5 == null || (logInfo = feedbackCard5.getLogInfo()) == null) {
                            logInfo = "";
                        }
                        linkedHashMap.put("question_text", logInfo);
                        linkedHashMap.put("card_type", "questionnaire");
                        FeedbackCard feedbackCard6 = this.LJIILIIL;
                        if (feedbackCard6 != null && (num = feedbackCard6.feedbackType) != null) {
                            if (num.intValue() == 1) {
                                str3 = "single";
                            } else if (num.intValue() == 2) {
                                str3 = "whole";
                            } else if (num.intValue() == 4 || num.intValue() == 3) {
                                str3 = "multiple";
                            }
                        }
                        linkedHashMap.put("question_type", str3);
                        linkedHashMap.put("live_type", C0C7G.LIZ(room2.getStreamType()));
                        linkedHashMap.put(PushMessageHelper.ERROR_TYPE, "bind_room_no_show");
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_feedback_card_show_error", linkedHashMap, new Object[0]);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final View qg(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ebe, viewGroup, false);
    }

    public final void LIZIZ(Context context, Room room) {
        IRenderView renderView;
        LIZLLL();
        LivePlayerScene.LIZ.getClass();
        C0ZP5 c0zp5 = LivePlayerScene.LJIIL;
        String idStr = room.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        LivePlayerView livePlayerView = new LivePlayerView(context, C284040Axz.LIZ(c0zp5, idStr));
        this.LJIILL = livePlayerView;
        this.LJIILLIIL = livePlayerView.getClient();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        LivePlayerView livePlayerView2 = this.LJIILL;
        if (livePlayerView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView2, layoutParams);
        }
        LivePlayerView livePlayerView3 = this.LJIILL;
        if (livePlayerView3 != null && (renderView = livePlayerView3.getRenderView()) != null) {
            renderView.setLayoutParams(layoutParams);
        }
        LivePlayerView livePlayerView4 = this.LJIILL;
        if (livePlayerView4 != null) {
            livePlayerView4.setVisibility(0);
        }
        LivePlayerView livePlayerView5 = this.LJIILL;
        if (livePlayerView5 != null) {
            livePlayerView5.setScaleType(2);
        }
    }

    public RoomQuestionFeedback(Context context, C915170ZoW feedbackContext, Function0<Unit> onSubmit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedbackContext, "feedbackContext");
        Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
        this.LIZ = context;
        this.LIZIZ = feedbackContext;
        this.LIZJ = onSubmit;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 388));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(482));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 387));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 386));
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(481));
        this.LJJ = new ALambdaS853S0100000_22(this, 389);
        this.LJJI = new ACListenerS40S0100000_2(this, 691);
    }
}
