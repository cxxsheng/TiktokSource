package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.commentgallery.view.CommentGalleryExpandableTextView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20569215Tz extends ConstraintLayout implements C15U5 {
    public final TextView a;
    public final ImageView b;
    public final CommentGalleryExpandableTextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final TextView g;
    public final List<C15U6> h;
    public Function0<Unit> i;
    public Function0<Unit> j;
    public Function0<Unit> k;
    public Function1<? super CommentNodeVO, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public CommentNodeVO f4179m;
    public C15U6 n;
    public int o;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDataChanged(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
    }

    @Override // X.C15U5
    public C15U6 getCurCommentGalleryModel() {
        return this.n;
    }

    @Override // X.C15U5
    public final void k6() {
        ExtensionsKt.visible(this);
    }

    @Override // X.C15U5
    public final void DQ() {
        setVisibility(4);
    }

    public final int getPosition() {
        return this.o + 1;
    }

    @Override // X.C15U5
    public final void Xp() {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // X.C15U5
    public void setBackListener(Function0<Unit> function0) {
        this.j = function0;
    }

    @Override // X.C15U5
    public void setDiggCommentListener(Function1<? super CommentNodeVO, Unit> function1) {
        this.l = function1;
    }

    @Override // X.C15U5
    public void setLoadMoreListener(Function0<Unit> function0) {
        this.i = function0;
    }

    @Override // X.C15U5
    public void setSwitchModeListener(Function0<Unit> function0) {
        this.k = function0;
    }

    @Override // X.C15U5
    public final void B6(List<C15U6> commentGalleryList) {
        Intrinsics.checkNotNullParameter(commentGalleryList, "commentGalleryList");
        ((ArrayList) this.h).clear();
        ((ArrayList) this.h).addAll(commentGalleryList);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentgallery.v.CommentGalleryIndicator", "com_bytedance_android_shopping_commentgallery_view_CommentGalleryIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.o = i;
        CommentNodeVO commentNodeVO = this.f4179m;
        if (commentNodeVO != null) {
            id = commentNodeVO.getId();
        } else {
            id = 0;
        }
        this.n = (C15U6) ((ArrayList) this.h).get(i);
        this.f4179m = ((C15U6) ((ArrayList) this.h).get(i)).LIZJ;
        TextView textView = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        CommentNodeVO commentNodeVO2 = this.f4179m;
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
        TextView textView2 = this.e;
        CommentNodeVO commentNodeVO3 = this.f4179m;
        if (commentNodeVO3 == null || (sku = commentNodeVO3.getSku()) == null) {
            sku = "";
        }
        textView2.setText(sku);
        CommentGalleryExpandableTextView commentGalleryExpandableTextView = this.c;
        CommentNodeVO commentNodeVO4 = this.f4179m;
        if (commentNodeVO4 != null && (content = commentNodeVO4.getContent()) != null) {
            str = content;
        }
        CommentNodeVO commentNodeVO5 = this.f4179m;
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
        ImageView imageView = this.f;
        CommentNodeVO commentNodeVO6 = this.f4179m;
        if (commentNodeVO6 != null && commentNodeVO6.getLiked()) {
            i2 = R.drawable.__res_0x7f081194;
        } else {
            i2 = R.drawable.__res_0x7f08119a;
        }
        imageView.setImageResource(i2);
        TextView textView3 = this.g;
        CommentNodeVO commentNodeVO7 = this.f4179m;
        if (commentNodeVO7 != null && commentNodeVO7.getLikes() != 0) {
            CommentNodeVO commentNodeVO8 = this.f4179m;
            if (commentNodeVO8 != null) {
                lValueOf = Long.valueOf(commentNodeVO8.getLikes());
            }
            strValueOf = String.valueOf(lValueOf);
        } else {
            strValueOf = "有用";
        }
        textView3.setText(strValueOf);
        TextView textView4 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i + 1);
        sb2.append('/');
        sb2.append(((ArrayList) this.h).size());
        textView4.setText(StringBuilderCache.release(sb2));
        if (i == ((ArrayList) this.h).size() - 2 && (function0 = this.i) != null) {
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
        ImageView imageView = this.f;
        if (z) {
            i = R.drawable.__res_0x7f081194;
        } else {
            i = R.drawable.__res_0x7f08119a;
        }
        imageView.setImageResource(i);
        TextView textView = this.g;
        if (j == 0) {
            strValueOf = "有用";
        } else {
            strValueOf = String.valueOf(j);
        }
        textView.setText(strValueOf);
        CommentNodeVO commentNodeVO = this.f4179m;
        if (commentNodeVO != null) {
            commentNodeVO.setLiked(z);
        }
        CommentNodeVO commentNodeVO2 = this.f4179m;
        if (commentNodeVO2 != null) {
            commentNodeVO2.setLikes(j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20569215Tz(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new ArrayList();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0c76, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gsy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gsx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gs__res_0x7f0a3003);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.b = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gsj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (CommentGalleryExpandableTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gtu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gtt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gs6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.f = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gtm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 864));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 865));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 866));
    }
}
