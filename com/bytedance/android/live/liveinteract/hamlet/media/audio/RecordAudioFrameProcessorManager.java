package com.bytedance.android.live.liveinteract.hamlet.media.audio;

import X.AbstractC647820PMj;
import X.C0CBI;
import X.C0P0R;
import X.C0PN5;
import X.C0Q6W;
import X.C645310PCs;
import X.C647830PMk;
import X.C647950PMw;
import X.C648110PNm;
import X.InterfaceC1162204Zt;
import Y.AConsumerS102S0100000_15;
import com.bef.avatarsdk.AvatarManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function3;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS477S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RecordAudioFrameProcessorManager implements C0P0R {
    public final Function0<C0CBI> LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public final C647830PMk LIZJ;

    @Override // X.C0P0R
    public final void LIZ(ByteBuffer byteBuffer) {
    }

    @Override // X.C0P0R
    public final void LIZIZ() {
    }

    @Override // X.C0P0R
    public final void LIZJ(String str, ByteBuffer byteBuffer) {
    }

    @Override // X.C0P0R
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C0P0R
    public final boolean LJFF() {
        return true;
    }

    @Override // X.C0P0R
    public final boolean LJI() {
        return false;
    }

    public final void LJII() {
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ == null) {
            return;
        }
        Observable<Boolean> observableOnValueChanged = c0pn5LIZ.kl1().onValueChanged();
        Observable<Boolean> observableOnValueChanged2 = c0pn5LIZ.jl1().onValueChanged();
        Observable<Boolean> observableOnValueChanged3 = c0pn5LIZ.ll1().onValueChanged();
        final AFLambdaS477S0000000_15 aFLambdaS477S0000000_15 = AFLambdaS477S0000000_15.get$arr$(6);
        RxUtilKt.LIZIZ(Observable.combineLatest(observableOnValueChanged, observableOnValueChanged2, observableOnValueChanged3, new Function3(aFLambdaS477S0000000_15) { // from class: X.0PMx
            public final /* synthetic */ kotlin.jvm.functions.Function3 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS477S0000000_15, "function");
                this.LIZ = aFLambdaS477S0000000_15;
            }

            @Override // io.reactivex.functions.Function3
            public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                return this.LIZ.invoke(obj, obj2, obj3);
            }
        }).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(c0pn5LIZ, this, 34), 80)), this.LIZIZ);
        Observable<Boolean> observableOnValueChanged4 = c0pn5LIZ.ll1().onValueChanged();
        Observable<Boolean> observableOnValueChanged5 = c0pn5LIZ.jl1().onValueChanged();
        Observable<Boolean> observableOnValueChanged6 = c0pn5LIZ.il1().onValueChanged();
        final AFLambdaS477S0000000_15 aFLambdaS477S0000000_152 = AFLambdaS477S0000000_15.get$arr$(7);
        RxUtilKt.LIZIZ(Observable.combineLatest(observableOnValueChanged4, observableOnValueChanged5, observableOnValueChanged6, new Function3(aFLambdaS477S0000000_152) { // from class: X.0PMx
            public final /* synthetic */ kotlin.jvm.functions.Function3 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS477S0000000_152, "function");
                this.LIZ = aFLambdaS477S0000000_152;
            }

            @Override // io.reactivex.functions.Function3
            public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                return this.LIZ.invoke(obj, obj2, obj3);
            }
        }).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 179), 80)), this.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PMj, X.0PMk] */
    public RecordAudioFrameProcessorManager(Function0<? extends C0CBI> function0) {
        this.LIZ = function0;
        ?? r2 = new AbstractC647820PMj<C647950PMw>() { // from class: X.0PMk
            @Override // X.AbstractC647820PMj
            public final C647950PMw LIZIZ(C647950PMw frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                return frame;
            }
        };
        this.LIZJ = r2;
        AbstractC647820PMj abstractC647820PMj = new AbstractC647820PMj<C647950PMw>() { // from class: X.0PMv
            @Override // X.AbstractC647820PMj
            public final C647950PMw LIZIZ(C647950PMw c647950PMw) {
                C647950PMw frame = c647950PMw;
                Intrinsics.checkNotNullParameter(frame, "frame");
                int i = frame.LIZIZ;
                byte[] bArr = new byte[i];
                ByteBuffer byteBuffer = frame.LIZ;
                if (byteBuffer != null) {
                    byteBuffer.get(bArr);
                }
                int i2 = 0;
                if (i != 0) {
                    int i3 = i / 2;
                    ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(new short[i3]);
                    float[] fArr = new float[i3];
                    int i4 = 0;
                    while (i2 < i3) {
                        fArr[i4] = (r5[i2] * 1.0f) / 32767;
                        i2++;
                        i4++;
                    }
                    int i5 = i3 * 4;
                    ByteBuffer byteBufferOrder = ByteBuffer.allocate(i5).order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferOrder.asFloatBuffer().put(fArr);
                    return new C647950PMw(i5, frame.LIZJ, frame.LIZLLL, frame.LJ, byteBufferOrder);
                }
                return frame;
            }
        };
        boolean z = C648110PNm.LIZ;
        if (C0Q6W.LJJJ().LJIIIIZZ()) {
            r2.LIZ = abstractC647820PMj;
            abstractC647820PMj.LIZ = new AbstractC647820PMj<C647950PMw>() { // from class: X.0PMz
                public final C0PN0 LIZIZ = new C0PN0();

                @Override // X.AbstractC647820PMj
                public final void LIZJ() {
                    C0PN0 c0pn0 = this.LIZIZ;
                    synchronized (c0pn0) {
                        c0pn0.LIZ.set(false);
                        AvatarManager avatarManager = AvatarManager.LJ;
                        Intrinsics.checkNotNullExpressionValue(avatarManager, "getInstance(...)");
                        C647790PMg.LIZ.LIZ("lip_sync_uninit", 2, 0, "", null);
                        avatarManager.LJ();
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00bb A[Catch: all -> 0x00fb, TryCatch #4 {, blocks: (B:4:0x000a, B:6:0x0012, B:9:0x0017, B:13:0x001d, B:15:0x0039, B:18:0x0042, B:24:0x005c, B:28:0x0078, B:33:0x008a, B:35:0x0096, B:37:0x00a6, B:39:0x00b4, B:48:0x00c5, B:50:0x00cb, B:52:0x00d6, B:54:0x00dc, B:56:0x00e4, B:42:0x00bb, B:31:0x0082, B:59:0x00ec, B:60:0x00f1, B:62:0x00f3, B:63:0x00f8, B:57:0x00e7, B:19:0x004b, B:21:0x0054, B:23:0x0059, B:25:0x006b, B:27:0x0074, B:30:0x007f), top: B:73:0x000a, inners: #1, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
                @Override // X.AbstractC647820PMj
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C647950PMw LIZIZ(X.C647950PMw r14) {
                    /*
                        Method dump skipped, instructions count: 254
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C647980PMz.LIZIZ(java.lang.Object):java.lang.Object");
                }
            };
        }
    }

    @Override // X.C0P0R
    public final void LJ(int i, int i2, int i3, long j, ByteBuffer byteBuffer) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1162204ZtIl1 = c0pn5LIZ.il1()) != null) {
            zBooleanValue = interfaceC1162204ZtIl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
        if (c0pn5LIZ2 != null && (interfaceC1162204ZtKl1 = c0pn5LIZ2.kl1()) != null) {
            zBooleanValue2 = interfaceC1162204ZtKl1.getValue().booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (zBooleanValue) {
            if (zBooleanValue2) {
                return;
            }
        } else if (!zBooleanValue2) {
            return;
        }
        LIZ(new C647950PMw(i, i2, i3, j, byteBuffer));
    }
}
