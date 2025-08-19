package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("profile_scroll_to_top_opt_white_type_list")
/* renamed from: X.017b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3232017b {

    @Group(isDefault = true, value = "默认，https://bytedance.larkoffice.com/docx/ZWsndtm1EoFk5ZxPP8jcRow4nKe")
    public static final ArrayList<Integer> LIZ;
    public static final ArrayList<Object> LIZIZ;

    static {
        ArrayList<Integer> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(0, 38, 16, 2, 33, 3, 17, 37, 39, 30, 4, 20, 40, 29, 5, 7, 9);
        LIZ = arrayListArrayListOf;
        LIZIZ = (ArrayList) SettingsManager.getInstance().getValueSafely("profile_scroll_to_top_opt_white_type_list", ArrayList.class, arrayListArrayListOf);
    }

    public static boolean LIZ(int i) {
        ArrayList<Object> arrayList = LIZIZ;
        if (arrayList == null) {
            return false;
        }
        Iterator<Object> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (((next instanceof Integer) && Intrinsics.areEqual(next, Integer.valueOf(i))) || ((next instanceof Double) && ((Number) next).doubleValue() == i)) {
                return true;
            }
        }
        return false;
    }
}
