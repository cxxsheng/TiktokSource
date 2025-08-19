package X;

import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271790AeE implements InterfaceC273270Agc {
    public CompositeDisposable a;
    public final C271670Ae2 b;
    public final C1161304Zk c;
    public final C271890AeO d;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC273270Agc
    public final void Y91() {
        C279790Ar8 c279790Ar8;
        int i;
        InterfaceC272740Afl interfaceC272740Afl = this.b.LIZJ;
        if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC272870Afy) && (c279790Ar8 = this.d.LJIILL) != null) {
            InterfaceC272870Afy interfaceC272870Afy = (InterfaceC272870Afy) interfaceC272740Afl;
            if (c279790Ar8.cl1() > 0) {
                i = 1;
            } else {
                i = 0;
            }
            int iLJ = interfaceC272870Afy.LJ() + i;
            interfaceC272870Afy.LJIILLIIL();
            this.b.LJ.setTouchInterceptListener(null);
            this.b.LJ.setIsLandSlideEnable(false);
            this.c.LJIILL = iLJ;
            CompositeDisposable compositeDisposable = this.a;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
                this.a = null;
            }
            this.d.LJIILL = null;
        }
    }

    @Override // X.InterfaceC273270Agc
    public final void z61() {
        String string;
        Bundle enterLiveExtra;
        Bundle enterLiveExtra2;
        InterfaceC272740Afl interfaceC272740Afl = this.b.LIZJ;
        if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC272870Afy)) {
            InterfaceC272870Afy interfaceC272870Afy = (InterfaceC272870Afy) interfaceC272740Afl;
            Bundle bundle = this.c.LJIILJJIL;
            String string2 = "";
            if (bundle == null || (enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) == null) {
                string = "";
            } else {
                string = enterLiveExtra2.getString("enter_from_merge", "");
            }
            Bundle bundle2 = this.c.LJIILJJIL;
            if (bundle2 != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle2)) != null) {
                string2 = enterLiveExtra.getString("enter_method", "");
            }
            if (C279790Ar8.Zk1(string, string2)) {
                Pair<C279790Ar8, Disposable> pairDl1 = C279790Ar8.dl1(interfaceC272870Afy, new InterfaceC279540Aqj() { // from class: X.0Aew
                    @Override // X.InterfaceC279540Aqj
                    public final int getCurrentIndex() {
                        return this.LIZ.b.LJ.getCurrentItem();
                    }

                    @Override // X.InterfaceC279540Aqj
                    public final long LIZIZ() {
                        RoomContext roomContextVo1 = RoomContext.vo1();
                        if (roomContextVo1 != null) {
                            return roomContextVo1.getRoom().getValue().getRoomId();
                        }
                        return -1000L;
                    }
                });
                this.d.LJIILL = pairDl1.getFirst();
                Disposable disposableSubscribe = this.d.LJIILL.fl1().onValueChanged().subscribe(new AConsumerS94S0100000_6(this, 425));
                interfaceC272870Afy.LIZLLL(this.b.LJ.getCurrentItem(), this.d.LJIILL);
                LiveVerticalViewPager viewPager = this.b.LJ;
                C279790Ar8 c279790Ar8 = this.d.LJIILL;
                c279790Ar8.getClass();
                Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                viewPager.setTouchInterceptListener(new C277800Anv(viewPager, c279790Ar8));
                this.b.LJ.setIsLandSlideEnable(true);
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                this.a = compositeDisposable;
                compositeDisposable.add(pairDl1.getSecond());
                this.a.add(disposableSubscribe);
            }
        }
    }

    public C271790AeE(C271670Ae2 c271670Ae2, C271890AeO c271890AeO, C1161304Zk c1161304Zk) {
        this.c = c1161304Zk;
        this.b = c271670Ae2;
        this.d = c271890AeO;
    }
}
