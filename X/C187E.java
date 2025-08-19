package X;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.187E, reason: invalid class name */
/* loaded from: classes39.dex */
public class C187E extends Property<ImageView, Matrix> {
    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Matrix get(ImageView imageView) {
        return null;
    }

    public C187E(Class cls) {
        super(cls, "animatedTransform");
    }

    @Override // android.util.Property
    public final void set(ImageView imageView, Matrix matrix) throws NoSuchMethodException, SecurityException {
        if (!C187F.LIZIZ) {
            try {
                Method declaredMethod = ImageView.class.getDeclaredMethod("animateTransform", Matrix.class);
                C187F.LIZ = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            C187F.LIZIZ = true;
        }
        Method method = C187F.LIZ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, imageView, new Object[]{matrix});
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }
}
