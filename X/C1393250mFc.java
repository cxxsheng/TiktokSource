package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyResetViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1393250mFc {
    public final InterfaceC1393240mFb LIZ;
    public InterfaceC1393770mGS LIZIZ;
    public InterfaceC1393520mG3 LIZJ;
    public final C1394050mGu LIZLLL;
    public final C1393650mGG LJ;
    public final C1393100mFN LJFF;

    public void LIZ(ComposerBeauty beautyMode) {
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
    }

    public void LJIILIIL() {
    }

    public void LJIILLIIL(ComposerBeauty beautyMode) {
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
    }

    public void LJIJJ() {
    }

    public void LJJIFFI(ComposerBeauty beautyMode) {
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
    }

    public final void LJIIJ() {
        InterfaceC1393520mG3 interfaceC1393520mG3 = this.LIZJ;
        if (interfaceC1393520mG3 != null) {
            interfaceC1393520mG3.LJIILJJIL();
        }
        C1394050mGu c1394050mGu = this.LIZLLL;
        String selectedCategoryName = this.LIZ.LJJIJL();
        c1394050mGu.getClass();
        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
        InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
        if (interfaceC1393130mFQ != null) {
            interfaceC1393130mFQ.LJFF("cancel", selectedCategoryName);
        }
    }

    public final void LJIIJJI() {
        InterfaceC1393520mG3 interfaceC1393520mG3 = this.LIZJ;
        if (interfaceC1393520mG3 != null) {
            interfaceC1393520mG3.LJIIJ();
        }
        C1394050mGu c1394050mGu = this.LIZLLL;
        String selectedCategoryName = this.LIZ.LJJIJL();
        c1394050mGu.getClass();
        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
        InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
        if (interfaceC1393130mFQ != null) {
            interfaceC1393130mFQ.LJFF("confirm", selectedCategoryName);
        }
        InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) this.LJ.LIZ(InterfaceC1393460mFx.class);
        if (interfaceC1393460mFx != null) {
            interfaceC1393460mFx.LJIILIIL();
        }
    }

    public final void LJIILJJIL() {
        Iterator<T> it = this.LIZ.LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty : ((BeautyCategory) it.next()).getBeautyList()) {
                if (composerBeauty.isBeautyMode()) {
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null) {
                        Iterator<T> it2 = childList.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                            LJIILL(composerBeauty, this);
                        }
                    }
                } else {
                    LJIILL(composerBeauty, this);
                }
            }
        }
    }

    public final void LJIL() {
        Iterator<T> it = this.LIZ.LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty : ((BeautyCategory) it.next()).getBeautyList()) {
                if (composerBeauty.isBeautyMode()) {
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null) {
                        Iterator<T> it2 = childList.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                            LJJI(composerBeauty, this);
                        }
                    }
                } else {
                    LJJI(composerBeauty, this);
                }
            }
        }
    }

    public final void LJIIZILJ() {
        Boolean boolValueOf;
        InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) this.LJ.LIZ(InterfaceC1393460mFx.class);
        ComposerBeauty composerBeauty = null;
        if (interfaceC1393460mFx != null) {
            boolValueOf = Boolean.valueOf(interfaceC1393460mFx.isShowAlbum());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            Iterator<ComposerBeauty> it = interfaceC1393460mFx.LJI().d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ComposerBeauty next = it.next();
                if (Intrinsics.areEqual(next, interfaceC1393460mFx.LJIILJJIL())) {
                    composerBeauty = next;
                    break;
                }
            }
            ComposerBeauty composerBeauty2 = composerBeauty;
            if (composerBeauty2 != null) {
                LJIJ(composerBeauty2, this);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return;
        }
        Iterator<ComposerBeauty> it2 = interfaceC1393460mFx.LJIIJ().d.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ComposerBeauty next2 = it2.next();
            if (Intrinsics.areEqual(next2, interfaceC1393460mFx.LJ())) {
                composerBeauty = next2;
                break;
            }
        }
        ComposerBeauty composerBeauty3 = composerBeauty;
        if (composerBeauty3 == null) {
            return;
        }
        LJIJ(composerBeauty3, this);
        int iIndexOf = interfaceC1393460mFx.LJIIJ().d.indexOf(composerBeauty3);
        if (iIndexOf < 0 || iIndexOf >= interfaceC1393460mFx.LJIIJ().d.size()) {
            return;
        }
        interfaceC1393460mFx.LJIIJ().LLLLIL(composerBeauty3);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJII() {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1393250mFc.LJII():boolean");
    }

    public final void LJIJJLI() {
        Object next;
        Object next2;
        Object next3;
        LikeSetArrayList likeSetArrayList = new LikeSetArrayList();
        Iterator<BeautyComposerInfo> it = this.LIZ.LJIIIZ().iterator();
        while (it.hasNext()) {
            likeSetArrayList.add(it.next());
        }
        Iterator<T> it2 = likeSetArrayList.iterator();
        while (it2.hasNext()) {
            String str = ((BeautyComposerInfo) it2.next()).c;
            for (BeautyCategory beautyCategory : this.LIZ.LJJIIJZLJL()) {
                if (C0LYB.LIZ(beautyCategory)) {
                    Iterator<T> it3 = beautyCategory.getBeautyList().iterator();
                    while (it3.hasNext()) {
                        List<ComposerBeauty> childList = ((ComposerBeauty) it3.next()).getChildList();
                        if (childList != null) {
                            Iterator<T> it4 = childList.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next2 = it4.next();
                                    if (Intrinsics.areEqual(((ComposerBeauty) next2).getEffect().getEffectId(), str)) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty = (ComposerBeauty) next2;
                            if (composerBeauty != null) {
                                LJJII(composerBeauty, null);
                            }
                        }
                    }
                } else {
                    Iterator<T> it5 = beautyCategory.getBeautyList().iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next3 = it5.next();
                            if (Intrinsics.areEqual(((ComposerBeauty) next3).getEffect().getEffectId(), str)) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty2 = (ComposerBeauty) next3;
                    if (composerBeauty2 != null) {
                        LJJII(composerBeauty2, null);
                    }
                }
            }
        }
        List<BeautyCategory> listLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (((BeautyCategory) obj).getBeautyCategoryExtra().getExclusive()) {
                arrayList.add(obj);
            }
        }
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            BeautyCategory beautyCategory2 = (BeautyCategory) it6.next();
            Iterator<T> it7 = beautyCategory2.getBeautyList().iterator();
            while (true) {
                if (it7.hasNext()) {
                    next = it7.next();
                    ComposerBeauty composerBeauty3 = (ComposerBeauty) next;
                    if (composerBeauty3.getExtra().getDefault() && composerBeauty3.getEnable()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ComposerBeauty composerBeauty4 = (ComposerBeauty) next;
            if (composerBeauty4 != null) {
                LJIIIZ(this, composerBeauty4, beautyCategory2.getBeautyList());
                this.LIZ.LJIIIIZZ(composerBeauty4, new C1393810mGW(this));
            } else {
                List<ComposerBeauty> beautyList = beautyCategory2.getBeautyList();
                if (beautyList != null && !beautyList.isEmpty()) {
                    LJIIIZ(this, beautyList.get(0), beautyCategory2.getBeautyList());
                    ComposerBeauty composerBeauty5 = beautyList.get(0);
                    Intrinsics.checkNotNullParameter(composerBeauty5, "composerBeauty");
                    this.LIZ.LJIIIIZZ(composerBeauty5, new C1393810mGW(this));
                }
            }
        }
        for (BeautyCategory beautyCategory3 : this.LIZ.LJJIIJZLJL()) {
            if (this.LIZ.LJJJJZ(beautyCategory3)) {
                Iterator<T> it8 = beautyCategory3.getBeautyList().iterator();
                while (it8.hasNext()) {
                    List<ComposerBeauty> childList2 = ((ComposerBeauty) it8.next()).getChildList();
                    if (childList2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : childList2) {
                            if (((ComposerBeauty) obj2).isCollectionType()) {
                                arrayList2.add(obj2);
                            }
                        }
                        Iterator it9 = arrayList2.iterator();
                        while (it9.hasNext()) {
                            LJIIL((ComposerBeauty) it9.next(), this);
                        }
                    }
                }
            } else {
                List<ComposerBeauty> beautyList2 = beautyCategory3.getBeautyList();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : beautyList2) {
                    if (((ComposerBeauty) obj3).isCollectionType()) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it10 = arrayList3.iterator();
                while (it10.hasNext()) {
                    LJIIL((ComposerBeauty) it10.next(), this);
                }
            }
        }
    }

    public final Number LJI(Number number) {
        BeautyResetViewConfig beautyResetViewConfig;
        C1393100mFN c1393100mFN = this.LJFF;
        if (c1393100mFN != null && (beautyResetViewConfig = c1393100mFN.LJII) != null && beautyResetViewConfig.LIZLLL) {
            return 0;
        }
        return number;
    }

    public final void LJIIIIZZ(ComposerBeauty beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) this.LJ.LIZ(InterfaceC1393460mFx.class);
        if (interfaceC1393460mFx != null) {
            interfaceC1393460mFx.LJII(beauty);
        }
    }

    public final boolean LIZLLL(ComposerBeauty beautyMode) {
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
        List<ComposerBeauty> childList = beautyMode.getChildList();
        boolean z = true;
        if (childList != null) {
            Iterator<T> it = childList.iterator();
            while (it.hasNext()) {
                if (!LJ((ComposerBeauty) it.next())) {
                    z = false;
                }
            }
        }
        return z;
    }

    public final boolean LJ(ComposerBeauty composerBeauty) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        boolean zIsCollectionType = composerBeauty.isCollectionType();
        if (zIsCollectionType) {
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null) {
                Iterator<T> it = childList.iterator();
                while (it.hasNext()) {
                    LJFF(this, booleanRef, (ComposerBeauty) it.next());
                }
            }
        } else if (!zIsCollectionType) {
            LJFF(this, booleanRef, composerBeauty);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return booleanRef.element;
    }

    public static final void LIZJ(List<ComposerBeauty> list, Ref.BooleanRef booleanRef) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((ComposerBeauty) next).getExtra().getDefault()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ComposerBeauty composerBeauty = (ComposerBeauty) next;
        if (composerBeauty != null) {
            if (!composerBeauty.getSelected()) {
                booleanRef.element = false;
            }
        } else {
            ComposerBeauty composerBeauty2 = (ComposerBeauty) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (composerBeauty2 == null || composerBeauty2.getSelected()) {
                return;
            }
            booleanRef.element = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJIJI(ComposerBeauty composerBeauty, Function1<? super ComposerBeauty, Unit> function1) {
        if (composerBeauty.isCollectionType()) {
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null) {
                Iterator<T> it = childList.iterator();
                while (it.hasNext()) {
                    function1.invoke(it.next());
                }
                return;
            }
            return;
        }
        function1.invoke(composerBeauty);
    }

    public static final void LJJ(ComposerBeauty composerBeauty, C1393250mFc c1393250mFc) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                c1393250mFc.LIZ.LJII(composerBeauty, itemsBean.getTag(), c1393250mFc.LJI(Integer.valueOf(itemsBean.getValue())).floatValue());
            }
        }
    }

    public static final void LJJI(ComposerBeauty composerBeauty, C1393250mFc c1393250mFc) {
        boolean zIsCollectionType = composerBeauty.isCollectionType();
        if (zIsCollectionType) {
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null) {
                Iterator<T> it = childList.iterator();
                while (it.hasNext()) {
                    LJJ((ComposerBeauty) it.next(), c1393250mFc);
                }
                return;
            }
            return;
        }
        if (!zIsCollectionType) {
            LJJ(composerBeauty, c1393250mFc);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void LIZIZ(List<ComposerBeauty> list, Ref.BooleanRef booleanRef) {
        ComposerBeauty composerBeauty;
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ComposerBeauty composerBeauty2 = (ComposerBeauty) obj;
            if (composerBeauty2.isCollectionType() && composerBeauty2.getEnable()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ComposerBeauty composerBeauty3 = (ComposerBeauty) it.next();
            List<ComposerBeauty> childList = composerBeauty3.getChildList();
            if (childList != null) {
                Iterator<T> it2 = childList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((ComposerBeauty) next).getExtra().getDefault()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ComposerBeauty composerBeauty4 = (ComposerBeauty) next;
                if (composerBeauty4 != null) {
                    if (!composerBeauty4.getSelected()) {
                        booleanRef.element = false;
                    }
                }
            }
            List<ComposerBeauty> childList2 = composerBeauty3.getChildList();
            if (childList2 != null && (composerBeauty = (ComposerBeauty) CollectionsKt___CollectionsKt.firstOrNull((List) childList2)) != null && !composerBeauty.getSelected()) {
                booleanRef.element = false;
            }
        }
    }

    public static final void LJIILL(ComposerBeauty composerBeauty, C1393250mFc c1393250mFc) {
        C1369810ldo c1369810ldoLJIIJ;
        Object next;
        boolean zIsCollectionType = composerBeauty.isCollectionType();
        if (zIsCollectionType) {
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null) {
                Iterator<T> it = childList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ComposerBeauty) next).getSelected()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ComposerBeauty composerBeauty2 = (ComposerBeauty) next;
                if (composerBeauty2 != null) {
                    c1393250mFc.LIZ.LJJJJL(composerBeauty2);
                    return;
                }
                return;
            }
            return;
        }
        if (!zIsCollectionType) {
            c1393250mFc.LIZ.LJJJJL(composerBeauty);
            InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) c1393250mFc.LJ.LIZ(InterfaceC1393460mFx.class);
            if (interfaceC1393460mFx == null || (c1369810ldoLJIIJ = interfaceC1393460mFx.LJIIJ()) == null) {
                return;
            }
            c1369810ldoLJIIJ.notifyDataSetChanged();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void LJIJ(ComposerBeauty composerBeauty, C1393250mFc c1393250mFc) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                C1393790mGU c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), itemsBean.getValue(), 0, 0.0f, 1932));
                InterfaceC1393990mGo interfaceC1393990mGo = (InterfaceC1393990mGo) c1393250mFc.LJ.LIZ(InterfaceC1393990mGo.class);
                int iIntValue = c1393250mFc.LJI(Integer.valueOf(c1393790mGULIZIZ.LJFF)).intValue();
                if (interfaceC1393990mGo != null) {
                    interfaceC1393990mGo.LIZJ(iIntValue);
                }
                composerBeauty.setProgressValue(iIntValue);
            }
        }
    }

    public final void LJJII(ComposerBeauty composerBeauty, Float f) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIIIIZZ(composerBeauty, new C1393810mGW(this));
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                if (this.LIZ.LJJII().LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty)) {
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = LJI(Integer.valueOf(itemsBean.getValue())).floatValue();
                    }
                    InterfaceC1393770mGS interfaceC1393770mGS = this.LIZIZ;
                    if (interfaceC1393770mGS != null) {
                        interfaceC1393770mGS.updateComposerNode(composerBeauty.getEffect().getUnzipPath(), itemsBean.getTag(), fFloatValue / 100.0f);
                    }
                }
            }
        }
    }

    public static final void LJIIL(ComposerBeauty composerBeauty, C1393250mFc c1393250mFc) {
        boolean z;
        Object next;
        boolean z2;
        List<ComposerBeauty> childList = composerBeauty.getChildList();
        if (childList != null) {
            Iterator<T> it = childList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ComposerBeauty composerBeauty2 = (ComposerBeauty) next;
                    if (composerBeauty2.getExtra().getDefault() && composerBeauty2.getEnable()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ComposerBeauty composerBeauty3 = (ComposerBeauty) next;
            if (composerBeauty3 != null) {
                List<ComposerBeauty> childList2 = composerBeauty.getChildList();
                if (childList2 != null) {
                    for (ComposerBeauty composerBeauty4 : childList2) {
                        if (Intrinsics.areEqual(composerBeauty3, composerBeauty4) && composerBeauty4.getEnable()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        composerBeauty4.setSelected(z2);
                    }
                }
                if (composerBeauty3.getSelected()) {
                    c1393250mFc.LIZ.LJJIJIL(composerBeauty3);
                    c1393250mFc.LIZ.LJJJJI(composerBeauty3);
                    c1393250mFc.LIZ.LJJJJL(composerBeauty3);
                    c1393250mFc.LJIIIIZZ(composerBeauty3);
                }
                c1393250mFc.LJJII(composerBeauty3, null);
                return;
            }
        }
        List<ComposerBeauty> childList3 = composerBeauty.getChildList();
        if (childList3 != null && (!childList3.isEmpty())) {
            ComposerBeauty composerBeauty5 = childList3.get(0);
            List<ComposerBeauty> childList4 = composerBeauty.getChildList();
            if (childList4 != null) {
                for (ComposerBeauty composerBeauty6 : childList4) {
                    if (Intrinsics.areEqual(composerBeauty5, composerBeauty6) && composerBeauty6.getEnable()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    composerBeauty6.setSelected(z);
                }
            }
            if (composerBeauty5.getSelected()) {
                c1393250mFc.LIZ.LJJIJIL(composerBeauty5);
                c1393250mFc.LIZ.LJJJJI(composerBeauty5);
                c1393250mFc.LIZ.LJJJJL(composerBeauty5);
                c1393250mFc.LJIIIIZZ(composerBeauty5);
            }
            c1393250mFc.LJJII(composerBeauty5, null);
        }
    }

    public static final void LJFF(C1393250mFc c1393250mFc, Ref.BooleanRef booleanRef, ComposerBeauty composerBeauty) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                if (MathKt__MathJVMKt.roundToInt(c1393250mFc.LIZ.LJJJJJ(composerBeauty, itemsBean.getTag(), c1393250mFc.LJI(Integer.valueOf(itemsBean.getValue())).floatValue()) * 100) != c1393250mFc.LJI(Integer.valueOf(itemsBean.getValue() * 100)).intValue()) {
                    booleanRef.element = false;
                }
            }
        }
    }

    public static void LJIIIZ(C1393250mFc c1393250mFc, ComposerBeauty it, List list) {
        String categoryId;
        C1369810ldo c1369810ldoLJIIJ;
        ComposerBeauty composerBeautyLJ;
        c1393250mFc.getClass();
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(list, "list");
        InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) c1393250mFc.LJ.LIZ(InterfaceC1393460mFx.class);
        InterfaceC1393990mGo interfaceC1393990mGo = (InterfaceC1393990mGo) c1393250mFc.LJ.LIZ(InterfaceC1393990mGo.class);
        Iterator it2 = list.iterator();
        while (true) {
            boolean z = false;
            if (!it2.hasNext()) {
                break;
            }
            ComposerBeauty composerBeauty = (ComposerBeauty) it2.next();
            if (Intrinsics.areEqual(it, composerBeauty) && it.getEnable()) {
                z = true;
            }
            composerBeauty.setSelected(z);
        }
        String categoryId2 = it.getCategoryId();
        if (interfaceC1393460mFx != null && (composerBeautyLJ = interfaceC1393460mFx.LJ()) != null) {
            categoryId = composerBeautyLJ.getCategoryId();
        } else {
            categoryId = null;
        }
        if (Intrinsics.areEqual(categoryId2, categoryId)) {
            if (!it.getExtra().isNone() && it.getEnable()) {
                if (interfaceC1393990mGo != null) {
                    interfaceC1393990mGo.LIZIZ(true);
                }
            } else if (interfaceC1393990mGo != null) {
                interfaceC1393990mGo.LIZIZ(false);
            }
            if (interfaceC1393460mFx != null) {
                interfaceC1393460mFx.LJIIJJI(it);
            }
        }
        if (it.getSelected()) {
            c1393250mFc.LIZ.LJJIJ(it);
            c1393250mFc.LIZ.LJIIL(it);
            c1393250mFc.LIZ.LJJJJL(it);
            if (interfaceC1393460mFx != null && (c1369810ldoLJIIJ = interfaceC1393460mFx.LJIIJ()) != null) {
                c1369810ldoLJIIJ.notifyDataSetChanged();
            }
        }
    }

    public C1393250mFc(InterfaceC1393240mFb source, InterfaceC1393770mGS interfaceC1393770mGS, InterfaceC1393520mG3 interfaceC1393520mG3, C1394050mGu beautyBuriedHelper, C1393650mGG apiManager, C1393100mFN c1393100mFN) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(beautyBuriedHelper, "beautyBuriedHelper");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        this.LIZ = source;
        this.LIZIZ = interfaceC1393770mGS;
        this.LIZJ = interfaceC1393520mG3;
        this.LIZLLL = beautyBuriedHelper;
        this.LJ = apiManager;
        this.LJFF = c1393100mFN;
    }
}
