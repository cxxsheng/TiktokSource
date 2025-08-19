package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import Y.AConsumerS193S0000000_42;
import Y.AFunctionS232S0000000_19;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor;
import com.bytedance.android.livesdk.model.TabRequestOptHelper;
import com.bytedance.common.utility.Lists;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* renamed from: X.1EOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2284731EOe extends C0BJH {
    public final BehaviorSubject<List<C2284211EMe>> d = BehaviorSubject.create();
    public final InterfaceC2284741EOf e;
    public final InterfaceC805830VcY<C2284211EMe> f;

    public final List<C2284211EMe> Zk1() {
        return this.e.LIZJ();
    }

    public final String al1() {
        String str;
        if (this.e.getExtra() != null) {
            str = this.e.getExtra().a;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) && !Lists.isEmpty(this.e.LIZJ()) && this.e.LIZJ().get(0) != null) {
            return this.e.LIZJ().get(0).LJIIIIZZ();
        }
        return str;
    }

    public C2284731EOe(InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC805830VcY<C2284211EMe> interfaceC805830VcY, InterfaceC2284591ENq interfaceC2284591ENq) {
        PublishSubject.create();
        this.e = interfaceC2284741EOf;
        this.f = interfaceC805830VcY;
        Yk1(interfaceC2284591ENq.currentUserStateChange().map(new Function() { // from class: X.0s21
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return ((C1485580oeX) obj).LIZ;
            }
        }).LJIILJJIL(new Predicate() { // from class: X.0s22
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                if (obj != IBaseUser.Status.Login && obj != IBaseUser.Status.Logout) {
                    return false;
                }
                return true;
            }
        }).subscribe(new AConsumerS136S0100000_49(this, 72), new AConsumerS182S0000000_19(4)));
        if (TabRequestOptHelper.canRequestTabForEnterTabPage()) {
            Yk1(interfaceC2284741EOf.LIZIZ(FeedTabMonitor.Action.TRIGGER_ACTION_OPEN_TAB_PAGE).filter(new Predicate() { // from class: X.1EOk
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    return !Lists.isEmpty((List) obj);
                }
            }).map(new AFunctionS232S0000000_19(2)).filter(new Predicate() { // from class: X.1EOg
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    C2284731EOe c2284731EOe = this.a;
                    return !c2284731EOe.f.LIZ((List) obj, c2284731EOe.d.getValue());
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 71), new AConsumerS193S0000000_42(0)));
        }
        TabRequestOptHelper.hasOpenedTabPageForSession = true;
    }
}
