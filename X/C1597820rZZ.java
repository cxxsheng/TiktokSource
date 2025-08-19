package X;

import O.O;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IHotGatherMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0rZZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597820rZZ extends FrameLayout {
    public IHotGatherMessage a;
    public final TextView b;
    public final TextView c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public boolean g;
    public ArrayList<Long> h;
    public ArrayList<Long> i;
    public boolean j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f3485m;
    public final long n;
    public final RunnableC1597830rZa o;
    public Function0<Unit> p;
    public C1597850rZc q;

    public final void setCallBack(InterfaceC497910JXu callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    public final void LIZ() {
        this.l = true;
        this.f3485m = getGiftComboAnim();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
        this.f3485m = null;
    }

    public final void LIZIZ() {
        AnimatorSet animatorSet;
        this.j = false;
        AnimatorSet animatorSet2 = this.f3485m;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.f3485m) != null) {
            animatorSet.cancel();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.o);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.l && this.f3485m == null) {
            this.f3485m = getGiftComboAnim();
        }
    }

    private final AnimatorSet getGiftComboAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.d, "scaleX", 1.15f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.d, "scaleY", 1.15f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(120L);
        return animatorSet;
    }

    private final void setCurMsg(IHotGatherMessage iHotGatherMessage) {
        this.a = iHotGatherMessage;
    }

    public final void setShowInfo(C1597850rZc showInfo) {
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.q = showInfo;
    }

    private final void setContent(String str) {
        TextView textView = this.f;
        SpannableString spannableString = new SpannableString(str);
        C1585130rF6.LJFF(spannableString, InteractivityOpt.LIZ(16.0f));
        textView.setText(spannableString);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.hot17.hot31", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_hotmsg_HotMsgGatherViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0rZa] */
    public C1597820rZZ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.l = true;
        this.n = 200L;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4249, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.krz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f3485m = getGiftComboAnim();
        this.o = new Runnable() { // from class: X.0rZa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1597820rZZ c1597820rZZ = this.a;
                if (!c1597820rZZ.j) {
                    return;
                }
                if (c1597820rZZ.k < c1597820rZZ.h.size()) {
                    C1597820rZZ c1597820rZZ2 = this.a;
                    this.a.c.setText(String.valueOf(c1597820rZZ2.h.get(c1597820rZZ2.k).longValue()));
                    AnimatorSet animatorSet = this.a.f3485m;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.a.f3485m;
                    if (animatorSet2 != null) {
                        animatorSet2.start();
                    }
                    C1597820rZZ c1597820rZZ3 = this.a;
                    Long l = c1597820rZZ3.i.get(c1597820rZZ3.k);
                    Intrinsics.checkNotNullExpressionValue(l, "get(...)");
                    long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(l.longValue(), this.a.n);
                    C1597820rZZ c1597820rZZ4 = this.a;
                    TimonTransmit.android_view_View_postDelayed(c1597820rZZ4, c1597820rZZ4.o, jCoerceAtLeast);
                    this.a.k++;
                    return;
                }
                C1597820rZZ c1597820rZZ5 = this.a;
                c1597820rZZ5.j = false;
                Function0<Unit> function0 = c1597820rZZ5.p;
                if (function0 != null) {
                    function0.invoke();
                }
                C1597820rZZ c1597820rZZ6 = this.a;
                c1597820rZZ6.p = null;
                c1597820rZZ6.h.clear();
                this.a.i.clear();
            }
        };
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
        C1589500rM9.LIZJ(c1586890rHwLIZIZ, new InterfaceC1589520rMB() { // from class: X.0rZb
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
                this.LIZ.f.setText(rendResult.LIZ);
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                this.LIZ.f.setText(spannable);
            }
        }, null, false, 28);
    }

    public final void setHotMsgModel(IHotGatherMessage iHotGatherMessage) {
        List<Long> num;
        List<Long> showDuration;
        ArrayList<Long> arrayList;
        ArrayList<Long> arrayList2;
        if (!this.g) {
            this.g = true;
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(getContext().getAssets(), "font/ttlive_base_gift_combo_font.ttf");
                this.b.setTypeface(typefaceCreateFromAsset);
                this.c.setTypeface(typefaceCreateFromAsset);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.hot17.hot31", "lofon", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("HotMsgGatherViewV2", O.C("load font asset exception: ", e.getMessage()));
            }
        }
        if (iHotGatherMessage != null && (num = iHotGatherMessage.getNum()) != null && (!num.isEmpty()) && (showDuration = iHotGatherMessage.getShowDuration()) != null && (!showDuration.isEmpty())) {
            setCurMsg(iHotGatherMessage);
            IText rtfContent = iHotGatherMessage.getRtfContent();
            String str = "";
            if (rtfContent != null) {
                setRtfContent(rtfContent);
            } else {
                String content = iHotGatherMessage.getContent();
                if (content == null) {
                    content = "";
                }
                setContent(content);
            }
            TextView textView = this.e;
            String title = iHotGatherMessage.getTitle();
            if (title != null) {
                str = title;
            }
            textView.setText(str);
            List<Long> num2 = iHotGatherMessage.getNum();
            if (!(num2 instanceof ArrayList) || (arrayList = (ArrayList) num2) == null) {
                arrayList = new ArrayList<>();
            }
            this.h = arrayList;
            if (true ^ arrayList.isEmpty()) {
                this.c.setText(String.valueOf(this.h.get(0).longValue()));
            }
            this.k = 0;
            List<Long> showDuration2 = iHotGatherMessage.getShowDuration();
            if (!(showDuration2 instanceof ArrayList) || (arrayList2 = (ArrayList) showDuration2) == null) {
                arrayList2 = new ArrayList<>();
            }
            this.i = arrayList2;
        }
    }
}
