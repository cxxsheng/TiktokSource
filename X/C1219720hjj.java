package X;

import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;

/* renamed from: X.0hjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219720hjj implements InterfaceC1210720hVD {
    public final C1219700hjh LIZ;
    public C1219730hjk LIZIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hjh, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public C1219720hjj() {
        ?? r1 = new JsEventSubscriber() { // from class: X.0hjh
            /* JADX WARN: Removed duplicated region for block: B:68:0x0167  */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r18) {
                /*
                    Method dump skipped, instructions count: 429
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1219700hjh.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        };
        this.LIZ = r1;
        EventCenter.registerJsEventSubscriber("search_ai_share_ready_to_capture", r1);
    }

    @Override // X.InterfaceC1210720hVD
    public final void release() {
        LIZIZ();
        EventCenter.unregisterJsEventSubscriber("search_ai_share_ready_to_capture", this.LIZ);
    }

    public final void LIZIZ() {
        boolean z = C229000nl.LIZ;
        if (C229000nl.LIZ) {
            C1219730hjk c1219730hjk = this.LIZIZ;
            if (c1219730hjk != null) {
                c1219730hjk.LJIILIIL = true;
                c1219730hjk.LJ();
            }
            this.LIZIZ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    @Override // X.InterfaceC1210720hVD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final android.view.ViewGroup r17, final X.C1219660hjd r18, final X.C1219670hje r19, final kotlin.jvm.functions.Function2 r20, final kotlin.jvm.functions.Function2 r21) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1219720hjj.LIZ(android.view.ViewGroup, X.0hjd, X.0hje, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2):void");
    }
}
