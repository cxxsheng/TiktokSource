package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC335680Cz5 extends BaseMetricsEvent {
    public String a;
    public String b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("ad_extra_data", str, c330210CqG);
        appendParam("scene_id", this.b, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC335680Cz5(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
