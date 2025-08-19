package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1M, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1M {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new Gson();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0O1N] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    public static UIViewGroup LIZ(C0O1N c0o1n, C0O0Y dto, List siblings) {
        C0O1Z c0o1zLIZIZ;
        ?? EmptyList;
        String asString;
        Class cls;
        C0O1U c0o1uLIZJ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(siblings, "siblings");
        String strLJ = dto.LJ();
        C0O0M.LIZ(strLJ, "viewType");
        AbstractC616910O1m abstractC616910O1mLIZ = null;
        if (strLJ == null) {
            return null;
        }
        String strLIZLLL = dto.LIZLLL();
        C0O0M.LIZ(strLIZLLL, "uniqueId");
        if (strLIZLLL == null) {
            return null;
        }
        C617000O1v c617000O1vLIZJ = dto.LIZJ();
        if (c617000O1vLIZJ != null) {
            c0o1zLIZIZ = c617000O1vLIZJ.LIZIZ();
        } else {
            c0o1zLIZIZ = null;
        }
        C0O0M.LIZ(c0o1zLIZIZ, "vo");
        if (c0o1zLIZIZ == null) {
            return null;
        }
        if (c0o1n != null && (c0o1uLIZJ = C0O1L.LIZIZ.LIZJ(c0o1n.LJ())) != null) {
            abstractC616910O1mLIZ = c0o1uLIZJ.LIZ(dto, siblings);
        }
        JsonArray jsonArrayLJI = dto.LJI();
        String str = "";
        if (jsonArrayLJI != null && jsonArrayLJI.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<JsonElement> it = jsonArrayLJI.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                if (next instanceof JsonObject) {
                    arrayList.add(next);
                }
            }
            EmptyList = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                JsonObject jsonObject = (JsonObject) it2.next();
                C0O1L c0o1l = C0O1L.LIZIZ;
                JsonElement jsonElement = jsonObject.get("view_type");
                if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
                    asString = "";
                } else {
                    asString = jsonElement.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                }
                if (c0o1l.LIZLLL(asString)) {
                    cls = C0O0Y.class;
                } else {
                    cls = C0O1N.class;
                }
                Object objLIZ = C0O0Z.LIZ(jsonObject, cls);
                if (objLIZ != null) {
                    EmptyList.add(objLIZ);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = EmptyList.iterator();
        while (it3.hasNext()) {
            AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams> abstractC616920O1nLJFF = ((C0O1N) it3.next()).LJFF(dto, EmptyList);
            if (abstractC616920O1nLJFF != null) {
                arrayList2.add(abstractC616920O1nLJFF);
            }
        }
        C0O1L c0o1l2 = C0O1L.LIZIZ;
        String strLIZIZ = dto.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        return c0o1l2.LIZIZ(strLJ, str, strLIZLLL, c0o1zLIZIZ, dto.LJII(), arrayList2, abstractC616910O1mLIZ);
    }
}
