package com.bytedance.android.ad.sheo.behavior;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface SHBehavior<T extends View> {

    public static final class DefaultImpls {
        public static <T extends View> void onViewCreated(SHBehavior<T> sHBehavior, T view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    T createView(Context context);

    void onViewCreated(T t2);

    void release();
}
