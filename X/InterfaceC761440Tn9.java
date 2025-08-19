package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.tools.infini.aiediting.PushStatus;
import kotlin.Pair;

/* renamed from: X.0Tn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC761440Tn9 extends InterfaceC383470Ety {
    void DT(InterfaceC741680SwN interfaceC741680SwN);

    PushStatus Dr0(InterfaceC741680SwN interfaceC741680SwN, InfiniAIEditConflictData infiniAIEditConflictData);

    String Jx(InterfaceC741680SwN interfaceC741680SwN, InfiniAIEditConflictType infiniAIEditConflictType);

    MutableLiveData TO();

    void VU0(boolean z, InterfaceC741680SwN interfaceC741680SwN, InfiniAIEditConflictData infiniAIEditConflictData);

    boolean YH(InterfaceC741680SwN interfaceC741680SwN, InfiniAIEditConflictType infiniAIEditConflictType);

    Pair<Boolean, AIEditConflictExtra> mF0(InterfaceC741680SwN interfaceC741680SwN, InfiniAIEditConflictType infiniAIEditConflictType);
}
