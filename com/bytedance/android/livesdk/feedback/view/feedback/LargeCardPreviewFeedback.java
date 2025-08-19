package com.bytedance.android.livesdk.feedback.view.feedback;

import X.C0B8J;
import X.C1277504sU;
import X.C1621630sBy;
import X.C915170ZoW;
import X.C915230Zoc;
import X.C915290Zoi;
import X.C915390Zos;
import X.C915430Zow;
import X.InterfaceC1277404sT;
import X.InterfaceC915160ZoV;
import X.InterfaceC915280Zoh;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.Option;
import com.bytedance.android.live.base.model.feedback.Question;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdk.feedback.view.feedback.LargeCardPreviewFeedback;
import com.bytedance.android.livesdk.feedback.view.preview.LargeCardReplaceViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LargeCardPreviewFeedback implements InterfaceC915160ZoV {
    public final Context LIZ;
    public final C915170ZoW LIZIZ;
    public final Function0<Unit> LIZJ;
    public LargeCardReplaceViewGroup LIZLLL;
    public SimpleDraweeView LJ;
    public SimpleDraweeView LJFF;
    public SimpleMediaView LJI;
    public GridLayout LJII;
    public TextView LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public TextView LJIIJ;
    public ViewGroup LJIIJJI;
    public TextView LJIIL;
    public FeedbackCard LJIILIIL;
    public Question LJIILJJIL;
    public Disposable LJIILL;
    public final Lazy LJIILLIIL;
    public final C915230Zoc LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.InterfaceC915160ZoV
    public final /* synthetic */ void onSlide() {
    }

    @Override // X.InterfaceC915160ZoV
    public final void onDestroy() {
        Disposable disposable = this.LJIILL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void n1() {
        LargeCardReplaceViewGroup largeCardReplaceViewGroup = this.LIZLLL;
        if (largeCardReplaceViewGroup != null) {
            InterfaceC915280Zoh interfaceC915280Zoh = largeCardReplaceViewGroup.b;
            if (interfaceC915280Zoh != null) {
                interfaceC915280Zoh.stopPreview();
            }
            InterfaceC915280Zoh interfaceC915280Zoh2 = largeCardReplaceViewGroup.c;
            if (interfaceC915280Zoh2 != null) {
                interfaceC915280Zoh2.stopPreview();
            }
        }
        SimpleMediaView simpleMediaView = this.LJI;
        if (simpleMediaView != null) {
            simpleMediaView.release();
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void startRoom() {
        LargeCardReplaceViewGroup largeCardReplaceViewGroup = this.LIZLLL;
        if (largeCardReplaceViewGroup != null) {
            InterfaceC915280Zoh interfaceC915280Zoh = largeCardReplaceViewGroup.b;
            if (interfaceC915280Zoh != null) {
                interfaceC915280Zoh.startPreview();
            }
            InterfaceC915280Zoh interfaceC915280Zoh2 = largeCardReplaceViewGroup.c;
            if (interfaceC915280Zoh2 != null) {
                interfaceC915280Zoh2.startPreview();
            }
        }
        try {
            SimpleMediaView simpleMediaView = this.LJI;
            if (simpleMediaView != null && !simpleMediaView.isPlaying() && ((PlayEntity) this.LJIILLIIL.getValue()) != null) {
                simpleMediaView.setPlayEntity((PlayEntity) this.LJIILLIIL.getValue());
                simpleMediaView.play();
                simpleMediaView.setLoop(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.fee2.lar7", "stro", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.d("FeedbackMediaPlayError", "LargePreviewQuestion");
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void onViewCreated(View view) {
        Integer num;
        int i;
        Integer num2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZLLL = (LargeCardReplaceViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhf);
        this.LJ = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bw3);
        this.LJFF = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kef);
        this.LJI = (SimpleMediaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qoh);
        this.LJII = (GridLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sow);
        this.LJIIJJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ugq);
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_l_res_0x7f0a8bbc);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.imh);
        this.LJIIIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_k_res_0x7f0a8bbb);
        this.LJIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yj2);
        Pair<Float, Float> pairLIZ = C915430Zow.LIZ(0.57391304f, UtilityKotlinExtentionsKt.LJIIIZ(316), UtilityKotlinExtentionsKt.LJIIIZ(100));
        ViewGroup viewGroup = this.LJIIJJI;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.width = (int) pairLIZ.getFirst().floatValue();
            layoutParams.height = (int) pairLIZ.getSecond().floatValue();
            ViewGroup viewGroup2 = this.LJIIJJI;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
        }
        TextView textView = this.LJIIL;
        int i2 = 8;
        if (textView != null) {
            C915390Zos c915390Zos = (C915390Zos) this.LJIJI.getValue();
            if (c915390Zos != null && (num2 = c915390Zos.LIZIZ) != null && num2.intValue() == 1) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
        ViewGroup viewGroup3 = this.LJIIIZ;
        if (viewGroup3 != null) {
            C915390Zos c915390Zos2 = (C915390Zos) this.LJIJI.getValue();
            if (c915390Zos2 != null && (num = c915390Zos2.LIZ) != null && num.intValue() == 1) {
                i2 = 0;
            }
            viewGroup3.setVisibility(i2);
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final void rg(FeedbackCard feedbackCard) {
        Question question;
        List<RoomCardStruct> list;
        View view;
        String strLJJIII;
        String str;
        List<Question> list2;
        this.LJIILIIL = feedbackCard;
        List<Option> list3 = null;
        if (feedbackCard != null && (list2 = feedbackCard.question) != null) {
            question = list2.get(0);
        } else {
            question = null;
        }
        this.LJIILJJIL = question;
        TextView textView = this.LJIIJ;
        if (textView != null) {
            if (question == null || (str = question.questionText) == null) {
                str = "";
            }
            textView.setText(str);
        }
        TextView textView2 = this.LJIIIIZZ;
        if (textView2 != null) {
            if (feedbackCard == null || (strLJJIII = feedbackCard.title) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a140);
            }
            textView2.setText(strLJJIII);
        }
        LargeCardReplaceViewGroup largeCardReplaceViewGroup = this.LIZLLL;
        if (largeCardReplaceViewGroup != null) {
            Question question2 = this.LJIILJJIL;
            if (question2 != null) {
                list = question2.rooms;
            } else {
                list = null;
            }
            C915170ZoW feedbackContext = this.LIZIZ;
            Intrinsics.checkNotNullParameter(feedbackContext, "feedbackContext");
            if (list != null) {
                largeCardReplaceViewGroup.e = list;
                largeCardReplaceViewGroup.f = feedbackContext;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(largeCardReplaceViewGroup.a);
                if (!list.isEmpty()) {
                    Context context = largeCardReplaceViewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C0B8J c0b8j = new C0B8J(context);
                    c0b8j.LIZJ(list.get(0));
                    largeCardReplaceViewGroup.setMFontPreviewView(c0b8j);
                    FrameLayout frameLayout = largeCardReplaceViewGroup.a;
                    InterfaceC915280Zoh interfaceC915280Zoh = largeCardReplaceViewGroup.b;
                    if (interfaceC915280Zoh != null) {
                        view = interfaceC915280Zoh.getView();
                    } else {
                        view = null;
                    }
                    frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
                }
                if (list.size() > 1) {
                    Context context2 = largeCardReplaceViewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C0B8J c0b8j2 = new C0B8J(context2);
                    c0b8j2.LIZJ(list.get(1));
                    largeCardReplaceViewGroup.c = c0b8j2;
                    FrameLayout frameLayout2 = largeCardReplaceViewGroup.a;
                    c0b8j2.getView();
                    if (frameLayout2.getChildCount() >= 1) {
                        frameLayout2.addView(c0b8j2, 0, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
                largeCardReplaceViewGroup.g = true;
            }
        }
        GridLayout gridLayout = this.LJII;
        if (gridLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(gridLayout);
        }
        C915290Zoi c915290Zoi = (C915290Zoi) this.LJIJ.getValue();
        Question question3 = this.LJIILJJIL;
        if (question3 != null) {
            list3 = question3.options;
        }
        List<C1277504sU> listLIZ = c915290Zoi.LIZ(list3);
        if (listLIZ != null) {
            for (C1277504sU c1277504sU : listLIZ) {
                GridLayout gridLayout2 = this.LJII;
                if (gridLayout2 != null) {
                    gridLayout2.addView(c1277504sU);
                }
            }
        }
        SimpleDraweeView simpleDraweeView = this.LJ;
        if (simpleDraweeView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/feedback_bg.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        SimpleDraweeView simpleDraweeView2 = this.LJFF;
        if (simpleDraweeView2 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/explore_slide_motion.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
            simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
    }

    @Override // X.InterfaceC915160ZoV
    public final View qg(LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ea8, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Zoc] */
    public LargeCardPreviewFeedback(Context context, C915170ZoW feedbackContext, Function0<Unit> onSubmit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedbackContext, "feedbackContext");
        Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
        this.LIZ = context;
        this.LIZIZ = feedbackContext;
        this.LIZJ = onSubmit;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 383));
        this.LJIIZILJ = new InterfaceC1277404sT() { // from class: X.0Zoc
            @Override // X.InterfaceC1277404sT
            public final void LIZ(Option option) {
                String str;
                long jLongValue;
                String str2;
                String recentRoomIds;
                String str3;
                String str4;
                String str5;
                String string;
                String idString;
                String str6;
                String string2;
                String string3;
                AbstractC915250Zoe abstractC915250ZoeLIZ;
                String logInfo;
                Integer index;
                Long l;
                Room room;
                User owner;
                Room room2;
                RoomCardStruct curRoom;
                Room room3;
                Long l2;
                Intrinsics.checkNotNullParameter(option, "option");
                LargeCardPreviewFeedback largeCardPreviewFeedback = this.LIZ;
                largeCardPreviewFeedback.getClass();
                StringBuilder sb = StringBuilderCache.get();
                Question question = largeCardPreviewFeedback.LJIILJJIL;
                String str7 = "";
                if (question == null || (str = question.questionKey) == null) {
                    str = "";
                }
                sb.append(str);
                sb.append('-');
                sb.append(option.key);
                String strRelease = StringBuilderCache.release(sb);
                IFeedbackApi iFeedbackApi = (IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class);
                FeedbackCard feedbackCard = largeCardPreviewFeedback.LJIILIIL;
                long id = 0;
                if (feedbackCard != null && (l2 = feedbackCard.feedbackId) != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                LargeCardReplaceViewGroup largeCardReplaceViewGroup = largeCardPreviewFeedback.LIZLLL;
                if (largeCardReplaceViewGroup != null && (curRoom = largeCardReplaceViewGroup.getCurRoom()) != null && (room3 = curRoom.room) != null) {
                    id = room3.getId();
                }
                C915170ZoW c915170ZoW = largeCardPreviewFeedback.LIZIZ;
                String str8 = c915170ZoW.b;
                if (str8 == null) {
                    str2 = "";
                } else {
                    str2 = str8;
                }
                String str9 = c915170ZoW.c;
                if (str9 == null) {
                    str9 = "";
                }
                String str10 = c915170ZoW.d;
                if (str10 == null) {
                    str10 = "";
                }
                if (str8 == null) {
                    str8 = "";
                }
                ILiveFeedbackService iLiveFeedbackService = (ILiveFeedbackService) largeCardPreviewFeedback.LJIJJ.getValue();
                if (iLiveFeedbackService == null || (recentRoomIds = iLiveFeedbackService.getRecentRoomIds()) == null) {
                    recentRoomIds = "";
                }
                largeCardPreviewFeedback.LJIILL = IFeedbackApi.CC.feedbackRequest$default(iFeedbackApi, jLongValue, id, strRelease, str2, str9, str10, str8, null, recentRoomIds, 128, null).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(105), 93), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(106), 93));
                LargeCardPreviewFeedback largeCardPreviewFeedback2 = this.LIZ;
                if (Intrinsics.areEqual(option.negative, Boolean.TRUE)) {
                    str3 = "dislike";
                } else {
                    str3 = "like";
                }
                largeCardPreviewFeedback2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C915170ZoW c915170ZoWLIZ = C915180ZoX.LIZ(largeCardPreviewFeedback2.hashCode());
                if (c915170ZoWLIZ == null || (str4 = c915170ZoWLIZ.c) == null) {
                    str4 = "";
                }
                linkedHashMap.put("enter_from_merge", str4);
                C915170ZoW c915170ZoWLIZ2 = C915180ZoX.LIZ(largeCardPreviewFeedback2.hashCode());
                if (c915170ZoWLIZ2 == null || (str5 = c915170ZoWLIZ2.d) == null) {
                    str5 = "";
                }
                linkedHashMap.put("enter_method", str5);
                FeedbackCard feedbackCard2 = largeCardPreviewFeedback2.LJIILIIL;
                if (feedbackCard2 == null || (room2 = feedbackCard2.room) == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("room_id", string);
                FeedbackCard feedbackCard3 = largeCardPreviewFeedback2.LJIILIIL;
                if (feedbackCard3 == null || (room = feedbackCard3.room) == null || (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
                linkedHashMap.put("anchor_id", idString);
                C915170ZoW c915170ZoWLIZ3 = C915180ZoX.LIZ(largeCardPreviewFeedback2.hashCode());
                if (c915170ZoWLIZ3 == null || (str6 = c915170ZoWLIZ3.b) == null) {
                    str6 = "";
                }
                linkedHashMap.put("request_id", str6);
                FeedbackCard feedbackCard4 = largeCardPreviewFeedback2.LJIILIIL;
                if (feedbackCard4 == null || (l = feedbackCard4.feedbackId) == null || (string2 = l.toString()) == null) {
                    string2 = "";
                }
                linkedHashMap.put("feedback_id", string2);
                FeedbackCard feedbackCard5 = largeCardPreviewFeedback2.LJIILIIL;
                if (feedbackCard5 == null || (index = feedbackCard5.getIndex()) == null || (string3 = index.toString()) == null) {
                    string3 = "";
                }
                linkedHashMap.put("draw_order", string3);
                linkedHashMap.put("flow_type", "internal_flow");
                FeedbackCard feedbackCard6 = largeCardPreviewFeedback2.LJIILIIL;
                if (feedbackCard6 != null && (logInfo = feedbackCard6.getLogInfo()) != null) {
                    str7 = logInfo;
                }
                linkedHashMap.put("question_text", str7);
                linkedHashMap.put("card_type", "big_card");
                linkedHashMap.put("question_type", "multiple");
                linkedHashMap.put("button_type", str3);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_feedback_card_click", linkedHashMap, new Object[0]);
                LargeCardReplaceViewGroup largeCardReplaceViewGroup2 = this.LIZ.LIZLLL;
                if (largeCardReplaceViewGroup2 != null && (abstractC915250ZoeLIZ = largeCardReplaceViewGroup2.LIZ()) != null && Intrinsics.areEqual(abstractC915250ZoeLIZ, C915240Zod.LIZ)) {
                    this.LIZ.LIZJ.invoke();
                    String strLJJIII = option.toastText;
                    if (strLJJIII == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a145);
                    }
                    ToastUtil.centerToast(strLJJIII);
                }
            }
        };
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 384));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(480));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(479));
    }
}
