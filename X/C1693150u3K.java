package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693150u3K {
    public final ViewStub LIZ;
    public boolean LIZIZ;
    public View LIZJ;

    public C1693150u3K(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.LIZ = viewStub;
    }

    public final <T extends View> T LIZ(int i) {
        if (!this.LIZIZ) {
            this.LIZJ = this.LIZ.inflate();
            this.LIZIZ = true;
        }
        View view = this.LIZJ;
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }
}
