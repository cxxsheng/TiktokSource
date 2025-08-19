package com.bytedance.android.ec.common.api;

import android.content.Context;

/* loaded from: classes7.dex */
public interface IECPendantStateListener {
    void onDestroy(String str, Context context, String str2);

    void onHide(String str, Context context, String str2);

    void onShow(String str, Context context, String str2);
}
