package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautySeekBar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393230mFa {
    public final InterfaceC1393240mFb LIZ;
    public InterfaceC1393770mGS LIZIZ;
    public InterfaceC1393520mG3 LIZJ;
    public final C1393650mGG LIZLLL;
    public final C1394050mGu LJ;

    public final boolean LIZ() {
        InterfaceC1394040mGt interfaceC1394040mGt = (InterfaceC1394040mGt) this.LIZLLL.LIZ(InterfaceC1394040mGt.class);
        if (interfaceC1394040mGt != null) {
            return interfaceC1394040mGt.LIZLLL();
        }
        return false;
    }

    public final boolean LJ() {
        InterfaceC1394040mGt interfaceC1394040mGt = (InterfaceC1394040mGt) this.LIZLLL.LIZ(InterfaceC1394040mGt.class);
        if (interfaceC1394040mGt != null) {
            return interfaceC1394040mGt.LJ();
        }
        return true;
    }

    public final ComposerBeauty LIZIZ() {
        boolean zIsShowAlbum;
        InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) this.LIZLLL.LIZ(InterfaceC1393460mFx.class);
        InterfaceC1393460mFx interfaceC1393460mFx2 = (InterfaceC1393460mFx) this.LIZLLL.LIZ(InterfaceC1393460mFx.class);
        if (interfaceC1393460mFx2 != null) {
            zIsShowAlbum = interfaceC1393460mFx2.isShowAlbum();
        } else {
            zIsShowAlbum = false;
        }
        if (zIsShowAlbum) {
            if (interfaceC1393460mFx == null) {
                return null;
            }
            return interfaceC1393460mFx.LJIILJJIL();
        }
        if (interfaceC1393460mFx == null) {
            return null;
        }
        return interfaceC1393460mFx.LJ();
    }

    public static List LIZJ(ComposerBeauty composerBeauty) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(((ComposerBeautyExtraBeautify.ItemsBean) it.next()).getTag());
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final void LJI(int i, BeautySeekBar beautySeekBar, HashMap map, ComposerBeauty composerBeauty) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                LIZLLL(composerBeauty, (ComposerBeautyExtraBeautify.ItemsBean) it.next(), beautySeekBar, i, composerBeauty);
            }
        }
    }

    public static final void LJFF(int i, C1393230mFa c1393230mFa, int i2, ComposerBeauty composerBeauty) {
        composerBeauty.setProgressValue(i);
        boolean zLJ = c1393230mFa.LIZ.LJJII().LJ(composerBeauty, false);
        boolean zLJI = C1393170mFU.LJI(composerBeauty);
        if (zLJ && zLJI) {
            List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
            if (items != null && !items.isEmpty()) {
                for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                    float fLIZ = C1393780mGT.LIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), 0.0f, i, 0.0f, 1868));
                    InterfaceC1393770mGS interfaceC1393770mGS = c1393230mFa.LIZIZ;
                    if (interfaceC1393770mGS != null) {
                        interfaceC1393770mGS.updateComposerNode(composerBeauty.getEffect().getUnzipPath(), itemsBean.getTag(), fLIZ / 100.0f);
                    }
                }
                return;
            }
            return;
        }
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update composer error, beautyAvailable:");
        sb.append(zLJ);
        sb.append(",canUpdateComposerNode:");
        sb.append(zLJI);
        sb.append(",effectId:");
        sb.append(composerBeauty.getEffect().getEffectId());
        sb.append(",name:");
        sb.append(composerBeauty.getEffect().getName());
        sb.append(",id:");
        sb.append(composerBeauty.getEffect().getId());
        beautyLog.e(StringBuilderCache.release(sb));
    }

    public C1393230mFa(C1394050mGu beautyBuriedHelper, C1393650mGG apiManager, InterfaceC1393240mFb source, InterfaceC1393770mGS interfaceC1393770mGS, InterfaceC1393520mG3 interfaceC1393520mG3) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(beautyBuriedHelper, "beautyBuriedHelper");
        this.LIZ = source;
        this.LIZIZ = interfaceC1393770mGS;
        this.LIZJ = interfaceC1393520mG3;
        this.LIZLLL = apiManager;
        this.LJ = beautyBuriedHelper;
    }

    public final void LIZLLL(ComposerBeauty composerBeauty, ComposerBeautyExtraBeautify.ItemsBean itemsBean, BeautySeekBar beautySeekBar, int i, ComposerBeauty composerBeauty2) {
        LikeSetArrayList<BeautyComposerInfo> likeSetArrayList;
        boolean doubleDirection = itemsBean.getDoubleDirection();
        beautySeekBar.getMaxPercent();
        float fLIZ = C1393780mGT.LIZ(new C1393790mGU(doubleDirection, itemsBean.getMax(), itemsBean.getMin(), 0.0f, i, 0.0f, 1868));
        this.LIZ.LJII(composerBeauty2, itemsBean.getTag(), fLIZ);
        LikeSetArrayList<BeautyComposerInfo> likeSetArrayListLJIIIZ = this.LIZ.LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(composerBeauty.getEffect().getUnzipPath());
        sb.append(':');
        sb.append(itemsBean.getTag());
        sb.append(':');
        float f = fLIZ / 100.0f;
        sb.append(f);
        String strRelease = StringBuilderCache.release(sb);
        String extra = composerBeauty.getEffect().getExtra();
        String str = "";
        if (extra == null) {
            extra = "";
        }
        likeSetArrayListLJIIIZ.add(new BeautyComposerInfo(strRelease, extra, composerBeauty.getEffect().getEffectId()));
        if (C1393170mFU.LJFF(composerBeauty)) {
            this.LIZ.LJJIJIL(composerBeauty2);
            this.LIZ.LJJJJI(composerBeauty2);
        } else {
            this.LIZ.LJJIJ(composerBeauty2);
            this.LIZ.LJIIL(composerBeauty2);
        }
        BeautyCategoryExtra categoryExtra = composerBeauty2.getCategoryExtra();
        if (categoryExtra != null && !Intrinsics.areEqual(categoryExtra.getParentId(), "null") && (likeSetArrayList = this.LIZ.LJIL().get(composerBeauty2.getCategoryExtra().getCategoryId())) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(composerBeauty.getEffect().getUnzipPath());
            sb2.append(':');
            sb2.append(itemsBean.getTag());
            sb2.append(':');
            sb2.append(f);
            String strRelease2 = StringBuilderCache.release(sb2);
            String extra2 = composerBeauty.getEffect().getExtra();
            if (extra2 != null) {
                str = extra2;
            }
            likeSetArrayList.add(new BeautyComposerInfo(strRelease2, str, composerBeauty.getEffect().getEffectId()));
        }
    }
}
