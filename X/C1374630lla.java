package X;

import com.bytedance.creativex.litecam.effect.composer.LiteCamComposerInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374630lla extends C1374640llb implements IMomentFilterApplyApi {
    public final Set<String> LIZIZ = new LinkedHashSet();
    public FilterBean LIZJ;

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi
    public final void removeFilter() {
        String name;
        List<LiteCamComposerInfo> listLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFilter,current: ");
        FilterBean filterBean = this.LIZJ;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1771850w6G.LJI("moment_filter", StringBuilderCache.release(sb));
        Iterator<String> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            LIZ().LJIIJ(new String[]{it.next()});
        }
        FilterBean filterBean2 = this.LIZJ;
        if (filterBean2 != null && (listLIZIZ = LIZIZ(filterBean2, 1.0f)) != null) {
            C1764720vul c1764720vul = this.LIZ;
            if (c1764720vul == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liteCam");
                c1764720vul = null;
            }
            ((InterfaceC1374590llW) c1764720vul.LJIIIIZZ.getValue()).removeNodes(listLIZIZ);
        }
        this.LIZIZ.clear();
        this.LIZJ = null;
    }

    public static List LIZIZ(FilterBean filterBean, float f) {
        String strLIZIZ = C1369560ldP.LIZIZ(filterBean, f);
        String extra = filterBean.getExtra();
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        return CollectionsKt__CollectionsJVMKt.listOf(new LiteCamComposerInfo(strLIZIZ, extra, String.valueOf(filterBean.getId())));
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi
    public final void setFilter(FilterBean filterBean, float f) {
        String name;
        List<LiteCamComposerInfo> listEmptyList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFilter  ");
        C1764720vul c1764720vul = null;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(", intensity:");
        sb.append(f);
        C1771850w6G.LJI("moment_filter", StringBuilderCache.release(sb));
        FilterBean filterBean2 = this.LIZJ;
        if (filterBean2 == null || (listEmptyList = LIZIZ(filterBean2, 1.0f)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        removeFilter();
        if (filterBean == null) {
            return;
        }
        List<LiteCamComposerInfo> listLIZIZ = LIZIZ(filterBean, f);
        C1764720vul c1764720vul2 = this.LIZ;
        if (c1764720vul2 != null) {
            c1764720vul = c1764720vul2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
        }
        ((InterfaceC1374590llW) c1764720vul.LJIIIIZZ.getValue()).replaceNodes(listEmptyList, listLIZIZ, LivePhotoEditExperiments.DEFAULT);
        Set<String> set = this.LIZIZ;
        String filterFolder = filterBean.getFilterFolder();
        if (filterFolder == null) {
            filterFolder = "";
        }
        set.add(filterFolder);
        this.LIZJ = filterBean;
    }

    public final void LIZJ(String str, float f, String str2) {
        String[] strArr = {str, str2};
        String[] strArr2 = {"leftSlidePosition", "rightSlidePosition"};
        float[] fArr = {f, f};
        C1764720vul c1764720vul = this.LIZ;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        ((InterfaceC1374590llW) c1764720vul.LJIIIIZZ.getValue()).LJJJIL(strArr, strArr2, fArr);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi
    public final void setLeftRightFilters(FilterBean left, float f, FilterBean right, float f2, float f3) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLeftRightFilters: ");
        sb.append(left.getName());
        sb.append(',');
        sb.append(right.getName());
        sb.append(',');
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(f3);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        CukaieManifest.LIZJ();
        String filterFolder = left.getFilterFolder();
        String str = "";
        if (filterFolder == null) {
            filterFolder = "";
        }
        String filterFolder2 = right.getFilterFolder();
        if (filterFolder2 != null) {
            str = filterFolder2;
        }
        if (filterFolder.length() != 0 && str.length() != 0) {
            float fMax = Math.max(0.0f, Math.min(1.0f, f3));
            if (fMax == 0.0f) {
                LIZJ(filterFolder, 0.0f, str);
                if (this.LIZIZ.contains(filterFolder)) {
                    this.LIZIZ.remove(filterFolder);
                    LIZ().LJIIJ(new String[]{filterFolder});
                    return;
                }
                return;
            }
            if (fMax == 1.0f) {
                LIZJ(filterFolder, 1.0f, str);
                if (!this.LIZIZ.contains(str)) {
                    return;
                }
                this.LIZIZ.remove(str);
                LIZ().LJIIJ(new String[]{str});
                return;
            }
            if (!this.LIZIZ.contains(filterFolder)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("appendComposerNodes left: ");
                sb2.append(left.getName());
                C1771850w6G.LJI("moment_filter", StringBuilderCache.release(sb2));
                this.LIZIZ.add(filterFolder);
                LIZ().LJIJ(new String[]{filterFolder});
                LIZ().LIZIZ(filterFolder, f);
            }
            if (!this.LIZIZ.contains(str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("appendComposerNodes right: ");
                sb3.append(right.getName());
                C1771850w6G.LJI("moment_filter", StringBuilderCache.release(sb3));
                this.LIZIZ.add(str);
                LIZ().LJIJ(new String[]{str});
                LIZ().LIZIZ(str, f2);
            }
            LIZJ(filterFolder, fMax, str);
        }
    }
}
