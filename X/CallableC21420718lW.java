package X;

import com.ss.android.ugc.aweme.familiar.utils.SocialTimeStatisticsUtil;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.18lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class CallableC21420718lW<V> implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;

    public CallableC21420718lW(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        SocialTimeStatisticsUtil.LIZ.LIZIZ(this.b, this.a, this.c);
        return Unit.INSTANCE;
    }
}
