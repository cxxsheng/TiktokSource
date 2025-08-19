package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.data.BeautySyncData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392610mEa {
    public static final Keva LIZ;
    public static final List<BeautySyncData> LIZIZ;

    static {
        Keva repo = Keva.getRepo("ulike_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = new ArrayList();
    }

    public static void LJ(String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        LIZ.storeString("key_last_gender", gender);
    }

    public static String LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        String string = LIZ.getString("key_last_gender", str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static BeautySyncData LIZJ(String str) {
        List<BeautySyncData> list;
        BeautySyncData next;
        if (!TextUtils.isEmpty(str) && (list = LIZIZ) != null && !((ArrayList) list).isEmpty()) {
            Iterator<BeautySyncData> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getEffectId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BeautySyncData beautySyncData = next;
            if (beautySyncData != null) {
                return beautySyncData;
            }
        }
        return null;
    }

    public static final void LIZLLL(ComposerBeauty composerBeauty) {
        ((ArrayList) LIZIZ).add(new BeautySyncData(composerBeauty.getEffect().getEffectId(), composerBeauty.getEffect().getResourceId(), composerBeauty.getCategoryId(), composerBeauty.getParentId()));
    }

    public static void LIZ(List allData) {
        boolean z;
        List<ComposerBeauty> childList;
        int i;
        Object[] objArr;
        Object[] objArr2;
        Intrinsics.checkNotNullParameter(allData, "allData");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) allData);
        if (mutableList != null && !mutableList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ((ArrayList) LIZIZ).clear();
        } else if (!((ArrayList) LIZIZ).isEmpty()) {
            BeautyLog.LIZ.getClass();
            BeautyLog.LIZIZ("data had parse");
        } else {
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                List<ComposerBeauty> beautyList = ((BeautyCategory) it.next()).getBeautyList();
                if (beautyList != null && !beautyList.isEmpty()) {
                    for (ComposerBeauty composerBeauty : beautyList) {
                        if (composerBeauty.isCollectionType() && (childList = composerBeauty.getChildList()) != null && (!childList.isEmpty())) {
                            Iterator<T> it2 = childList.iterator();
                            while (it2.hasNext()) {
                                LIZLLL((ComposerBeauty) it2.next());
                            }
                        }
                        LIZLLL(composerBeauty);
                    }
                }
            }
        }
        Keva keva = LIZ;
        if (keva.getBoolean("key_had_converted_keys", false)) {
            BeautyLog.LIZ.getClass();
            BeautyLog.LIZIZ("nothing to convert");
            return;
        }
        BeautyLog.LIZ.getClass();
        BeautyLog.LIZIZ("prepare to convert data");
        Set<String> setKeySet = keva.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (StringsKt__StringsKt.contains$default((CharSequence) obj, (CharSequence) "composer_beauty_manual", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (true) {
            i = 5;
            if (!it3.hasNext()) {
                break;
            }
            String str = (String) it3.next();
            BeautyLog beautyLog = BeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convert data key:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            beautyLog.getClass();
            BeautyLog.LIZIZ(strRelease);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() < 8) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bad key:");
                sb2.append(str);
                BeautyLog.LIZJ(StringBuilderCache.release(sb2));
            } else {
                Object obj2 = listSplit$default.get(0);
                if (Intrinsics.areEqual("live", obj2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("not record tag value key:");
                    sb3.append(str);
                    BeautyLog.LIZJ(StringBuilderCache.release(sb3));
                } else {
                    Object obj3 = listSplit$default.get(6);
                    String strRelease2 = (String) listSplit$default.get(7);
                    int size = listSplit$default.size();
                    for (int i2 = 8; i2 < size; i2++) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease2);
                        sb4.append('_');
                        sb4.append((String) listSplit$default.get(i2));
                        strRelease2 = StringBuilderCache.release(sb4);
                    }
                    objArr2 = new String[]{str, obj2, "composer_beauty_manual", obj3, strRelease2};
                    arrayList2.add(objArr2);
                }
            }
            objArr2 = null;
            arrayList2.add(objArr2);
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            String[] strArr = (String[]) it4.next();
            if (strArr != null && strArr.length != 0 && strArr.length == 5) {
                String str2 = strArr[0];
                BeautySyncData beautySyncDataLIZJ = LIZJ(strArr[3]);
                if (beautySyncDataLIZJ != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strArr[1]);
                    sb5.append('_');
                    sb5.append(strArr[2]);
                    sb5.append('_');
                    sb5.append(beautySyncDataLIZJ.getResourceId());
                    sb5.append('_');
                    sb5.append(strArr[4]);
                    String strRelease3 = StringBuilderCache.release(sb5);
                    Keva keva2 = LIZ;
                    int i3 = keva2.getInt(str2, Integer.MIN_VALUE);
                    if (i3 != Integer.MIN_VALUE && !keva2.contains(strRelease3)) {
                        keva2.storeFloat(strRelease3, i3);
                        BeautyLog beautyLog2 = BeautyLog.LIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("convert key:");
                        sb6.append(strRelease3);
                        sb6.append(" val:");
                        sb6.append(i3);
                        String strRelease4 = StringBuilderCache.release(sb6);
                        beautyLog2.getClass();
                        BeautyLog.LIZIZ(strRelease4);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : setKeySet) {
            if (StringsKt__StringsKt.contains$default((CharSequence) obj4, (CharSequence) "key_selected_album", false, 2, (Object) null)) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            String str3 = (String) it5.next();
            BeautyLog beautyLog3 = BeautyLog.LIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("convert selected key:");
            sb7.append(str3);
            String strRelease5 = StringBuilderCache.release(sb7);
            beautyLog3.getClass();
            BeautyLog.LIZIZ(strRelease5);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"_"}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() < 6) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("bad selected key:");
                sb8.append(str3);
                BeautyLog.LIZJ(StringBuilderCache.release(sb8));
            } else {
                Object obj5 = listSplit$default2.get(0);
                if (Intrinsics.areEqual("live", obj5)) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("not record selected key:");
                    sb9.append(str3);
                    BeautyLog.LIZJ(StringBuilderCache.release(sb9));
                } else {
                    objArr = new String[]{str3, obj5, "key_selected_album", listSplit$default2.get(i)};
                    arrayList4.add(objArr);
                    i = 5;
                }
            }
            objArr = null;
            arrayList4.add(objArr);
            i = 5;
        }
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            String[] strArr2 = (String[]) it6.next();
            if (strArr2 != null && strArr2.length != 0 && strArr2.length == 4) {
                String str4 = strArr2[0];
                BeautySyncData beautySyncDataLIZJ2 = LIZJ(strArr2[3]);
                if (beautySyncDataLIZJ2 != null) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strArr2[1]);
                    sb10.append('_');
                    sb10.append(strArr2[2]);
                    sb10.append('_');
                    sb10.append(beautySyncDataLIZJ2.getResourceId());
                    String strRelease6 = StringBuilderCache.release(sb10);
                    Keva keva3 = LIZ;
                    if (!keva3.contains(strRelease6)) {
                        String string = keva3.getString(str4, "");
                        Intrinsics.checkNotNull(string);
                        BeautySyncData beautySyncDataLIZJ3 = LIZJ(string);
                        if (beautySyncDataLIZJ3 != null) {
                            keva3.storeString(strRelease6, beautySyncDataLIZJ3.getResourceId());
                            BeautyLog beautyLog4 = BeautyLog.LIZ;
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("convert selected key:");
                            sb11.append(strRelease6);
                            sb11.append(" val:");
                            sb11.append(beautySyncDataLIZJ3.getResourceId());
                            String strRelease7 = StringBuilderCache.release(sb11);
                            beautyLog4.getClass();
                            BeautyLog.LIZIZ(strRelease7);
                        }
                    }
                }
            }
        }
        LIZ.storeBoolean("key_had_converted_keys", true);
    }
}
