package X;

import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1693620u45 extends C1681230tk6 implements InterfaceC1693990u4g, InterfaceC1694010u4i {

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, JsEventSubscriber> f3651m = new LinkedHashMap();

    public C1693800u4N dl1() {
        return new C1693800u4N(this);
    }

    public C1693680u4B el1() {
        return new C1693680u4B(this);
    }

    public final void fl1() {
        JsEventSubscriber jsEventSubscriberLJJ = C1693260u3V.LIZIZ.LJJ(this);
        if (jsEventSubscriberLJJ != null) {
            this.f3651m.put("gift_pay_status_change", jsEventSubscriberLJJ);
            EventCenter.registerJsEventSubscriber("gift_pay_status_change", jsEventSubscriberLJJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        for (Map.Entry entry : ((LinkedHashMap) this.f3651m).entrySet()) {
            EventCenter.unregisterJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
        }
        super.onCleared();
    }

    @Override // X.InterfaceC1694010u4i
    public final void D21(C1693980u4f result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f.setValue(result);
    }

    @Override // X.InterfaceC1693990u4g
    public final void Vv0(C1693640u47 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.d.setValue(result);
    }

    @Override // X.InterfaceC1693990u4g
    public final void Ws0(C1693640u47 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.b.setValue(result);
    }

    @Override // X.C1681230tk6
    public boolean Zk1(Aweme aweme) {
        if (!C1693090u3E.LJIIJ(aweme) && !C1693080u3D.LJIIIZ(aweme)) {
            return false;
        }
        return true;
    }

    public final void gl1(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1693680u4B c1693680u4BEl1 = el1();
        this.f3651m.put(eventName, c1693680u4BEl1);
        EventCenter.registerJsEventSubscriber(eventName, c1693680u4BEl1);
    }
}
