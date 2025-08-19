package X;

import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TXK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXK {
    public static final HashMap<String, List<String>> LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("lv", CollectionsKt__CollectionsJVMKt.listOf("aw7c4z4ej0o3efzd")), TuplesKt.to("retouch", CollectionsKt__CollectionsJVMKt.listOf("awbojmysanphc8b0")), TuplesKt.to("beautyme", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"awli4y4n2of8jsz1", "awcj1duaau9ctcma"})), TuplesKt.to("dreamina", CollectionsKt__CollectionsJVMKt.listOf("awtevpmmurz2w6kh")), TuplesKt.to("live_high_light", CollectionsKt__CollectionsJVMKt.listOf("live_high_light")), TuplesKt.to("xinghui", CollectionsKt__CollectionsJVMKt.listOf("awb0ecn0juojto47")), TuplesKt.to("douyin_interest", CollectionsKt__CollectionsJVMKt.listOf("awsgjqjlogda7")));

    public static String LIZJ(String str, MainBusinessContext mainBusinessContext) {
        ShareContext shareContext;
        String str2;
        if ((str == null || StringsKt__StringsKt.isBlank(str)) && VegaAnchorConfig.LIZ().LIZJ() && mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && (str2 = shareContext.mClientKey) != null && str2.length() != 0) {
            Collection<List<String>> collectionValues = LIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                Intrinsics.checkNotNull(list);
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, list);
            }
            if (arrayList.contains(str2)) {
                return "{}";
            }
            return str;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(CreationData creationData, List packs) {
        MainBusinessContext mainBusinessContext;
        ShareContext shareContext;
        ArrayList<String> arrayList;
        EditShareModel shareModel;
        HashMap<String, String> fileUriAbsolutePathCache;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packs, "packs");
        if (VegaAnchorConfig.LIZ().LJ() && (mainBusinessContext = creationData.getMainBusinessContext()) != null && (shareContext = mainBusinessContext.getShareContext()) != null && (arrayList = shareContext.shareFilePaths) != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = packs.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((PackComposer) it.next()).getClips());
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ClipComposer clipComposer = (ClipComposer) it2.next();
                arrayList3.add(new Pair(clipComposer.getFileUri(), clipComposer.getFileAbsolutePath()));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Pair pair = (Pair) it3.next();
                if (arrayList.contains(pair.getSecond()) && (shareModel = creationData.getShareModel()) != null && (fileUriAbsolutePathCache = shareModel.getFileUriAbsolutePathCache()) != 0) {
                    fileUriAbsolutePathCache.put(pair.getFirst(), pair.getSecond());
                }
            }
        }
    }

    public static void LIZ(boolean z, String str, EditReportModel editReportModel, VegaAnchorDeleteReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (str == null || editReportModel == null) {
            return;
        }
        if ((z && reason == VegaAnchorDeleteReason.OTHER) || !CollectionsKt__CollectionsKt.arrayListOf("aw7c4z4ej0o3efzd", "awbojmysanphc8b0", "awtevpmmurz2w6kh").contains(str)) {
            return;
        }
        if (z) {
            if (reason == VegaAnchorDeleteReason.MORE_TIME) {
                if (editReportModel.getVegaAnchorTrackInfo().get(str) == null) {
                    editReportModel.getVegaAnchorTrackInfo().put(str, reason.name());
                    return;
                }
                return;
            }
            editReportModel.getVegaAnchorTrackInfo().put(str, reason.name());
            return;
        }
        editReportModel.getVegaAnchorTrackInfo().remove(str);
    }
}
