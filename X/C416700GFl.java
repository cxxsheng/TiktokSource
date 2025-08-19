package X;

import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416700GFl {
    public static final void LIZIZ(C0GNG c0gng, LocalAigcProcessResponse localAigcProcessResponse) {
        if (c0gng == null) {
            return;
        }
        for (Map.Entry<AIGCResourceMapKey, List<LocalAigcResource>> entry : localAigcProcessResponse.getDownloadResourceMap().entrySet()) {
            int i = C416720GFn.LIZ[entry.getKey().ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
                        List<LocalAigcResource> value = entry.getValue();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                        Iterator<T> it = value.iterator();
                        while (it.hasNext()) {
                            String path = ((LocalAigcResource) it.next()).getPath();
                            if (path == null) {
                                path = "";
                            }
                            arrayList.add(path);
                        }
                        for (AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo : c0ghaLIZIZ.LJI(arrayList)) {
                            c0gng.LIZ(1);
                            c0gng.LJI(1);
                            c0gng.LIZLLL(aIGenerationLivePhotoInfo.getImagePath());
                            c0gng.LIZLLL(aIGenerationLivePhotoInfo.getVideoPath());
                        }
                    }
                } else {
                    for (LocalAigcResource localAigcResource : entry.getValue()) {
                        c0gng.LIZ(1);
                        c0gng.LJI(1);
                        c0gng.LIZLLL(localAigcResource.getCoverPath());
                        c0gng.LIZLLL(localAigcResource.getPath());
                    }
                }
            } else {
                for (LocalAigcResource localAigcResource2 : entry.getValue()) {
                    c0gng.LIZ(1);
                    c0gng.LIZLLL(localAigcResource2.getPath());
                }
            }
        }
        List<LocalAigcResource> rawImageList = localAigcProcessResponse.getRawImageList();
        if (rawImageList != null) {
            for (LocalAigcResource localAigcResource3 : rawImageList) {
                c0gng.LIZ(1);
                c0gng.LIZLLL(localAigcResource3.getPath());
            }
        }
    }

    public static final Object LIZ(List list, Map map, String str, int i, Set set, C0GNG c0gng, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2(list, map, str, i, set, c0gng, null), continuation);
    }
}
