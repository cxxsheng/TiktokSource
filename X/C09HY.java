package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterSkinConfig;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09HY, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09HY<T, B> extends ViewModel implements InterfaceC941460aUv {
    public String a;
    public int b;
    public String c;
    public String d;
    public long e;
    public long f;
    public long g;
    public final MutableLiveData<PageState> h = new MutableLiveData<>();
    public final MutableLiveData<LoadState> i = new MutableLiveData<>();
    public final C09HZ j = new C09HZ(CoroutineExceptionHandler.Key);

    public abstract List<Object> Yk1();

    public String al1() {
        return "";
    }

    public EntTheaterSkinConfig bl1() {
        return null;
    }

    public abstract void cl1(Function0 function0, Function0 function02, boolean z);

    @Override // X.InterfaceC941460aUv
    public final MutableLiveData<PageState> LJIILIIL() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        return Yk1().size();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Zk1() {
        /*
            r4 = this;
            java.util.List r0 = r4.Yk1()
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L9:
            boolean r0 = r3.hasNext()
            r1 = -1
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r3.next()
            boolean r0 = r0 instanceof X.C2383509Fm
            if (r0 == 0) goto L23
            if (r2 != r1) goto L22
        L1a:
            java.util.List r0 = r4.Yk1()
            int r2 = r0.size()
        L22:
            return r2
        L23:
            int r2 = r2 + 1
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09HY.Zk1():int");
    }
}
