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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4E, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0S4E implements C02XT, ByteXGenericLifecycleObserver {
    public final InterfaceC732900SiD a;
    public final int b;
    public final VEEditor.GET_FRAMES_FLAGS c;
    public final String d;
    public final Function0<String> e;
    public int f;
    public int[] g;
    public final List<Long> h;
    public final String i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C02XT
    public final int LIZIZ() {
        return this.b;
    }

    @Override // X.C02XT
    public final void reset() {
        this.f = -1;
        this.g = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Task.callInBackground(new ACallableS404S0100000_17(this, 21));
        C1769950w3C.LIZ(this.d, this.h);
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
    public final void LIZ(int i, int i2, C02XW videoCoverGeneratorListener) {
        boolean z;
        int i3 = i;
        int i4 = i2;
        Intrinsics.checkNotNullParameter(videoCoverGeneratorListener, "videoCoverGeneratorListener");
        int iLJJLIIIJ = this.a.LJJLIIIJ(this.e.invoke());
        int i5 = this.f;
        if (i5 > 0 && i5 == iLJJLIIIJ) {
            z = false;
        } else {
            this.f = iLJJLIIIJ;
            z = true;
        }
        if (this.g == null || z) {
            this.g = LIZJ(this.f, this.b);
        }
        int[] iArr = this.g;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if ((i4 <= i3 || i3 == -1) && i4 != -1) {
            i3 = -1;
        } else {
            i4 = -1;
        }
        Task.callInBackground(new ACallableS0S0402100_17(iArr, this, i3, i4, atomicInteger, videoCoverGeneratorListener, System.currentTimeMillis(), 0));
    }

    public C0S4E(InterfaceC732900SiD editor, int i, VEEditor.GET_FRAMES_FLAGS get_frames_flags, String scene, Function0<String> workingPack) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(workingPack, "workingPack");
        this.a = editor;
        this.b = i;
        this.c = get_frames_flags;
        this.d = scene;
        this.e = workingPack;
        this.h = new ArrayList();
        this.i = "VEVideoCoverGeneratorImpl";
    }
}
