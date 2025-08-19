package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0yxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881780yxZ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.0QkT] */
    public static InterfaceC683340QkT LIZ(int i, Context context, String str, Function0 function0, boolean z) {
        Drawable drawable;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1277204sR c1277204sR = new C1277204sR(context);
        c1277204sR.setTipsText(str);
        if (z && (drawable = ContextCompat.getDrawable(c1277204sR.getContext(), R.drawable.__res_0x7f082ba8)) != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1277204sR.getContext(), R.color.ConstTextInverse));
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "also(...)");
            RotatingDrawable rotatingDrawable = new RotatingDrawable(drawableMutate);
            rotatingDrawable.start();
            c1277204sR.c.setImageDrawable(rotatingDrawable);
            ViewExtensionKt.LJI(c1277204sR.c);
        }
        c1277204sR.setCancelBtnClickListener(new ALambdaS550S0200000_25(objectRef, (Ref.ObjectRef<InterfaceC683340QkT>) function0, (Function0<Unit>) 68));
        C677850Qbc c677850Qbc = new C677850Qbc();
        C677860Qbd c677860Qbd = c677850Qbc.LIZ;
        c677860Qbd.LIZIZ = c1277204sR;
        c677860Qbd.LJFF = i;
        ?? LIZ2 = CreativeStyleToastFactory.LIZ(context, c677850Qbc);
        objectRef.element = LIZ2;
        return LIZ2;
    }
}
