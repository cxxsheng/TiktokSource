package X;

import android.os.Message;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* renamed from: X.0HCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441500HCv extends AbstractC447610Ha8 {
    public static volatile C441500HCv b;
    public C0HD0 a;

    @Override // X.AbstractC447610Ha8
    public final C447650HaC LIZIZ(Object obj, Method method, Object[] objArr) {
        if (TextUtils.equals(method.getName(), "handleMessage")) {
            this.a.LIZ((Message) objArr[0]);
        }
        return new C447650HaC();
    }
}
