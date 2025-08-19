package X;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0GHA, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GHA {
    void LIZ(Function1<? super AigcProcessResponse, Unit> function1, Function1<? super AigcProcessTaskInfoResponse, Unit> function12);

    void LIZIZ(C0GFD c0gfd, String str, int i, Function1<? super C0GF5, Unit> function1, Function1<? super String, Unit> function12);

    void LIZJ(LifecycleOwner lifecycleOwner, String str, Function1<? super List<C0GF1>, Unit> function1);

    C0GFD LIZLLL(C0GPW c0gpw, String str, String str2, Map<String, Object> map);

    Object LJ(C0GFD c0gfd, AigcProcessRequest aigcProcessRequest, boolean z, boolean z2, Continuation<? super AigcProcessResponse> continuation);

    void LJFF(AICreationEditModel aICreationEditModel, String str, String str2);

    List<AIGenerationLivePhotoInfo> LJI(List<String> list);

    void LJII(String str, Function2<? super AigcProcessResponse, ? super AigcProcessTaskInfoResponse, Boolean> function2);

    void LJIIIIZZ(AigcProcessRequest aigcProcessRequest, C0GFD c0gfd, Function1<? super AigcProcessResponse, Unit> function1, Function1<? super String, Unit> function12);

    void LJIIIZ(C0GFD c0gfd, String str, String str2, String str3, List<String> list, int i, Function0<Unit> function0, Function1<? super String, Unit> function1);

    void LJIIJ(Activity activity, String str, Effect effect, String str2, String str3);

    Object LJIIJJI(C0GFD c0gfd, List list, List list2, String str, Continuation continuation);

    void LJIIL(String str, Effect effect, Integer num, boolean z, boolean z2, String str2, boolean z3, Integer num2);

    Object LJIILIIL(String str, Continuation<? super C084C> continuation);

    void LJIILJJIL(int i, String str, String str2, boolean z, boolean z2);

    Object LJIILL(String str, String str2, String str3, String str4, Boolean bool, LoraUgcPrompt loraUgcPrompt, Boolean bool2, String str5, String str6, Function1 function1, Continuation continuation);

    void LJIILLIIL(C0GFD c0gfd, List<String> list, Function1<? super List<String>, Unit> function1, Function1<? super String, Unit> function12);

    void LJIIZILJ();

    Object getAiPortraitModelList(Continuation<? super AiPortraitModelListResponse> continuation);

    void removeInterceptor(String str);
}
