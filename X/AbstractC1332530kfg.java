package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1332530kfg implements InterfaceC714370RtQ, InterfaceC1555710qTe {
    public final Activity a;

    public AbstractC1332530kfg(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }

    @Override // X.InterfaceC1555710qTe
    public final void enable(boolean z) {
        if (z) {
            ComponentCallbacks2 componentCallbacks2 = this.a;
            if (componentCallbacks2 instanceof C0XIN) {
                if ((componentCallbacks2 instanceof IMainActivity) || (componentCallbacks2 instanceof AnonymousClass1463)) {
                    ((C0XIN) componentCallbacks2).registerActivityOnKeyDownListener(this);
                }
                if (C19512111Fk.LIZIZ.isUserProfileActivity(this.a)) {
                    ((C0XIN) this.a).registerActivityOnKeyDownListener(this);
                }
                C1IUN.LIZJ.a(this.a, this);
                return;
            }
            return;
        }
        ComponentCallbacks2 componentCallbacks22 = this.a;
        if (!(componentCallbacks22 instanceof C0XIN)) {
            return;
        }
        if ((componentCallbacks22 instanceof IMainActivity) || (componentCallbacks22 instanceof AnonymousClass1463)) {
            ((C0XIN) componentCallbacks22).unRegisterActivityOnKeyDownListener(this);
        }
        if (C19512111Fk.LIZIZ.isUserProfileActivity(this.a)) {
            ((C0XIN) this.a).unRegisterActivityOnKeyDownListener(this);
        }
        C1IUN.LIZJ.X(this.a, this);
    }
}
