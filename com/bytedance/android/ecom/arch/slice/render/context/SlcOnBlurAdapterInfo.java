package com.bytedance.android.ecom.arch.slice.render.context;

import X.InterfaceC1896300zKz;
import android.view.View;

/* loaded from: classes53.dex */
public final class SlcOnBlurAdapterInfo {
    public final boolean LIZ;
    public final View LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC1896300zKz LIZLLL;

    public SlcOnBlurAdapterInfo() {
        this(false, null, 15);
    }

    public SlcOnBlurAdapterInfo(boolean z, View view) {
        this(z, view, 12);
    }

    public /* synthetic */ SlcOnBlurAdapterInfo(boolean z, View view, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : view, false, null);
    }

    public SlcOnBlurAdapterInfo(boolean z, View view, boolean z2, InterfaceC1896300zKz interfaceC1896300zKz) {
        this.LIZ = z;
        this.LIZIZ = view;
        this.LIZJ = z2;
        this.LIZLLL = interfaceC1896300zKz;
    }
}
