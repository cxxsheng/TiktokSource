package X;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderTrashStation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWA {
    public boolean LIZ = true;
    public int LIZIZ = -241;
    public final C0DW9 LIZJ = new C0DW9(null);
    public JediViewHolderTrashStation LIZLLL;
    public boolean LJ;
    public Method LJFF;

    public final int LIZ(RecyclerView recyclerView, int i) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        RecyclerView.RecycledViewPool recycledViewPool = recyclerView.getRecycledViewPool();
        Intrinsics.checkNotNullExpressionValue(recycledViewPool, "recyclerView.recycledViewPool");
        Method declaredMethod = C0DWE.LIZIZ;
        if (declaredMethod == null) {
            declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.recyclerview.widget.RecyclerView$RecycledViewPool").getDeclaredMethod("getScrapDataForType", Integer.TYPE);
            C0DWE.LIZIZ = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        Field declaredField = C0DWE.LIZJ;
        if (declaredField == null) {
            declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData").getDeclaredField("mMaxScrap");
            C0DWE.LIZJ = declaredField;
            declaredField.setAccessible(true);
        }
        Method declaredMethod2 = C0DWE.LIZ;
        if (declaredMethod2 == null) {
            declaredMethod2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.recyclerview.widget.RecyclerView$ViewHolder").getDeclaredMethod("resetInternal", new Class[0]);
            C0DWE.LIZ = declaredMethod2;
            declaredMethod2.setAccessible(true);
        }
        this.LJFF = declaredMethod2;
        Object obj = declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, recycledViewPool, new Object[]{Integer.valueOf(i)}));
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) obj).intValue();
    }
}
