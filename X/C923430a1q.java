package X;

import Y.AConsumerS109S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.ContentTag;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0a1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923430a1q extends AbstractC922540a0P {
    public static final int y;
    public final MentionTextView j;
    public boolean k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f2705m;
    public final DmtTextView n;
    public final ViewGroup o;
    public final DmtTextView p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final AnimatorSet f2706t;
    public boolean u;
    public Disposable v;
    public C922050Zzc w;
    public final IAdSupportService x;

    private final String getAdSpanStr() {
        return " [t]";
    }

    @Override // X.AbstractC923030a1C
    public String getTagString() {
        return "ExtendWithTitleView";
    }

    @Override // X.AbstractC923030a1C
    public PreviewExtendArea getData() {
        return getMExtendData();
    }

    static {
        C0UT8.LIZ.getClass();
        y = C0UT8.LIZ().LIZLLL();
    }

    @Override // X.AbstractC923030a1C
    public final void LJ() {
        this.f = true;
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.f2706t.isRunning()) {
            this.f2706t.end();
        }
        this.u = false;
    }

    private final List<Animator> getAnimators() {
        float fDip2Px = UIUtils.dip2Px(getContext(), 40.0f);
        ArrayList arrayList = new ArrayList();
        MentionTextView mentionTextView = this.j;
        if (mentionTextView != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(mentionTextView, "translationY", 0.0f, -fDip2Px).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            arrayList.add(duration);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(mentionTextView, "alpha", 1.0f, 0.0f).setDuration(220L);
            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
            arrayList.add(duration2);
        }
        View mExtendContainer = getMExtendContainer();
        if (mExtendContainer != null) {
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(mExtendContainer, "translationY", fDip2Px, 0.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
            arrayList.add(duration3);
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(mExtendContainer, "alpha", 0.0f, 1.0f).setDuration(220L);
            Intrinsics.checkNotNullExpressionValue(duration4, "setDuration(...)");
            arrayList.add(duration4);
        }
        return arrayList;
    }

    @Override // X.AbstractC922540a0P, X.AbstractC923030a1C
    public final void LJFF() {
        CharSequence text;
        Integer enableClickableArea;
        super.LJFF();
        C922050Zzc c922050Zzc = this.w;
        if ((c922050Zzc != null && !c922050Zzc.LIZJ) || C172800eh.LIZ == 1) {
            MentionTextView mentionTextView = this.j;
            if (mentionTextView != null) {
                text = mentionTextView.getText();
            } else {
                text = null;
            }
            if (!TextUtils.isEmpty(text)) {
                this.k = true;
                MentionTextView mentionTextView2 = this.j;
                if (mentionTextView2 != null) {
                    mentionTextView2.setTranslationY(0.0f);
                }
                MentionTextView mentionTextView3 = this.j;
                if (mentionTextView3 != null) {
                    mentionTextView3.setAlpha(1.0f);
                }
                MentionTextView mentionTextView4 = this.j;
                if (mentionTextView4 != null) {
                    mentionTextView4.setVisibility(0);
                }
                View mExtendContainer = getMExtendContainer();
                if (mExtendContainer != null) {
                    mExtendContainer.setTranslationY(0.0f);
                }
                View mExtendContainer2 = getMExtendContainer();
                if (mExtendContainer2 != null) {
                    mExtendContainer2.setAlpha(0.0f);
                }
                PreviewExtendArea mExtendData = getMExtendData();
                if (mExtendData != null && (enableClickableArea = mExtendData.getEnableClickableArea()) != null && enableClickableArea.intValue() != 0) {
                    View mExtendContainer3 = getMExtendContainer();
                    if (mExtendContainer3 != null) {
                        mExtendContainer3.setClickable(false);
                    }
                    SmartImageView mPreIcon = getMPreIcon();
                    if (mPreIcon != null) {
                        mPreIcon.setClickable(false);
                    }
                }
                if (!this.f2706t.isRunning() && !this.u) {
                    this.u = true;
                    this.v = Observable.timer(y, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 524), 198), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 525), 198));
                    return;
                }
                return;
            }
        }
        this.k = false;
        MentionTextView mentionTextView5 = this.j;
        if (mentionTextView5 != null) {
            mentionTextView5.setVisibility(8);
        }
        View mExtendContainer4 = getMExtendContainer();
        if (mExtendContainer4 == null) {
            return;
        }
        mExtendContainer4.setVisibility(0);
    }

    @Override // X.AbstractC923030a1C
    public final void LJIIIIZZ() {
        Integer enableClickableArea;
        this.k = false;
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            dmtTextView.setText((CharSequence) null);
        }
        DmtTextView dmtTextView2 = this.f2705m;
        if (dmtTextView2 != null) {
            dmtTextView2.setText((CharSequence) null);
        }
        DmtTextView dmtTextView3 = this.n;
        if (dmtTextView3 != null) {
            dmtTextView3.setText((CharSequence) null);
        }
        DmtTextView dmtTextView4 = this.p;
        if (dmtTextView4 != null) {
            dmtTextView4.setText((CharSequence) null);
        }
        DmtTextView dmtTextView5 = this.q;
        if (dmtTextView5 != null) {
            dmtTextView5.setText((CharSequence) null);
        }
        DmtTextView dmtTextView6 = this.r;
        if (dmtTextView6 != null) {
            dmtTextView6.setText((CharSequence) null);
        }
        DmtTextView dmtTextView7 = this.s;
        if (dmtTextView7 != null) {
            dmtTextView7.setText((CharSequence) null);
        }
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        MentionTextView mentionTextView = this.j;
        if (mentionTextView != null) {
            mentionTextView.setTranslationY(0.0f);
        }
        MentionTextView mentionTextView2 = this.j;
        if (mentionTextView2 != null) {
            mentionTextView2.setAlpha(1.0f);
        }
        View mExtendContainer = getMExtendContainer();
        if (mExtendContainer != null) {
            mExtendContainer.setTranslationY(0.0f);
        }
        View mExtendContainer2 = getMExtendContainer();
        if (mExtendContainer2 != null) {
            mExtendContainer2.setAlpha(1.0f);
        }
        PreviewExtendArea mExtendData = getMExtendData();
        if (mExtendData != null && (enableClickableArea = mExtendData.getEnableClickableArea()) != null && enableClickableArea.intValue() != 0) {
            SmartImageView mPreIcon = getMPreIcon();
            if (mPreIcon != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPreIcon, null);
            }
            View mExtendContainer3 = getMExtendContainer();
            if (mExtendContainer3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mExtendContainer3, null);
            }
            View mExtendContainer4 = getMExtendContainer();
            if (mExtendContainer4 != null) {
                mExtendContainer4.setClickable(true);
            }
            SmartImageView mPreIcon2 = getMPreIcon();
            if (mPreIcon2 != null) {
                mPreIcon2.setClickable(true);
            }
        }
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.f2706t.isRunning()) {
            this.f2706t.end();
        }
        this.u = false;
    }

    public final void setUnRecyclableData(C922050Zzc c922050Zzc) {
        this.w = c922050Zzc;
    }

    @Override // X.AbstractC922540a0P, X.AbstractC923030a1C, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.ext34", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_ExtendWithTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC923030a1C
    public final boolean LIZIZ(PreviewExtendArea previewExtendArea) {
        List<Part> rightPart;
        List<Part> midPart;
        List<Part> bottomPart;
        List<Part> rightPart2;
        List<Part> midPart2;
        PreviewExtendArea data = getData();
        List<Part> bottomPart2 = null;
        if (data != null) {
            rightPart = data.getRightPart();
        } else {
            rightPart = null;
        }
        String strLIZLLL = AbstractC923030a1C.LIZLLL(rightPart);
        if (data != null) {
            midPart = data.getMidPart();
        } else {
            midPart = null;
        }
        String strLIZLLL2 = AbstractC923030a1C.LIZLLL(midPart);
        if (data != null) {
            bottomPart = data.getBottomPart();
        } else {
            bottomPart = null;
        }
        String strLIZLLL3 = AbstractC923030a1C.LIZLLL(bottomPart);
        if (previewExtendArea != null) {
            rightPart2 = previewExtendArea.getRightPart();
        } else {
            rightPart2 = null;
        }
        String strLIZLLL4 = AbstractC923030a1C.LIZLLL(rightPart2);
        if (previewExtendArea != null) {
            midPart2 = previewExtendArea.getMidPart();
        } else {
            midPart2 = null;
        }
        String strLIZLLL5 = AbstractC923030a1C.LIZLLL(midPart2);
        if (previewExtendArea != null) {
            bottomPart2 = previewExtendArea.getBottomPart();
        }
        String strLIZLLL6 = AbstractC923030a1C.LIZLLL(bottomPart2);
        if (TextUtils.equals(strLIZLLL, strLIZLLL4) && TextUtils.equals(strLIZLLL2, strLIZLLL5) && TextUtils.equals(strLIZLLL3, strLIZLLL6)) {
            return true;
        }
        return false;
    }

    public final List LJIIJJI(List list, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ContentTag contentTag = (ContentTag) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" #");
            sb.append(contentTag.getText());
            String strRelease = StringBuilderCache.release(sb);
            int length = spannableStringBuilder.length() + 1;
            int length2 = strRelease.length() + length;
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            textExtraStruct.setStart(length);
            textExtraStruct.setEnd(length2);
            textExtraStruct.setType(65288);
            textExtraStruct.setHashTagName(contentTag.getText());
            arrayList.add(textExtraStruct);
            spannableStringBuilder.append((CharSequence) strRelease);
        }
        MentionTextView mentionTextView = this.j;
        if (mentionTextView != null) {
            mentionTextView.setText(spannableStringBuilder);
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C923430a1q(int i, Context context, VHPreviewContext vHPreviewContext) throws Throwable {
        MentionTextView mentionTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        ViewGroup viewGroup;
        DmtTextView dmtTextView4;
        DmtTextView dmtTextView5;
        DmtTextView dmtTextView6;
        super(i, context, vHPreviewContext);
        Intrinsics.checkNotNullParameter(context, "context");
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2706t = animatorSet;
        this.x = LiveAdSupportService.LJIJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            mentionTextView = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pa__res_0x7f0a6642);
        } else {
            mentionTextView = null;
        }
        this.j = mentionTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pa9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        setMExtendContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o5o);
        } else {
            smartImageView = null;
        }
        setMPreIcon(smartImageView);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_n_res_0x7f0a721a);
        } else {
            dmtTextView = null;
        }
        this.l = dmtTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_m_res_0x7f0a7219);
        } else {
            dmtTextView2 = null;
        }
        this.f2705m = dmtTextView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_q_res_0x7f0a721d);
        } else {
            dmtTextView3 = null;
        }
        this.n = dmtTextView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_k_res_0x7f0a12b2);
        } else {
            viewGroup = null;
        }
        this.o = viewGroup;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_m_res_0x7f0a12b4);
        } else {
            dmtTextView4 = null;
        }
        this.p = dmtTextView4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_l_res_0x7f0a12b3);
        } else {
            dmtTextView5 = null;
        }
        this.q = dmtTextView5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView6 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_n_res_0x7f0a12b5);
        } else {
            dmtTextView6 = null;
        }
        this.r = dmtTextView6;
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v__) : null;
        animatorSet.playTogether(getAnimators());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0a0Y
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View mExtendContainer = this.a.getMExtendContainer();
                if (mExtendContainer != null) {
                    C915890Zpg.LJFF(mExtendContainer);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int iIntValue;
                Integer enableClickableArea;
                Intrinsics.checkNotNullParameter(animation, "animation");
                MentionTextView mentionTextView2 = this.a.j;
                if (mentionTextView2 != null) {
                    C915890Zpg.LJ(mentionTextView2);
                }
                PreviewExtendArea mExtendData = this.a.getMExtendData();
                if (mExtendData != null && (enableClickableArea = mExtendData.getEnableClickableArea()) != null) {
                    iIntValue = enableClickableArea.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue != 0) {
                    View mExtendContainer = this.a.getMExtendContainer();
                    if (mExtendContainer != null) {
                        mExtendContainer.setClickable(true);
                    }
                    SmartImageView mPreIcon = this.a.getMPreIcon();
                    if (mPreIcon != null) {
                        mPreIcon.setClickable(true);
                    }
                }
                C923430a1q c923430a1q = this.a;
                c923430a1q.k = false;
                C922050Zzc c922050Zzc = c923430a1q.w;
                if (c922050Zzc != null) {
                    c922050Zzc.LIZJ = true;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.text.SpannableStringBuilder, java.lang.Object] */
    @Override // X.AbstractC923030a1C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 1089
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C923430a1q.LIZ(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
