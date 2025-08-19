package X;

import com.bytedance.android.monitorV2.event.HybridEvent;
import com.lynx.tasm.LynxView;
import java.lang.ref.WeakReference;

/* renamed from: X.1GYN, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GYN {
    public final WeakReference<LynxView> a;

    public abstract void onEventPost(HybridEvent hybridEvent);

    public C1GYN(LynxView lynxView) {
        this.a = new WeakReference<>(lynxView);
    }
}
