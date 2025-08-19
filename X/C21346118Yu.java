package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21346118Yu {
    public static final String LIZ(InterfaceC21342018Xf interfaceC21342018Xf) {
        String key;
        if (interfaceC21342018Xf != null) {
            key = interfaceC21342018Xf.getKey();
        } else {
            key = null;
        }
        return C21342318Xi.LJIILJJIL(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LIZIZ(C21342218Xh c21342218Xh) {
        if (c21342218Xh instanceof C21342218Xh) {
            return C21342318Xi.LJJ(c21342218Xh);
        }
        if (c21342218Xh instanceof C21342518Xk) {
            return C21342318Xi.LJJIFFI((C21342518Xk) c21342218Xh, C18WR.LJII());
        }
        return false;
    }

    public static final void LIZLLL(ImageView imageView, String localPath) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        imageView.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(localPath));
    }

    public static final Uri LJ(int i, Context context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            objCreateFailure = Uri.parse("android.resource://" + context.getPackageName() + '/' + i);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.ut.ResourceExt", "toDrawableUri", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Uri) objCreateFailure;
    }

    public static final void LIZJ(int i, View view, Function2 onResult) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Drawable drawable = view.getContext().getResources().getDrawable(i);
        Intrinsics.checkNotNullExpressionValue(drawable, "context.resources.getDrawable(idRes)");
        onResult.invoke(view, drawable);
    }
}
