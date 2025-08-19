package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.lynx.tasm.behavior.ImageInterceptor;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894120Yvf {
    public static void LIZIZ(InterfaceC894070Yva interfaceC894070Yva, Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(interfaceC894070Yva, uri, e);
    }

    public static void LIZ(InterfaceC894070Yva interfaceC894070Yva, Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        IAnnieXLifeCycle.DefaultImpls.loadImage(interfaceC894070Yva, context, str, str2, f, f2, transformer, handler);
    }
}
