package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.TaskState;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.ThreadMode;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskTrigger;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import java.util.List;

/* renamed from: X.0bTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC979120bTf<T> {
    void LIZ(TaskState taskState);

    boolean LIZIZ();

    AtomicTaskTrigger LIZJ();

    boolean LIZLLL();

    boolean LJ(String str, String str2);

    void LJFF(C979040bTX c979040bTX, C979010bTU c979010bTU);

    C979010bTU LJI(C979040bTX c979040bTX);

    List<String> LJII();

    boolean LJIIIIZZ(String str, String str2, boolean z);

    TaskState LJIIIZ();

    void LJIIJ(C979040bTX c979040bTX);

    float LJIIJJI();

    String getId();

    String getUniqueKey();

    float priority();

    String taskType();

    ThreadMode threadMode();

    TriggerType triggerType();
}
