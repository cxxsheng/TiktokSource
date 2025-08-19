package com.bytedance.android.live.revlink.link.streaminteract.stream;

import X.C07VH;
import X.C0ZSE;
import X.C14P6;
import X.C1627510sLS;
import X.C183P;
import X.C20875816fp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC20873116fO;
import X.InterfaceC20873316fQ;
import Y.AObjectS521S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class StreamManager extends C1627510sLS implements C07VH, InterfaceC20873316fQ {
    public final InterfaceC20873116fO b;
    public final CompositeDisposable c;
    public final Map<String, Object> d;
    public final C20875816fp e;
    public final InterfaceC1162204Zt<Map<String, Object>> f;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(this, 133)).getSecond(), this.c);
        DisposableKt.bind(C0ZSE.LIZ(this.b.Ic1(), new AnonymousClass2(this)), this.c);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.streaminteract.stream.StreamManager$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Map<String, ? extends C14P6>, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, StreamManager.class, "onRenderFramesChange", "onRenderFramesChange(Ljava/util/Map;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends C14P6> map) {
            invoke2((Map<String, C14P6>) map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Map<String, C14P6> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            StreamManager streamManager = (StreamManager) this.receiver;
            streamManager.getClass();
            for (Map.Entry<String, C14P6> entry : p0.entrySet()) {
                final String key = entry.getKey();
                final C14P6 value = entry.getValue();
                LinkedHashMap linkedHashMap = (LinkedHashMap) streamManager.d;
                if (linkedHashMap.get(key) == null) {
                    linkedHashMap.put(key, new Object(key, value) { // from class: X.16fP
                        {
                            Intrinsics.checkNotNullParameter(key, "streamID");
                            Intrinsics.checkNotNullParameter(value, "renderView");
                        }
                    });
                }
            }
            C20875816fp c20875816fp = streamManager.e;
            ((InterfaceC1162304Zu) c20875816fp.b.LIZ(c20875816fp, C20875816fp.c[0])).setValue(streamManager.d);
        }
    }

    public StreamManager(InterfaceC20873116fO rtcManagerDataContext) {
        Intrinsics.checkNotNullParameter(rtcManagerDataContext, "rtcManagerDataContext");
        this.b = rtcManagerDataContext;
        this.c = new CompositeDisposable();
        this.d = new LinkedHashMap();
        C20875816fp c20875816fp = new C20875816fp();
        this.e = c20875816fp;
        this.f = (InterfaceC1162204Zt) c20875816fp.b.LIZ(c20875816fp, C20875816fp.c[0]);
    }
}
