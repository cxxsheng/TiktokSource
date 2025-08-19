package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0zeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1908420zeX {
    String LIZIZ();

    Object LIZJ(Class cls, String str, List list);

    <T> T LIZLLL(Bundle bundle);

    void LJ(String str, String str2, Function1<? super String, Unit> function1);

    Integer LJFF(Throwable th);

    Map<String, String> LJI(Map<String, String> map);

    void LJII(Object obj);

    <T> T LJIIIIZZ(String str, boolean z, Class<T> cls, List<? extends Interceptor> list, String str2, Converter.Factory factory, String str3);

    Map<String, String> LJIIIZ(Map<String, String> map);

    Object LJIIJ(Object obj, Bundle bundle);

    Map<String, String> LJIIJJI(Uri uri);

    Map<String, String> LJIIL(String str, Map<String, String> map);

    <T> T LJIILIIL(Map<String, String> map);

    String LJIILJJIL(Bundle bundle);

    <T> T create(String str, Class<T> cls);
}
