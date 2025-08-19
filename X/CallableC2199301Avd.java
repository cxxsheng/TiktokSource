package X;

import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import java.util.concurrent.Callable;

/* renamed from: X.1Avd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final /* synthetic */ class CallableC2199301Avd implements Callable {
    public final /* synthetic */ C2199291Avc a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ CallableC2199301Avd(C2199291Avc c2199291Avc, int i, int i2) {
        this.a = c2199291Avc;
        this.b = i;
        this.c = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C2199291Avc c2199291Avc = this.a;
        int i = this.b;
        int i2 = this.c;
        c2199291Avc.getClass();
        return MusicServiceV2Impl.LIZJ().LJJIIJZLJL(i, i2, c2199291Avc.getmUid(), c2199291Avc.getmSecUid());
    }
}
