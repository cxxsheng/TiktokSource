package com.bytedance.android.ec.sdk.helper;

import X.C0O7N;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.android.ec.host.api.ui.IECStatusView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHostUIService implements C0O7N {
    public static final ECHostUIService INSTANCE = new ECHostUIService();

    private final C0O7N getService() {
        return ECBaseHostService.INSTANCE.getIECHostUIService();
    }

    @Override // X.C0O7N
    public IECStatusView getStatusView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getService().getStatusView(context);
    }

    @Override // X.C0O7N
    public Typeface getDuxFont(Context context, String fontName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        return getService().getDuxFont(context, fontName);
    }

    @Override // X.C0O7N
    public PopupWindow showDuxPopover(Activity activity, View anchorView, Bundle params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(params, "params");
        return getService().showDuxPopover(activity, anchorView, params);
    }

    @Override // X.C0O7N
    public void showToast(Context context, String content, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(content, "content");
        getService().showToast(context, content, z, z2);
    }
}
