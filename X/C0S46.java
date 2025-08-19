package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.vesdk.VEEditor;

/* renamed from: X.0S46, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S46 extends C0S4B {
    public final int h;

    @Override // X.C0S4B, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0S4B
    public final int[] LIZJ(int i, int i2) {
        int[] iArr = new int[i2];
        int i3 = i / i2;
        for (int i4 = 0; i4 < i2; i4++) {
            iArr[i4] = (i3 * i4) + this.h;
        }
        return iArr;
    }

    public C0S46(C0S1H c0s1h, LifecycleOwner lifecycleOwner, int i, int i2, int i3, VEEditor.GET_FRAMES_FLAGS get_frames_flags) {
        super(c0s1h, lifecycleOwner, i, get_frames_flags, "choose_cover");
        this.b = i2;
        this.h = i3;
    }
}
