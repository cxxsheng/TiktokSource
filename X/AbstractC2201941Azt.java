package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.1Azt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2201941Azt extends AbstractC2274651Dts {
    public final C2201961Azv mUserVisibleLifecycleOwner = new C2201961Azv();
    public boolean mUserVisibleHint = true;
    public boolean mResume = false;
    public boolean mStart = false;
    public final LifecycleObserver mUserVisibleLifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.1Azu
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
                return;
            }
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
                return;
            }
            if (event == Lifecycle.Event.ON_STOP) {
                onStop();
            } else if (event == Lifecycle.Event.ON_START) {
                onStart();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy() {
            this.a.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_DESTROY);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public void onPause() {
            AbstractC2201941Azt abstractC2201941Azt = this.a;
            abstractC2201941Azt.mResume = false;
            if (abstractC2201941Azt.mUserVisibleHint) {
                abstractC2201941Azt.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_PAUSE);
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public void onResume() {
            AbstractC2201941Azt abstractC2201941Azt = this.a;
            abstractC2201941Azt.mResume = true;
            if (abstractC2201941Azt.mUserVisibleHint) {
                abstractC2201941Azt.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_RESUME);
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            AbstractC2201941Azt abstractC2201941Azt = this.a;
            abstractC2201941Azt.mStart = true;
            if (abstractC2201941Azt.mUserVisibleHint) {
                abstractC2201941Azt.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_START);
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStop() {
            AbstractC2201941Azt abstractC2201941Azt = this.a;
            abstractC2201941Azt.mStart = false;
            if (abstractC2201941Azt.mUserVisibleHint) {
                abstractC2201941Azt.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_STOP);
            }
        }
    };

    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public LifecycleOwner getUserVisibleHintLifecycleOwner() {
        return this.mUserVisibleLifecycleOwner;
    }

    public Lifecycle getUserVisibleHintLifecycle() {
        C2201961Azv c2201961Azv = this.mUserVisibleLifecycleOwner;
        if (c2201961Azv.a == null) {
            c2201961Azv.a = new LifecycleRegistry(c2201961Azv);
        }
        return c2201961Azv.a;
    }

    @Override // com.bytedance.scene.Scene
    public boolean isVisible() {
        if (super.isVisible() && this.mUserVisibleHint) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        getLifecycle().removeObserver(this.mUserVisibleLifecycleObserver);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.mUserVisibleHint = bundle.getBoolean("bd-scene-nav:scene_user_visible_hint");
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("bd-scene-nav:scene_user_visible_hint", this.mUserVisibleHint);
    }

    @Override // com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_CREATE);
        getLifecycle().addObserver(this.mUserVisibleLifecycleObserver);
    }

    public void setUserVisibleHint(boolean z) {
        if (this.mUserVisibleHint == z) {
            return;
        }
        this.mUserVisibleHint = z;
        dispatchVisibleChanged();
        if (this.mUserVisibleHint) {
            if (this.mStart) {
                this.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_START);
            }
            if (this.mResume) {
                this.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_RESUME);
                return;
            }
            return;
        }
        if (this.mResume) {
            this.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_PAUSE);
        }
        if (!this.mStart) {
            return;
        }
        this.mUserVisibleLifecycleOwner.LIZ(Lifecycle.Event.ON_STOP);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }
}
