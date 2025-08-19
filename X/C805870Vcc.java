package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805870Vcc {
    public static final /* synthetic */ int LIZ = 0;

    public static C805880Vcd LIZ(C775970UPg c775970UPg) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Type[] typeArr;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(c775970UPg.LIZLLL());
        Intrinsics.checkExpressionValueIsNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "Class.forName(typeInfo.rawTypeName)");
        String strLIZJ = c775970UPg.LIZJ();
        if (strLIZJ != null) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLIZJ);
        } else {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        List<C775970UPg> listLIZ = c775970UPg.LIZ();
        if (listLIZ != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(LIZ((C775970UPg) it.next()));
            }
            Object[] array = arrayList.toArray(new Type[0]);
            if (array != null) {
                typeArr = (Type[]) array;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        } else {
            typeArr = new Type[0];
        }
        return new C805880Vcd(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, typeArr);
    }
}
