package Y;

import X.C21129317fc;
import X.C21129417fd;
import android.content.Context;
import com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl$invoke$1$2;
import com.bytedance.android.live.revenue.platform.container.impl.RpcMethodImpl$invoke$1$3;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AOSubscribeS70S0400000_43 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS70S0400000_43 aOSubscribeS70S0400000_43, ObservableEmitter emitter) {
        CompositeDisposable compositeDisposable = (CompositeDisposable) aOSubscribeS70S0400000_43.l0;
        C21129317fc c21129317fc = (C21129317fc) aOSubscribeS70S0400000_43.l1;
        C21129417fd c21129417fd = (C21129417fd) aOSubscribeS70S0400000_43.l2;
        Context context = (Context) aOSubscribeS70S0400000_43.l3;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.setDisposable(compositeDisposable);
        c21129317fc.LIZ(c21129417fd, compositeDisposable, new AObjectS320S0100000_29(emitter, 14), new RpcMethodImpl$invoke$1$2(emitter), new RpcMethodImpl$invoke$1$3(emitter), context);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$1(Y.AOSubscribeS70S0400000_43 r7, io.reactivex.ObservableEmitter r8) {
        /*
            java.lang.Object r4 = r7.l0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            java.lang.Object r3 = r7.l1
            com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder r3 = (com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder) r3
            java.lang.Object r2 = r7.l2
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r2 = (com.bytedance.android.live.revlink.impl.behavior.PkPanelType) r2
            java.lang.Object r1 = r7.l3
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r1 = (com.bytedance.android.live.revlink.impl.behavior.PkPanelType) r1
            java.lang.String r0 = "emitter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r4.invoke()
            X.17A3 r5 = r3.LIZIZ
            com.bytedance.android.live.revlink.impl.behavior.IvPkId r4 = com.bytedance.android.live.revlink.impl.behavior.IvPkId.BAK
            Y.AObjectS159S0300000_43 r7 = new Y.AObjectS159S0300000_43
            r0 = 8
            r7.<init>(r2, r3, r1, r0)
            Y.AObjectS345S0200000_43 r6 = new Y.AObjectS345S0200000_43
            r0 = 38
            r6.<init>(r2, r3, r0)
            Y.AObjectS520S0100000_42 r1 = new Y.AObjectS520S0100000_42
            r0 = 2
            r1.<init>(r8, r0)
            r5.getClass()
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "ivPkId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.17AA r4 = new X.17AA
            r4.<init>()
            int[] r1 = X.C17A6.LIZ
            int r0 = r2.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L85
            r0 = 2
            if (r1 != r0) goto L81
            X.17A1 r0 = r5.LIZIZ
            r0.getClass()
            boolean r0 = X.C17A1.LJIIIZ()
            if (r0 == 0) goto L81
            com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo r0 = X.C17A1.LIZJ()
            if (r0 == 0) goto L81
            com.bytedance.android.live.api.IImageModel r1 = r0.getPk2LinkImage()
            if (r1 == 0) goto L81
            X.17A2 r0 = r5.LIZ()
            if (r0 == 0) goto L70
            r0.LJIIIZ()
        L70:
            X.17A2 r0 = r5.LIZ()
            if (r0 == 0) goto L81
            X.17AP r1 = r0.LJII(r1, r4)
        L7a:
            if (r1 == 0) goto L81
            io.reactivex.disposables.CompositeDisposable r0 = r3.LJ
            r0.add(r1)
        L81:
            com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder.LIZIZ(r3, r2)
            return
        L85:
            X.17A1 r0 = r5.LIZIZ
            r0.getClass()
            boolean r0 = X.C17A1.LJIIIZ()
            if (r0 == 0) goto L81
            com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo r0 = X.C17A1.LIZJ()
            if (r0 == 0) goto L81
            com.bytedance.android.live.api.IImageModel r1 = r0.getLink2PkImage()
            if (r1 == 0) goto L81
            X.17A2 r0 = r5.LIZ()
            if (r0 == 0) goto La5
            r0.LJIIIZ()
        La5:
            X.17A2 r0 = r5.LIZ()
            if (r0 == 0) goto L81
            X.17AP r1 = r0.LJII(r1, r4)
            goto L7a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS70S0400000_43.subscribe$1(Y.AOSubscribeS70S0400000_43, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS70S0400000_43(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
