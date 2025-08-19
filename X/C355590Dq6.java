package X;

import com.bytedance.android.btm.api.model.PageFinder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355590Dq6 implements C0CXD {
    public final C356200Dr5 LIZ;

    public C355590Dq6(C356200Dr5 tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.LIZ = tracker;
    }

    public final void LIZJ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C356200Dr5 c356200Dr5 = this.LIZ;
        c356200Dr5.getClass();
        C355800DqR c355800DqR = c356200Dr5.LIZ;
        c355800DqR.getClass();
        c355800DqR.LIZ(params);
    }

    @Override // X.C0CXD
    public final void LIZ(String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C356200Dr5 c356200Dr5 = this.LIZ;
        c356200Dr5.getClass();
        C355800DqR c355800DqR = c356200Dr5.LIZ;
        c355800DqR.getClass();
        InterfaceC355980Dqj interfaceC355980Dqj = c355800DqR.c;
        interfaceC355980Dqj.getPlatformContainer();
        c355800DqR.nk0(PageFinder.via(interfaceC355980Dqj), eventName, params);
    }

    public final void LIZIZ(String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C356200Dr5 c356200Dr5 = this.LIZ;
        c356200Dr5.getClass();
        C355800DqR c355800DqR = c356200Dr5.LIZ;
        c355800DqR.getClass();
        if (!c355800DqR.d.contains(eventName)) {
            InterfaceC355980Dqj interfaceC355980Dqj = c355800DqR.c;
            interfaceC355980Dqj.getPlatformContainer();
            c355800DqR.nk0(PageFinder.via(interfaceC355980Dqj), eventName, params);
            c355800DqR.d.add(eventName);
        }
    }
}
