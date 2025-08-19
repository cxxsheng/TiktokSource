package X;

import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16yC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20989716yC implements InterfaceC20972916vU {
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public final List<String> LIZJ = new CopyOnWriteArrayList();
    public long LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC20972916vU
    public final void dispose() {
        this.LJ = false;
        ((CopyOnWriteArrayList) this.LIZJ).clear();
        if (!this.LIZIZ.isDisposed()) {
            this.LIZIZ.dispose();
        }
    }

    public C20989716yC() {
        C0QEL.LIZ.getClass();
        this.LIZLLL = ((Number) C0QEL.LIZLLL.getValue(r3, C0QEL.LIZIZ[1])).intValue();
    }

    public final void LIZLLL() {
        Observable<Long> observableTimer = Observable.timer(this.LIZLLL, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LIZIZ.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43(this, 956)));
    }

    @Override // X.InterfaceC20972916vU
    public final void LIZ(boolean z) {
        this.LJ = z;
    }

    public static String LIZJ(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(string, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            String strSubstring = string.substring(0, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011d A[PHI: r10
      0x011d: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:78:0x0114, B:82:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01da  */
    @Override // X.InterfaceC20972916vU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20989716yC.LIZIZ(java.lang.String):void");
    }
}
