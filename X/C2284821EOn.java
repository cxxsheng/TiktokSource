package X;

import Y.AConsumerS293S0200000_49;
import Y.AFunctionS480S0100000_49;
import Y.AOSubscribeS784S0100000_49;
import android.os.SystemClock;
import com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.1EOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2284821EOn implements InterfaceC2284741EOf {
    public final InterfaceC2284811EOm LIZ;
    public final InterfaceC786400UmJ LIZIZ;
    public final FeedTabMonitor LIZJ = new FeedTabMonitor();

    @Override // X.InterfaceC2284741EOf
    public final List<C2284211EMe> LIZJ() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC2284741EOf
    public final C2284801EOl getExtra() {
        return this.LIZ.getExtra();
    }

    @Override // X.InterfaceC2284741EOf
    public final Observable<List<C2284211EMe>> LJ() {
        FeedTabMonitor feedTabMonitor = this.LIZJ;
        feedTabMonitor.getClass();
        feedTabMonitor.LIZ = SystemClock.uptimeMillis();
        return Observable.concat(Observable.create(new AOSubscribeS784S0100000_49(this, 0)), Observable.create(new AOSubscribeS784S0100000_49(this, 1)));
    }

    @Override // X.InterfaceC2284741EOf
    public final C2284211EMe LIZLLL(long j) {
        return this.LIZ.LIZJ(j);
    }

    @Override // X.InterfaceC2284741EOf
    public final boolean LIZ(long j) {
        C2284211EMe c2284211EMeLIZLLL = LIZLLL(j);
        if (c2284211EMeLIZLLL != null && c2284211EMeLIZLLL.LIZJ() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2284741EOf
    public final Observable<List<C2284211EMe>> LIZIZ(FeedTabMonitor.Action action) {
        FeedTabMonitor feedTabMonitor = this.LIZJ;
        feedTabMonitor.getClass();
        feedTabMonitor.LIZ = SystemClock.uptimeMillis();
        return this.LIZIZ.LIZ().map(new AFunctionS480S0100000_49(this, 3)).doOnNext(new AConsumerS293S0200000_49(this, action, 1)).doOnError(new AConsumerS293S0200000_49(this, action, 2));
    }

    public C2284821EOn(C773160UEl c773160UEl, InterfaceC786400UmJ interfaceC786400UmJ) {
        this.LIZ = c773160UEl;
        this.LIZIZ = interfaceC786400UmJ;
    }
}
