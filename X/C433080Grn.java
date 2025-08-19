package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.live.soloktv.api.SoloKtvApi;
import java.util.Arrays;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Grn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433080Grn extends C2244551CmQ<C0G80<Unit>, InterfaceC433090Gro> {
    public KtvMusic a;

    public C433080Grn() {
        bindModel(new C0G80<Unit>() { // from class: X.0G32
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
                    return false;
                }
                C433080Grn c433080Grn = this.a;
                WeakHandler mHandler = this.mHandler;
                Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
                Object obj = params[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                final long jLongValue = ((Long) obj).longValue();
                Object obj2 = params[1];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                final int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = params[2];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
                final long jLongValue2 = ((Long) obj3).longValue();
                c433080Grn.getClass();
                if (!C10W6.LJIIIZ()) {
                    C1008460cEz.LIZIZ().LIZ(mHandler, new Callable() { // from class: X.0ajq
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            SoloKtvApi.LIZ.getClass();
                            return C950520ajX.LIZ().addFavorite(jLongValue, iIntValue, jLongValue2).get();
                        }
                    }, 1);
                }
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        InterfaceC433090Gro interfaceC433090Gro;
        KtvMusic ktvMusic = this.a;
        if (ktvMusic != null && (interfaceC433090Gro = (InterfaceC433090Gro) this.mView) != null) {
            interfaceC433090Gro.Am(ktvMusic);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception e) {
        InterfaceC433090Gro interfaceC433090Gro;
        Intrinsics.checkNotNullParameter(e, "e");
        KtvMusic ktvMusic = this.a;
        if (ktvMusic != null && (interfaceC433090Gro = (InterfaceC433090Gro) this.mView) != null) {
            interfaceC433090Gro.FQ(ktvMusic);
        }
    }
}
