package X;

import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkReserveView;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210229178m {
    public final InteractPkReserveView LIZ;
    public Disposable LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public final C17G4 LJ;

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r5 = this;
            io.reactivex.disposables.Disposable r0 = r5.LIZIZ
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            X.16xM r0 = X.InterfaceC20981816wv.LIZ
            X.16wv r4 = X.C20954316sU.LIZ(r0)
            X.17G4 r0 = r5.LJ
            if (r0 == 0) goto L5f
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L5f
            long r2 = r0.getRoomId()
        L23:
            int r1 = r5.LIZJ
            java.lang.String r0 = r5.LIZLLL
            io.reactivex.Observable r1 = r4.LJIL(r1, r2, r0)
            if (r1 == 0) goto L5d
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r4 = r1.compose(r0)
            if (r4 == 0) goto L5d
            Y.AObjectS332S0100000_43 r1 = new Y.AObjectS332S0100000_43
            r0 = 193(0xc1, float:2.7E-43)
            r1.<init>(r5, r0)
            Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
            r0 = 389(0x185, float:5.45E-43)
            r3.<init>(r1, r0)
            Y.AObjectS332S0100000_43 r2 = new Y.AObjectS332S0100000_43
            r0 = 195(0xc3, float:2.73E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 394(0x18a, float:5.52E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
        L5a:
            r5.LIZIZ = r0
            return
        L5d:
            r0 = 0
            goto L5a
        L5f:
            r2 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210229178m.LIZ():void");
    }

    public C210229178m(InteractPkReserveView view) {
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZLLL = "";
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.LJ = roomContext;
    }
}
