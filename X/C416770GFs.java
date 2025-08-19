package X;

import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0GFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416770GFs implements C0GK4 {
    public final /* synthetic */ AigcProcessResponseJson LIZ;
    public final /* synthetic */ LocalAigcProcessResponse LIZIZ;

    @Override // X.C0GK4
    public final AiProfileTaskResponse LJII() {
        return null;
    }

    @Override // X.C0GK4
    public final AigcProcessResponse LIZIZ() {
        return this.LIZIZ.getResponse();
    }

    @Override // X.C0GK4
    public final String LIZ() {
        AigcProcessResponse response = this.LIZIZ.getResponse();
        if (response != null) {
            return response.getStatusMsgImpl();
        }
        return null;
    }

    @Override // X.C0GK4
    public final int LIZJ() {
        AigcProcessResponse response = this.LIZIZ.getResponse();
        if (response != null) {
            return response.getStatusCodeImpl();
        }
        return -1;
    }

    @Override // X.C0GK4
    public final String LJI() {
        AigcProcessResponseJson aigcProcessResponseJson = this.LIZ;
        if (aigcProcessResponseJson != null) {
            return aigcProcessResponseJson.getEffectExtra();
        }
        return null;
    }

    @Override // X.C0GK4
    public final AiGenerationTaskMediaEnum mediaType() {
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum = AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
        Iterator<Map.Entry<AIGCResourceMapKey, List<LocalAigcResource>>> it = this.LIZIZ.getDownloadResourceMap().entrySet().iterator();
        while (it.hasNext()) {
            int i = C416760GFr.LIZ[it.next().getKey().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        aiGenerationTaskMediaEnum = AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo;
                    }
                } else {
                    aiGenerationTaskMediaEnum = AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
                }
            } else {
                aiGenerationTaskMediaEnum = AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto;
            }
        }
        return aiGenerationTaskMediaEnum;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    @Override // X.C0GK4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo> LIZLLL() {
        /*
            r4 = this;
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0GDy r0 = r0.LJJJI()
            X.0GHA r3 = r0.LIZIZ()
            com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse r0 = r4.LIZIZ
            java.util.Map r1 = r0.getDownloadResourceMap()
            com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey r0 = com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey.LIVE_PHOTOS
            java.lang.Object r1 = r1.get(r0)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L4d
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L2b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.aigc.LocalAigcResource r0 = (com.ss.android.ugc.aweme.aigc.LocalAigcResource) r0
            java.lang.String r0 = r0.getPath()
            if (r0 != 0) goto L3f
            java.lang.String r0 = ""
        L3f:
            r2.add(r0)
            goto L2b
        L43:
            if (r2 == 0) goto L4d
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L4d
            if (r2 != 0) goto L51
        L4d:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L51:
            java.util.List r0 = r3.LJI(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C416770GFs.LIZLLL():java.util.List");
    }

    @Override // X.C0GK4
    public final List<String> LJ() {
        List<LocalAigcResource> list;
        Map<AIGCResourceMapKey, List<LocalAigcResource>> downloadResourceMap = this.LIZIZ.getDownloadResourceMap();
        if (downloadResourceMap != null && (list = downloadResourceMap.get(AIGCResourceMapKey.WATERMARK_IMAGES)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String path = ((LocalAigcResource) it.next()).getPath();
                if (path == null) {
                    path = "";
                }
                arrayList.add(path);
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    @Override // X.C0GK4
    public final List<String> LJFF() {
        ArrayList arrayList;
        List<LocalAigcResource> list;
        Map<AIGCResourceMapKey, List<LocalAigcResource>> downloadResourceMap = this.LIZIZ.getDownloadResourceMap();
        if (downloadResourceMap != null && (list = downloadResourceMap.get(AIGCResourceMapKey.IMAGES)) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String path = ((LocalAigcResource) it.next()).getPath();
                if (path == null) {
                    path = "";
                }
                arrayList.add(path);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            List<LocalAigcResource> list2 = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.VIDEOS);
            if (list2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    String path2 = ((LocalAigcResource) it2.next()).getPath();
                    if (path2 == null) {
                        path2 = "";
                    }
                    arrayList.add(path2);
                }
                if (arrayList.isEmpty()) {
                }
            }
            return null;
        }
        return arrayList;
    }

    public final List<String> LJIIIZ() {
        List<LocalAigcResource> list = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.VIDEOS);
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String path = ((LocalAigcResource) it.next()).getPath();
                if (path == null) {
                    path = "";
                }
                arrayList.add(path);
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public final List<String> LJIIIIZZ() {
        ArrayList arrayList;
        List<LocalAigcResource> list;
        Map<AIGCResourceMapKey, List<LocalAigcResource>> downloadResourceMap = this.LIZIZ.getDownloadResourceMap();
        if (downloadResourceMap != null && (list = downloadResourceMap.get(AIGCResourceMapKey.COVER_IMAGES)) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String path = ((LocalAigcResource) it.next()).getPath();
                if (path == null) {
                    path = "";
                }
                arrayList.add(path);
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            return arrayList;
        }
        List<LocalAigcResource> list2 = this.LIZIZ.getDownloadResourceMap().get(AIGCResourceMapKey.IMAGES);
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                String path2 = ((LocalAigcResource) it2.next()).getPath();
                if (path2 == null) {
                    path2 = "";
                }
                arrayList2.add(path2);
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        return null;
    }

    public C416770GFs(AigcProcessResponseJson aigcProcessResponseJson, LocalAigcProcessResponse localAigcProcessResponse) {
        this.LIZ = aigcProcessResponseJson;
        this.LIZIZ = localAigcProcessResponse;
    }
}
