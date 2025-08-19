package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1H2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355471H2g {
    public boolean LIZ;
    public List<ThreadPoolType> LIZIZ;
    public List<String> LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;

    public C2355471H2g() {
        List<ThreadPoolType> listEmptyList = Collections.emptyList();
        C2355461H2f.LIZ(listEmptyList);
        this.LIZIZ = listEmptyList;
        List<String> listEmptyList2 = Collections.emptyList();
        C2355461H2f.LIZ(listEmptyList2);
        this.LIZJ = listEmptyList2;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.LIZLLL = timeUnit.toMillis(5L);
        this.LJ = timeUnit.toMillis(5L);
        this.LJFF = timeUnit.toMillis(15L);
    }
}
