package X;

import com.ss.android.ugc.aweme.poi.virgo.TaskStatusAction;
import com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2336701GSb extends AbsSimpleTask {
    public final InterfaceC2336721GSd LIZJ;
    public final int LIZLLL;
    public int LJ;

    public C2336701GSb(InterfaceC2336721GSd iTask, int i) {
        Intrinsics.checkNotNullParameter(iTask, "iTask");
        this.LIZJ = iTask;
        this.LIZLLL = i;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC513320Jxv
    public void LJ(TaskStatusAction action, Map<String, Object> map) {
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        TaskStatusAction taskStatusAction = TaskStatusAction.FINISH;
        if (action == taskStatusAction) {
            return;
        }
        TaskStatusAction taskStatusAction2 = TaskStatusAction.DISPATCH;
        if (action == taskStatusAction2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i2 = this.LIZLLL;
            if (i2 > 0) {
                int i3 = this.LJ;
                if (i3 < i2) {
                    int i4 = i3 + 1;
                    this.LJ = i4;
                    linkedHashMap.put("dispatch_times", Integer.valueOf(i4));
                }
            } else {
                int i5 = this.LJ + 1;
                this.LJ = i5;
                linkedHashMap.put("dispatch_times", Integer.valueOf(i5));
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            map = linkedHashMap;
        }
        super.LJ(action, map);
        if (action == taskStatusAction2 && (i = this.LIZLLL) > 0 && this.LJ == i) {
            super.LJ(taskStatusAction, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("finished_tag", "system_force")));
        }
    }
}
