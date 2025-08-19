package X;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251070iYI {
    @JvmStatic
    public static C1251080iYJ LIZ(long j, View view) throws JSONException, NoSuchMethodException, SecurityException {
        String name;
        String name2;
        Context context = view.getContext();
        Method declaredMethod = View.class.getDeclaredMethod("getListenerInfo", new Class[0]);
        declaredMethod.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, view, new Object[0]);
        Object objLIZJ = null;
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null && (objLIZJ = C1250890iY0.LIZJ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "mOnClickListener")) != null) {
            C1250900iY1.LIZ().getClass();
        }
        ArrayList arrayList = new ArrayList();
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            String name3 = parent.getClass().getName();
            arrayList.add(name3);
            if (Intrinsics.areEqual(name3, "android.view.ViewRootImpl")) {
                break;
            }
        }
        String name4 = view.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name4, "v.javaClass.name");
        String name5 = "";
        if (objLIZJ == null) {
            name = "";
        } else {
            name = objLIZJ.getClass().getName();
        }
        if (context == null) {
            name2 = "";
        } else {
            name2 = context.getClass().getName();
        }
        view.hashCode();
        JSONObject jSONObject = new JSONObject();
        if (!Intrinsics.areEqual(objLIZJ, objLIZJ)) {
            if (objLIZJ != null) {
                name5 = objLIZJ.getClass().getName();
            }
            jSONObject.put("origin_click_listener_proxy", name5);
        }
        return new C1251080iYJ(name4, name, arrayList, name2, j, jSONObject);
    }
}
