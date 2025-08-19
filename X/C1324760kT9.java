package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0kT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324760kT9 {
    public static final C1324770kTA LJ = new C1324770kTA();
    public static final ConcurrentHashMap<String, C1324760kT9> LJFF = new ConcurrentHashMap<>();
    public final String LIZ;
    public AbstractC1325470kUI<?> LIZIZ;
    public final NextLiveData<Integer> LIZJ;
    public final NextLiveData LIZLLL;

    public C1324760kT9(String str) {
        this.LIZ = str;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        this.LIZJ = nextLiveData;
        this.LIZLLL = nextLiveData;
    }

    public final void LIZ(int i) {
        if (i < 0) {
            return;
        }
        this.LIZJ.setValue(Integer.valueOf(i));
    }
}
