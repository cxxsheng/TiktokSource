package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC735300Sm5 extends Scene {
    public C735330Sm8 a;

    public abstract void LLJJIJIL(String str, String str2);

    public abstract void onHide();

    public abstract void onShow();

    public final C735330Sm8 LLJJIJIIJIL() {
        C735330Sm8 c735330Sm8 = this.a;
        if (c735330Sm8 != null) {
            return c735330Sm8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiActions");
        return null;
    }
}
