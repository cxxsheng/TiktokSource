package X;

import com.ss.android.ugc.aweme.setting.api.BlackApiManager;
import com.ss.android.ugc.aweme.setting.model.BlackListModel;
import java.util.concurrent.Callable;

/* renamed from: X.1DBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final /* synthetic */ class CallableC2256081DBz implements Callable {
    public final /* synthetic */ BlackListModel a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ CallableC2256081DBz(BlackListModel blackListModel, int i, int i2, int i3) {
        this.a = blackListModel;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return BlackApiManager.LIZ(this.b, this.a.mBlockSource, this.c, this.d);
    }
}
