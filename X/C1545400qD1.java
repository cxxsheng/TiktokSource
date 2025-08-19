package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend;
import com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0qD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1545400qD1 implements IAdWebViewDepend {
    @Override // com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend
    public String LIZ() {
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend
    public View createLoadingView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostUIDepend.class));
        if (iAdHostUIDepend != null) {
            return iAdHostUIDepend.createLoadingView(context);
        }
        return null;
    }
}
