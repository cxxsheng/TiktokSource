package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037840d0N {
    @JvmStatic
    public static ViewStubDelegate LIZ(int i, View root, boolean z) {
        Intrinsics.checkNotNullParameter(root, "root");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, i);
        if (viewStub != null) {
            return new ViewStubDelegate(viewStub, z);
        }
        return null;
    }
}
