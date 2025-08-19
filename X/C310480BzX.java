package X;

import Y.AConsumerS94S0100000_6;
import android.os.SystemClock;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310480BzX {
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZ;
    public final C310490BzY LIZIZ;
    public boolean LIZJ;
    public final CompositeDisposable LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;

    public final long LIZIZ() {
        if (this.LJ && this.LJFF && this.LJI > 0) {
            return this.LJII + (SystemClock.elapsedRealtime() - this.LJI);
        }
        return this.LJII;
    }

    public final void LIZJ(EnlargeGuestInfo enlargeGuestInfo) {
        boolean z;
        if (enlargeGuestInfo.getEnlargeGuestType() == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal()) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJFF != z) {
            if (z) {
                LIZ(this.LJ, true);
            } else {
                LIZ(this.LJ, false);
            }
            this.LJFF = z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0BzY, X.0CAI] */
    public C310480BzX(LinkUserInfoCenterV2 userCenter) {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk12;
        Observable<EnlargeGuestInfo> observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.LIZ = userCenter;
        ?? r0 = new C310010Bym<ILinkPlayerInfoBridge>() { // from class: X.0BzY
            @Override // X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                if (list != null) {
                    this.a.LIZLLL(list);
                }
            }
        };
        this.LIZIZ = r0;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZLLL = compositeDisposable;
        userCenter.K(r0);
        CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList = userCenter.e;
        Intrinsics.checkNotNullExpressionValue(copyOnWriteArrayList, "getOnlineUserList(...)");
        LIZLLL(copyOnWriteArrayList);
        C300510BjS.d.getClass();
        C309300Bxd.LIZLLL();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk12 = c300510BjSLIZLLL.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk12.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 122), 56))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        C300510BjS c300510BjSLIZLLL2 = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL2 != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL2.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            LIZJ(value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.List<? extends com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r8) {
        /*
            r7 = this;
            java.lang.String r6 = X.C309430Bxq.LJJJJZI()
            r5 = 1
            r4 = 0
            if (r6 == 0) goto L4d
            int r0 = r6.length()
            if (r0 == 0) goto L4d
            java.util.Iterator r3 = r8.iterator()
        L12:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L31
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L2a
            java.lang.String r2 = r0.getIdString()
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r0 == 0) goto L12
            r2 = r1
        L31:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r2 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r2
            if (r2 == 0) goto L4d
            boolean r1 = r2.isEnlarged()
        L39:
            boolean r0 = r7.LJ
            if (r0 == r1) goto L46
            if (r1 == 0) goto L47
            boolean r0 = r7.LJFF
            r7.LIZ(r5, r0)
        L44:
            r7.LJ = r1
        L46:
            return
        L47:
            boolean r0 = r7.LJFF
            r7.LIZ(r4, r0)
            goto L44
        L4d:
            r1 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C310480BzX.LIZLLL(java.util.List):void");
    }

    public final void LIZ(boolean z, boolean z2) {
        if (z && z2) {
            this.LJI = SystemClock.elapsedRealtime();
        } else {
            if (this.LJI <= 0) {
                return;
            }
            this.LJII += SystemClock.elapsedRealtime() - this.LJI;
            this.LJI = 0L;
        }
    }
}
