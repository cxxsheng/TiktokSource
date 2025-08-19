package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4F, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4F extends C0S4E {
    public final int j;

    @Override // X.C0S4E, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0S4E
    public final int[] LIZJ(int i, int i2) {
        int[] iArr = new int[i2];
        int i3 = i / i2;
        for (int i4 = 0; i4 < i2; i4++) {
            iArr[i4] = (i3 * i4) + this.j;
        }
        return iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0S4F(InterfaceC732900SiD editor, int i, int i2, int i3, VEEditor.GET_FRAMES_FLAGS get_frames_flags, Function0<String> workingPack) {
        super(editor, i, get_frames_flags, "choose_cover", workingPack);
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(workingPack, "workingPack");
        this.j = i3;
        this.f = i2;
    }
}
