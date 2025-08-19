package X;

import X.AbstractC978980bTR;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.ThreadMode;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskTrigger;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0bTS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC978990bTS<T extends AbstractC978980bTR<?>> {
    public C0UY5 LIZLLL;
    public AtomicTaskTrigger LJFF;
    public boolean LJI;
    public List<C781440UeJ> LJII;
    public float LJIIIIZZ;
    public String LIZ = "";
    public String LIZIZ = "unknown_task";
    public TriggerType LIZJ = TriggerType.Immediately;
    public List<String> LJ = CollectionsKt__CollectionsKt.emptyList();
    public ThreadMode LJIIIZ = ThreadMode.MAIN;
    public float LJIIJ = Float.MAX_VALUE;

    public abstract T LIZ();

    public C978260bSH LIZJ() {
        return null;
    }

    public abstract AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct atomicTaskStruct);

    public float LIZIZ() {
        return this.LJIIJ;
    }

    public void LJ(float f) {
        this.LJIIJ = f;
    }
}
