package com.bytedance.android.ec.window.base.shop;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreBottomDialog extends AppCompatDialog {
    private final void makeSizeFullScreen() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        ECUIExtensionsKt.makeSizeFullScreen(window);
        window.setGravity(80);
    }

    private final void makeStatusBarTransparent() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        ECUIExtensionsKt.makeStatusBarTransparent(window);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECStoreBottomDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        makeStatusBarTransparent();
        makeSizeFullScreen();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreBottomDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
