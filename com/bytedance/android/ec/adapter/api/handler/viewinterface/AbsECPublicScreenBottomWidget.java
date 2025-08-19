package com.bytedance.android.ec.adapter.api.handler.viewinterface;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class AbsECPublicScreenBottomWidget extends AbsECExternalWidget {
    public String a;
    public IECPublicScreenBottomListener b;

    public abstract String getBusinessName();

    public void onInit() {
    }

    public final String getBiz() {
        return this.a;
    }

    public final IECPublicScreenBottomListener getCallback() {
        return this.b;
    }

    public final void onInit(String str, IECPublicScreenBottomListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = str;
        this.b = callback;
        onInit();
    }
}
