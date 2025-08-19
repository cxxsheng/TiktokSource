package Y;

import X.C1432020nG9;
import X.C1434660nKP;
import X.C1485380oeD;
import com.bytedance.android.livesdk.user.AbsParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class AOSubscribeS197S0300000_30 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$2(AOSubscribeS197S0300000_30 aOSubscribeS197S0300000_30, ObservableEmitter observableEmitter) {
        UserCenter userCenter = (UserCenter) aOSubscribeS197S0300000_30.l0;
        UnFollowParams unFollowParams = (UnFollowParams) aOSubscribeS197S0300000_30.l1;
        userCenter.LIZJ.unFollowWithConfirm(unFollowParams.activity, unFollowParams.followStatus, unFollowParams.LIZ, new C1485380oeD((AbsParams) aOSubscribeS197S0300000_30.l2, unFollowParams, userCenter, observableEmitter));
    }

    public static final void subscribe$0(AOSubscribeS197S0300000_30 aOSubscribeS197S0300000_30, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Iterator it = ((List) aOSubscribeS197S0300000_30.l0).iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            Sticker stickerLIZIZ = C1434660nKP.LIZIZ((Effect) it.next());
            stickerLIZIZ.setStickerPanel(((C1432020nG9) aOSubscribeS197S0300000_30.l1).f);
            List<Sticker> list = ((C1432020nG9) aOSubscribeS197S0300000_30.l1).h;
            Intrinsics.checkNotNull(stickerLIZIZ);
            ((ArrayList) list).add(stickerLIZIZ);
            ((ArrayList) ((C1432020nG9) aOSubscribeS197S0300000_30.l1).i).add(Long.valueOf(stickerLIZIZ.getId()));
            if (((C1432020nG9) aOSubscribeS197S0300000_30.l1).l == stickerLIZIZ.getId()) {
                ((Ref.IntRef) aOSubscribeS197S0300000_30.l2).element = i;
            }
            i = i2;
        }
        emitter.onComplete();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$1(Y.AOSubscribeS197S0300000_30 r10, io.reactivex.ObservableEmitter r11) {
        /*
            java.lang.String r0 = "emitter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Object r0 = r10.l0
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r9 = r0.iterator()
            r4 = 0
        Le:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L94
            int r8 = r4 + 1
            java.lang.Object r0 = r9.next()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            com.bytedance.android.livesdkapi.depend.model.Sticker r7 = X.C1434660nKP.LIZIZ(r0)
            java.lang.Object r0 = r10.l1
            X.0nG9 r0 = (X.C1432020nG9) r0
            java.lang.String r0 = r0.f
            r7.setStickerPanel(r0)
            java.lang.Object r1 = r10.l1
            X.0nG9 r1 = (X.C1432020nG9) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r0 = r1.v
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L61
            java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r0 = r1.v
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        L42:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r0
            java.lang.String r1 = r0.getEffectId()
            java.lang.String r0 = r7.getEffectId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            if (r2 == 0) goto L61
        L5f:
            r4 = r8
            goto Le
        L61:
            java.lang.Object r0 = r10.l1
            X.0nG9 r0 = (X.C1432020nG9) r0
            java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r0 = r0.h
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r7)
            java.lang.Object r0 = r10.l1
            X.0nG9 r0 = (X.C1432020nG9) r0
            java.util.List<java.lang.Long> r2 = r0.i
            long r0 = r7.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r0)
            java.lang.Object r0 = r10.l1
            X.0nG9 r0 = (X.C1432020nG9) r0
            long r5 = r0.l
            long r1 = r7.getId()
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L5f
            java.lang.Object r0 = r10.l2
            kotlin.jvm.internal.Ref$IntRef r0 = (kotlin.jvm.internal.Ref.IntRef) r0
            r0.element = r4
            goto L5f
        L94:
            r11.onComplete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS197S0300000_30.subscribe$1(Y.AOSubscribeS197S0300000_30, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS197S0300000_30(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
