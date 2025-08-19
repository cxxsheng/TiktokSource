package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170870gSw {
    public static final Map<Integer, Integer> LIZ;
    public static final Map<Integer, Integer> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        Integer numValueOf = Integer.valueOf(R.color.TextPrimary);
        linkedHashMap2.put(numValueOf, Integer.valueOf(R.color.__res_0x7f0617c4));
        Integer numValueOf2 = Integer.valueOf(R.color.TextSecondary);
        linkedHashMap2.put(numValueOf2, Integer.valueOf(R.color.__res_0x7f0617cc));
        Integer numValueOf3 = Integer.valueOf(R.color.__res_0x7f060198);
        linkedHashMap2.put(numValueOf3, Integer.valueOf(R.color.__res_0x7f0617d4));
        Integer numValueOf4 = Integer.valueOf(R.color.__res_0x7f06028c);
        linkedHashMap2.put(numValueOf4, Integer.valueOf(R.color.__res_0x7f0617ce));
        Integer numValueOf5 = Integer.valueOf(R.color.__res_0x7f06028d);
        linkedHashMap2.put(numValueOf5, Integer.valueOf(R.color.__res_0x7f0617d0));
        Integer numValueOf6 = Integer.valueOf(R.color.__res_0x7f060187);
        linkedHashMap2.put(numValueOf6, Integer.valueOf(R.color.__res_0x7f0617ca));
        Integer numValueOf7 = Integer.valueOf(R.color.__res_0x7f060188);
        linkedHashMap2.put(numValueOf7, Integer.valueOf(R.color.__res_0x7f0617c6));
        Integer numValueOf8 = Integer.valueOf(R.color.__res_0x7f0601b1);
        linkedHashMap2.put(numValueOf8, Integer.valueOf(R.color.__res_0x7f0617c8));
        Integer numValueOf9 = Integer.valueOf(R.color.__res_0x7f0601f2);
        linkedHashMap2.put(numValueOf9, Integer.valueOf(R.color.__res_0x7f0617b8));
        Integer numValueOf10 = Integer.valueOf(R.color.__res_0x7f0600fd);
        linkedHashMap2.put(numValueOf10, Integer.valueOf(R.color.__res_0x7f0617ba));
        Integer numValueOf11 = Integer.valueOf(R.color.Primary2);
        linkedHashMap2.put(numValueOf11, Integer.valueOf(R.color.__res_0x7f0617bc));
        Integer numValueOf12 = Integer.valueOf(R.color.BGInput);
        linkedHashMap2.put(numValueOf12, Integer.valueOf(R.color.__res_0x7f0617a2));
        Integer numValueOf13 = Integer.valueOf(R.color.__res_0x7f060040);
        linkedHashMap2.put(numValueOf13, Integer.valueOf(R.color.__res_0x7f0617a4));
        Integer numValueOf14 = Integer.valueOf(R.color.__res_0x7f0600f2);
        linkedHashMap2.put(numValueOf14, Integer.valueOf(R.color.__res_0x7f0617b6));
        Integer numValueOf15 = Integer.valueOf(R.color.BGPrimary);
        linkedHashMap2.put(numValueOf15, Integer.valueOf(R.color.__res_0x7f0617a8));
        Integer numValueOf16 = Integer.valueOf(R.color.__res_0x7f060007);
        linkedHashMap2.put(numValueOf16, Integer.valueOf(R.color.__res_0x7f0617ad));
        Integer numValueOf17 = Integer.valueOf(R.color.BGCard);
        linkedHashMap2.put(numValueOf17, Integer.valueOf(R.color.__res_0x7f061798));
        Integer numValueOf18 = Integer.valueOf(R.color.__res_0x7f06001d);
        linkedHashMap2.put(numValueOf18, Integer.valueOf(R.color.__res_0x7f061796));
        Integer numValueOf19 = Integer.valueOf(R.color.__res_0x7f060156);
        linkedHashMap2.put(numValueOf19, Integer.valueOf(R.color.__res_0x7f0617be));
        Integer numValueOf20 = Integer.valueOf(R.color.__res_0x7f060056);
        linkedHashMap2.put(numValueOf20, Integer.valueOf(R.color.__res_0x7f0617ab));
        Integer numValueOf21 = Integer.valueOf(R.color.__res_0x7f060049);
        linkedHashMap2.put(numValueOf21, Integer.valueOf(R.color.__res_0x7f0617a6));
        Integer numValueOf22 = Integer.valueOf(R.color.SDQuaternary);
        linkedHashMap2.put(numValueOf22, Integer.valueOf(R.color.__res_0x7f0617c0));
        Integer numValueOf23 = Integer.valueOf(R.color.__res_0x7f0600f3);
        linkedHashMap2.put(numValueOf23, Integer.valueOf(R.color.__res_0x7f0617b4));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f060117), Integer.valueOf(R.color.__res_0x7f0617a0));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f06002e), Integer.valueOf(R.color.__res_0x7f06179e));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f06002d), Integer.valueOf(R.color.__res_0x7f06179c));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f060180), Integer.valueOf(R.color.__res_0x7f0617c2));
        linkedHashMap2.put(Integer.valueOf(R.color.ConstTextInverse), Integer.valueOf(R.color.__res_0x7f0617c2));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f060114), Integer.valueOf(R.color.__res_0x7f06179a));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f06189f), Integer.valueOf(R.color.__res_0x7f0618a1));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f0618a2), Integer.valueOf(R.color.__res_0x7f0618a4));
        linkedHashMap2.put(Integer.valueOf(R.color.__res_0x7f0618a5), Integer.valueOf(R.color.__res_0x7f0618a7));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0855c5), Integer.valueOf(R.drawable.__res_0x7f0855c7));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0855c8), Integer.valueOf(R.drawable.__res_0x7f0855ca));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0855cb), Integer.valueOf(R.drawable.__res_0x7f0855cd));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085620), Integer.valueOf(R.drawable.__res_0x7f085622));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085623), Integer.valueOf(R.drawable.__res_0x7f085625));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085626), Integer.valueOf(R.drawable.__res_0x7f085628));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0853ed), Integer.valueOf(R.drawable.__res_0x7f0853ef));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0853f1), Integer.valueOf(R.drawable.__res_0x7f0853f3));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085518), Integer.valueOf(R.drawable.__res_0x7f08551a));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08551b), Integer.valueOf(R.drawable.__res_0x7f08551d));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08550b), Integer.valueOf(R.drawable.__res_0x7f08550d));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08550e), Integer.valueOf(R.drawable.__res_0x7f085510));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085511), Integer.valueOf(R.drawable.__res_0x7f085513));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085514), Integer.valueOf(R.drawable.__res_0x7f085516));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08562b), Integer.valueOf(R.drawable.__res_0x7f08562d));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0853d5), Integer.valueOf(R.drawable.__res_0x7f0853d7));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085653), Integer.valueOf(R.drawable.__res_0x7f085655));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085633), Integer.valueOf(R.drawable.__res_0x7f085635));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085637), Integer.valueOf(R.drawable.__res_0x7f085639));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085615), Integer.valueOf(R.drawable.__res_0x7f087359));
        Integer numValueOf24 = Integer.valueOf(R.drawable.__res_0x7f0855dd);
        linkedHashMap2.put(numValueOf24, Integer.valueOf(R.drawable.__res_0x7f0855df));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0855e3), Integer.valueOf(R.drawable.__res_0x7f0855e5));
        Integer numValueOf25 = Integer.valueOf(R.drawable.__res_0x7f0855ec);
        linkedHashMap2.put(numValueOf25, Integer.valueOf(R.drawable.__res_0x7f0855eb));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08542e), Integer.valueOf(R.drawable.__res_0x7f085430));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0854a5), Integer.valueOf(R.drawable.__res_0x7f0854a7));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085676), Integer.valueOf(R.drawable.__res_0x7f085678));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08553f), Integer.valueOf(R.drawable.__res_0x7f085541));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085542), Integer.valueOf(R.drawable.__res_0x7f085544));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0854b2), Integer.valueOf(R.drawable.__res_0x7f0854b4));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0854af), Integer.valueOf(R.drawable.__res_0x7f0854b1));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085481), Integer.valueOf(R.drawable.__res_0x7f085483));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085488), Integer.valueOf(R.drawable.__res_0x7f08548a));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08548b), Integer.valueOf(R.drawable.__res_0x7f08548f));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085609), Integer.valueOf(R.drawable.__res_0x7f08560c));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f08549e), Integer.valueOf(R.drawable.__res_0x7f0854a0));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085492), Integer.valueOf(R.drawable.__res_0x7f085494));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0856cf), Integer.valueOf(R.drawable.__res_0x7f0856d1));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0854fc), Integer.valueOf(R.drawable.__res_0x7f0854fd));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085503), Integer.valueOf(R.drawable.__res_0x7f085504));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085502), Integer.valueOf(R.drawable.__res_0x7f085506));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085508), Integer.valueOf(R.drawable.__res_0x7f085509));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0854f8), Integer.valueOf(R.drawable.__res_0x7f0854f9));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0854f5), Integer.valueOf(R.drawable.__res_0x7f0854f6));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f085484), Integer.valueOf(R.drawable.__res_0x7f0853b9));
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0826ad), Integer.valueOf(R.drawable.__res_0x7f0826af));
        Integer numValueOf26 = Integer.valueOf(R.drawable.__res_0x7f0856c2);
        linkedHashMap2.put(numValueOf26, numValueOf26);
        Integer numValueOf27 = Integer.valueOf(R.drawable.__res_0x7f0856c5);
        linkedHashMap2.put(numValueOf27, numValueOf27);
        Integer numValueOf28 = Integer.valueOf(R.drawable.__res_0x7f0854d5);
        linkedHashMap2.put(numValueOf28, numValueOf28);
        Integer numValueOf29 = Integer.valueOf(R.drawable.__res_0x7f0854d7);
        linkedHashMap2.put(numValueOf29, numValueOf29);
        Integer numValueOf30 = Integer.valueOf(R.drawable.__res_0x7f085558);
        linkedHashMap2.put(numValueOf30, numValueOf30);
        linkedHashMap2.put(Integer.valueOf(R.drawable.__res_0x7f0856c7), Integer.valueOf(R.drawable.__res_0x7f0856c9));
        linkedHashMap.put(numValueOf, Integer.valueOf(R.color.__res_0x7f0617c3));
        linkedHashMap.put(numValueOf2, Integer.valueOf(R.color.__res_0x7f0617cb));
        linkedHashMap.put(numValueOf3, Integer.valueOf(R.color.__res_0x7f0617d1));
        linkedHashMap.put(numValueOf4, Integer.valueOf(R.color.__res_0x7f0617cd));
        linkedHashMap.put(numValueOf5, Integer.valueOf(R.color.__res_0x7f0617cf));
        linkedHashMap.put(numValueOf6, Integer.valueOf(R.color.__res_0x7f0617c9));
        linkedHashMap.put(numValueOf7, Integer.valueOf(R.color.__res_0x7f0617c5));
        linkedHashMap.put(numValueOf8, Integer.valueOf(R.color.__res_0x7f0617c7));
        linkedHashMap.put(numValueOf9, Integer.valueOf(R.color.__res_0x7f0617b7));
        linkedHashMap.put(numValueOf10, Integer.valueOf(R.color.__res_0x7f0617b9));
        linkedHashMap.put(numValueOf11, Integer.valueOf(R.color.__res_0x7f0617bb));
        linkedHashMap.put(numValueOf12, Integer.valueOf(R.color.__res_0x7f0617a1));
        linkedHashMap.put(numValueOf13, Integer.valueOf(R.color.__res_0x7f0617a3));
        linkedHashMap.put(numValueOf14, Integer.valueOf(R.color.__res_0x7f0617b5));
        linkedHashMap.put(numValueOf15, Integer.valueOf(R.color.__res_0x7f0617a7));
        linkedHashMap.put(numValueOf16, Integer.valueOf(R.color.__res_0x7f0617ac));
        linkedHashMap.put(numValueOf17, Integer.valueOf(R.color.__res_0x7f061797));
        linkedHashMap.put(numValueOf18, Integer.valueOf(R.color.__res_0x7f061795));
        linkedHashMap.put(numValueOf19, Integer.valueOf(R.color.__res_0x7f0617bd));
        linkedHashMap.put(numValueOf20, Integer.valueOf(R.color.__res_0x7f0617aa));
        linkedHashMap.put(numValueOf21, Integer.valueOf(R.color.__res_0x7f0617a5));
        linkedHashMap.put(numValueOf22, Integer.valueOf(R.color.__res_0x7f0617bf));
        linkedHashMap.put(numValueOf23, Integer.valueOf(R.color.__res_0x7f0617b3));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f060117), Integer.valueOf(R.color.__res_0x7f06179f));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f06002e), Integer.valueOf(R.color.__res_0x7f06179d));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f06002d), Integer.valueOf(R.color.__res_0x7f06179b));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f060180), Integer.valueOf(R.color.__res_0x7f0617c1));
        linkedHashMap.put(Integer.valueOf(R.color.ConstTextInverse), Integer.valueOf(R.color.__res_0x7f0617c1));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f060114), Integer.valueOf(R.color.__res_0x7f061799));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f06189f), Integer.valueOf(R.color.__res_0x7f0618a0));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f0618a2), Integer.valueOf(R.color.__res_0x7f0618a3));
        linkedHashMap.put(Integer.valueOf(R.color.__res_0x7f0618a5), Integer.valueOf(R.color.__res_0x7f0618a6));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0855c5), Integer.valueOf(R.drawable.__res_0x7f0855c6));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0855c8), Integer.valueOf(R.drawable.__res_0x7f0855c9));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0855cb), Integer.valueOf(R.drawable.__res_0x7f0855cc));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085620), Integer.valueOf(R.drawable.__res_0x7f085621));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085623), Integer.valueOf(R.drawable.__res_0x7f085624));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085626), Integer.valueOf(R.drawable.__res_0x7f085627));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085518), Integer.valueOf(R.drawable.__res_0x7f085519));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08551b), Integer.valueOf(R.drawable.__res_0x7f08551c));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08550b), Integer.valueOf(R.drawable.__res_0x7f08550c));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08550e), Integer.valueOf(R.drawable.__res_0x7f08550f));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085511), Integer.valueOf(R.drawable.__res_0x7f085512));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085514), Integer.valueOf(R.drawable.__res_0x7f085515));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0853ed), Integer.valueOf(R.drawable.__res_0x7f0853ee));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0853f1), Integer.valueOf(R.drawable.__res_0x7f0853f2));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08562b), Integer.valueOf(R.drawable.__res_0x7f08562c));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0853d5), Integer.valueOf(R.drawable.__res_0x7f0853d6));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085653), Integer.valueOf(R.drawable.__res_0x7f085654));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085633), Integer.valueOf(R.drawable.__res_0x7f085634));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085637), Integer.valueOf(R.drawable.__res_0x7f085638));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085615), Integer.valueOf(R.drawable.__res_0x7f0873d3));
        linkedHashMap.put(numValueOf24, Integer.valueOf(R.drawable.__res_0x7f0855de));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0855e3), Integer.valueOf(R.drawable.__res_0x7f0855e4));
        linkedHashMap.put(numValueOf25, numValueOf25);
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08542e), Integer.valueOf(R.drawable.__res_0x7f08542f));
        linkedHashMap.put(numValueOf24, Integer.valueOf(R.drawable.__res_0x7f0855df));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0854a5), Integer.valueOf(R.drawable.__res_0x7f0854a6));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085676), Integer.valueOf(R.drawable.__res_0x7f085677));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08553f), Integer.valueOf(R.drawable.__res_0x7f085540));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085542), Integer.valueOf(R.drawable.__res_0x7f085543));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0854b2), Integer.valueOf(R.drawable.__res_0x7f0854b3));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0854af), Integer.valueOf(R.drawable.__res_0x7f0854b0));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085481), Integer.valueOf(R.drawable.__res_0x7f085482));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085488), Integer.valueOf(R.drawable.__res_0x7f085489));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08548b), Integer.valueOf(R.drawable.__res_0x7f08548c));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085609), Integer.valueOf(R.drawable.__res_0x7f08560b));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f08549e), Integer.valueOf(R.drawable.__res_0x7f08549f));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085492), Integer.valueOf(R.drawable.__res_0x7f085493));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0856cf), Integer.valueOf(R.drawable.__res_0x7f0856d0));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0854fc), Integer.valueOf(R.drawable.__res_0x7f0854fe));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085503), Integer.valueOf(R.drawable.__res_0x7f085505));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085502), Integer.valueOf(R.drawable.__res_0x7f085507));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085508), Integer.valueOf(R.drawable.__res_0x7f08550a));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0854f8), Integer.valueOf(R.drawable.__res_0x7f0854fa));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0854f5), Integer.valueOf(R.drawable.__res_0x7f0854f7));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f085484), Integer.valueOf(R.drawable.__res_0x7f0853b8));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0826ad), Integer.valueOf(R.drawable.__res_0x7f0826ae));
        linkedHashMap.put(numValueOf26, Integer.valueOf(R.drawable.__res_0x7f0856c3));
        linkedHashMap.put(numValueOf27, Integer.valueOf(R.drawable.__res_0x7f0856c6));
        linkedHashMap.put(numValueOf28, Integer.valueOf(R.drawable.__res_0x7f0854d6));
        linkedHashMap.put(numValueOf29, Integer.valueOf(R.drawable.__res_0x7f0854d8));
        linkedHashMap.put(numValueOf30, Integer.valueOf(R.drawable.__res_0x7f085559));
        linkedHashMap.put(Integer.valueOf(R.drawable.__res_0x7f0856c7), Integer.valueOf(R.drawable.__res_0x7f0856c8));
    }

    @JvmStatic
    public static final Integer LIZIZ(int i) {
        return (Integer) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(i));
    }

    @JvmStatic
    public static final Resources LJ(Context context) {
        int i;
        C1170880gSx.LIZ();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Configuration configuration = new Configuration(appContextManager.getApplicationContext().getResources().getConfiguration());
        if (C0Z8X.LIZ(context)) {
            i = 16;
        } else {
            i = 32;
        }
        configuration.uiMode = i;
        if (SearchTool.LJIIIZ()) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(appContextManager.getApplicationContext(), configuration).getResources();
    }

    @JvmStatic
    public static final Drawable LIZLLL(Context context, int i) {
        Drawable drawable;
        Resources resourcesLJ = LJ(context);
        if (resourcesLJ == null || (drawable = resourcesLJ.getDrawable(i)) == null) {
            Integer numLJFF = LJFF(i, context);
            if (numLJFF != null) {
                return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), numLJFF.intValue());
            }
            return null;
        }
        return drawable;
    }

    public static Integer LJFF(int i, Context context) {
        if (C0Z8X.LIZ(context)) {
            return (Integer) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(i));
        }
        return (Integer) ((LinkedHashMap) LIZ).get(Integer.valueOf(i));
    }

    @JvmStatic
    public static final Integer LIZJ(Context context, int i) {
        C1170890gSy c1170890gSyLIZ;
        SparseArray<Integer> sparseArray;
        SparseArray<Integer> sparseArray2;
        Integer num;
        C1170890gSy c1170890gSyLIZ2 = C1170880gSx.LIZ();
        Integer numValueOf = null;
        if (c1170890gSyLIZ2 != null && (sparseArray2 = c1170890gSyLIZ2.a) != null && (num = sparseArray2.get(i)) != null) {
            return num;
        }
        Resources resourcesLJ = LJ(context);
        if (resourcesLJ != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resourcesLJ, i));
        } else {
            Integer numLJFF = LJFF(i, context);
            if (numLJFF != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), numLJFF.intValue()));
            }
            return numValueOf;
        }
        if (numValueOf != null && (c1170890gSyLIZ = C1170880gSx.LIZ()) != null && (sparseArray = c1170890gSyLIZ.a) != null) {
            sparseArray.put(i, numValueOf);
        }
        return numValueOf;
    }

    @JvmStatic
    public static final Integer LIZ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 0) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        }
        Integer numLJI = LJI(context, i, i2);
        if (numLJI != null) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, numLJI.intValue()));
        }
        return null;
    }

    @JvmStatic
    public static final Integer LJI(Context context, int i, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (C0Z8X.LIZ(context)) {
                    return (Integer) ((LinkedHashMap) LIZ).get(Integer.valueOf(i2));
                }
                return LIZIZ(i2);
            }
            return (Integer) ((LinkedHashMap) LIZ).get(Integer.valueOf(i2));
        }
        return LIZIZ(i2);
    }
}
