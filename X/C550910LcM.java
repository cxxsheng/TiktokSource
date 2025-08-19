package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0LcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550910LcM {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.Bitmap] */
    public static Bitmap LIZ(ViewGroup viewGroup) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        viewGroup.draw(canvas);
        return (Bitmap) objectRef.element;
    }
}
