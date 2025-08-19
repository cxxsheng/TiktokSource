package X;

import Y.AObjectS155S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SAN, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAN extends InfiniChangeMaterialsConfig {
    public static final /* synthetic */ KProperty<Object>[] I;
    public final C680160QfL A;
    public boolean B;
    public final LottieDrawable C;
    public LottieComposition D;
    public boolean E;
    public final AObjectS155S0100000_17 F;
    public final AObjectS155S0100000_17 G;
    public final AObjectS155S0100000_17 H;
    public final C0S9C z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112a4a;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112a4a;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.CHANGE_TEMPLATES;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Drawable LJJIJ() {
        if (this.B) {
            return this.C;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (this.B) {
            return -1;
        }
        return R.drawable.__res_0x7f0829cc;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SAN.class, "oldEditToolbarApi", "getOldEditToolbarApi()Lcom/ss/android/ugc/gamora/editor/toolbar/EditToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        I = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJIIZILJ() {
        if (!CreationReviewerExtKt.v(LJJJJIZL())) {
            return false;
        }
        return this.z.LIZ.getBoolean("can_shown_edit_change_template_bubble", false);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (CreationReviewerExtKt.r0(LJJJJIZL(), true) && this.E) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataCr;
        this.C.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0SAO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0SAN c0san = this.a;
                c0san.B = false;
                c0san.LJIILLIIL(true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0SAN c0san = this.a;
                c0san.B = true;
                c0san.LJIILLIIL(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0SAN c0san = this.a;
                c0san.B = false;
                c0san.LJIILLIIL(true);
            }
        });
        InterfaceC719860S5l interfaceC719860S5l = (InterfaceC719860S5l) this.A.getValue(this, I[0]);
        if (interfaceC719860S5l != null && (mutableLiveDataCr = interfaceC719860S5l.cr()) != null) {
            mutableLiveDataCr.observe(this.n, this.F);
        }
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.CHANGE_TEMPLATES;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.G);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.H);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SAN(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        super(lifecycleOwner, diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.z = new C0S9C();
        this.A = C680170QfM.LIZIZ(this.f13557m, InterfaceC719860S5l.class);
        this.C = new LottieDrawable();
        this.E = true;
        this.F = new AObjectS155S0100000_17(this, 93);
        this.G = new AObjectS155S0100000_17(this, 89);
        this.H = new AObjectS155S0100000_17(this, 96);
    }
}
