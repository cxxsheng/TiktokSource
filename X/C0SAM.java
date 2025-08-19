package X;

import Y.AObjectS155S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SAM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAM extends ChangeMaterialsConfig {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2150J;
    public final C0S9C A;
    public final C680150QfK B;
    public boolean C;
    public final LottieDrawable D;
    public LottieComposition E;
    public boolean F;
    public final AObjectS155S0100000_17 G;
    public final AObjectS155S0100000_17 H;
    public final AObjectS155S0100000_17 I;
    public final LifecycleOwner z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112a4a;
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112a4a;
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.CHANGE_TEMPLATES;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Drawable LJJIJ() {
        if (this.C) {
            return this.D;
        }
        return null;
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (this.C) {
            return -1;
        }
        return R.drawable.__res_0x7f083327;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SAM.class, "oldEditToolbarApi", "getOldEditToolbarApi()Lcom/ss/android/ugc/gamora/editor/toolbar/EditToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f2150J = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJIIZILJ() {
        if (!VideoPublishEditModelExtKt.LJLJL(LJJJJJL())) {
            return false;
        }
        VideoPublishEditModelExtKt.LLFF(LJJJJJL());
        return this.A.LIZ.getBoolean("can_shown_edit_change_template_bubble", false);
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (VideoPublishEditModelExtKt.LL(LJJJJJL(), true) && this.F) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        this.D.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0SAP
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0SAM c0sam = this.a;
                c0sam.C = false;
                c0sam.LJIILLIIL(true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0SAM c0sam = this.a;
                c0sam.C = true;
                c0sam.LJIILLIIL(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0SAM c0sam = this.a;
                c0sam.C = false;
                c0sam.LJIILLIIL(true);
            }
        });
        ((InterfaceC719860S5l) this.B.getValue(this, f2150J[0])).cr().observe(this.z, this.G);
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.CHANGE_TEMPLATES;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.z, this.H);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.z, this.I);
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SAM(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        super(lifecycleOwner, diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.z = lifecycleOwner;
        this.A = new C0S9C();
        this.B = C680170QfM.LIZ(this.f13906m, InterfaceC719860S5l.class);
        this.D = new LottieDrawable();
        this.F = true;
        this.G = new AObjectS155S0100000_17(this, 162);
        this.H = new AObjectS155S0100000_17(this, 159);
        this.I = new AObjectS155S0100000_17(this, 164);
    }
}
