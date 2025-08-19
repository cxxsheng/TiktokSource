package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.homepage.api.data.StateSensitiveLock;
import java.util.concurrent.locks.Lock;

/* renamed from: X.0cYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020510cYQ extends C1020480cYN {
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final Lock LJIJJ;
    public final MutableLiveData<Integer> LJIJJLI;
    public final C0UFE LJIL;

    public C1020510cYQ(String str, String str2, String str3, String str4, String str5, StateSensitiveLock stateSensitiveLock, MutableLiveData mutableLiveData, C0UFE c0ufe) {
        super(0, str3, str5, str, str2);
        this.LJIIZILJ = str;
        this.LJIJ = str2;
        this.LJIJI = str4;
        this.LJIJJ = stateSensitiveLock;
        this.LJIJJLI = mutableLiveData;
        this.LJIL = c0ufe;
    }
}
