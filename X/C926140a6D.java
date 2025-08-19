package X;

import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926140a6D extends C1628370sMq implements C07VH {
    public final C0ZT2 f;
    public final InterfaceC926150a6E g;
    public final VHPreviewContext h;
    public final Map<OnRoomDataSyncListener, OnWRDSDataUpdateListener> i;

    @Override // X.C1628370sMq, X.C07VH
    public final void onStart() {
        IMessageManager iMessageManagerLJIIL;
        InterfaceC920150ZwY interfaceC920150ZwY = this.h.Z;
        if (interfaceC920150ZwY != null && (iMessageManagerLJIIL = interfaceC920150ZwY.LJIIL()) != null) {
            this.a.onNext(C1579790r6U.LIZ(this.g.q80(iMessageManagerLJIIL)));
        }
        this.b.onNext(C1579790r6U.LIZ(new InterfaceC1628430sMw() { // from class: X.0a6C
            @Override // X.InterfaceC1628430sMw
            public final RoomDataSync LIZIZ(C926190a6I type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }

            @Override // X.InterfaceC1628430sMw
            public final void LIZ(IPreviewSyncDataType type, OnRoomDataSyncListener listener) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
                OnWRDSDataUpdateListener onWRDSDataUpdateListener = new OnWRDSDataUpdateListener(listener) { // from class: X.0a6B
                    public OnRoomDataSyncListener a;

                    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
                    public final void LIZLLL(Object obj, String syncKey) {
                        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                    }

                    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
                    public final OnRoomDataSyncListener getDataSyncListener() {
                        return this.a;
                    }

                    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
                    public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
                        this.a = onRoomDataSyncListener;
                    }

                    {
                        this.a = listener;
                    }
                };
                InterfaceC920150ZwY interfaceC920150ZwY2 = this.LIZ.h.Z;
                if (interfaceC920150ZwY2 != null) {
                    interfaceC920150ZwY2.addWRDSListener(type, onWRDSDataUpdateListener, false);
                }
                this.LIZ.i.put(listener, onWRDSDataUpdateListener);
            }

            @Override // X.InterfaceC1628430sMw
            public final void LIZJ(IPreviewSyncDataType type, OnRoomDataSyncListener listener) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
                OnWRDSDataUpdateListener onWRDSDataUpdateListener = (OnWRDSDataUpdateListener) ((LinkedHashMap) this.LIZ.i).get(listener);
                if (onWRDSDataUpdateListener != null) {
                    C926140a6D c926140a6D = this.LIZ;
                    InterfaceC920150ZwY interfaceC920150ZwY2 = c926140a6D.h.Z;
                    if (interfaceC920150ZwY2 != null) {
                        interfaceC920150ZwY2.removeWRDSListener(type, onWRDSDataUpdateListener);
                    }
                    c926140a6D.i.remove(listener);
                }
            }
        }));
    }

    @Override // X.C1628370sMq, X.C07VH
    public final void onStop() {
        BehaviorSubject<AbstractC1443570nYm<InterfaceC1628180sMX>> behaviorSubject = this.a;
        C1443580nYn c1443580nYn = C1443580nYn.LIZ;
        behaviorSubject.onNext(c1443580nYn);
        this.a.onComplete();
        this.b.onNext(c1443580nYn);
        this.b.onComplete();
        this.c.clear();
        this.d.clear();
    }

    public C926140a6D(C0ZT2 dependencyResolver, InterfaceC926150a6E converter) {
        Intrinsics.checkNotNullParameter(dependencyResolver, "dependencyResolver");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.f = dependencyResolver;
        this.g = converter;
        Object objLIZ = dependencyResolver.LIZ(C0ZVJ.LIZ);
        Intrinsics.checkNotNull(objLIZ);
        this.h = (VHPreviewContext) objLIZ;
        this.i = new LinkedHashMap();
    }
}
