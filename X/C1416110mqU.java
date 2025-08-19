package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.HashMap;

/* renamed from: X.0mqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416110mqU implements ByteXGenericLifecycleObserver {
    public final Activity a;
    public final String b;
    public final boolean c;
    public final CertificationSubmit d;
    public final Bundle e;
    public boolean f;
    public final InterfaceC1416960mrr g;
    public final InterfaceC1408120mdb h;
    public final boolean i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (!this.f) {
            return;
        }
        this.f = false;
        IdentityVerifyUtil.LIZ(this.a, this.d, this.b, this.e, this.c, 0, new HashMap(), this.h, this.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1416110mqU(Activity activity, CertificationSubmit certificationSubmit, String str, Bundle bundle, boolean z, InterfaceC1408120mdb interfaceC1408120mdb, boolean z2) {
        this.a = activity;
        this.b = str;
        this.e = bundle;
        this.c = z;
        this.d = certificationSubmit;
        this.h = interfaceC1408120mdb;
        this.i = z2;
        if (activity instanceof LifecycleOwner) {
            ((LifecycleOwner) activity).getLifecycle().addObserver(this);
        }
        this.g = C1GJ7.LIZ("webcast_jsb_local_data");
    }
}
