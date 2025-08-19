package X;

import androidx.lifecycle.ViewModel;

/* renamed from: X.0vFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739260vFh extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public volatile int a;

    public final synchronized void Yk1() {
        if (this.a < 0) {
            this.a = 0;
        }
        this.a++;
    }

    public final synchronized void Zk1() {
        this.a--;
        if (this.a < 0) {
            this.a = 0;
        }
    }
}
