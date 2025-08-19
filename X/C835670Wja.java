package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835670Wja {
    public static final Drawable LIZ(Function1<? super InterfaceC835660WjZ, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        C835680Wjb c835680Wjb = new C835680Wjb(new GradientDrawable());
        init.invoke(c835680Wjb);
        return c835680Wjb.LIZ;
    }
}
