package Y;

import X.C645140PCb;
import androidx.lifecycle.Observer;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public class AObserverS386S0200000_15 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObserverS386S0200000_15 r4, java.lang.Object r5) {
        /*
            java.lang.Object r1 = r4.l0
            X.0Pl9 r1 = (X.C658280Pl9) r1
            com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType r0 = com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType.EAR_BACK_VOLUME
            android.view.View r3 = r1.LIZIZ(r0)
            if (r3 == 0) goto L39
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.ConcertTuningVolumeOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.ConcertTuningVolumeOuterCallback) r0
            X.0PWu r0 = r0.LIZ
            r2 = 0
            if (r0 == 0) goto L3a
            boolean r1 = r0.LJIIJ()
            r0 = 1
            if (r1 != r0) goto L3a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.ConcertTuningVolumeOuterCallback r0 = (com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.ConcertTuningVolumeOuterCallback) r0
            X.0PWu r0 = r0.LIZ
            if (r0 == 0) goto L3a
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L3a
        L36:
            r3.setVisibility(r2)
        L39:
            return
        L3a:
            r2 = 8
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS386S0200000_15.onChanged$0(Y.AObserverS386S0200000_15, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Long] */
    public static final void onChanged$1(AObserverS386S0200000_15 aObserverS386S0200000_15, Object obj) {
        C645140PCb c645140PCb = (C645140PCb) obj;
        if (c645140PCb != null) {
            T t2 = ((Ref.ObjectRef) aObserverS386S0200000_15.l0).element;
            if (t2 == 0 || c645140PCb.LIZIZ != ((Long) t2).longValue()) {
                ((Ref.ObjectRef) aObserverS386S0200000_15.l0).element = Long.valueOf(c645140PCb.LIZIZ);
                ((Observer) aObserverS386S0200000_15.l1).onChanged(c645140PCb);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Integer] */
    public static final void onChanged$2(AObserverS386S0200000_15 aObserverS386S0200000_15, Object obj) {
        C645140PCb c645140PCb = (C645140PCb) obj;
        if (c645140PCb != null) {
            T t2 = ((Ref.ObjectRef) aObserverS386S0200000_15.l0).element;
            if (t2 == 0 || c645140PCb.LIZ != ((Integer) t2).intValue()) {
                ((Ref.ObjectRef) aObserverS386S0200000_15.l0).element = Integer.valueOf(c645140PCb.LIZ);
                ((Observer) aObserverS386S0200000_15.l1).onChanged(c645140PCb);
            }
        }
    }

    public AObserverS386S0200000_15(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
