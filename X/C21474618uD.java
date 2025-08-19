package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.excitingvideo.InsertScreenView;
import com.ss.android.excitingvideo.interstitial.IInterstitialAd;
import com.ss.android.excitingvideo.interstitial.InterstitialAdParams;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21474618uD implements IInterstitialAd {
    public static final Set<Integer> LJFF = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 3, 5, 15});
    public static final Set<String> LJI = SetsKt__SetsKt.setOf((Object[]) new String[]{"app", "web"});
    public final Activity LIZ;
    public final BaseAd LIZIZ;
    public final InterstitialAdParams LIZJ;
    public final InsertScreenView LIZLLL;
    public final C21475118uI LJ;

    @Override // com.ss.android.excitingvideo.interstitial.IInterstitialAd
    public final void hide() {
        this.LIZLLL.hideView();
    }

    @Override // com.ss.android.excitingvideo.interstitial.IInterstitialAd
    public final void show() {
        this.LIZLLL.showView();
    }

    @Override // com.ss.android.excitingvideo.interstitial.IInterstitialAd
    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 componentCallbacks2 = this.LIZ;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJ);
        }
        this.LIZLLL.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.18uI, androidx.lifecycle.LifecycleObserver] */
    public C21474618uD(Activity activity, BaseAd ad, InterstitialAdParams params) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = activity;
        this.LIZIZ = ad;
        this.LIZJ = params;
        this.LIZLLL = new InsertScreenView(activity);
        ?? r1 = new ByteXGenericLifecycleObserver() { // from class: X.18uI
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LIZLLL.onPause();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.LIZLLL.onResume();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                LifecycleOwner lifecycleOwner2;
                Lifecycle lifecycle2;
                ComponentCallbacks2 componentCallbacks2 = this.a.LIZ;
                if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) componentCallbacks2) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle2.removeObserver(this);
                }
            }
        };
        this.LJ = r1;
        if ((activity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) activity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != 0) {
            lifecycle.addObserver(r1);
        }
    }
}
