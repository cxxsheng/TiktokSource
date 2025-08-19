package com.bytedance.android.live.room.api.screenrotation.entrance;

import X.C07R0;
import X.C07YO;
import X.C1606520rnb;
import X.InterfaceC1903107Qs;
import X.InterfaceC1903307Qu;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class EntranceChecker {
    public final RoomContext LIZ;
    public final DataCenter LIZIZ;
    public final C1606520rnb<Boolean> LIZJ;
    public final C1606520rnb LIZLLL;
    public final CompositeDisposable LJ;
    public final Lazy LJFF;

    public abstract void LJ();

    public abstract void LJFF();

    public abstract List<InterfaceC1903107Qs> LJI();

    public final List<InterfaceC1903107Qs> LIZJ() {
        return (List) this.LJFF.getValue();
    }

    public final void LIZLLL() {
        DataCenter dataCenter;
        RoomContext roomContext = this.LIZ;
        if (roomContext == null || (dataCenter = this.LIZIZ) == null) {
            return;
        }
        InterfaceC1903307Qu interfaceC1903307QuRotateSession = ((IScreenRotateService) ServiceManager.LJIIJ(IScreenRotateService.class)).rotateSession(dataCenter, roomContext);
        Iterator<T> it = LIZJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1903107Qs) it.next()).LIZ(interfaceC1903307QuRotateSession);
        }
        LJ();
    }

    public final void LJII() {
        this.LJ.clear();
        Iterator<T> it = LIZJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1903107Qs) it.next()).onUnload();
        }
        LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance r5) {
        /*
            r4 = this;
            java.lang.String r0 = "entrance"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r0 = r4.LIZJ()
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            r2 = 1
            if (r0 == 0) goto L7a
            java.lang.Object r3 = r1.next()
            r0 = r3
            X.07Qs r0 = (X.InterfaceC1903107Qs) r0
            boolean r0 = r0.LIZIZ(r5)
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld
        L23:
            X.07Qs r3 = (X.InterfaceC1903107Qs) r3
            if (r3 == 0) goto L6f
            com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder r2 = new com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder
            r2.<init>()
            java.lang.String r0 = "EntranceVisibility"
            r2.LIZLLL(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "entrance UIVisible ["
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "] invisible by judger ["
            r1.append(r0)
            java.lang.String r0 = r3.getTag()
            r1.append(r0)
            r0 = 93
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZJ(r0)
            X.07Qz r0 = r2.LIZIZ()
            X.C07R0.LIZ(r0)
        L5c:
            r2 = 0
        L5d:
            X.0rnb<java.lang.Boolean> r0 = r4.LIZJ
            java.lang.Object r0 = r0.LIZ()
            if (r0 != 0) goto L6e
            X.0rnb<java.lang.Boolean> r1 = r4.LIZJ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.LIZJ(r0)
        L6e:
            return r2
        L6f:
            java.util.List r0 = r4.LIZJ()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5c
            goto L5d
        L7a:
            r3 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker.LIZ(com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance):boolean");
    }

    public final boolean LIZIZ(IRotateEntrance entrance) {
        Object next;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Iterator<T> it = LIZJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!((InterfaceC1903107Qs) next).LIZJ(entrance)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1903107Qs interfaceC1903107Qs = (InterfaceC1903107Qs) next;
        if (interfaceC1903107Qs != null) {
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL("EntranceVisibility");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("entrance [");
            sb.append(entrance);
            sb.append("] nonsupport by judger [");
            sb.append(interfaceC1903107Qs.getTag());
            sb.append(']');
            simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
            C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
            return false;
        }
        if (!LIZJ().isEmpty()) {
            return true;
        }
        return false;
    }

    public EntranceChecker(RoomContext roomContext, DataCenter dataCenter) {
        this.LIZ = roomContext;
        this.LIZIZ = dataCenter;
        C1606520rnb<Boolean> c1606520rnbLIZ = C07YO.LIZ();
        this.LIZJ = c1606520rnbLIZ;
        this.LIZLLL = c1606520rnbLIZ;
        this.LJ = new CompositeDisposable();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 49));
    }
}
