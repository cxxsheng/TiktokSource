package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerApiHolder;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731020SfB<T> implements InvocationHandler {
    public final C731030SfC<T> a;

    public C731020SfB(EditStickerApiHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.a = holder;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] objArr) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(method, "method");
        C731030SfC<T> c731030SfC = this.a;
        T tLIZ = c731030SfC.LIZ;
        if (tLIZ == null && (tLIZ = c731030SfC.LIZ()) == null) {
            return null;
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, tLIZ, Arrays.copyOf(objArr, objArr.length));
    }
}
