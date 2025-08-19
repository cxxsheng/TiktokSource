package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.commentgallery.view.CommentGalleryExpandableTextView;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.15U0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15U0 extends ConstraintLayout implements C15U5 {
    public final View a;
    public final TextView b;
    public final LinearLayout c;
    public final CommentGalleryExpandableTextView d;
    public final TextView e;
    public final TextView f;
    public final ImageView g;
    public final TextView h;
    public final List<C15U6> i;
    public Function0<Unit> j;
    public Function0<Unit> k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super CommentNodeVO, Unit> f4180m;
    public CommentNodeVO n;
    public C15U6 o;
    public int p;
    public float q;
    public float r;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDataChanged(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
    }

    @Override // X.C15U5
    public C15U6 getCurCommentGalleryModel() {
        return this.o;
    }

    @Override // X.C15U5
    public final void Xp() {
        this.c.setVisibility(8);
    }

    public final int getPosition() {
        return this.p + 1;
    }

    @Override // X.C15U5
    public final void DQ() {
        this.e.setVisibility(8);
        this.f.setVisibility(8);
        this.d.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
    }

    @Override // X.C15U5
    public final void k6() {
        this.e.setVisibility(0);
        this.f.setVisibility(0);
        this.d.setVisibility(0);
        this.g.setVisibility(0);
        this.h.setVisibility(0);
    }

    @Override // X.C15U5
    public void setBackListener(Function0<Unit> function0) {
        this.k = function0;
    }

    @Override // X.C15U5
    public void setDiggCommentListener(Function1<? super CommentNodeVO, Unit> function1) {
        this.f4180m = function1;
    }

    @Override // X.C15U5
    public void setLoadMoreListener(Function0<Unit> function0) {
        this.j = function0;
    }

    @Override // X.C15U5
    public void setSwitchModeListener(Function0<Unit> function0) {
        this.l = function0;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        if (i == 3) {
            this.q = this.r;
        }
    }

    public final void setExpandBtnClickListener(Function0<Unit> function0) {
        this.d.setExpandBtnClickListener(function0);
    }

    @Override // X.C15U5
    public final void B6(List<C15U6> commentGalleryList) {
        Intrinsics.checkNotNullParameter(commentGalleryList, "commentGalleryList");
        ((ArrayList) this.i).clear();
        ((ArrayList) this.i).addAll(commentGalleryList);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentgallery.v.newcommentgallery.NewCommentGalleryIndicator", "com_bytedance_android_shopping_commentgallery_view_newcommentgallery_NewCommentGalleryIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onPageSelected(int i) {
        long id;
        String userName;
        String sku;
        Number numberValueOf;
        boolean z;
        int i2;
        String strValueOf;
        Function0<Unit> function0;
        String content;
        this.p = i;
        CommentNodeVO commentNodeVO = this.n;
        if (commentNodeVO != null) {
            id = commentNodeVO.getId();
        } else {
            id = 0;
        }
        this.o = (C15U6) ((ArrayList) this.i).get(i);
        this.n = ((C15U6) ((ArrayList) this.i).get(i)).LIZJ;
        TextView textView = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        CommentNodeVO commentNodeVO2 = this.n;
        Long lValueOf = null;
        if (commentNodeVO2 != null) {
            userName = commentNodeVO2.getUserName();
        } else {
            userName = null;
        }
        sb.append(userName);
        String strRelease = StringBuilderCache.release(sb);
        String str = "";
        if (strRelease == null) {
            strRelease = "";
        }
        textView.setText(strRelease);
        TextView textView2 = this.f;
        CommentNodeVO commentNodeVO3 = this.n;
        if (commentNodeVO3 == null || (sku = commentNodeVO3.getSku()) == null) {
            sku = "";
        }
        textView2.setText(sku);
        CommentGalleryExpandableTextView commentGalleryExpandableTextView = this.d;
        CommentNodeVO commentNodeVO4 = this.n;
        if (commentNodeVO4 != null && (content = commentNodeVO4.getContent()) != null) {
            str = content;
        }
        CommentNodeVO commentNodeVO5 = this.n;
        if (commentNodeVO5 != null) {
            numberValueOf = Long.valueOf(commentNodeVO5.getId());
        } else {
            numberValueOf = 0;
        }
        if ((numberValueOf instanceof Long) && id == numberValueOf.longValue()) {
            z = false;
        } else {
            z = true;
        }
        commentGalleryExpandableTextView.getClass();
        if (z) {
            commentGalleryExpandableTextView.a.setText(str);
            commentGalleryExpandableTextView.j = str;
            commentGalleryExpandableTextView.LIZJ();
        }
        ImageView imageView = this.g;
        CommentNodeVO commentNodeVO6 = this.n;
        if (commentNodeVO6 != null && commentNodeVO6.getLiked()) {
            i2 = R.drawable.__res_0x7f081195;
        } else {
            i2 = R.drawable.__res_0x7f08119b;
        }
        imageView.setImageResource(i2);
        TextView textView3 = this.h;
        CommentNodeVO commentNodeVO7 = this.n;
        if (commentNodeVO7 != null && commentNodeVO7.getLikes() != 0) {
            CommentNodeVO commentNodeVO8 = this.n;
            if (commentNodeVO8 != null) {
                lValueOf = Long.valueOf(commentNodeVO8.getLikes());
            }
            strValueOf = String.valueOf(lValueOf);
        } else {
            strValueOf = "有用";
        }
        textView3.setText(strValueOf);
        TextView textView4 = this.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i + 1);
        sb2.append('/');
        sb2.append(((ArrayList) this.i).size());
        textView4.setText(StringBuilderCache.release(sb2));
        if (i == ((ArrayList) this.i).size() - 2 && (function0 = this.j) != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onAttach(int i, TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        IIndicatorView.DefaultImpls.onAttach(this, i, adapter);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDetach(int i, TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        IIndicatorView.DefaultImpls.onDetach(this, i, adapter);
    }

    @Override // X.C15U5
    public final void W4(long j, boolean z) {
        int i;
        String strValueOf;
        ImageView imageView = this.g;
        if (z) {
            i = R.drawable.__res_0x7f081195;
        } else {
            i = R.drawable.__res_0x7f08119b;
        }
        imageView.setImageResource(i);
        TextView textView = this.h;
        if (j == 0) {
            strValueOf = "有用";
        } else {
            strValueOf = String.valueOf(j);
        }
        textView.setText(strValueOf);
        CommentNodeVO commentNodeVO = this.n;
        if (commentNodeVO != null) {
            commentNodeVO.setLiked(z);
        }
        CommentNodeVO commentNodeVO2 = this.n;
        if (commentNodeVO2 != null) {
            commentNodeVO2.setLikes(j);
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        f = 1.0f;
                    } else {
                        f = 1 - RangesKt___RangesKt.coerceAtLeast(f, 0.0f);
                    }
                } else {
                    f = this.q * (1 - f);
                }
            } else {
                float f2 = this.q;
                f = f2 + ((1 - f2) * f);
            }
        }
        this.r = f;
        if (f > 1.0f) {
            this.r = 1.0f;
        }
        if (this.r < 0.0f) {
            this.r = 0.0f;
        }
        this.a.getBackground().setAlpha((int) (this.r * 255));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15U0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new ArrayList();
        this.q = 1.0f;
        this.r = 1.0f;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0c77, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gsz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gsy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gsx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gs_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.c = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gsj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (CommentGalleryExpandableTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gtu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.e = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gtt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gs6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.g = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gtm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        C048J.LIZJ(textView, numValueOf);
        C048J.LIZJ(textView2, numValueOf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 867));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 868));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 869));
    }
}
