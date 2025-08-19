package X;

import X.C1597250rYe;
import Y.ACListenerS43S0100000_6;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.HotWord;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.NewHotMsgView$1;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597250rYe extends FrameLayout {
    public HotWord a;
    public final List<HotWord> b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final FrameLayout h;
    public final LinearLayout i;
    public AnimatorSet j;
    public final NewHotMsgView$1 k;
    public final RunnableC1597280rYh l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1597270rYg f3484m;
    public Function0<Unit> n;
    public final boolean o;
    public boolean p;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ("onDetachedFromWindow");
        LIZ();
        this.j = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZIZ("onAttachedToWindow");
        if (this.j == null) {
            this.j = getResizeAnim();
        }
    }

    public final void LIZ() {
        AnimatorSet animatorSet;
        LIZIZ("cancelAnimation");
        AnimatorSet animatorSet2 = this.j;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.j) != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet3 = this.j;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        MainThreadPostUtils.LIZLLL(this.k);
        MainThreadPostUtils.LIZLLL(this.l);
        MainThreadPostUtils.LIZLLL(this.f3484m);
    }

    public final Map<String, String> getLogExtraParams() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.p) {
            linkedHashMap.put("show_area", "public_screen_emphasize");
        } else {
            linkedHashMap.put("show_area", "public_screen_normal");
        }
        if (this.o) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        return linkedHashMap;
    }

    private final AnimatorSet getResizeAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f, "scaleX", 1.0f, 1.35f);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f, "scaleY", 1.0f, 1.35f);
        objectAnimatorOfFloat2.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    public final void LIZLLL() {
        LIZIZ("resetUI resource");
        this.c.setText((CharSequence) null);
        this.d.setText((CharSequence) null);
        this.e.setText((CharSequence) null);
        this.f.setText((CharSequence) null);
        LJFF(false);
        if (!this.o) {
            UtilityKotlinExtentionsKt.LJIL(this.g);
            LIZJ(this.i, true);
        } else {
            LIZJ(this.i, false);
        }
        LIZ();
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        layoutParams.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams);
    }

    public final void setShowInPSHighlightArea(boolean z) {
        this.p = z;
    }

    public static void LIZIZ(String str) {
        ALogger.i("NewHotMsgViewManager", str);
    }

    public final void setFinishAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.n = action;
    }

    public final void LJFF(boolean z) {
        if (z) {
            UtilityKotlinExtentionsKt.LJIJJ(this.e);
            UtilityKotlinExtentionsKt.LJIL(this.f);
        } else {
            UtilityKotlinExtentionsKt.LJIL(this.e);
            UtilityKotlinExtentionsKt.LJIJJ(this.f);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.hot17.NewHotMsgView", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_hotmsg_NewHotMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setRtfContent(IText text) {
        IImageModel.IContent imageContent;
        String name;
        int iLIZ = InteractivityOpt.LIZ(14.0f);
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        Intrinsics.checkNotNullParameter(text, "text");
        C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(text, null);
        for (RenderPiece renderPiece : c1586890rHwLIZIZ.LIZ) {
            ITextPieceImage imageValue = renderPiece.getImageValue();
            if (imageValue != null) {
                int scalingRate = (int) (iLIZ * imageValue.getScalingRate());
                if (imageValue.getScalingRate() > 0.0f) {
                    imageValue.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                    imageValue.setHeight(scalingRate);
                }
                IImageModel imageModel = imageValue.getImageModel();
                if (imageModel != null && (imageContent = imageModel.getImageContent()) != null && (name = imageContent.getName()) != null && name.length() > 0) {
                    imageValue.setEnableTextWhenFailed(true);
                    renderPiece.setText(name);
                }
            }
        }
        C1589500rM9.LIZJ(c1586890rHwLIZIZ, new InterfaceC1589520rMB() { // from class: X.0rYf
            @Override // X.InterfaceC1589520rMB
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZIZ(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZLLL(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                SpannableString spannableString = new SpannableString(rendResult.LIZ);
                C1585130rF6.LJFF(spannableString, UtilityKotlinExtentionsKt.LJIIJ(14));
                this.LIZ.d.setText(spannableString);
                C1597250rYe c1597250rYe = this.LIZ;
                c1597250rYe.LJ(c1597250rYe.getLogExtraParams());
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                SpannableString spannableString = new SpannableString(spannable);
                C1585130rF6.LJFF(spannableString, UtilityKotlinExtentionsKt.LJIIJ(14));
                this.LIZ.d.setText(spannableString);
                C1597250rYe c1597250rYe = this.LIZ;
                c1597250rYe.LJ(c1597250rYe.getLogExtraParams());
            }
        }, null, false, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.NewHotMsgView$1] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0rYh] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0rYg] */
    public C1597250rYe(Context context) {
        boolean zAreEqual;
        InterfaceC1591810rPs roomDataContext;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d42ac, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rgn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e93);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr8);
        this.i = linearLayout;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
            zAreEqual = Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.o = zAreEqual;
        if (zAreEqual) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
            LIZJ(linearLayout, false);
        } else {
            LIZJ(linearLayout, true);
        }
        this.j = getResizeAnim();
        this.k = new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.NewHotMsgView$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF(true);
                C1597250rYe c1597250rYe = this.a;
                AnimatorSet animatorSet = c1597250rYe.j;
                if (animatorSet != null) {
                    AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS916S0100000_32(c1597250rYe, 877));
                }
                AnimatorSet animatorSet2 = this.a.j;
                if (animatorSet2 != null) {
                    animatorSet2.start();
                }
            }
        };
        this.l = new Runnable() { // from class: X.0rYh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF(false);
            }
        };
        this.f3484m = new Runnable() { // from class: X.0rYg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                C1597250rYe.LIZIZ("endRunnable run");
                if (((ArrayList) this.a.b).isEmpty()) {
                    this.a.getClass();
                    C1597250rYe.LIZIZ("waitingList is empty, finish");
                    Function0<Unit> function0 = this.a.n;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                this.a.getClass();
                C1597250rYe.LIZIZ("remove waitList first element");
                C1597250rYe c1597250rYe = this.a;
                c1597250rYe.LJI((HotWord) CollectionsKt__MutableCollectionsKt.removeFirst(c1597250rYe.b));
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 282));
    }

    public final void LJ(Map<String, String> map) {
        Long repeatCount;
        Pair[] pairArr = new Pair[5];
        HotWord hotWord = this.a;
        Long msgId = null;
        if (hotWord != null) {
            repeatCount = hotWord.getRepeatCount();
        } else {
            repeatCount = null;
        }
        pairArr[0] = TuplesKt.to("msg_collection_cnt", String.valueOf(repeatCount));
        HotWord hotWord2 = this.a;
        if (hotWord2 != null) {
            msgId = hotWord2.getMsgId();
        }
        pairArr[1] = TuplesKt.to("tray_id", String.valueOf(msgId));
        String str = "0";
        pairArr[2] = TuplesKt.to("hot_word_id", "0");
        pairArr[3] = TuplesKt.to("hot_word_title", this.d.getText().toString());
        if (this.o) {
            str = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("is_anchor", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            mapMutableMapOf.put(entry.getKey(), entry.getValue());
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_message_tray_show", mapMutableMapOf, IRoom.class, C274780Aj3.class);
    }

    public final void LJI(HotWord hotWord) {
        String preContent;
        String displayCount;
        long jLongValue;
        Long showDuration;
        Long repeatCount;
        IText content;
        LIZIZ("showHotWord");
        LIZLLL();
        this.a = hotWord;
        if (hotWord != null && (content = hotWord.getContent()) != null) {
            setRtfContent(content);
        }
        TextView textView = this.c;
        HotWord hotWord2 = this.a;
        if (hotWord2 == null || (preContent = hotWord2.getPreContent()) == null) {
            preContent = "";
        }
        textView.setText(preContent);
        TextView textView2 = this.e;
        HotWord hotWord3 = this.a;
        String displayCount2 = null;
        if (hotWord3 != null) {
            displayCount = hotWord3.getDisplayCount();
        } else {
            displayCount = null;
        }
        textView2.setText(displayCount);
        HotWord hotWord4 = this.a;
        if (hotWord4 != null && Intrinsics.areEqual(hotWord4.getMockCounter(), Boolean.TRUE)) {
            HotWord hotWord5 = this.a;
            if (hotWord5 != null && (repeatCount = hotWord5.getRepeatCount()) != null) {
                displayCount2 = Long.valueOf(repeatCount.longValue() + 1).toString();
            }
        } else {
            HotWord hotWord6 = this.a;
            if (hotWord6 != null) {
                displayCount2 = hotWord6.getDisplayCount();
            }
        }
        this.f.setText(displayCount2);
        LJFF(false);
        LIZIZ("post an endRunnable");
        RunnableC1597270rYg runnableC1597270rYg = this.f3484m;
        if (hotWord != null && (showDuration = hotWord.getShowDuration()) != null) {
            jLongValue = showDuration.longValue();
        } else {
            jLongValue = 0;
        }
        MainThreadPostUtils.LIZJ(runnableC1597270rYg, jLongValue * 1000);
    }

    public static void LIZJ(View view, boolean z) {
        int i;
        if (view == null || !C1587850rJU.LIZ.getValue().booleanValue()) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        if (z) {
            i = 4;
        } else {
            i = 8;
        }
        view.setPadding(paddingLeft, paddingTop, UtilityKotlinExtentionsKt.LJIIJ(i), view.getPaddingBottom());
    }
}
