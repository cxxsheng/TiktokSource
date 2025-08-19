package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21467918t8 extends AbstractC21469718tQ {
    public final String a;
    public final C21467318t2 b;

    @Override // X.AbstractC21469718tQ, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC21469718tQ
    public final IJsBridgeMethod LIZIZ() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21467918t8(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showRewardAdWithInspireData";
        this.b = new C21467318t2();
    }
}
