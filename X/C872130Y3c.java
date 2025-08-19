package X;

import Y.AObjectS157S0100000_19;
import Y.AObjectS159S0100000_21;
import Y.AObjectS77S0200000_21;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872130Y3c extends AbstractC872160Y3f {
    public final QUIManager LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final C865370XqO LIZIZ() {
        return (C865370XqO) this.LIZJ.getValue();
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" source:");
        sb.append(getClass().getSimpleName());
        sb.append(' ');
        C1181120gjT.LIZ("SPlayerModule", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC872160Y3f
    public final void LIZ(Fragment owner, AObjectS159S0100000_21 observer) {
        boolean z;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(owner, observer);
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.f2462J) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setSpeedObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(Fragment owner, AObjectS159S0100000_21 observer) {
        boolean z;
        QLiveData<C868170Xuu> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.f) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setFirstFrameObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJ(Fragment owner, AObjectS157S0100000_19 observer) {
        boolean z;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865460XqX c865460XqX = (C865460XqX) this.LJ.getValue();
        if (c865460XqX != null && (mutableLiveData = c865460XqX.b) != null) {
            mutableLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setIaaPreviewEndObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJFF(Fragment owner, AObjectS157S0100000_19 observer) {
        boolean z;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.K) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setIapPreviewEndObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJI(Fragment owner, AObjectS157S0100000_19 observer) {
        boolean z;
        QLiveData<Unit> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.G) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPaidIaaObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJII(Fragment owner, AObjectS157S0100000_19 observer) {
        boolean z;
        QLiveData<Unit> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.H) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPaidIapObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(Fragment owner, AObjectS159S0100000_21 observer) {
        boolean z;
        QLiveData<Integer> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.I) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPaidIapPlayBtnVisibilityObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIIZ(Fragment owner, AObjectS159S0100000_21 observer) {
        boolean z;
        QLiveData<C860990XjK> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.e) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPausePlayObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIJ(Fragment owner, AObjectS77S0200000_21 observer) {
        boolean z;
        QLiveData<C860990XjK> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.k) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPlayCompleteObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIJJI(Fragment owner, AObjectS157S0100000_19 observer) {
        boolean z;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.F) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPlayFailedObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIL(Fragment owner, AObjectS77S0200000_21 observer) {
        boolean z;
        QLiveData<C860980XjJ> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.g) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPlayProgressObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIILIIL(Fragment owner, AObjectS77S0200000_21 observer) {
        boolean z;
        QLiveData<Integer> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.w) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPlayStatusObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIILJJIL(Fragment owner, AObjectS159S0100000_21 observer) {
        boolean z;
        QLiveData<C860990XjK> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.h) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPlayingPlayObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIILL(Fragment owner, AObjectS157S0100000_19 observer) {
        boolean z;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.C) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setRecallObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIILLIIL(Fragment owner, AObjectS159S0100000_21 observer) {
        boolean z;
        QLiveData<C868190Xuw> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AObjectS159S0100000_21 aObjectS159S0100000_21 = new AObjectS159S0100000_21(observer, 106);
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.p) != null) {
            qLiveData.observe(owner, aObjectS159S0100000_21);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setReleaseMediaObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIIZILJ(Fragment owner, AObjectS159S0100000_21 observer) {
        boolean z;
        QLiveData<C860990XjK> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C865370XqO c865370XqOLIZIZ = LIZIZ();
        if (c865370XqOLIZIZ != null && (qLiveData = c865370XqOLIZIZ.d) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setResumePlayObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJIJ(Fragment owner, AObjectS157S0100000_19 observer) {
        boolean z;
        QLiveData<C08S2> qLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C866200Xrj c866200Xrj = (C866200Xrj) this.LIZLLL.getValue();
        if (c866200Xrj != null && (qLiveData = c866200Xrj.a) != null) {
            qLiveData.observe(owner, observer);
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setTapAreaObserver] ");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C872130Y3c(C872200Y3j source, QUIManager uiManager) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.LIZIZ = uiManager;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 110));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 111));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 109));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 112));
    }
}
