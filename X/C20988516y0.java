package X;

import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.16y0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20988516y0 implements InterfaceC20905016kX {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    @Override // X.InterfaceC20905016kX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "reqSrc"
            r11 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            kotlin.properties.ReadOnlyProperty r2 = X.C0Q75.LJ
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C0Q75.LIZ
            r0 = 3
            r0 = r1[r0]
            r1 = 0
            java.lang.Object r0 = r2.getValue(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1b
            return
        L1b:
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r2 = X.C15979067i.LIZ()
            java.lang.Class<X.0ohL> r0 = X.InterfaceC1487320ohL.class
            X.0nwF r0 = X.C1486680ogJ.LIZJ(r2, r0)
            X.0ohL r0 = (X.InterfaceC1487320ohL) r0
            r7 = 0
            if (r0 == 0) goto L96
            X.17G4 r0 = r0.getRoomContext()
            if (r0 == 0) goto L96
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L96
            long r5 = r0.getRoomId()
        L48:
            X.16mz r0 = X.C20936616pd.LIZ()
            if (r0 == 0) goto L92
            androidx.lifecycle.MutableLiveData r0 = r0.Cg()
            if (r0 == 0) goto L92
            java.lang.Object r2 = r0.getValue()
            X.16sl r2 = (X.AbstractC20956016sl) r2
            if (r2 == 0) goto L93
            java.lang.String r1 = r2.LJ
            long r3 = r2.LIZ
        L60:
            X.16di r0 = X.C20936616pd.LIZJ()
            if (r0 == 0) goto L71
            X.16yR r0 = r0.LJLJLJ()
            if (r0 == 0) goto L71
            int r0 = r0.getMixType()
            long r7 = (long) r0
        L71:
            X.16di r0 = X.C20936616pd.LIZJ()
            java.lang.String r9 = ""
            if (r0 == 0) goto L85
            X.16yR r0 = r0.LJLJLJ()
            if (r0 == 0) goto L85
            java.lang.String r10 = r0.getRtcExtInfo()
            if (r10 != 0) goto L89
        L85:
            if (r2 == 0) goto L90
            java.lang.String r10 = r2.LJFF
        L89:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L99
            return
        L90:
            r10 = r9
            goto L89
        L92:
            r2 = r1
        L93:
            r3 = 0
            goto L60
        L96:
            r5 = 0
            goto L48
        L99:
            X.16to r0 = X.InterfaceC20988416xz.LIZ
            X.16xz r2 = X.C20962316tm.LIZ(r0)
            if (r1 == 0) goto La2
            r9 = r1
        La2:
            X.16xo r2 = (X.C20987316xo) r2
            io.reactivex.Observable r1 = r2.LIZIZ(r3, r5, r7, r9, r10, r11)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r4 = r1.compose(r0)
            Y.AObjectS134S0000000_43 r1 = new Y.AObjectS134S0000000_43
            r0 = 86
            r1.<init>(r0)
            Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
            r0 = 346(0x15a, float:4.85E-43)
            r3.<init>(r1, r0)
            Y.AObjectS134S0000000_43 r2 = new Y.AObjectS134S0000000_43
            r0 = 87
            r2.<init>(r0)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 347(0x15b, float:4.86E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r12.LIZ
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20988516y0.LIZ(java.lang.String):void");
    }
}
