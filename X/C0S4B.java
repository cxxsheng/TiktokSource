package X;

import Y.ACallableS0S0402100_17;
import Y.ACallableS404S0100000_17;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.vesdk.VEEditor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0S4B, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0S4B implements C02XT, ByteXGenericLifecycleObserver {
    public final int a;
    public int b;
    public final C0S1H c;
    public int[] d;
    public final String e;
    public final List<Long> f = new ArrayList();
    public final VEEditor.GET_FRAMES_FLAGS g;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C02XT
    public final int LIZIZ() {
        return this.a;
    }

    @Override // X.C02XT
    public final void reset() {
        this.b = -1;
        this.d = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Task.callInBackground(new ACallableS404S0100000_17(this, 23));
        C1769950w3C.LIZ(this.e, this.f);
    }

    public int[] LIZJ(int i, int i2) {
        int[] iArr = new int[i2];
        int i3 = i / i2;
        for (int i4 = 0; i4 < i2; i4++) {
            iArr[i4] = i3 * i4;
        }
        return iArr;
    }

    @Override // X.C02XT
    public final void LIZ(int i, int i2, C02XW c02xw) {
        boolean z;
        int i3 = i;
        int i4 = i2;
        int duration = this.c.getDuration();
        int i5 = this.b;
        if (i5 > 0 && i5 == duration) {
            z = false;
        } else {
            this.b = duration;
            z = true;
        }
        if (this.d == null || z) {
            this.d = LIZJ(this.b, this.a);
        }
        int[] iArr = this.d;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if ((i4 <= i3 || i3 == -1) && i4 != -1) {
            i3 = -1;
        } else {
            i4 = -1;
        }
        Task.callInBackground(new ACallableS0S0402100_17(this, iArr, i3, i4, c02xw, atomicInteger, System.currentTimeMillis(), 1));
    }

    public C0S4B(C0S1H c0s1h, LifecycleOwner lifecycleOwner, int i, VEEditor.GET_FRAMES_FLAGS get_frames_flags, String str) {
        lifecycleOwner.getLifecycle().addObserver(this);
        this.c = c0s1h;
        this.a = i;
        this.g = get_frames_flags;
        this.e = str;
    }
}
