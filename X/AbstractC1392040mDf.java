package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import com.ss.android.ugc.aweme.DefaultCKBeautyUIOperationApiImpl$1;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.aweme.data.ItemBeautyDownloadState;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1392040mDf implements InterfaceC1392000mDb {
    public final InterfaceC1392280mE3 LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public C698360RKt LIZLLL;
    public InterfaceC1392250mE0 LJ;
    public long LJFF;
    public final C1392070mDi LJI;

    @Override // X.InterfaceC1392000mDb
    public final C698360RKt LJIILIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C1391640mD1> LJII() {
        return LJJIJIL(((C1392030mDe) this).LJIIIZ());
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJIIJJI() {
        InterfaceC1392220mDx interfaceC1392220mDx = LJJIZ().LIZIZ;
        interfaceC1392220mDx.LIZJ(interfaceC1392220mDx.LIZ() + 1);
    }

    public final C1392050mDg LJJIL() {
        return (C1392050mDg) this.LIZIZ.getValue();
    }

    public final C1392060mDh LJJIZ() {
        return (C1392060mDh) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1392000mDb
    public final int getDetectFemaleCount() {
        return LJJIZ().LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C1391680mD5> LJ() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZLLL.LIZ.iterator();
        while (it.hasNext()) {
            LJJIJL((C1391680mD5) it.next(), arrayList);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C1391640mD1> LJIJ() {
        Object next;
        List<C1391640mD1> listEmptyList;
        Iterator<T> it = this.LIZLLL.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1391680mD5 c1391680mD5 = (C1391680mD5) next;
                if (c1391680mD5.LJ.LIZ && LJJIIZI(c1391680mD5, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1391680mD5 c1391680mD52 = (C1391680mD5) next;
        if (c1391680mD52 != null) {
            listEmptyList = LJFF(c1391680mD52);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return LJJIJIL(listEmptyList);
    }

    @Override // X.InterfaceC1392000mDb
    public final boolean LJIILL() {
        CKBeautyLog.LIZ("PreFetchBeautyData-Step updateDownloadState");
        ArrayList arrayList = new ArrayList();
        System.currentTimeMillis();
        C1392030mDe c1392030mDe = (C1392030mDe) this;
        Iterator it = ((ArrayList) c1392030mDe.LJIIIZ()).iterator();
        boolean z = false;
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (c1391640mD1.LJIIJJI()) {
                if (!c1392030mDe.LJII.LIZ.LJIL) {
                    for (C1391640mD1 c1391640mD12 : c1391640mD1.LIZJ) {
                        int iLIZJ = LJJIL().LIZJ(c1391640mD12);
                        if (c1392030mDe.LJII.LIZ.LJIJJLI) {
                            LJJJ(arrayList, c1391640mD12, iLIZJ);
                        }
                        boolean zLJIJ = c1391640mD12.LJIJ(iLIZJ);
                        if (!z && zLJIJ) {
                            z = true;
                        }
                    }
                }
            } else {
                int iLIZJ2 = LJJIL().LIZJ(c1391640mD1);
                if (c1392030mDe.LJII.LIZ.LJIJJLI) {
                    LJJJ(arrayList, c1391640mD1, iLIZJ2);
                }
                boolean zLJIJ2 = c1391640mD1.LJIJ(iLIZJ2);
                if (!z && zLJIJ2) {
                    z = true;
                }
            }
        }
        if (c1392030mDe.LJII.LIZ.LJIJJLI && (!arrayList.isEmpty())) {
            c1392030mDe.LJII.LIZIZ.LIZIZ.LJIILLIIL(arrayList);
        }
        return z;
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJI(DefaultCKBeautyUIOperationApiImpl$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ = listener;
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJIIZ(C698360RKt data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL = data;
    }

    @Override // X.InterfaceC1392000mDb
    public final boolean LJIIJ(C1391640mD1 beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (LJJIL().LJ(beauty) && beauty.LJIIJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJIJ(String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        C1392060mDh c1392060mDhLJJIZ = LJJIZ();
        c1392060mDhLJJIZ.getClass();
        c1392060mDhLJJIZ.LIZIZ.setString("key_last_gender_flag", gender);
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C700880RUl> LJJI(C1391680mD5 category) {
        Intrinsics.checkNotNullParameter(category, "category");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) LJFF(category)).iterator();
        while (it.hasNext()) {
            arrayList.addAll(LJIJJLI((C1391640mD1) it.next()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJIJIIJIL(C1391640mD1 beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (!LJJIL().LJ(beauty)) {
            this.LJFF = System.currentTimeMillis();
            LJJIL().LJI(new C1392120mDn(beauty), this.LJI);
            C1392050mDg.LIZIZ(LJJIL(), new C1392120mDn(beauty));
        }
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C1391640mD1> LJFF(C1391680mD5 category) {
        Intrinsics.checkNotNullParameter(category, "category");
        ArrayList arrayList = new ArrayList();
        List<C1391640mD1> list = category.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((C1391640mD1) obj).LJIIL()) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (c1391640mD1.LJIIJJI()) {
                Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (((C1391640mD1) next).LJ.LIZ) {
                            if (next != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
            } else {
                arrayList.add(c1391640mD1);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C700880RUl> LJIIL(C1391680mD5 category) {
        Intrinsics.checkNotNullParameter(category, "category");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<C1391640mD1> list = category.LIZJ;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (!((C1391640mD1) obj).LJIIL()) {
                arrayList3.add(obj);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            arrayList2.add(c1391640mD1);
            if (c1391640mD1.LJIIJJI()) {
                Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next());
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList.addAll(LJIJJ((C1391640mD1) it3.next()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJIILJJIL(List<C1391640mD1> downloadList) {
        Intrinsics.checkNotNullParameter(downloadList, "downloadList");
        if (downloadList.isEmpty()) {
            return;
        }
        this.LJFF = System.currentTimeMillis();
        Iterator<T> it = downloadList.iterator();
        while (it.hasNext()) {
            LJJIL().LJI(new C1392120mDn((C1391640mD1) it.next()), this.LJI);
        }
        LJJIL().LJFF(downloadList);
        LJJIL().LIZLLL().LJIIJJI();
    }

    public final List<C1391640mD1> LJJIJIL(List<C1391640mD1> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((C1391640mD1) obj).LJIIJ()) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (!LJJIL().LJ(c1391640mD1)) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((C1391640mD1) next).LIZ.getUnzipPath(), c1391640mD1.LIZ.getUnzipPath())) {
                        if (next == null) {
                        }
                    }
                }
                arrayList.add(c1391640mD1);
            }
        }
        return arrayList;
    }

    public final BeautyCategoryGender LJJIJLIJ(BeautyCategoryGender defaultGender) {
        Intrinsics.checkNotNullParameter(defaultGender, "defaultGender");
        String strLJI = LJJIZ().LJI();
        String strLJI2 = null;
        if ((!Intrinsics.areEqual(strLJI, "")) && strLJI != null) {
            BeautyCategoryGender beautyCategoryGender = BeautyCategoryGender.MALE;
            if (!Intrinsics.areEqual(strLJI, beautyCategoryGender.getFlag())) {
                return BeautyCategoryGender.FEMALE;
            }
            return beautyCategoryGender;
        }
        InterfaceC1392160mDr interfaceC1392160mDr = ((C1392030mDe) this).LJIIIZ;
        if (interfaceC1392160mDr != null) {
            strLJI2 = interfaceC1392160mDr.LJI();
        }
        if ((!Intrinsics.areEqual(strLJI2, "")) && strLJI2 != null) {
            BeautyCategoryGender beautyCategoryGender2 = BeautyCategoryGender.MALE;
            if (!Intrinsics.areEqual(strLJI2, beautyCategoryGender2.getFlag())) {
                return BeautyCategoryGender.FEMALE;
            }
            return beautyCategoryGender2;
        }
        return defaultGender;
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C700880RUl> LJIJJ(C1391640mD1 beauty) {
        C1392110mDm c1392110mDm;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        ArrayList arrayList = new ArrayList();
        List<C1392110mDm> listLIZ = beauty.LIZLLL.LIZ();
        if (((listLIZ != null && !listLIZ.isEmpty()) || beauty.LIZIZ.LIZJ()) && beauty.LIZ.getUnzipPath().length() > 0) {
            String str = "";
            if (beauty.LJIILJJIL()) {
                String unzipPath = beauty.LIZ.getUnzipPath();
                String extra = beauty.LIZ.getExtra();
                if (extra != null) {
                    str = extra;
                }
                arrayList.add(new C700880RUl(unzipPath, str, beauty.LIZ.getEffectId(), beauty.LIZ.getResourceId()));
            } else if (beauty.LJIIZILJ()) {
                List<C1392110mDm> listLIZ2 = beauty.LIZLLL.LIZ();
                if (listLIZ2 != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null) {
                    float fLIZIZ = C1392210mDw.LIZIZ(c1392110mDm, beauty.LJ.LJII.LIZIZ);
                    String unzipPath2 = beauty.LIZ.getUnzipPath();
                    String extra2 = beauty.LIZ.getExtra();
                    if (extra2 != null) {
                        str = extra2;
                    }
                    arrayList.add(new C700880RUl(unzipPath2, str, beauty.LIZ.getEffectId(), beauty.LIZ.getResourceId(), c1392110mDm.LJFF(), Float.valueOf(fLIZIZ / 100.0f)));
                    return arrayList;
                }
            } else {
                List<C1392110mDm> listLIZ3 = beauty.LIZLLL.LIZ();
                if (listLIZ3 != null) {
                    for (C1392110mDm c1392110mDm2 : listLIZ3) {
                        float fLIZIZ2 = C1392210mDw.LIZIZ(c1392110mDm2, beauty.LJ.LJII.LIZIZ);
                        String unzipPath3 = beauty.LIZ.getUnzipPath();
                        String extra3 = beauty.LIZ.getExtra();
                        if (extra3 == null) {
                            extra3 = "";
                        }
                        arrayList.add(new C700880RUl(unzipPath3, extra3, beauty.LIZ.getEffectId(), beauty.LIZ.getResourceId(), c1392110mDm2.LJFF(), Float.valueOf(fLIZIZ2 / 100.0f)));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C700880RUl> LJIJJLI(C1391640mD1 beauty) {
        C1392110mDm c1392110mDm;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        ArrayList arrayList = new ArrayList();
        if (LJJIL().LJ(beauty) && beauty.LJIIJ()) {
            String str = "";
            if (beauty.LJIILJJIL()) {
                String unzipPath = beauty.LIZ.getUnzipPath();
                String extra = beauty.LIZ.getExtra();
                if (extra != null) {
                    str = extra;
                }
                arrayList.add(new C700880RUl(unzipPath, str, beauty.LIZ.getEffectId(), beauty.LIZ.getResourceId()));
            } else if (beauty.LJIIZILJ()) {
                List<C1392110mDm> listLIZ = beauty.LIZLLL.LIZ();
                if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                    float fLIZIZ = C1392210mDw.LIZIZ(c1392110mDm, beauty.LJ.LJII.LIZIZ);
                    String unzipPath2 = beauty.LIZ.getUnzipPath();
                    String extra2 = beauty.LIZ.getExtra();
                    if (extra2 != null) {
                        str = extra2;
                    }
                    arrayList.add(new C700880RUl(unzipPath2, str, beauty.LIZ.getEffectId(), beauty.LIZ.getResourceId(), c1392110mDm.LJFF(), Float.valueOf(fLIZIZ / 100.0f)));
                    return arrayList;
                }
            } else {
                List<C1392110mDm> listLIZ2 = beauty.LIZLLL.LIZ();
                if (listLIZ2 != null) {
                    for (C1392110mDm c1392110mDm2 : listLIZ2) {
                        float fLIZIZ2 = C1392210mDw.LIZIZ(c1392110mDm2, beauty.LJ.LJII.LIZIZ);
                        String unzipPath3 = beauty.LIZ.getUnzipPath();
                        String extra3 = beauty.LIZ.getExtra();
                        if (extra3 == null) {
                            extra3 = "";
                        }
                        arrayList.add(new C700880RUl(unzipPath3, extra3, beauty.LIZ.getEffectId(), beauty.LIZ.getResourceId(), c1392110mDm2.LJFF(), Float.valueOf(fLIZIZ2 / 100.0f)));
                    }
                }
            }
        }
        return arrayList;
    }

    public static final void LJJIJL(C1391680mD5 c1391680mD5, List<C1391680mD5> list) {
        ((ArrayList) list).add(c1391680mD5);
        Iterator<T> it = c1391680mD5.LIZLLL.iterator();
        while (it.hasNext()) {
            LJJIJL((C1391680mD5) it.next(), list);
        }
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJIII(C1391680mD5 mode, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(gender, "gender");
        LJJIZ().LJIIJJI(mode, gender);
    }

    @Override // X.InterfaceC1392000mDb
    public final String LIZ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        String strLIZ2 = LJJIZ().LIZ(gender, itemBeauty);
        if (strLIZ2 != null) {
            return strLIZ2;
        }
        InterfaceC1392160mDr interfaceC1392160mDr = ((C1392030mDe) this).LJIIIZ;
        if (interfaceC1392160mDr != null && (strLIZ = interfaceC1392160mDr.LIZ(gender, itemBeauty)) != null) {
            return strLIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1392000mDb
    public final String LIZIZ(BeautyCategoryGender gender, String modeId) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        String strLIZIZ2 = LJJIZ().LIZIZ(gender, modeId);
        if (strLIZIZ2 != null) {
            return strLIZIZ2;
        }
        InterfaceC1392160mDr interfaceC1392160mDr = ((C1392030mDe) this).LJIIIZ;
        if (interfaceC1392160mDr != null && (strLIZIZ = interfaceC1392160mDr.LIZIZ(gender, modeId)) != null) {
            return strLIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1392000mDb
    public final String LIZJ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        String strLIZJ2 = LJJIZ().LIZJ(gender, itemBeauty);
        if (strLIZJ2 != null) {
            return strLIZJ2;
        }
        InterfaceC1392160mDr interfaceC1392160mDr = ((C1392030mDe) this).LJIIIZ;
        if (interfaceC1392160mDr != null && (strLIZJ = interfaceC1392160mDr.LIZJ(gender, itemBeauty)) != null) {
            return strLIZJ;
        }
        return null;
    }

    @Override // X.InterfaceC1392000mDb
    public final boolean LJJIIZI(C1391680mD5 category, boolean z) {
        String strLJ;
        Intrinsics.checkNotNullParameter(category, "category");
        String strLJ2 = LJJIZ().LJ(category);
        if (strLJ2 != null) {
            return Boolean.parseBoolean(strLJ2);
        }
        InterfaceC1392160mDr interfaceC1392160mDr = ((C1392030mDe) this).LJIIIZ;
        if (interfaceC1392160mDr != null && (strLJ = interfaceC1392160mDr.LJ(category)) != null) {
            return Boolean.parseBoolean(strLJ);
        }
        return z;
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJIJIIJI(C1391680mD5 category, boolean z) {
        Intrinsics.checkNotNullParameter(category, "category");
        C1392060mDh c1392060mDhLJJIZ = LJJIZ();
        c1392060mDhLJJIZ.getClass();
        InterfaceC1392220mDx interfaceC1392220mDx = c1392060mDhLJJIZ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_category_switch_");
        sb.append(category.LIZ.LIZIZ);
        interfaceC1392220mDx.setString(StringBuilderCache.release(sb), String.valueOf(z));
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJIIIIZZ(C1391640mD1 collection, C1391640mD1 beauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        LJJIZ().LJIIJ(collection, beauty, gender);
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJIILLIIL(C1391640mD1 collection, C1391640mD1 beauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        LJJIZ().LJIIL(collection, beauty, gender);
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJ(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        LJJIZ().LJII(itemBeauty, gender, f);
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJII(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        LJJIZ().LJIIIIZZ(itemBeauty, gender, f);
    }

    @Override // X.InterfaceC1392000mDb
    public final void LJJIIJ(C1391640mD1 c1391640mD1, C1391680mD5 mode, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(gender, "gender");
        LJJIZ().LJIIIZ(c1391640mD1, mode, gender);
    }

    public static final void LJJJ(List<String> list, C1391640mD1 c1391640mD1, int i) {
        boolean z;
        if (c1391640mD1.LJ.LJIIIIZZ == ItemBeautyDownloadState.DOWNLOADED && !c1391640mD1.LJIILL() && !c1391640mD1.LJIILJJIL()) {
            boolean zExists = new File(c1391640mD1.LIZ.getUnzipPath()).exists();
            if (i == 4) {
                z = true;
            } else {
                z = false;
            }
            if (zExists != z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{id:");
                sb.append(c1391640mD1.LIZ.getEffectId());
                sb.append(",name=");
                sb.append(c1391640mD1.LIZ.getName());
                sb.append(",beforeState:");
                sb.append(c1391640mD1.LJ.LJIIIIZZ);
                sb.append(",state:");
                sb.append(i);
                sb.append(",fileExists=");
                sb.append(zExists);
                sb.append('}');
                ((ArrayList) list).add(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC1392000mDb
    public final float LJIIZILJ(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Float fValueOf = Float.valueOf(LJJIZ().LIZLLL(itemBeauty, gender));
        if (fValueOf.floatValue() == -1.0f) {
            Float fValueOf2 = null;
            if (!(!true)) {
                InterfaceC1392160mDr interfaceC1392160mDr = ((C1392030mDe) this).LJIIIZ;
                if (interfaceC1392160mDr != null) {
                    fValueOf2 = Float.valueOf(interfaceC1392160mDr.LIZLLL(itemBeauty, gender));
                }
                if ((!Intrinsics.areEqual(fValueOf2, -1.0f)) && fValueOf2 != null) {
                    return fValueOf2.floatValue();
                }
                return f;
            }
        }
        return fValueOf.floatValue();
    }

    @Override // X.InterfaceC1392000mDb
    public final float LJIL(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Float fValueOf = Float.valueOf(LJJIZ().LJFF(itemBeauty, gender));
        if (fValueOf.floatValue() == -1.0f) {
            Float fValueOf2 = null;
            if (!(!true)) {
                InterfaceC1392160mDr interfaceC1392160mDr = ((C1392030mDe) this).LJIIIZ;
                if (interfaceC1392160mDr != null) {
                    fValueOf2 = Float.valueOf(interfaceC1392160mDr.LJFF(itemBeauty, gender));
                }
                if ((!Intrinsics.areEqual(fValueOf2, -1.0f)) && fValueOf2 != null) {
                    return fValueOf2.floatValue();
                }
                return f;
            }
        }
        return fValueOf.floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0mDi] */
    public AbstractC1392040mDf(C0RSN beautyConfig, InterfaceC1392220mDx beautyKeva, InterfaceC1392160mDr interfaceC1392160mDr, CKBeautyContextImpl beautyContext) {
        Intrinsics.checkNotNullParameter(beautyConfig, "beautyConfig");
        Intrinsics.checkNotNullParameter(beautyKeva, "beautyKeva");
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        this.LIZ = beautyContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 96));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 97));
        this.LIZLLL = new C698360RKt(CollectionsKt__CollectionsKt.emptyList());
        this.LJI = new C1FSY<C1392120mDn, Void>() { // from class: X.0mDi
            @Override // X.C1FSY
            public final void LIZIZ(C1392120mDn c1392120mDn) {
                InterfaceC1392250mE0 interfaceC1392250mE0;
                C1392120mDn param = c1392120mDn;
                Intrinsics.checkNotNullParameter(param, "param");
                InterfaceC1391570mCu interfaceC1391570mCu = ((C1392030mDe) this.LIZ).LJII.LIZIZ.LJFF;
                if (interfaceC1391570mCu != null) {
                    interfaceC1391570mCu.LJIIIZ("start", 0, param.LIZ.LJI(), 0L, false, param.LIZ.LIZ.getName(), "");
                }
                if (this.LIZ.LJIILL() && (interfaceC1392250mE0 = this.LIZ.LJ) != null) {
                    interfaceC1392250mE0.LIZ(param.LIZ);
                }
            }

            @Override // X.C1FSY
            public final void LIZ(Object obj) {
                C1392120mDn param = (C1392120mDn) obj;
                Intrinsics.checkNotNullParameter(param, "param");
                InterfaceC1391570mCu interfaceC1391570mCu = ((C1392030mDe) this.LIZ).LJII.LIZIZ.LJFF;
                if (interfaceC1391570mCu != null) {
                    interfaceC1391570mCu.LJIIIZ("fail", -1, param.LIZ.LJI(), System.currentTimeMillis() - this.LIZ.LJFF, false, param.LIZ.LIZ.getName(), "");
                }
                this.LIZ.LJIILL();
                InterfaceC1392250mE0 interfaceC1392250mE0 = this.LIZ.LJ;
                if (interfaceC1392250mE0 != null) {
                    interfaceC1392250mE0.LIZIZ(param.LIZ);
                }
            }

            @Override // X.C1FSY
            public final void onSuccess(Object obj) {
                C1392120mDn param = (C1392120mDn) obj;
                Intrinsics.checkNotNullParameter(param, "param");
                InterfaceC1391570mCu interfaceC1391570mCu = ((C1392030mDe) this.LIZ).LJII.LIZIZ.LJFF;
                if (interfaceC1391570mCu != null) {
                    interfaceC1391570mCu.LJIIIZ("success", 0, param.LIZ.LJI(), System.currentTimeMillis() - this.LIZ.LJFF, false, param.LIZ.LIZ.getName(), "");
                }
                this.LIZ.LJIILL();
                InterfaceC1392250mE0 interfaceC1392250mE0 = this.LIZ.LJ;
                if (interfaceC1392250mE0 != null) {
                    interfaceC1392250mE0.LIZJ(param.LIZ);
                }
            }
        };
    }
}
