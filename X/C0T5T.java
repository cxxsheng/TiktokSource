package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ToolsVqMobUpdate;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityCompileType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0T5T, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5T {
    public static final void LJ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (ToolsVqMobUpdate.LIZ()) {
            block.invoke();
        }
    }

    public static final String LIZJ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String strSubstring = filePath.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (strSubstring.length() == 0) {
            return filePath;
        }
        return strSubstring;
    }

    public static final boolean LIZLLL(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"*"}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                List listSortedDescending = CollectionsKt___CollectionsKt.sortedDescending(arrayList);
                int iIntValue = ((Number) listSortedDescending.get(1)).intValue();
                int iIntValue2 = ((Number) listSortedDescending.get(0)).intValue();
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"*"}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it2 = listSplit$default2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                }
                List listSortedDescending2 = CollectionsKt___CollectionsKt.sortedDescending(arrayList2);
                int iIntValue3 = ((Number) listSortedDescending2.get(1)).intValue();
                int iIntValue4 = ((Number) listSortedDescending2.get(0)).intValue();
                if (iIntValue < iIntValue3 || iIntValue2 < iIntValue4) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.wat8.VideoQualityReportUtilsKt", "resolutionDowngrade", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static final C746090T8i LIZ(CreationData creationData, boolean z, boolean z2) {
        VideoQualityCompileType compileType;
        boolean z3;
        String strLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (z2) {
            compileType = VideoQualityCompileType.VIDEO;
        } else {
            compileType = VideoQualityCompileType.IMAGE;
        }
        Intrinsics.checkNotNullParameter(compileType, "compileType");
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(creationData);
        boolean zAreEqual = Intrinsics.areEqual(CreationReviewerExtKt.LJJIL(creationData), "live_photo");
        boolean zLLZZZIL = CreationReviewerExtKt.LLZZZIL(creationData);
        if (creationData.getShootModel().getTakeHDPhotoSuccess() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        String strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        SlideGenericTemplateModel slideGenericTemplateModelLJLIIIL = CreationReviewerExtKt.LJLIIIL(creationData);
        if (slideGenericTemplateModelLJLIIIL == null || (strLJJLIIIJLJLI = slideGenericTemplateModelLJLIIIL.getTemplateId()) == null) {
            strLJJLIIIJLJLI = CreationReviewerExtKt.LJJLIIIJLJLI(creationData);
        }
        return new C746090T8i(creationId, strLJJIJLIJ, zAreEqual, zLLZZZIL, z3, z, strLJJIL, strLJJLIIIJLJLI, CreationReviewerExtKt.LJJIJIIJI(creationData), compileType);
    }

    public static C746090T8i LIZIZ(InterfaceC744940T3x provider, VideoQualityCompileType compileType, int i) {
        boolean z;
        String strBo;
        if ((i & 4) != 0) {
            compileType = VideoQualityCompileType.ALL;
        }
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(compileType, "compileType");
        String creationId = provider.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        String contentSource = provider.getContentSource();
        boolean zAreEqual = Intrinsics.areEqual(provider.getContentType(), "live_photo");
        boolean zLJFF = provider.LJFF();
        if (provider.Mr() == 1) {
            z = true;
        } else {
            z = false;
        }
        String contentType = provider.getContentType();
        SlideGenericTemplateModel slideGenericTemplateModelCj = provider.cj();
        if (slideGenericTemplateModelCj == null || (strBo = slideGenericTemplateModelCj.getTemplateId()) == null) {
            strBo = provider.bo();
        }
        return new C746090T8i(creationId, contentSource, zAreEqual, zLJFF, z, false, contentType, strBo, provider.LJIIJJI(), compileType);
    }
}
