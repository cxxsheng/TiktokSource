package X;

import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Ers, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382170Ers {
    public List<String> LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public Boolean LJ;
    public final Map<String, Object> LJFF = new LinkedHashMap();
    public boolean LJI;
    public C378820EmT LJII;
    public C382190Eru LJIIIIZZ;

    public final C378740EmL LIZ() {
        boolean zBooleanValue;
        boolean z;
        if (this.LJ == null) {
            List<String> list = this.LIZ;
            if (list != null && list.size() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.LJ = Boolean.valueOf(z);
        }
        C382190Eru c382190Eru = this.LJIIIIZZ;
        if (c382190Eru == null) {
            c382190Eru = new C382190Eru();
        }
        Map<String, Object> map = this.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = c382190Eru.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("wish_flag", str);
        linkedHashMap.put("accept_downgrade", Integer.valueOf(c382190Eru.LIZIZ ? 1 : 0));
        linkedHashMap.put(Scene.SCENE_SERVICE, Integer.valueOf(c382190Eru.LIZJ));
        map.putAll(linkedHashMap);
        this.LJFF.put("need_user_label", Boolean.valueOf(this.LIZLLL));
        Map<String, Object> map2 = this.LJFF;
        String str3 = this.LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        map2.put("source", str3);
        List<String> listEmptyList = this.LIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z2 = this.LIZIZ;
        String str4 = this.LIZJ;
        if (str4 != null) {
            str2 = str4;
        }
        Boolean bool = this.LJ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean z3 = this.LIZLLL;
        boolean z4 = this.LJI;
        C378820EmT c378820EmT = this.LJII;
        if (c378820EmT == null) {
            c378820EmT = new C378820EmT(false, true);
        }
        C378740EmL c378740EmL = new C378740EmL(listEmptyList, z2, str2, zBooleanValue, z3, z4, c378820EmT, this.LJFF);
        c378740EmL.LJIIIIZZ = null;
        return c378740EmL;
    }
}
