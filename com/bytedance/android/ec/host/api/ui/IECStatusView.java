package com.bytedance.android.ec.host.api.ui;

import X.C0DUA;
import android.content.Context;
import android.view.View;

/* loaded from: classes53.dex */
public interface IECStatusView {
    public static final C0DUA Companion = new Object() { // from class: X.0DUA
    };

    boolean isECReset();

    void resetEC();

    void setECStatus(int i);

    void setEmptyViewAndErrorView(Context context, View view, View view2);

    void showECEmpty();

    void showECError();

    void showECLoading();
}
