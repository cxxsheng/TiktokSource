package X;

import com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069Y, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069Y implements ILiveWidgetLoadTaskScheduler {
    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onAllWidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onContinueShow() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDestroy() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDirectCompleteShow() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP0WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP1WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP2WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onPartShow() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void setData(DataCenter dataCenter) {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP0WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZ(task, widgetVisibilityControl);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP1WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZ(task, widgetVisibilityControl);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP2WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZ(task, widgetVisibilityControl);
    }

    public static void LIZ(C1GQ6 c1gq6, final IWidgetVisibilityControl iWidgetVisibilityControl) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("direct run task ");
        sb.append(c1gq6.a);
        sb.append(' ');
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        c1gq6.LIZ(new InterfaceC2336181GQb<C1GQ6>() { // from class: X.1GQF
            @Override // X.InterfaceC2336181GQb
            public final void LIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZJ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                iWidgetVisibilityControl.setWidgetInVisible();
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZLLL(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                iWidgetVisibilityControl.setWidgetVisible();
            }
        });
        c1gq6.b.LIZLLL.transition(C1GQA.LIZ, null);
        c1gq6.LIZIZ(true);
    }
}
