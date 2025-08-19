package com.bytedance.android.ec.core.widget;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public interface IStatusView {
    void addViewCreators(Function0<? extends View> function0, Function0<? extends View> function02, Function0<? extends View> function03);

    boolean isECReset();

    void reset();

    void setECStatus(int i);

    void setViews(View view, View view2, View view3, boolean z);

    void showEmpty();

    void showError();

    void showLoading();

    public static final class DefaultImpls {
        public static /* synthetic */ void setViews$default(IStatusView iStatusView, View view, View view2, View view3, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    z = false;
                }
                iStatusView.setViews(view, view2, view3, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setViews");
        }
    }
}
