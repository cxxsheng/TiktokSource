package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xr.ringtone.ui.select.page.enumm.XrRingTonePageState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xZ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1828170xZ6 extends AbstractC374660Efl {
    public static final /* synthetic */ int e = 0;
    public final MutableLiveData<XrRingTonePageState> c;
    public final MutableLiveData d;

    public C1828170xZ6() {
        MutableLiveData<XrRingTonePageState> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
    }

    public final void Yk1(XrRingTonePageState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.c.setValue(state);
    }
}
