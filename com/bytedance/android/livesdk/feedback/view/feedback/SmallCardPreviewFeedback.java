package com.bytedance.android.livesdk.feedback.view.feedback;

import X.C0B8I;
import X.C1621630sBy;
import X.C915170ZoW;
import X.C915340Zon;
import X.C915390Zos;
import X.InterfaceC915160ZoV;
import X.InterfaceC915360Zop;
import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.feedback.view.preview.SmallCardCardPreviewView;
import com.bytedance.android.livesdk.feedback.view.preview.SmallCardReplaceViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SmallCardPreviewFeedback implements InterfaceC915160ZoV {
    public final C915170ZoW LIZ;
    public final Function0<Unit> LIZIZ;
    public SmallCardReplaceViewGroup LIZJ;
    public SimpleDraweeView LIZLLL;
    public SimpleDraweeView LJ;
    public SimpleMediaView LJFF;
    public ViewGroup LJI;
    public TextView LJII;
    public TextView LJIIIIZZ;
    public TextView LJIIIZ;
    public TextView LJIIJ;
    public View LJIIJJI;
    public FeedbackCard LJIIL;
    public Question LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public Disposable LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final C915340Zon LJIJ;

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void onSlide() {
    }

    @Override // X.InterfaceC915160ZoV
    public final void onDestroy() {
        Disposable disposable = this.LJIILLIIL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void n1() {
        SmallCardReplaceViewGroup smallCardReplaceViewGroup = this.LIZJ;
        if (smallCardReplaceViewGroup != null) {
            InterfaceC915360Zop interfaceC915360Zop = smallCardReplaceViewGroup.b;
            if (interfaceC915360Zop != null) {
                interfaceC915360Zop.stopPreview();
            }
            InterfaceC915360Zop interfaceC915360Zop2 = smallCardReplaceViewGroup.c;
            if (interfaceC915360Zop2 != null) {
                interfaceC915360Zop2.stopPreview();
            }
        }
        SimpleMediaView simpleMediaView = this.LJFF;
        if (simpleMediaView != null) {
            simpleMediaView.release();
        }
    }

    public final void LIZIZ() {
        int i;
        List<RoomCardStruct> list;
        View view = this.LJIIJJI;
        if (view != null) {
            SmallCardReplaceViewGroup smallCardReplaceViewGroup = this.LIZJ;
            boolean z = false;
            if (smallCardReplaceViewGroup != null && (list = smallCardReplaceViewGroup.e) != null && list.size() > 4) {
                z = true;
                i = R.drawable.__res_0x7f0861c8;
            } else {
                i = R.drawable.__res_0x7f0861c7;
            }
            view.setBackground(C1621630sBy.LJIIJJI(i));
            view.setClickable(z);
        }
    }

    public final void LIZJ() {
        FeedbackCard feedbackCard;
        List<RoomCardStruct> likedRooms;
        int i;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        TextView textView = this.LJIIJ;
        if (textView != null && (feedbackCard = this.LJIIL) != null && (likedRooms = feedbackCard.getLikedRooms()) != null) {
            boolean z = true;
            if (likedRooms.size() >= 1) {
                i = R.drawable.__res_0x7f0861c9;
            } else {
                z = false;
                i = R.drawable.__res_0x7f0861ca;
            }
            textView.setBackground(C1621630sBy.LJIIJJI(i));
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF");
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            textView.setClickable(z);
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void startRoom() {
        InterfaceC915360Zop interfaceC915360Zop;
        SmallCardReplaceViewGroup smallCardReplaceViewGroup = this.LIZJ;
        if (smallCardReplaceViewGroup != null && (interfaceC915360Zop = smallCardReplaceViewGroup.b) != null) {
            interfaceC915360Zop.startPreview();
        }
        try {
            SimpleMediaView simpleMediaView = this.LJFF;
            if (simpleMediaView != null && !simpleMediaView.isPlaying() && ((PlayEntity) this.LJIILJJIL.getValue()) != null) {
                simpleMediaView.setPlayEntity((PlayEntity) this.LJIILJJIL.getValue());
                simpleMediaView.play();
                simpleMediaView.setLoop(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.fee2.sma69", "stro", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.d("FeedbackMediaPlayError", "SmallPreviewQuestion");
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void onViewCreated(View view) {
        Integer num;
        int i;
        Integer num2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = (SmallCardReplaceViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhf);
        this.LIZLLL = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bw3);
        this.LJ = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kef);
        this.LJFF = (SimpleMediaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qoh);
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.submit);
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz9);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.imh);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_l_res_0x7f0a8bbc);
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yj2);
        this.LJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_k_res_0x7f0a8bbb);
        View view2 = this.LJIIJJI;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS59S0100000_22(this, 16));
        }
        TextView textView = this.LJIIJ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS59S0100000_22(this, 17));
        }
        SmallCardReplaceViewGroup smallCardReplaceViewGroup = this.LIZJ;
        if (smallCardReplaceViewGroup != null) {
            smallCardReplaceViewGroup.setLikeClickListener(this.LJIJ);
        }
        TextView textView2 = this.LJIIIZ;
        int i2 = 0;
        if (textView2 != null) {
            C915390Zos c915390Zos = (C915390Zos) this.LJIILL.getValue();
            if (c915390Zos != null && (num2 = c915390Zos.LIZIZ) != null && num2.intValue() == 1) {
                i = 0;
            } else {
                i = 8;
            }
            textView2.setVisibility(i);
        }
        ViewGroup viewGroup = this.LJI;
        if (viewGroup != null) {
            C915390Zos c915390Zos2 = (C915390Zos) this.LJIILL.getValue();
            if (c915390Zos2 == null || (num = c915390Zos2.LIZ) == null || num.intValue() != 1) {
                i2 = 4;
            }
            viewGroup.setVisibility(i2);
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void rg(FeedbackCard feedbackCard) {
        Question question;
        List<RoomCardStruct> list;
        String strLJJIII;
        String str;
        List<Question> list2;
        this.LJIIL = feedbackCard;
        View view = null;
        if (feedbackCard != null && (list2 = feedbackCard.question) != null) {
            question = list2.get(0);
        } else {
            question = null;
        }
        this.LJIILIIL = question;
        TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            if (question == null || (str = question.questionText) == null) {
                str = "";
            }
            textView.setText(str);
        }
        TextView textView2 = this.LJII;
        if (textView2 != null) {
            if (feedbackCard == null || (strLJJIII = feedbackCard.title) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a140);
            }
            textView2.setText(strLJJIII);
        }
        SmallCardReplaceViewGroup smallCardReplaceViewGroup = this.LIZJ;
        if (smallCardReplaceViewGroup != null) {
            Question question2 = this.LJIILIIL;
            if (question2 != null) {
                list = question2.rooms;
            } else {
                list = null;
            }
            C915170ZoW feedbackContext = this.LIZ;
            Intrinsics.checkNotNullParameter(feedbackContext, "feedbackContext");
            if (list != null) {
                smallCardReplaceViewGroup.e = list;
                smallCardReplaceViewGroup.i = feedbackContext;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(smallCardReplaceViewGroup.a);
                if (!list.isEmpty()) {
                    List<RoomCardStruct> listLIZIZ = SmallCardReplaceViewGroup.LIZIZ(0, 4, list);
                    smallCardReplaceViewGroup.g = listLIZIZ;
                    Context context = smallCardReplaceViewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    SmallCardCardPreviewView smallCardCardPreviewView = new SmallCardCardPreviewView(context, smallCardReplaceViewGroup.h);
                    smallCardCardPreviewView.LIZJ(listLIZIZ);
                    smallCardReplaceViewGroup.setMFontSmallCardPreview(smallCardCardPreviewView);
                    FrameLayout frameLayout = smallCardReplaceViewGroup.a;
                    InterfaceC915360Zop interfaceC915360Zop = smallCardReplaceViewGroup.b;
                    if (interfaceC915360Zop != null) {
                        view = interfaceC915360Zop.getView();
                    }
                    frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
                }
                if (list.size() > 4) {
                    Context context2 = smallCardReplaceViewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    SmallCardCardPreviewView smallCardCardPreviewView2 = new SmallCardCardPreviewView(context2, smallCardReplaceViewGroup.h);
                    smallCardCardPreviewView2.LIZJ(SmallCardReplaceViewGroup.LIZIZ(4, 8, list));
                    smallCardReplaceViewGroup.c = smallCardCardPreviewView2;
                    FrameLayout frameLayout2 = smallCardReplaceViewGroup.a;
                    smallCardCardPreviewView2.getView();
                    if (frameLayout2.getChildCount() >= 1) {
                        frameLayout2.addView(smallCardCardPreviewView2, 0, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
                smallCardReplaceViewGroup.f = true;
            }
        }
        SimpleDraweeView simpleDraweeView = this.LIZLLL;
        if (simpleDraweeView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/feedback_bg.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        SimpleDraweeView simpleDraweeView2 = this.LJ;
        if (simpleDraweeView2 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/explore_slide_motion.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
            simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
        LIZIZ();
        LIZJ();
    }

    @Override // X.InterfaceC915160ZoV
    public final View qg(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3eab, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Zon] */
    public SmallCardPreviewFeedback(Context context, C915170ZoW feedbackContext, Function0<Unit> onSubmit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedbackContext, "feedbackContext");
        Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
        this.LIZ = feedbackContext;
        this.LIZIZ = onSubmit;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 390));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(484));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(483));
        this.LJIJ = new C0B8I() { // from class: X.0Zon
            @Override // X.C0B8I
            public final void LIZ(RoomCardStruct room) {
                List<RoomCardStruct> likedRooms;
                Intrinsics.checkNotNullParameter(room, "room");
                FeedbackCard feedbackCard = this.LIZ.LJIIL;
                if (feedbackCard != null && (likedRooms = feedbackCard.getLikedRooms()) != null && (!likedRooms.contains(room))) {
                    room.setLike(true);
                    likedRooms.add(room);
                }
                this.LIZ.LIZJ();
            }

            @Override // X.C0B8I
            public final void LIZIZ(RoomCardStruct room) {
                List<RoomCardStruct> likedRooms;
                Intrinsics.checkNotNullParameter(room, "room");
                FeedbackCard feedbackCard = this.LIZ.LJIIL;
                if (feedbackCard != null && (likedRooms = feedbackCard.getLikedRooms()) != null && likedRooms.contains(room)) {
                    room.setLike(false);
                    likedRooms.remove(room);
                }
                this.LIZ.LIZJ();
            }
        };
    }
}
