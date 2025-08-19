package com.bytedance.android.gamecp.host_api.service;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;

/* loaded from: classes35.dex */
public interface ILiveActionHandleService extends IBaseHostService {
    boolean handle(Context context, Uri uri);

    boolean handle(Context context, String str);

    boolean handleWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener);

    void openExternalBrowser(Context context, String str, String str2);
}
