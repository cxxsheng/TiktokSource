package com.bytedance.android.ec.host.api.hybrid;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface IECAnnieCardCallback {

    public static final class DefaultImpls {
        public static void onPrepareTemplateEnd(IECAnnieCardCallback iECAnnieCardCallback, boolean z, String resFrom) {
            Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        }
    }

    void onLoadFail(View view, String str, String str2);

    void onLoadSuccess(View view);

    void onPrepareTemplateEnd(boolean z, String str);
}
