package X;

import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureColorModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureInfoModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1Abr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187041Abr {
    public static final /* synthetic */ int LJ = 0;
    public final ConcurrentHashMap<String, C2187081Abv> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, InterfaceC2186311Aag> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C2186131AaO> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C2187141Ac1> LIZLLL = new ConcurrentHashMap<>();

    public final InterfaceC2186311Aag LIZJ() {
        if (this.LIZIZ.containsKey("emotion")) {
            return this.LIZIZ.get("emotion");
        }
        return null;
    }

    public final InterfaceC2186311Aag LIZIZ(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (this.LIZIZ.containsKey(categoryKey)) {
            return this.LIZIZ.get(categoryKey);
        }
        return null;
    }

    public final C2186131AaO LJFF(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (this.LIZJ.containsKey(categoryKey)) {
            return this.LIZJ.get(categoryKey);
        }
        return null;
    }

    public final void LJI(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (this.LIZIZ.containsKey(categoryKey)) {
            this.LIZIZ.remove(categoryKey);
        }
    }

    public final ArrayList<ProfileNaviFeatureDataModel> LIZLLL(Map<String, ? extends List<InterfaceC2187131Ac0>> categoryGroupMap) {
        InterfaceC2187131Ac0 interfaceC2187131Ac0;
        C2187221Ac9 c2187221Ac9LIZIZ;
        C2187081Abv c2187081Abv;
        boolean z;
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        String groupId;
        ProfileNaviFeatureDataModel profileNaviFeatureDataModelLJ;
        String groupId2;
        Intrinsics.checkNotNullParameter(categoryGroupMap, "categoryGroupMap");
        ArrayList<ProfileNaviFeatureDataModel> arrayList = new ArrayList<>();
        HashMap map = new HashMap(this.LIZ);
        for (InterfaceC2186311Aag interfaceC2186311Aag : this.LIZIZ.values()) {
            Intrinsics.checkNotNullExpressionValue(interfaceC2186311Aag, "next(...)");
            InterfaceC2186311Aag interfaceC2186311Aag2 = interfaceC2186311Aag;
            InterfaceC2187131Ac0 category = interfaceC2186311Aag2.getCategory();
            if (category != null) {
                String key = category.getKey();
                if (category.LIZIZ() == null && (groupId2 = category.getGroupId()) != null && groupId2.length() != 0) {
                    InterfaceC2187131Ac0 category2 = interfaceC2186311Aag2.getCategory();
                    Intrinsics.checkNotNull(category2);
                    ProfileNaviFeatureDataModel profileNaviFeatureDataModelLJ2 = LJ(category2, categoryGroupMap);
                    if (profileNaviFeatureDataModelLJ2 != null) {
                        TypeIntrinsics.asMutableMap(map).remove(category.getGroupId());
                        arrayList.add(profileNaviFeatureDataModelLJ2);
                    }
                }
                if (!Intrinsics.areEqual(key, "emotion")) {
                    arrayList.add(LIZ(interfaceC2186311Aag2, map));
                    String groupId3 = category.getGroupId();
                    if (groupId3 != null) {
                        key = groupId3;
                    }
                    map.remove(key);
                }
            }
        }
        for (C2186131AaO c2186131AaO : this.LIZJ.values()) {
            Intrinsics.checkNotNullExpressionValue(c2186131AaO, "next(...)");
            C2186131AaO c2186131AaO2 = c2186131AaO;
            InterfaceC2187131Ac0 interfaceC2187131Ac02 = c2186131AaO2.LIZJ;
            String key2 = interfaceC2187131Ac02.getKey();
            if (interfaceC2187131Ac02.LIZIZ() == null && (groupId = interfaceC2187131Ac02.getGroupId()) != null && groupId.length() != 0 && (profileNaviFeatureDataModelLJ = LJ(c2186131AaO2.LIZJ, categoryGroupMap)) != null) {
                TypeIntrinsics.asMutableMap(map).remove(interfaceC2187131Ac02.getGroupId());
                arrayList.add(profileNaviFeatureDataModelLJ);
            }
            arrayList.add(LIZ(c2186131AaO2, map));
            String groupId4 = interfaceC2187131Ac02.getGroupId();
            if (groupId4 != null) {
                key2 = groupId4;
            }
            map.remove(key2);
        }
        for (C2187141Ac1 c2187141Ac1 : this.LIZLLL.values()) {
            Intrinsics.checkNotNullExpressionValue(c2187141Ac1, "next(...)");
            arrayList.add(LIZ(c2187141Ac1, map));
        }
        for (Object obj : map.values()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str = ((C2187081Abv) obj).LIZ;
            HashMap<String, InterfaceC2187131Ac0> map2 = C2186741AbN.LJ;
            if (map2 != null && (interfaceC2187131Ac0 = map2.get(str)) != null && (c2187221Ac9LIZIZ = interfaceC2187131Ac0.LIZIZ()) != null && interfaceC2187131Ac0.getEffects().isEmpty() && interfaceC2187131Ac0.LIZ().isEmpty() && interfaceC2187131Ac0.LJI().isEmpty()) {
                ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = new ProfileNaviFeatureInfoModel(null, null, null, null, null, null, null, null);
                C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                    String groupId5 = interfaceC2187131Ac0.getGroupId();
                    if (groupId5 == null) {
                        groupId5 = interfaceC2187131Ac0.getKey();
                    }
                    c2187081Abv = concurrentHashMap.get(groupId5);
                } else {
                    c2187081Abv = null;
                }
                if (c2187221Ac9LIZIZ.LIZIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                LJII(z, c2187081Abv, profileNaviFeatureInfoModel);
                arrayList.add(new ProfileNaviFeatureDataModel(str, profileNaviFeatureInfoModel));
            }
        }
        return arrayList;
    }

    public static ProfileNaviFeatureDataModel LIZ(InterfaceC2186101AaL interfaceC2186101AaL, Map map) {
        C2187081Abv c2187081Abv;
        C2187221Ac9 c2187221Ac9LIZIZ;
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        String groupId;
        String groupId2;
        C2187221Ac9 c2187221Ac9LIZIZ2;
        String key = null;
        ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = new ProfileNaviFeatureInfoModel(null, null, null, null, null, null, null, null);
        InterfaceC2187131Ac0 category = interfaceC2186101AaL.getCategory();
        boolean z = true;
        if (interfaceC2186101AaL instanceof InterfaceC2186311Aag) {
            profileNaviFeatureInfoModel.setResourceId(((InterfaceC2186311Aag) interfaceC2186101AaL).LIZ().getResourceId());
            profileNaviFeatureInfoModel.setEffectId(interfaceC2186101AaL.getKey());
            if (category != null) {
                groupId2 = category.getGroupId();
                if (groupId2 == null) {
                    groupId2 = category.getKey();
                }
            } else {
                groupId2 = null;
            }
            C2187081Abv c2187081Abv2 = (C2187081Abv) ((HashMap) map).get(groupId2);
            if (category == null || (c2187221Ac9LIZIZ2 = category.LIZIZ()) == null || c2187221Ac9LIZIZ2.LIZIZ == null) {
                z = false;
            }
            LJII(z, c2187081Abv2, profileNaviFeatureInfoModel);
        } else if (interfaceC2186101AaL instanceof C2186131AaO) {
            profileNaviFeatureInfoModel.setInspirationKey(((C2186131AaO) interfaceC2186101AaL).LIZ);
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                if (category != null) {
                    groupId = category.getGroupId();
                    if (groupId == null) {
                        groupId = category.getKey();
                    }
                } else {
                    groupId = null;
                }
                c2187081Abv = concurrentHashMap.get(groupId);
            } else {
                c2187081Abv = null;
            }
            if (category == null || (c2187221Ac9LIZIZ = category.LIZIZ()) == null || c2187221Ac9LIZIZ.LIZIZ == null) {
                z = false;
            }
            LJII(z, c2187081Abv, profileNaviFeatureInfoModel);
        } else if (interfaceC2186101AaL instanceof C2187141Ac1) {
            profileNaviFeatureInfoModel.setCollectionKey(((C2187141Ac1) interfaceC2186101AaL).LIZ);
        }
        if (category != null) {
            key = category.getKey();
        }
        return new ProfileNaviFeatureDataModel(key, profileNaviFeatureInfoModel);
    }

    public static ProfileNaviFeatureDataModel LJ(InterfaceC2187131Ac0 interfaceC2187131Ac0, Map map) {
        List list;
        boolean z;
        Object next;
        C2187221Ac9 c2187221Ac9LIZIZ;
        C2187081Abv c2187081Abv;
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        String groupId = interfaceC2187131Ac0.getGroupId();
        if (groupId != null && (list = (List) ((HashMap) map).get(groupId)) != null) {
            Iterator it = list.iterator();
            while (true) {
                z = false;
                if (it.hasNext()) {
                    next = it.next();
                    InterfaceC2187131Ac0 interfaceC2187131Ac02 = (InterfaceC2187131Ac0) next;
                    if (interfaceC2187131Ac02.LIZIZ() != null && !Intrinsics.areEqual(interfaceC2187131Ac02.getKey(), interfaceC2187131Ac0.getKey())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC2187131Ac0 interfaceC2187131Ac03 = (InterfaceC2187131Ac0) next;
            if (interfaceC2187131Ac03 == null || (c2187221Ac9LIZIZ = interfaceC2187131Ac03.LIZIZ()) == null) {
                return null;
            }
            ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = new ProfileNaviFeatureInfoModel(null, null, null, null, null, null, null, null);
            if (c2187221Ac9LIZIZ.LIZIZ != null) {
                z = true;
            }
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                c2187081Abv = concurrentHashMap.get(groupId);
            } else {
                c2187081Abv = null;
            }
            LJII(z, c2187081Abv, profileNaviFeatureInfoModel);
            if (profileNaviFeatureInfoModel.getSingleColor() != null || profileNaviFeatureInfoModel.getColor() != null) {
                return new ProfileNaviFeatureDataModel(interfaceC2187131Ac03.getKey(), profileNaviFeatureInfoModel);
            }
        }
        return null;
    }

    public static void LJII(boolean z, C2187081Abv c2187081Abv, ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel) {
        if (c2187081Abv == null) {
            return;
        }
        if (z) {
            C2187191Ac6 c2187191Ac6 = c2187081Abv.LIZIZ;
            if (c2187191Ac6 != null) {
                profileNaviFeatureInfoModel.setSingleColor(new ProfileNaviFeatureColorModel(c2187191Ac6.LIZ(), Float.valueOf(c2187191Ac6.LIZJ()), c2187191Ac6.LIZLLL(), Boolean.valueOf(c2187191Ac6.LJ()), Boolean.valueOf(c2187191Ac6.LIZIZ())));
            }
            C2187191Ac6 c2187191Ac62 = c2187081Abv.LIZJ;
            if (c2187191Ac62 != null) {
                profileNaviFeatureInfoModel.setGradientColor(new ProfileNaviFeatureColorModel(c2187191Ac62.LIZ(), Float.valueOf(c2187191Ac62.LIZJ()), c2187191Ac62.LIZLLL(), Boolean.valueOf(c2187191Ac62.LJ()), Boolean.valueOf(c2187191Ac62.LIZIZ())));
            }
            C2187191Ac6 c2187191Ac63 = c2187081Abv.LIZLLL;
            if (c2187191Ac63 != null) {
                profileNaviFeatureInfoModel.setStreakColor(new ProfileNaviFeatureColorModel(c2187191Ac63.LIZ(), Float.valueOf(c2187191Ac63.LIZJ()), c2187191Ac63.LIZLLL(), Boolean.valueOf(c2187191Ac63.LJ()), Boolean.valueOf(c2187191Ac63.LIZIZ())));
                return;
            }
            return;
        }
        C2187191Ac6 c2187191Ac64 = c2187081Abv.LIZIZ;
        if (c2187191Ac64 == null) {
            return;
        }
        profileNaviFeatureInfoModel.setColor(new ProfileNaviFeatureColorModel(c2187191Ac64.LIZ(), Float.valueOf(c2187191Ac64.LIZJ()), c2187191Ac64.LIZLLL(), Boolean.valueOf(c2187191Ac64.LJ()), Boolean.valueOf(c2187191Ac64.LIZIZ())));
    }
}
