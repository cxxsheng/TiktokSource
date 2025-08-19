package X;

import Y.ACListenerS54S0100000_17;
import Y.AConsumerS116S0100000_29;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359940lNt {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final boolean LIZJ;
    public final C1359950lNu LIZLLL;
    public ViewGroup LJ;
    public BaseTransitionView LJFF;
    public TextView LJI;
    public View LJII;
    public boolean LJIIIIZZ;
    public final PublishSubject<Boolean> LJIIIZ;
    public final PublishSubject<Boolean> LJIIJ;
    public final CompositeDisposable LJIIJJI;

    public final void LIZ() {
        if (!this.LJIIIIZZ) {
            ViewGroup root = this.LIZ;
            Intrinsics.checkNotNullParameter(root, "root");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3758, root, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS54S0100000_17(this, 3));
            this.LJ = viewGroup;
            ViewGroup viewGroup2 = this.LIZ;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                viewGroup = null;
            }
            viewGroup2.addView(viewGroup);
            ViewGroup contentView = this.LJ;
            if (contentView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                contentView = null;
            }
            Intrinsics.checkNotNullParameter(contentView, "contentView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._1_0_res_0x7f0ab809);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            C1359950lNu c1359950lNu = this.LIZLLL;
            String str = c1359950lNu.LIZ;
            if (str != null) {
                textView.setText(str);
            }
            if (c1359950lNu.LIZIZ != 0) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c1359950lNu.LIZIZ));
            }
            this.LJI = textView;
            ViewGroup content = this.LJ;
            if (content == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                content = null;
            }
            Intrinsics.checkNotNullParameter(content, "content");
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.mx6);
            if (imageView != null) {
                if (!this.LIZJ) {
                    imageView.setVisibility(8);
                }
                int i = this.LIZLLL.LIZJ;
                if (i != 0) {
                    imageView.setImageResource(i);
                }
            } else {
                imageView = null;
            }
            this.LJII = imageView;
            ViewGroup content2 = this.LJ;
            if (content2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                content2 = null;
            }
            Intrinsics.checkNotNullParameter(content2, "content");
            View view = this.LIZIZ;
            BaseTransitionView baseTransitionView = new BaseTransitionView(view, null, view, AFLambdaS387S0000000_29.get$arr$(10));
            Disposable disposableSubscribe = baseTransitionView.LJI().subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 35), 17));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJIIJJI.add(disposableSubscribe);
            this.LJFF = baseTransitionView;
            baseTransitionView.LJ();
            this.LJIIIIZZ = true;
        }
    }

    public final void LIZIZ(boolean z) {
        float f;
        if (z) {
            BaseTransitionView baseTransitionView = this.LJFF;
            if (baseTransitionView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                baseTransitionView = null;
            }
            baseTransitionView.LIZLLL(null);
        } else {
            BaseTransitionView baseTransitionView2 = this.LJFF;
            if (baseTransitionView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                baseTransitionView2 = null;
            }
            baseTransitionView2.LIZJ(null);
        }
        View view = this.LJII;
        if (view != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            if (!z) {
                f = 0.0f;
            } else {
                f = 180.0f;
            }
            viewPropertyAnimatorAnimate.rotation(f).setDuration(300L).start();
        }
    }

    public C1359940lNt(ViewGroup root, View folderListContentView, boolean z, Function1<? super C1359950lNu, Unit> function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(folderListContentView, "folderListContentView");
        this.LIZ = root;
        this.LIZIZ = folderListContentView;
        this.LIZJ = z;
        C1359950lNu c1359950lNu = new C1359950lNu();
        this.LIZLLL = c1359950lNu;
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIIZ = publishSubjectCreate;
        PublishSubject<Boolean> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIIJ = publishSubjectCreate2;
        this.LJIIJJI = new CompositeDisposable();
        if (function1 != null) {
            function1.invoke(c1359950lNu);
        }
    }
}
