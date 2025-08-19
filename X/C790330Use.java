package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Use, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790330Use implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final FragmentActivity b;
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final C0VMQ d = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0VMQ
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDetached(FragmentManager fm, Fragment f) {
            IExternalContactService contactService;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDetached(fm, f);
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null && contactService.isDialogCoverInF2fPage(f)) {
                this.a.c.setValue(Boolean.FALSE);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
            IExternalContactService contactService;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(context, "context");
            super.onFragmentAttached(fm, f, context);
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null && contactService.isDialogCoverInF2fPage(f)) {
                this.a.c.setValue(Boolean.TRUE);
            }
        }
    };

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LIZ() {
        FragmentManager supportFragmentManager;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks(this.d, false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        FragmentManager supportFragmentManager;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(this.d);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0VMQ] */
    public C790330Use(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner) {
        this.a = lifecycleOwner;
        this.b = fragmentActivity;
    }
}
