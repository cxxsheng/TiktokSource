package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautyExclusiveFlag;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393300mFh extends AbstractC1393380mFp {
    public final C0R23 LJIIIZ;
    public final boolean LJIIJ;

    public final BeautyMetadata LIZLLL() {
        boolean z;
        BeautyMetadata beautyMetadataSd = this.LIZIZ.z5().Sd();
        StringBuilder sb = new StringBuilder();
        List<ComposerBeauty> listLJJJ = this.LIZIZ.z5().LJJJ();
        int size = listLJJJ.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            if (this.LIZIZ.z5().LJ(listLJJJ.get(i).getCategoryId(), this.LJIIJ)) {
                listLJJJ.get(i).setEnable(true);
                if (!listLJJJ.get(i).isCollectionType()) {
                    if (C1393170mFU.LJI(listLJJJ.get(i))) {
                        LIZJ(listLJJJ.get(i));
                    }
                } else if (listLJJJ.get(i).getChildList() != null) {
                    List<ComposerBeauty> childList = listLJJJ.get(i).getChildList();
                    Intrinsics.checkNotNull(childList);
                    if (!childList.isEmpty()) {
                        List<ComposerBeauty> childList2 = listLJJJ.get(i).getChildList();
                        Intrinsics.checkNotNull(childList2);
                        int size2 = childList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            List<ComposerBeauty> childList3 = listLJJJ.get(i).getChildList();
                            Intrinsics.checkNotNull(childList3);
                            ComposerBeauty composerBeauty = childList3.get(i2);
                            composerBeauty.setEnable(true);
                            if (C1393170mFU.LJI(composerBeauty)) {
                                LIZJ(composerBeauty);
                            }
                        }
                        List<ComposerBeauty> childList4 = listLJJJ.get(i).getChildList();
                        Intrinsics.checkNotNull(childList4);
                        Iterator<ComposerBeauty> it = childList4.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next().getEnable()) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        listLJJJ.get(i).setEnable(z);
                    }
                }
                if (!z2) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                } else {
                    z2 = false;
                }
                sb.append(listLJJJ.get(i).getEnable() ? 1 : 0);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        beautyMetadataSd.setBeautyValid(string);
        return beautyMetadataSd;
    }

    @Override // X.AbstractC1393380mFp
    public final void LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C0R23 c0r23 = this.LJIIIZ;
        if (c0r23 == null) {
            return;
        }
        c0r23.y20();
    }

    public final void LIZJ(ComposerBeauty composerBeauty) {
        if (composerBeauty.getExtra().isNone()) {
            int[] iArrCheckComposerNodeExclusion = this.LIZ.checkComposerNodeExclusion(composerBeauty.getEffect().getUnzipPath(), "");
            if (iArrCheckComposerNodeExclusion.length == 2 && iArrCheckComposerNodeExclusion[0] == 0 && iArrCheckComposerNodeExclusion[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                composerBeauty.setEnable(false);
                return;
            }
            return;
        }
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        Intrinsics.checkNotNull(items);
        Iterator<ComposerBeautyExtraBeautify.ItemsBean> it = items.iterator();
        while (it.hasNext()) {
            int[] iArrCheckComposerNodeExclusion2 = this.LIZ.checkComposerNodeExclusion(composerBeauty.getEffect().getUnzipPath(), it.next().getTag());
            if (iArrCheckComposerNodeExclusion2.length == 2 && iArrCheckComposerNodeExclusion2[0] == 0 && iArrCheckComposerNodeExclusion2[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                composerBeauty.setEnable(false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1393300mFh(C705610RfI module, C0R23 c0r23, C1393390mFq beautyManager, InterfaceC690940Qwj beautyApiComponent, InterfaceC699930RQu interfaceC699930RQu, boolean z) {
        super(module, beautyManager, beautyApiComponent, c0r23, interfaceC699930RQu);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(beautyManager, "beautyManager");
        Intrinsics.checkNotNullParameter(beautyApiComponent, "beautyApiComponent");
        this.LJIIIZ = c0r23;
        this.LJIIJ = z;
    }
}
