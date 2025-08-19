package X;

import com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* renamed from: X.0GFI, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GFI {
    Job LIZ(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, List<LocalAigcResource> list, List<AigcResource> list2, Boolean bool3, Long l, Long l2, SceneParam sceneParam, boolean z, AigcRequestMeta aigcRequestMeta, boolean z2, Function2<? super String, ? super List<AigcResource>, String> function2, C0GF6 c0gf6, List<String> list3, AigcRequestOptions aigcRequestOptions);

    Object LIZIZ(CoroutineScope coroutineScope, C0GFD c0gfd, List<LocalAigcResource> list, AigcRequestOptions aigcRequestOptions, Continuation<? super List<String>> continuation);

    Object LIZJ(List<String> list, AITaskDeleteScene aITaskDeleteScene, Continuation<? super Boolean> continuation);

    List<LocalAigcResource> LIZLLL(List<String> list, List<LocalAigcResource> list2);

    Job LJ(String str, String str2, String str3, Boolean bool, Boolean bool2, AigcProcessResponse aigcProcessResponse, String str4, Boolean bool3, Boolean bool4, Map<String, ? extends Object> map, C0GF6 c0gf6);

    Object LJFF(List list, DraftDeleteFrom draftDeleteFrom);

    List<AigcResource> LJI(List<LocalAigcResource> list);

    Object LJII(CoroutineScope coroutineScope, C0GFD c0gfd, C0GFB c0gfb, Map<String, ? extends List<AigcResource>> map, Continuation<? super Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>> continuation);
}
