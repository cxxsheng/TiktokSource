package com.bytedance.android.horizon.music;

import X.C1660990tDS;
import X.InterfaceC1662260tFV;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes28.dex */
public final class MusicPlayVM extends ViewModel {
    public static final C1660990tDS e = new C1660990tDS();
    public boolean a;
    public boolean b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 19));
    public final Map<String, IPlayListener> d = new LinkedHashMap();

    public final InterfaceC1662260tFV Yk1() {
        return (InterfaceC1662260tFV) this.c.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (this.a) {
            Yk1().release();
        }
    }
}
