package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenPlayerImpl;

/* renamed from: X.0jyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305840jyd extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public InterfaceC1308480k2t a;
    public Aweme b;
    public int c;
    public final MutableLiveData<Aweme> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<Integer> f;
    public String g;

    public C1305840jyd() {
        InterfaceC1308480k2t.G1.getClass();
        this.a = new TeenPlayerImpl();
        this.c = -1;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
    }
}
