package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1865307Ce implements C1DEE {
    public final Dialog a;

    @Override // X.C1DEE
    public final Object za() {
        return this.a;
    }

    @Override // X.C1DEE
    public final boolean isShowing() {
        return this.a.isShowing();
    }

    @Override // X.C1DEE
    public final Activity getOwnerActivity() {
        ContextWrapper contextWrapper;
        if (this.a.getOwnerActivity() != null) {
            return this.a.getOwnerActivity();
        }
        Context context = this.a.getContext();
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                context = contextWrapper.getBaseContext();
            } else {
                context = null;
            }
        }
        return null;
    }

    public C1865307Ce(Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.a = dialog;
        Window window = dialog.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag(R.id.stz, this);
        }
    }
}
