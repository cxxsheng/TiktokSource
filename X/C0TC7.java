package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$PublishPageBlockPublishClickTimeSwitch;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TC7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TC7 extends LogicComponent<InterfaceC747030TBy> implements InterfaceC747030TBy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final C0TF3 b;
    public final C0TC7 c;
    public volatile Long d;
    public final C694510R5y<DraftAndPublishApi.EventType> e;
    public final String f;

    @Override // X.InterfaceC747030TBy
    public final void dv() {
        this.d = null;
    }

    @Override // X.InterfaceC747030TBy
    public final Long Q11() {
        return this.d;
    }

    @Override // X.InterfaceC747030TBy
    public final C694510R5y T9() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.InterfaceC747030TBy
    public final boolean isPublishing() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC747030TBy
    public final void CS0() {
        this.d = Long.valueOf(System.currentTimeMillis());
    }

    @Override // X.InterfaceC747030TBy
    public final boolean Wl() {
        Long l = this.d;
        if (l != null) {
            long jLongValue = l.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l2 = (Long) InfiniPublishExpOptExperiments$PublishPageBlockPublishClickTimeSwitch.LIZ.getValue();
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                C0TF3 c0tf3 = this.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isPublishStartTimeValid limit time ");
                sb.append(jLongValue2);
                sb.append("ms");
                c0tf3.LIZJ(StringBuilderCache.release(sb));
                long j = jCurrentTimeMillis - jLongValue;
                if (j <= jLongValue2) {
                    C0TF3 c0tf32 = this.b;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isPublishStartTimeValid false, usedTime=");
                    sb2.append(j);
                    sb2.append("ms");
                    c0tf32.LIZ(StringBuilderCache.release(sb2));
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC747030TBy
    public final void BG0(DraftAndPublishApi.EventType event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.e.LJFF(event);
    }

    public C0TC7(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C0TF3("PublishPageStateComponent");
        this.c = this;
        this.e = new C694510R5y<>();
        this.f = "PublishPageStateComponent";
    }
}
