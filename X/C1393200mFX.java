package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautySwitchView;
import com.ss.android.ugc.aweme.tools.beauty.views.ComposerBeautyViewImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393200mFX {
    public final InterfaceC1393240mFb LIZ;
    public final ComposerBeautyViewImpl LIZIZ;

    public final void LIZIZ() {
        ComposerBeauty composerBeauty;
        Object next;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        List<BeautyCategory> listLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (((BeautyCategory) obj).getBeautyCategoryExtra().getExclusive()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        boolean z = true;
        while (true) {
            Object obj2 = null;
            if (!it.hasNext()) {
                break;
            }
            BeautyCategory beautyCategory = (BeautyCategory) it.next();
            Iterator<T> it2 = beautyCategory.getBeautyList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((ComposerBeauty) next2).getExtra().getDefault()) {
                    obj2 = next2;
                    break;
                }
            }
            ComposerBeauty composerBeauty2 = (ComposerBeauty) obj2;
            if (composerBeauty2 != null) {
                if (!composerBeauty2.getSelected()) {
                    z = false;
                }
            } else if (!beautyCategory.getBeautyList().get(0).getSelected()) {
                z = false;
            }
        }
        Iterator<T> it3 = this.LIZ.LJJIIJZLJL().iterator();
        while (it3.hasNext()) {
            List<ComposerBeauty> beautyList = ((BeautyCategory) it3.next()).getBeautyList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : beautyList) {
                if (((ComposerBeauty) obj3).isCollectionType()) {
                    arrayList2.add(obj3);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                ComposerBeauty composerBeauty3 = (ComposerBeauty) it4.next();
                List<ComposerBeauty> childList = composerBeauty3.getChildList();
                if (childList != null) {
                    Iterator<T> it5 = childList.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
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
                            z = false;
                        }
                    }
                }
                List<ComposerBeauty> childList2 = composerBeauty3.getChildList();
                if (childList2 != null && (composerBeauty = childList2.get(0)) != null && !composerBeauty.getSelected()) {
                    z = false;
                }
            }
        }
        Iterator<T> it6 = this.LIZ.LJJIIJZLJL().iterator();
        while (it6.hasNext()) {
            for (ComposerBeauty composerBeauty5 : ((BeautyCategory) it6.next()).getBeautyList()) {
                boolean zIsCollectionType = composerBeauty5.isCollectionType();
                if (zIsCollectionType) {
                    List<ComposerBeauty> childList3 = composerBeauty5.getChildList();
                    if (childList3 != null) {
                        Iterator<T> it7 = childList3.iterator();
                        while (it7.hasNext()) {
                            LIZ(this, booleanRef, (ComposerBeauty) it7.next());
                        }
                    }
                } else if (!zIsCollectionType) {
                    LIZ(this, booleanRef, composerBeauty5);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if (z && booleanRef.element) {
            this.LIZIZ.getRlClearContainer().setAlpha(0.5f);
            this.LIZIZ.getRlClearContainer().setClickable(false);
        } else {
            this.LIZIZ.getRlClearContainer().setAlpha(1.0f);
            this.LIZIZ.getRlClearContainer().setClickable(true);
        }
    }

    public final void LIZLLL() {
        ComposerBeauty next;
        Object next2;
        ComposerBeauty next3;
        boolean z;
        Object next4;
        boolean z2;
        Object next5;
        Object next6;
        Iterator<T> it = this.LIZ.LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty : ((BeautyCategory) it.next()).getBeautyList()) {
                boolean zIsCollectionType = composerBeauty.isCollectionType();
                if (zIsCollectionType) {
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null) {
                        Iterator<T> it2 = childList.iterator();
                        while (it2.hasNext()) {
                            LJI(this, (ComposerBeauty) it2.next());
                        }
                    }
                } else if (!zIsCollectionType) {
                    LJI(this, composerBeauty);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        LikeSetArrayList likeSetArrayList = new LikeSetArrayList();
        Iterator<BeautyComposerInfo> it3 = this.LIZ.LJIIIZ().iterator();
        while (it3.hasNext()) {
            likeSetArrayList.add(it3.next());
        }
        Iterator<T> it4 = likeSetArrayList.iterator();
        while (it4.hasNext()) {
            String str = ((BeautyComposerInfo) it4.next()).c;
            Iterator<T> it5 = this.LIZ.LJJIIJZLJL().iterator();
            while (it5.hasNext()) {
                Iterator<T> it6 = ((BeautyCategory) it5.next()).getBeautyList().iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next6 = it6.next();
                        if (Intrinsics.areEqual(((ComposerBeauty) next6).getEffect().getEffectId(), str)) {
                            break;
                        }
                    } else {
                        next6 = null;
                        break;
                    }
                }
                ComposerBeauty composerBeauty2 = (ComposerBeauty) next6;
                if (composerBeauty2 != null) {
                    LJ(this, composerBeauty2);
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
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            BeautyCategory beautyCategory = (BeautyCategory) it7.next();
            Iterator<T> it8 = beautyCategory.getBeautyList().iterator();
            while (true) {
                if (it8.hasNext()) {
                    next5 = it8.next();
                    ComposerBeauty composerBeauty3 = (ComposerBeauty) next5;
                    if (composerBeauty3.getExtra().getDefault() && composerBeauty3.getEnable()) {
                        break;
                    }
                } else {
                    next5 = null;
                    break;
                }
            }
            ComposerBeauty composerBeauty4 = (ComposerBeauty) next5;
            if (composerBeauty4 != null) {
                LJIIIIZZ(composerBeauty4, beautyCategory.getBeautyList());
                this.LIZ.LJIIIIZZ(composerBeauty4, new C1393750mGQ(this));
            } else {
                List<ComposerBeauty> beautyList = beautyCategory.getBeautyList();
                if (beautyList != null && !beautyList.isEmpty()) {
                    LJIIIIZZ(beautyList.get(0), beautyCategory.getBeautyList());
                    this.LIZ.LJIIIIZZ(beautyList.get(0), new C1393750mGQ(this));
                }
            }
        }
        Iterator<T> it9 = this.LIZ.LJJIIJZLJL().iterator();
        while (it9.hasNext()) {
            List<ComposerBeauty> beautyList2 = ((BeautyCategory) it9.next()).getBeautyList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : beautyList2) {
                if (((ComposerBeauty) obj2).isCollectionType()) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it10 = arrayList2.iterator();
            while (it10.hasNext()) {
                ComposerBeauty composerBeauty5 = (ComposerBeauty) it10.next();
                List<ComposerBeauty> childList2 = composerBeauty5.getChildList();
                if (childList2 != null) {
                    Iterator<T> it11 = childList2.iterator();
                    while (true) {
                        if (it11.hasNext()) {
                            next4 = it11.next();
                            ComposerBeauty composerBeauty6 = (ComposerBeauty) next4;
                            if (composerBeauty6.getExtra().getDefault() && composerBeauty6.getEnable()) {
                                break;
                            }
                        } else {
                            next4 = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty7 = (ComposerBeauty) next4;
                    if (composerBeauty7 != null) {
                        List<ComposerBeauty> childList3 = composerBeauty5.getChildList();
                        if (childList3 != null) {
                            for (ComposerBeauty composerBeauty8 : childList3) {
                                if (Intrinsics.areEqual(composerBeauty7, composerBeauty8) && composerBeauty8.getEnable()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                composerBeauty8.setSelected(z2);
                            }
                        }
                        if (composerBeauty7.getSelected()) {
                            this.LIZ.LJJIJIL(composerBeauty7);
                            this.LIZ.LJJJJL(composerBeauty7);
                            this.LIZIZ.setCurSelectAlbumBeauty(composerBeauty7);
                        }
                        LJ(this, composerBeauty7);
                    }
                }
                List<ComposerBeauty> childList4 = composerBeauty5.getChildList();
                if (childList4 != null && (!childList4.isEmpty())) {
                    ComposerBeauty composerBeauty9 = childList4.get(0);
                    List<ComposerBeauty> childList5 = composerBeauty5.getChildList();
                    if (childList5 != null) {
                        for (ComposerBeauty composerBeauty10 : childList5) {
                            if (Intrinsics.areEqual(composerBeauty9, composerBeauty10) && composerBeauty10.getEnable()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            composerBeauty10.setSelected(z);
                        }
                    }
                    if (composerBeauty9.getSelected()) {
                        this.LIZ.LJJIJIL(composerBeauty9);
                        this.LIZ.LJJJJL(composerBeauty9);
                        this.LIZIZ.setCurSelectAlbumBeauty(composerBeauty9);
                    }
                    LJ(this, composerBeauty9);
                }
            }
        }
        ComposerBeautyViewImpl composerBeautyViewImpl = this.LIZIZ;
        boolean z3 = composerBeautyViewImpl.E;
        if (z3) {
            Iterator<ComposerBeauty> it12 = composerBeautyViewImpl.getAlbumAdapter().d.iterator();
            while (true) {
                if (it12.hasNext()) {
                    next3 = it12.next();
                    if (Intrinsics.areEqual(next3, this.LIZIZ.getCurSelectAlbumBeauty())) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            ComposerBeauty composerBeauty11 = next3;
            if (composerBeauty11 != null) {
                LJFF(this, composerBeauty11);
            }
        } else if (!z3) {
            Iterator<ComposerBeauty> it13 = composerBeautyViewImpl.getCategoryAdapter().d.iterator();
            while (true) {
                if (it13.hasNext()) {
                    next = it13.next();
                    if (Intrinsics.areEqual(next, this.LIZIZ.getCurSelectBeauty())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ComposerBeauty composerBeauty12 = next;
            if (composerBeauty12 != null) {
                LJFF(this, composerBeauty12);
                int iIndexOf = this.LIZIZ.getCategoryAdapter().d.indexOf(composerBeauty12);
                if (iIndexOf >= 0 && iIndexOf < this.LIZIZ.getCategoryAdapter().d.size()) {
                    this.LIZIZ.getCategoryAdapter().LLLLIL(composerBeauty12);
                }
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Iterator<T> it14 = this.LIZ.LJJIIJZLJL().iterator();
        while (it14.hasNext()) {
            for (ComposerBeauty composerBeauty13 : ((BeautyCategory) it14.next()).getBeautyList()) {
                boolean zIsCollectionType2 = composerBeauty13.isCollectionType();
                if (zIsCollectionType2) {
                    List<ComposerBeauty> childList6 = composerBeauty13.getChildList();
                    if (childList6 != null) {
                        Iterator<T> it15 = childList6.iterator();
                        while (true) {
                            if (it15.hasNext()) {
                                next2 = it15.next();
                                if (((ComposerBeauty) next2).getSelected()) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        ComposerBeauty composerBeauty14 = (ComposerBeauty) next2;
                        if (composerBeauty14 != null) {
                            this.LIZ.LJJJJL(composerBeauty14);
                        }
                    }
                } else if (!zIsCollectionType2) {
                    this.LIZ.LJJJJL(composerBeauty13);
                    this.LIZIZ.getCategoryAdapter().notifyDataSetChanged();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        LIZIZ();
        ComposerBeautyViewImpl composerBeautyViewImpl2 = this.LIZIZ;
        if (composerBeautyViewImpl2.b.LIZIZ) {
            BeautySwitchView beautySwitchView = composerBeautyViewImpl2.w;
            if (!beautySwitchView.h) {
                beautySwitchView.setChecked(true);
            }
        }
    }

    public final void LIZJ(boolean z) {
        Object next;
        Iterator<T> it = this.LIZ.LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty : ((BeautyCategory) it.next()).getBeautyList()) {
                boolean zIsCollectionType = composerBeauty.isCollectionType();
                if (zIsCollectionType) {
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null) {
                        Iterator<T> it2 = childList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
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
                            this.LIZ.LJJJJLI(composerBeauty2, z);
                        }
                    }
                } else if (!zIsCollectionType) {
                    this.LIZ.LJJJJLI(composerBeauty, z);
                    this.LIZIZ.getCategoryAdapter().notifyDataSetChanged();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    public C1393200mFX(InterfaceC1393240mFb source, ComposerBeautyViewImpl beautyViewImpl) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(beautyViewImpl, "beautyViewImpl");
        this.LIZ = source;
        this.LIZIZ = beautyViewImpl;
    }

    public static final void LJI(C1393200mFX c1393200mFX, ComposerBeauty composerBeauty) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                c1393200mFX.LIZ.LJII(composerBeauty, ((ComposerBeautyExtraBeautify.ItemsBean) it.next()).getTag(), r0.getValue());
            }
        }
    }

    public static final void LJ(C1393200mFX c1393200mFX, ComposerBeauty composerBeauty) {
        InterfaceC1393770mGS beautyViewListener;
        c1393200mFX.LIZ.LJIIIIZZ(composerBeauty, new C1393750mGQ(c1393200mFX));
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                if (c1393200mFX.LIZ.LJJII().LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty) && (beautyViewListener = c1393200mFX.LIZIZ.getBeautyViewListener()) != null) {
                    beautyViewListener.updateComposerNode(composerBeauty.getEffect().getUnzipPath(), itemsBean.getTag(), itemsBean.getValue() / 100.0f);
                }
            }
        }
    }

    public static final void LJFF(C1393200mFX c1393200mFX, ComposerBeauty composerBeauty) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                C1393790mGU c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), itemsBean.getValue(), 0, 0.0f, 1932));
                c1393200mFX.LIZIZ.getPbProgressBar().setPercent(c1393790mGULIZIZ.LJFF);
                composerBeauty.setProgressValue(c1393790mGULIZIZ.LJFF);
            }
        }
    }

    public final void LJIIIIZZ(ComposerBeauty composerBeauty, List<ComposerBeauty> list) {
        String categoryId;
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            ComposerBeauty composerBeauty2 = (ComposerBeauty) it.next();
            if (!Intrinsics.areEqual(composerBeauty, composerBeauty2) || !composerBeauty.getEnable()) {
                z = false;
            }
            composerBeauty2.setSelected(z);
        }
        String categoryId2 = composerBeauty.getCategoryId();
        ComposerBeauty curSelectBeauty = this.LIZIZ.getCurSelectBeauty();
        if (curSelectBeauty != null) {
            categoryId = curSelectBeauty.getCategoryId();
        } else {
            categoryId = null;
        }
        if (Intrinsics.areEqual(categoryId2, categoryId)) {
            if (!composerBeauty.getExtra().isNone() && composerBeauty.getEnable()) {
                this.LIZIZ.LIZLLL(true);
            } else {
                this.LIZIZ.LIZLLL(false);
            }
            this.LIZIZ.setCurSelectBeauty(composerBeauty);
        }
        if (composerBeauty.getSelected()) {
            this.LIZ.LJJIJ(composerBeauty);
            this.LIZ.LJJJJL(composerBeauty);
            this.LIZIZ.getCategoryAdapter().notifyDataSetChanged();
        }
    }

    public static final void LJII(C1393200mFX c1393200mFX, ComposerBeauty composerBeauty) {
        InterfaceC1393770mGS beautyViewListener;
        c1393200mFX.LIZ.LJIIIIZZ(composerBeauty, new C1393750mGQ(c1393200mFX));
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                C1393790mGU c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), itemsBean.getValue(), 0, 0.0f, 1932));
                c1393200mFX.LIZIZ.getPbProgressBar().setPercent(c1393790mGULIZIZ.LJFF);
                c1393200mFX.LIZ.LJII(composerBeauty, itemsBean.getTag(), itemsBean.getValue());
                if (c1393200mFX.LIZ.LJJII().LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty) && (beautyViewListener = c1393200mFX.LIZIZ.getBeautyViewListener()) != null) {
                    beautyViewListener.updateComposerNode(composerBeauty.getEffect().getUnzipPath(), itemsBean.getTag(), itemsBean.getValue() / 100.0f);
                }
                composerBeauty.setProgressValue(c1393790mGULIZIZ.LJFF);
            }
        }
    }

    public static final void LIZ(C1393200mFX c1393200mFX, Ref.BooleanRef booleanRef, ComposerBeauty composerBeauty) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                if (MathKt__MathJVMKt.roundToInt(c1393200mFX.LIZ.LJJJJJ(composerBeauty, itemsBean.getTag(), itemsBean.getValue()) * 100) != itemsBean.getValue() * 100) {
                    booleanRef.element = false;
                }
            }
        }
    }
}
