package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0GNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC418710GNe {
    void LIZ(AICreationTaskInfo aICreationTaskInfo, AigcProcessResponse aigcProcessResponse);

    void LIZIZ(String str);

    void LIZJ(String str, boolean z);

    void LIZLLL(AIGCMobParams aIGCMobParams, AICreationTaskInfo aICreationTaskInfo, String str);

    void LJ(AIGCMobParams aIGCMobParams, AigcProcessResponse aigcProcessResponse);

    C0GPW LJFF();

    void LJI(UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, Function1<? super UnifyAIGCEditLoadingRetryState, Unit> function1);

    void LJII(AIGCMobParams aIGCMobParams);

    C418690GNc LJIIIIZZ();

    void LJIIIZ(C416630GFe c416630GFe);

    Object LJIIJ(AigcProcessResponse aigcProcessResponse, AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson, Effect effect, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation);

    void LJIIJJI(AigcProcessResponse aigcProcessResponse);

    void LJIIL(C416630GFe c416630GFe);
}
