package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.04Ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1116204Ib extends C1116104Ia {
    public DataCenter LJIIZILJ;
    public Room LJIJ;
    public Boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public Boolean LJJ;
    public final CompositeDisposable LJJI;
    public final C1116604If LJJIFFI;
    public final List<Observer<KVData>> LJJII;

    public C1116204Ib() {
        Boolean bool = Boolean.FALSE;
        this.LJIJI = bool;
        this.LJJ = bool;
        this.LJJI = new CompositeDisposable();
        this.LJJIFFI = new C1116604If(0);
        this.LJJII = new ArrayList();
    }

    public final void LIZLLL() {
        for (Observer<KVData> observer : this.LJJII) {
            DataCenter dataCenter = this.LJIIZILJ;
            if (dataCenter != null) {
                dataCenter.removeObserver(observer);
            }
        }
        ((ArrayList) this.LJJII).clear();
    }

    public final void LJ(String str, Observer<KVData> observer) {
        if (observer != null) {
            ((ArrayList) this.LJJII).add(observer);
        }
        DataCenter dataCenter = this.LJIIZILJ;
        if (dataCenter != null) {
            dataCenter.observeForever(str, observer);
        }
    }
}
