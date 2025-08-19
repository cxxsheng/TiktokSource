package X;

import Y.AComparatorS82S0000000_29;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.model.TutorialBtnType;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.NewMomentTutorialCardBeat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mSL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401140mSL {
    public static InterfaceC1401160mSN LIZJ;
    public static List<C1400730mRg> LIZLLL;
    public static boolean LJFF;
    public static final C1401140mSL LIZ = new C1401140mSL();
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();
    public static final Map<String, NewMomentTutorialCardBeat> LJ = new LinkedHashMap();

    public static List LIZLLL() {
        ArrayList arrayList = new ArrayList();
        List listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (!CollectionsKt___CollectionsKt.contains(((LinkedHashMap) LIZIZ).keySet(), ((C1400730mRg) obj).LJ())) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS82S0000000_29(2));
    }

    public static List LIZIZ() {
        List listSplit$default;
        JsonArray asJsonArray;
        if (C1748690vUu.LIZIZ(LIZLLL)) {
            return LIZLLL;
        }
        try {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) "new_moment_video_tutorial_config.config_widget", new String[]{"."}, false, 0, 6, (Object) null);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.new68.tut.new69", "gcon", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        if (listSplit$default.size() <= 1) {
            return null;
        }
        JsonObject newMomentVideoTutorialConfig = CloseFriendsSettings.LIZ().getNewMomentVideoTutorialConfig();
        if (newMomentVideoTutorialConfig != null && (asJsonArray = newMomentVideoTutorialConfig.getAsJsonArray((String) listSplit$default.get(1))) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                JsonObject jsonObject = (JsonObject) CloseFriendsSettings.LIZIZ.getValue();
                if (jsonObject == null) {
                    jsonObject = CloseFriendsSettings.LIZ;
                }
                Object objFromJson = GsonUtil.fromJson(jsonObject.getAsJsonObject(next.getAsString()).toString(), (Class<Object>) C1400730mRg.class);
                Intrinsics.checkNotNull(objFromJson);
                arrayList.add(objFromJson);
            }
            LIZLLL = arrayList;
            return arrayList;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(C1400730mRg.LJIIJJI);
    }

    public static NewMomentTutorialCardBeat LIZJ(String str) {
        if (str == null) {
            return null;
        }
        Map<String, NewMomentTutorialCardBeat> map = LJ;
        if (!map.containsKey(str)) {
            map.put(str, new NewMomentTutorialCardBeat(str));
        }
        return (NewMomentTutorialCardBeat) ((LinkedHashMap) map).get(str);
    }

    public static C1400730mRg LIZ(String str) {
        List listLIZIZ;
        Object obj = null;
        if (str == null || (listLIZIZ = LIZIZ()) == null) {
            return null;
        }
        Iterator it = listLIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C1400730mRg) next).LJ(), str)) {
                obj = next;
                break;
            }
        }
        return (C1400730mRg) obj;
    }

    public final synchronized void LJI(InterfaceC1403840mWh repo, boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(repo, "repo");
        Iterator it = LIZLLL().iterator();
        while (it.hasNext()) {
            LJFF((C1400730mRg) it.next(), repo, z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInsertTutorialCardList into Repo insertSuccess ");
        List list = (List) repo.LJIJI().getValue();
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("CfTutorial", StringBuilderCache.release(sb));
    }

    public static boolean LJFF(C1400730mRg c1400730mRg, InterfaceC1403840mWh interfaceC1403840mWh, boolean z) {
        Integer numValueOf;
        String strLJI;
        Integer numLJFF;
        String strLIZIZ;
        Integer numLIZJ;
        Integer numLIZJ2;
        NewMomentTutorialCardBeat newMomentTutorialCardBeatLIZJ;
        List list;
        Integer numValueOf2;
        boolean zLIZ;
        C964770b6W c964770b6WLIZIZ;
        C964770b6W c964770b6WLIZIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInsertTutorialCard: momentListSize ");
        List list2 = (List) interfaceC1403840mWh.LJIJI().getValue();
        Integer numValueOf3 = null;
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" insertIndex = ");
        sb.append(c1400730mRg.LJ());
        sb.append(", ");
        sb.append(c1400730mRg.LJFF());
        Logger.d("CfTutorial", StringBuilderCache.release(sb));
        String strLJ = c1400730mRg.LJ();
        boolean zLJ = false;
        if (strLJ != null && (strLJI = c1400730mRg.LJI()) != null && (numLJFF = c1400730mRg.LJFF()) != null) {
            int iIntValue = numLJFF.intValue();
            InterfaceC1401160mSN interfaceC1401160mSN = LIZJ;
            if (interfaceC1401160mSN != null) {
                strLIZIZ = interfaceC1401160mSN.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            List<String> newMomentTutorialEnterFromBlackList = CloseFriendsSettings.LIZ().getNewMomentTutorialEnterFromBlackList();
            if (newMomentTutorialEnterFromBlackList == null) {
                newMomentTutorialEnterFromBlackList = new ArrayList<>();
            }
            if (strLIZIZ != null && !newMomentTutorialEnterFromBlackList.contains(strLIZIZ)) {
                C1400730mRg c1400730mRgLIZ = LIZ(strLJ);
                if (c1400730mRgLIZ != null && (c964770b6WLIZIZ2 = c1400730mRgLIZ.LIZIZ()) != null) {
                    numLIZJ = c964770b6WLIZIZ2.LIZJ();
                } else {
                    numLIZJ = null;
                }
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity != null) {
                    int value = TutorialBtnType.WIDGET.getValue();
                    if (numLIZJ == null || numLIZJ.intValue() != value || !C1119820f8b.LIZ.LIZ(validTopActivity)) {
                        C1400730mRg c1400730mRgLIZ2 = LIZ(strLJ);
                        if (c1400730mRgLIZ2 != null && (c964770b6WLIZIZ = c1400730mRgLIZ2.LIZIZ()) != null) {
                            numLIZJ2 = c964770b6WLIZIZ.LIZJ();
                        } else {
                            numLIZJ2 = null;
                        }
                        int value2 = TutorialBtnType.WIDGET.getValue();
                        if ((numLIZJ2 == null || numLIZJ2.intValue() != value2 || C037Y.LIZ()) && (newMomentTutorialCardBeatLIZJ = LIZJ(strLJI)) != null && newMomentTutorialCardBeatLIZJ.LIZIZ()) {
                            if ((!z && ((LinkedHashMap) LIZIZ).keySet().contains(strLJ)) || (list = (List) interfaceC1403840mWh.LJIJI().getValue()) == null) {
                                return false;
                            }
                            InterfaceC1401160mSN interfaceC1401160mSN2 = LIZJ;
                            if (interfaceC1401160mSN2 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1401160mSN2.LIZJ());
                            } else {
                                numValueOf2 = null;
                            }
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (((C1402430mUQ) obj).LJIILIIL()) {
                                    arrayList.add(obj);
                                }
                            }
                            int size = arrayList.size();
                            Collection collectionValues = ((LinkedHashMap) LIZIZ).values();
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : collectionValues) {
                                if (((Number) obj2).intValue() < iIntValue) {
                                    arrayList2.add(obj2);
                                }
                            }
                            int size2 = (iIntValue - 1) + size + arrayList2.size();
                            InterfaceC1401160mSN interfaceC1401160mSN3 = LIZJ;
                            if (interfaceC1401160mSN3 != null) {
                                zLIZ = interfaceC1401160mSN3.LIZ();
                            } else {
                                zLIZ = true;
                            }
                            if (numValueOf2 != null && size2 > -1) {
                                if (z) {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj3 : list) {
                                        C1402430mUQ c1402430mUQ = (C1402430mUQ) obj3;
                                        if ((c1402430mUQ instanceof C1401310mSc) && Intrinsics.areEqual(((C1401310mSc) c1402430mUQ).LJ, strLJ)) {
                                            arrayList3.add(obj3);
                                        }
                                    }
                                    interfaceC1403840mWh.LJIIIIZZ(arrayList3);
                                }
                                List list3 = (List) interfaceC1403840mWh.LJIJI().getValue();
                                if (list3 != null) {
                                    int size3 = list3.size();
                                    if (size3 >= size2) {
                                        zLJ = LJ(strLJ, strLJI, iIntValue, interfaceC1403840mWh, size2);
                                    } else if (zLIZ) {
                                        zLJ = LJ(strLJ, strLJI, iIntValue, interfaceC1403840mWh, size3);
                                    }
                                    StringBuilder sb2 = new StringBuilder("insertSuccess ");
                                    sb2.append(zLJ);
                                    sb2.append(" Repo = position ");
                                    sb2.append(numValueOf2);
                                    sb2.append(", insertIndex ");
                                    sb2.append(size2);
                                    sb2.append(", isLoadFinish ");
                                    sb2.append(zLIZ);
                                    sb2.append(", repo Size ");
                                    List list4 = (List) interfaceC1403840mWh.LJIJI().getValue();
                                    if (list4 != null) {
                                        numValueOf3 = Integer.valueOf(list4.size());
                                    }
                                    sb2.append(numValueOf3);
                                    Logger.d("CfTutorial", sb2.toString());
                                    return zLJ;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(String str, String str2, int i, InterfaceC1403840mWh interfaceC1403840mWh, int i2) {
        List list = (List) interfaceC1403840mWh.LJIJI().getValue();
        if (list != null && list.size() >= i2) {
            LIZIZ.put(str, Integer.valueOf(i));
            C1401310mSc c1401310mSc = new C1401310mSc(str, str2);
            Aweme aweme = new Aweme();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tutorial_");
            sb.append(c1401310mSc.LJ);
            aweme.setAid(StringBuilderCache.release(sb));
            c1401310mSc.LIZ = aweme;
            interfaceC1403840mWh.LJIJJLI(i2, c1401310mSc);
            return true;
        }
        return false;
    }
}
