package X;

import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724460SNd {
    public final C724480SNf LIZ;
    public final InterfaceC724650SNw LIZIZ;
    public final HashMap<String, ArrayList<C724500SNh>> LIZJ;

    public final void LIZ(String funcType) {
        Intrinsics.checkNotNullParameter(funcType, "funcType");
        LIZIZ(new String[]{funcType});
    }

    public final void LIZJ(String funcType) {
        Intrinsics.checkNotNullParameter(funcType, "funcType");
        LIZLLL(new String[]{funcType});
    }

    public final void LIZIZ(String[] funcTypesArray) {
        Intrinsics.checkNotNullParameter(funcTypesArray, "funcTypesArray");
        for (String str : funcTypesArray) {
            LJ(str, false);
        }
    }

    public final void LIZLLL(String[] funcTypesArray) {
        Intrinsics.checkNotNullParameter(funcTypesArray, "funcTypesArray");
        for (String str : funcTypesArray) {
            LJ(str, true);
        }
    }

    public final void LJ(String str, boolean z) {
        InterfaceC724650SNw interfaceC724650SNw;
        C724500SNh c724500SNhLIZ = this.LIZ.LIZ(str);
        if (c724500SNhLIZ != null) {
            c724500SNhLIZ.LJFF = z;
        } else {
            Collection<ArrayList<C724500SNh>> collectionValues = this.LIZJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                Intrinsics.checkNotNull(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C724500SNh c724500SNh = (C724500SNh) it2.next();
                    if (Intrinsics.areEqual(str, c724500SNh.LIZLLL)) {
                        c724500SNh.LJFF = z;
                    }
                }
            }
        }
        C724500SNh c724500SNhLIZJ = this.LIZ.LIZJ(str);
        if (c724500SNhLIZJ != null) {
            InterfaceC724650SNw interfaceC724650SNw2 = this.LIZIZ;
            if (interfaceC724650SNw2 != null) {
                interfaceC724650SNw2.LIZ(c724500SNhLIZJ.LIZ());
                return;
            }
            return;
        }
        Iterator<Map.Entry<String, ArrayList<C724500SNh>>> it3 = this.LIZJ.entrySet().iterator();
        while (it3.hasNext()) {
            ArrayList<C724500SNh> value = it3.next().getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator<C724500SNh> it4 = value.iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().LIZLLL);
            }
            if (arrayList2.contains(str)) {
                InterfaceC724650SNw interfaceC724650SNw3 = this.LIZIZ;
                if (interfaceC724650SNw3 != null) {
                    interfaceC724650SNw3.LIZ(value);
                    return;
                }
                return;
            }
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue() || (interfaceC724650SNw = this.LIZIZ) == null) {
            return;
        }
        interfaceC724650SNw.LIZ(this.LIZ.LIZ);
    }

    public final void LJFF(String funcType, String newDesc) {
        InterfaceC724650SNw interfaceC724650SNw;
        Intrinsics.checkNotNullParameter(funcType, "funcType");
        Intrinsics.checkNotNullParameter(newDesc, "newDesc");
        C724500SNh c724500SNhLIZ = this.LIZ.LIZ(funcType);
        if (c724500SNhLIZ != null) {
            c724500SNhLIZ.LJ = newDesc;
        } else {
            Collection<ArrayList<C724500SNh>> collectionValues = this.LIZJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                Intrinsics.checkNotNull(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C724500SNh c724500SNh = (C724500SNh) it2.next();
                    if (Intrinsics.areEqual(funcType, c724500SNh.LIZLLL)) {
                        c724500SNh.LJ = newDesc;
                    }
                }
            }
        }
        C724500SNh c724500SNhLIZJ = this.LIZ.LIZJ(funcType);
        if (c724500SNhLIZJ != null) {
            InterfaceC724650SNw interfaceC724650SNw2 = this.LIZIZ;
            if (interfaceC724650SNw2 != null) {
                interfaceC724650SNw2.LIZ(c724500SNhLIZJ.LIZ());
                return;
            }
            return;
        }
        Iterator<Map.Entry<String, ArrayList<C724500SNh>>> it3 = this.LIZJ.entrySet().iterator();
        while (it3.hasNext()) {
            ArrayList<C724500SNh> value = it3.next().getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator<C724500SNh> it4 = value.iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().LIZLLL);
            }
            if (arrayList2.contains(funcType)) {
                InterfaceC724650SNw interfaceC724650SNw3 = this.LIZIZ;
                if (interfaceC724650SNw3 != null) {
                    interfaceC724650SNw3.LIZ(value);
                    return;
                }
                return;
            }
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue() || (interfaceC724650SNw = this.LIZIZ) == null) {
            return;
        }
        interfaceC724650SNw.LIZ(this.LIZ.LIZ);
    }

    public final void LJI(Integer num, String funcType) {
        InterfaceC724650SNw interfaceC724650SNw;
        Intrinsics.checkNotNullParameter(funcType, "funcType");
        C724500SNh c724500SNhLIZ = this.LIZ.LIZ(funcType);
        if (c724500SNhLIZ != null) {
            c724500SNhLIZ.LIZJ = num;
        } else {
            Collection<ArrayList<C724500SNh>> collectionValues = this.LIZJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                Intrinsics.checkNotNull(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C724500SNh c724500SNh = (C724500SNh) it2.next();
                    if (Intrinsics.areEqual(funcType, c724500SNh.LIZLLL)) {
                        c724500SNh.LIZJ = num;
                    }
                }
            }
        }
        C724500SNh c724500SNhLIZJ = this.LIZ.LIZJ(funcType);
        if (c724500SNhLIZJ != null) {
            InterfaceC724650SNw interfaceC724650SNw2 = this.LIZIZ;
            if (interfaceC724650SNw2 != null) {
                interfaceC724650SNw2.LIZ(c724500SNhLIZJ.LIZ());
                return;
            }
            return;
        }
        Iterator<Map.Entry<String, ArrayList<C724500SNh>>> it3 = this.LIZJ.entrySet().iterator();
        while (it3.hasNext()) {
            ArrayList<C724500SNh> value = it3.next().getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator<C724500SNh> it4 = value.iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().LIZLLL);
            }
            if (arrayList2.contains(funcType)) {
                InterfaceC724650SNw interfaceC724650SNw3 = this.LIZIZ;
                if (interfaceC724650SNw3 != null) {
                    interfaceC724650SNw3.LIZ(value);
                    return;
                }
                return;
            }
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue() || (interfaceC724650SNw = this.LIZIZ) == null) {
            return;
        }
        interfaceC724650SNw.LIZ(this.LIZ.LIZ);
    }

    public C724460SNd(C724480SNf functionItemTreeHelper, C0SO0 functionHandlerRegister, C724520SNj c724520SNj) {
        Intrinsics.checkNotNullParameter(functionItemTreeHelper, "functionItemTreeHelper");
        Intrinsics.checkNotNullParameter(functionHandlerRegister, "functionHandlerRegister");
        this.LIZ = functionItemTreeHelper;
        this.LIZIZ = c724520SNj;
        this.LIZJ = new HashMap<>();
        if (c724520SNj != null) {
            c724520SNj.LIZ(C724600SNr.LIZIZ);
        }
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        C723210SIi.LIZ().LIZ().getClass();
    }
}
