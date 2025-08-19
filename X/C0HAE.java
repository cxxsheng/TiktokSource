package X;

import com.ss.android.ugc.aweme.settings.LowMemoryKillConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* renamed from: X.0HAE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HAE {
    public static boolean LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static Disposable LIZLLL;
    public static C441980HEr LJ;
    public static final List<InterfaceC690202fx> LJFF = new ArrayList();
    public static final ActivityStack.OnAppBackGroundListener LJI = new ActivityStack.OnAppBackGroundListener() { // from class: X.0HEq
        public long a;

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            this.a = System.currentTimeMillis();
            if (C0HAE.LIZ) {
                C0HAE.LIZ = false;
                Disposable disposable = C0HAE.LIZLLL;
                C0HAE.LIZLLL = null;
                C0HAE.LJ = null;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            if (this.a != 0) {
                C0HAE.LIZJ += System.currentTimeMillis() - this.a;
            }
            if (!C0HAE.LIZ) {
                C0HAE.LIZ = true;
                C441980HEr c441980HEr = new C441980HEr();
                C0HAE.LJ = c441980HEr;
                Lazy lazy = LowMemoryKillConfig.LIZIZ;
                C0HAE.LIZLLL = Observable.interval(((C442000HEt) lazy.getValue()).LIZLLL() / ((C442000HEt) lazy.getValue()).LIZ(), TimeUnit.SECONDS).subscribe(c441980HEr);
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r17) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HAE.LIZ(android.content.Context):boolean");
    }
}
