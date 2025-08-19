package X;

import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptInfo;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptRespJson;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageSnapshot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQT {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(AIGCUgcFusionToolsPageSnapshot snapshot, CharSequence currentPrompt) {
        String strLIZJ;
        List<AIAutoPromptInfo> aiAutoPromptInfoList;
        List<AigcPromptStruct> ugcTextImpl;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(currentPrompt, "currentPrompt");
        LoraUgcPrompt loraUgcPrompt = snapshot.LJ;
        if (loraUgcPrompt != null && (ugcTextImpl = loraUgcPrompt.getUgcTextImpl()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = ugcTextImpl.iterator();
            while (it.hasNext()) {
                String strM808getContentImpl = ((AigcPromptStruct) it.next()).m808getContentImpl();
                if (strM808getContentImpl != null) {
                    arrayList.add(strM808getContentImpl);
                }
            }
            strLIZJ = C421410GXo.LIZJ(arrayList);
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, currentPrompt.toString())) {
            return true;
        }
        AIAutoPromptRespJson aIAutoPromptRespJson = snapshot.LJI;
        if (aIAutoPromptRespJson != null && (aiAutoPromptInfoList = aIAutoPromptRespJson.getAiAutoPromptInfoList()) != null && (!(aiAutoPromptInfoList instanceof Collection) || !aiAutoPromptInfoList.isEmpty())) {
            Iterator<T> it2 = aiAutoPromptInfoList.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((AIAutoPromptInfo) it2.next()).getPrompt(), currentPrompt.toString())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZIZ(List snapshotRefs, AigcRefImageResource aigcRefImageResource) {
        String uri;
        String uri2;
        String path;
        String path2;
        Intrinsics.checkNotNullParameter(snapshotRefs, "snapshotRefs");
        if (aigcRefImageResource == null) {
            return snapshotRefs.isEmpty();
        }
        if (aigcRefImageResource.getType() == AigcRefImageResource.Type.Local) {
            if ((snapshotRefs instanceof Collection) && snapshotRefs.isEmpty()) {
                return false;
            }
            Iterator it = snapshotRefs.iterator();
            while (it.hasNext()) {
                AigcRefImageResource aigcRefImageResource2 = (AigcRefImageResource) it.next();
                if (aigcRefImageResource2.getType() == aigcRefImageResource.getType()) {
                    AigcLocalRefImageResource localResource = aigcRefImageResource2.getLocalResource();
                    if (localResource != null) {
                        path = localResource.getPath();
                    } else {
                        path = null;
                    }
                    AigcLocalRefImageResource localResource2 = aigcRefImageResource.getLocalResource();
                    if (localResource2 != null) {
                        path2 = localResource2.getPath();
                    } else {
                        path2 = null;
                    }
                    if (Intrinsics.areEqual(path, path2)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if ((snapshotRefs instanceof Collection) && snapshotRefs.isEmpty()) {
            return false;
        }
        Iterator it2 = snapshotRefs.iterator();
        while (it2.hasNext()) {
            AigcRefImageResource aigcRefImageResource3 = (AigcRefImageResource) it2.next();
            if (aigcRefImageResource3.getType() == aigcRefImageResource.getType()) {
                AigcRemoteRefImageResource remoteResource = aigcRefImageResource3.getRemoteResource();
                if (remoteResource != null) {
                    uri = remoteResource.getUri();
                } else {
                    uri = null;
                }
                AigcRemoteRefImageResource remoteResource2 = aigcRefImageResource.getRemoteResource();
                if (remoteResource2 != null) {
                    uri2 = remoteResource2.getUri();
                } else {
                    uri2 = null;
                }
                if (Intrinsics.areEqual(uri, uri2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
