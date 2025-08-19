package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.live.core.tetris.layout.IViewPool;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1699506eM {
    public final LayoutInflater LIZ;
    public final HashMap<Class<? extends View>, Constructor<? extends View>> LIZIZ;

    public Context LIZIZ() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public C1699506eM(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        this.LIZ = layoutInflater;
        this.LIZIZ = new HashMap<>();
    }

    public <T extends View> T LIZ(Class<T> viewClass) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Constructor<T> declaredConstructor;
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        if (this.LIZIZ.containsKey(viewClass)) {
            GenericDeclaration genericDeclaration = this.LIZIZ.get(viewClass);
            Intrinsics.checkNotNull(genericDeclaration);
            declaredConstructor = (Constructor) genericDeclaration;
        } else {
            declaredConstructor = viewClass.getDeclaredConstructor(Context.class);
            this.LIZIZ.put(viewClass, declaredConstructor);
        }
        T tNewInstance = declaredConstructor.newInstance(this.LIZ.getContext());
        Intrinsics.checkNotNull(tNewInstance, "null cannot be cast to non-null type T of com.bytedance.android.live.core.tetris.layer.core.tetris.TetrisLayoutInflater.createView");
        return tNewInstance;
    }

    public View LIZJ(int i) {
        if (this.LIZ.getContext() instanceof AppCompatActivity) {
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            IViewPool iViewPoolObtainViewPool = ViewPools.obtainViewPool((AppCompatActivity) context);
            if (iViewPoolObtainViewPool.LIZ(i)) {
                View viewLIZIZ = iViewPoolObtainViewPool.LIZIZ(i);
                Intrinsics.checkNotNull(viewLIZIZ);
                return viewLIZIZ;
            }
        }
        View viewInflate = this.LIZ.inflate(i, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
