package X;

import com.bytedance.ies.popviewmanager.DynamicCondition;
import com.bytedance.ies.popviewmanager.DynamicPopView;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.helper.EmptyTask;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.12a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19820912a4 {
    public final InterfaceC19821612aB LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public Trigger LIZLLL;
    public AbstractC19823412aT LJ;
    public long LJFF;
    public AbstractC856610XcG LJI;
    public boolean LJII;
    public String LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            id = ");
        sb.append(this.LIZIZ);
        sb.append(",\n            priority = ");
        sb.append(this.LIZJ);
        sb.append(",\n            trigger = ");
        sb.append(this.LIZLLL);
        sb.append(",\n            condition = ");
        sb.append(this.LJ);
        sb.append(",\n            mTask = ");
        sb.append(this.LJI);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public C19820912a4(InterfaceC19821612aB registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.LIZ = registry;
        this.LIZIZ = registry.getId();
        this.LIZJ = registry.getPriority();
        this.LIZLLL = registry.getTrigger();
        this.LJ = registry.getCondition();
        this.LJI = EmptyTask.b;
        this.LJIIIIZZ = "";
    }

    public final void LIZ(DynamicPopView dynamicPopView) {
        AbstractC19823412aT condition$popview_release;
        Trigger triggerLJIJJLI;
        if (!this.LJII) {
            Integer priority = dynamicPopView.getPriority();
            if (priority != null) {
                this.LIZJ = priority.intValue();
            }
            String trigger = dynamicPopView.getTrigger();
            if (trigger != null && (triggerLJIJJLI = PopViewManagerDelegate.LJIJJLI(trigger)) != null) {
                this.LIZLLL = triggerLJIJJLI;
            }
            DynamicCondition condition = dynamicPopView.getCondition();
            if (condition != null && (condition$popview_release = condition.toCondition$popview_release()) != null) {
                this.LJ = condition$popview_release;
            }
            this.LJFF = dynamicPopView.getShowTimeout();
            this.LJII = true;
            this.LJIIIIZZ = dynamicPopView.getFeatureId();
        }
    }
}
