package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0GGF, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GGF {
    void LIZ(AICreationTaskInfo aICreationTaskInfo, int i, String str, boolean z, boolean z2, C0GNG c0gng, C0GF6 c0gf6);

    Unit LIZIZ(List list, Function3 function3, Function1 function1);

    Object LIZJ(AICreationTaskInfo aICreationTaskInfo, String str, Continuation continuation);

    void LIZLLL(AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, AICreationTaskInfo aICreationTaskInfo, boolean z, C0GF6 c0gf6);

    void LJ(String str, String str2, int i, Function2 function2, Function1 function1);
}
