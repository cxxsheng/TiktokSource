package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;

/* renamed from: X.15AS, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C15AS {
    <T> T LIZ(Class<T> cls, String str);

    int LIZIZ(Exception exc);

    <T> T LIZJ(Class<T> cls, String str, List<? extends Interceptor> list);

    <T> T LIZLLL(Class<T> cls, String str, C2248401Csd c2248401Csd);

    int LJ(FragmentActivity fragmentActivity, Throwable th);

    Object LJFF(Class cls, String str);

    void LJI();

    <T> T LJII(Class<T> cls, String str, List<? extends Interceptor> list);

    boolean LJIIIIZZ(String str);

    int LJIIIZ();

    long LJIIJ();

    boolean LJIIJJI(Context context);

    int getServerTime();

    C958903iC getType();
}
