package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.FilterCategoryExtra;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0lc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368750lc6 {
    public static final C1368280lbL LIZ = new C1368280lbL("", "");

    public static final C1368780lc9 LIZIZ(FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        int id = filterBean.getId();
        String resId = filterBean.getResId();
        Intrinsics.checkNotNullExpressionValue(resId, "getResId(...)");
        String extra = filterBean.getExtra();
        String name = filterBean.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String categoryKey = filterBean.getCategoryKey();
        Intrinsics.checkNotNullExpressionValue(categoryKey, "getCategoryKey(...)");
        String enName = filterBean.getEnName();
        ToolsUrlModel resource = filterBean.getResource();
        List<String> tags = filterBean.getTags();
        Intrinsics.checkNotNullExpressionValue(tags, "getTags(...)");
        return new C1368780lc9(id, resId, name, categoryKey, enName, resource, tags, filterBean.getTagUpdateAt(), filterBean.getThumbnailFileUri(), extra);
    }

    public static final void LIZJ(EffectCategoryResponse categoryResponse, FilterBean filterBean) {
        FilterCategoryExtra filterCategoryExtra;
        Intrinsics.checkNotNullParameter(categoryResponse, "categoryResponse");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        try {
            filterCategoryExtra = (FilterCategoryExtra) new Gson().fromJson(categoryResponse.getExtra(), FilterCategoryExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.rep.in.ut.int37", "sycatfilitfilbea1", "java/lang/Exception", ProfileManager.VERSION);
            filterCategoryExtra = new FilterCategoryExtra("0", "");
        }
        filterBean.setCategoryExtra(filterCategoryExtra);
    }

    public static final void LIZLLL(FilterBean filterBean, C1368780lc9 filterMeta) {
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        filterBean.setId(filterMeta.LIZ);
        filterBean.setResId(filterMeta.LIZIZ);
        filterBean.setExtra(filterMeta.LJIIIZ);
        filterBean.setName(filterMeta.LIZJ);
        filterBean.setCategoryKey(filterMeta.LIZLLL);
        filterBean.setEnName(filterMeta.LJ);
        filterBean.setResource(filterMeta.LJFF);
        filterBean.setTags(filterMeta.LJI);
        filterBean.setTagUpdateAt(filterMeta.LJII);
        filterBean.setThumbnailFileUri(filterMeta.LJIIIIZZ);
    }

    public static final C1368230lbG LJ(FilterBean filterBean, FilterState state) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        int id = filterBean.getId();
        String filterFilePath = filterBean.getFilterFilePath();
        Intrinsics.checkNotNullExpressionValue(filterFilePath, "getFilterFilePath(...)");
        String filterFolder = filterBean.getFilterFolder();
        Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
        return new C1368230lbG(id, state, filterFilePath, filterFolder);
    }

    public static final C1368780lc9 LIZ(Effect effect, String categoryName) throws NumberFormatException {
        int i;
        String strSubstring;
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        try {
            i = Integer.parseInt(effect.getEffectId());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.rep.in.ut.int37", "gfilid", "java/lang/Exception", ProfileManager.VERSION);
            i = -1;
        }
        String resourceId = effect.getResourceId();
        String extra = effect.getExtra();
        String name = effect.getName();
        List<String> tags = effect.getTags();
        Object obj = null;
        if (tags != null && !tags.isEmpty()) {
            for (String str2 : tags) {
                if (StringsKt__StringsJVMKt.startsWith$default(str2, "pinyin:", false, 2, null)) {
                    strSubstring = str2.substring(7);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    break;
                }
            }
            strSubstring = null;
        } else {
            strSubstring = null;
        }
        ToolsUrlModel toolsUrlModelLIZ = C1368770lc8.LIZ(C0RV1.LIZ(effect.getFileUrl()));
        List<String> tags2 = effect.getTags();
        if (tags2 == null) {
            tags2 = new ArrayList<>();
        }
        String tagsUpdatedAt = effect.getTagsUpdatedAt();
        try {
            List<String> urlList = effect.getIconUrl().getUrlList();
            if (urlList != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fi.rep.in.ut.int37", "con1eftfil", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return new C1368780lc9(i, resourceId, name, categoryName, strSubstring, toolsUrlModelLIZ, tags2, tagsUpdatedAt, (Uri) obj, extra);
    }
}
