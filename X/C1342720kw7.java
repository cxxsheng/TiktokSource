package X;

import Y.ACListenerS17S0300000_16;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0kw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342720kw7 implements InterfaceC1342270kvO<C1342200kvH>, BaseJediView {
    public final FragmentActivity a;
    public final Lifecycle b;
    public final MovieDetailViewModel c;
    public final boolean d;
    public View e;
    public ViewGroup f;
    public View g;
    public View h;
    public CheckableImageView i;
    public DuxTextView j;
    public View k;
    public RemoteImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f3232m;
    public C1342200kvH n;
    public boolean o;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    public final void LIZLLL(C433060Grl c433060Grl) {
        AiProfileModelResponse aiProfileModelResponse;
        if (this.o && (aiProfileModelResponse = c433060Grl.LIZ) != null && c433060Grl.LIZIZ) {
            RemoteImageView remoteImageView = this.l;
            View view = null;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBtnImage");
                remoteImageView = null;
            }
            C1343060kwf c1343060kwf = C1343060kwf.LIZ;
            FragmentActivity fragmentActivity = this.a;
            AiPortraitModelStruct model = aiProfileModelResponse.getModel();
            c1343060kwf.getClass();
            C1343060kwf.LIZ(fragmentActivity, remoteImageView, model);
            View view2 = this.k;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBtnContainer");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS17S0300000_16(aiProfileModelResponse, this, view2, 13));
            View view3 = this.k;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBtnContainer");
            } else {
                view = view3;
            }
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d373a, container, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d5v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d5__res_0x7f0a1f30);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pkj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fz3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fz4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fz5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f3232m = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().aiPortraitDisplayAdjust() || this.o) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060126));
            View view = this.k;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftBtnContainer");
                view = null;
            }
            view.setBackground(gradientDrawable);
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
                view2 = null;
            }
            view2.setBackground(gradientDrawable);
        }
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera()) {
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view3 = null;
            }
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().zoomView(view3, true);
        }
    }

    public final void LJ(C1342130kvA c1342130kvA) {
        int i;
        int i2;
        boolean z;
        DuxTextView duxTextView = this.j;
        ViewGroup viewGroup = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectText");
            duxTextView = null;
        }
        FragmentActivity fragmentActivity = this.a;
        if (C432540Gqv.LIZIZ(c1342130kvA)) {
            i = R.string.__res_0x7f115fb8;
        } else {
            i = R.string.__res_0x7f1185ee;
        }
        duxTextView.setText(fragmentActivity.getString(i));
        CheckableImageView checkableImageView = this.i;
        if (checkableImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectButtonImage");
            checkableImageView = null;
        }
        if (C432540Gqv.LIZIZ(c1342130kvA)) {
            i2 = R.drawable.__res_0x7f0826ed;
        } else {
            i2 = R.drawable.__res_0x7f0826e9;
        }
        checkableImageView.setActualImageResource(i2);
        C1342200kvH c1342200kvH = this.n;
        if (c1342200kvH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentData");
            c1342200kvH = null;
        }
        if (!this.d) {
            z = false;
        } else {
            z = !c1342200kvH.LIZIZ.LJ();
        }
        if (!z) {
            View view = this.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
                view = null;
            }
            view.setVisibility(8);
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(8);
            return;
        }
        View view2 = this.h;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectContainer");
            view2 = null;
        }
        view2.setVisibility(0);
        ViewGroup viewGroup3 = this.f;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            viewGroup3 = null;
        }
        if (!(C2146908Mm.LIZ(viewGroup3) instanceof LinearLayout)) {
            return;
        }
        ViewGroup viewGroup4 = this.f;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        } else {
            viewGroup = viewGroup4;
        }
        ViewGroup viewGroupLIZ = C2146908Mm.LIZ(viewGroup);
        if (viewGroupLIZ == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.f_g_res_0x7f0a2ceb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.f_h_res_0x7f0a2cec);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
    @Override // X.InterfaceC1342270kvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void render(X.C1342200kvH r12) {
        /*
            r11 = this;
            X.0kvH r12 = (X.C1342200kvH) r12
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r4 = r11
            r4.n = r12
            r2 = 0
            X.0kvA r0 = r12.LIZIZ
            com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem r0 = r0.LIZLLL()
            if (r0 == 0) goto L9a
            boolean r1 = X.C1344100kyL.LIZJ(r0)
            r0 = 1
            if (r1 != r0) goto L9a
        L1a:
            r4.o = r0
            X.0kvA r0 = r12.LIZIZ
            r4.LJ(r0)
            com.bytedance.dux.text.DuxTextView r3 = r4.f3232m
            if (r3 != 0) goto L2b
            java.lang.String r0 = "leftBtnText"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = r2
        L2b:
            androidx.fragment.app.FragmentActivity r1 = r4.a
            r0 = 2131854839(0x7f1185f7, float:1.9343364E38)
            java.lang.String r0 = androidx.core.content.ContextCompat.getString(r1, r0)
            r3.setText(r0)
            com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel r0 = r4.c
            com.bytedance.jedi.arch.State r0 = com.bytedance.jedi.arch.BaseJediView.DefaultImpls.LIZIZ(r4, r0)
            com.ss.android.ugc.aweme.movie.presenter.MovieDetailState r0 = (com.ss.android.ugc.aweme.movie.presenter.MovieDetailState) r0
            X.0R2o r0 = r0.getCurrentProfilePortraitData()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r0.peekContent()
            X.0Grl r0 = (X.C433060Grl) r0
            if (r0 == 0) goto L50
            r4.LIZLLL(r0)
        L50:
            android.view.View r1 = r4.h
            if (r1 != 0) goto L5a
            java.lang.String r0 = "collectContainer"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r2
        L5a:
            X.0kw6 r0 = new X.0kw6
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            com.ss.android.ugc.aweme.music.ui.CheckableImageView r0 = r4.i
            if (r0 != 0) goto L98
            java.lang.String r0 = "collectButtonImage"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L6b:
            X.0kw5 r0 = new X.0kw5
            r0.<init>()
            r2.setOnStateChangeListener(r0)
            com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel r3 = r4.c
            com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1
                static {
                    /*
                        com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1 r0 = new com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1) com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1.INSTANCE com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<com.ss.android.ugc.aweme.movie.presenter.MovieDetailState> r3 = com.ss.android.ugc.aweme.movie.presenter.MovieDetailState.class
                        java.lang.String r2 = "getFavoriteStateChangedEvent()Lcom/bytedance/jedi/arch/Event;"
                        r1 = 0
                        java.lang.String r0 = "favoriteStateChangedEvent"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        com.ss.android.ugc.aweme.movie.presenter.MovieDetailState r2 = (com.ss.android.ugc.aweme.movie.presenter.MovieDetailState) r2
                        X.0R2o r0 = r2.getFavoriteStateChangedEvent()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$1.get(java.lang.Object):java.lang.Object");
                }
            }
            r7 = 0
            kotlin.jvm.internal.ALambdaS965S0100000_28 r1 = new kotlin.jvm.internal.ALambdaS965S0100000_28
            r0 = 25
            r1.<init>(r4, r0)
            r9 = 2
            com.bytedance.jedi.arch.SubscriptionConfig r0 = new com.bytedance.jedi.arch.SubscriptionConfig
            r0.<init>()
            r4.selectNonNullSubscribe(r3, r2, r0, r1)
            com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel r5 = r4.c
            com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3 r6 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3
                static {
                    /*
                        com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3 r0 = new com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3) com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3.INSTANCE com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<com.ss.android.ugc.aweme.movie.presenter.MovieDetailState> r3 = com.ss.android.ugc.aweme.movie.presenter.MovieDetailState.class
                        java.lang.String r2 = "getCurrentProfilePortraitData()Lcom/bytedance/jedi/arch/Event;"
                        r1 = 0
                        java.lang.String r0 = "currentProfilePortraitData"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        com.ss.android.ugc.aweme.movie.presenter.MovieDetailState r2 = (com.ss.android.ugc.aweme.movie.presenter.MovieDetailState) r2
                        X.0R2o r0 = r2.getCurrentProfilePortraitData()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.half.MovieUnderHeaderInteractiveWidget$registerObserver$3.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS965S0100000_28 r8 = new kotlin.jvm.internal.ALambdaS965S0100000_28
            r0 = 26
            r8.<init>(r4, r0)
            r10 = r7
            com.bytedance.jedi.arch.ISubscriber.DefaultImpls.selectSubscribe$default(r4, r5, r6, r7, r8, r9, r10)
            return
        L98:
            r2 = r0
            goto L6b
        L9a:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1342720kw7.render(java.lang.Object):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    public C1342720kw7(FragmentActivity context, Lifecycle _lifecycle, MovieDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = context;
        this.b = _lifecycle;
        this.c = viewModel;
        this.d = true;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
