package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.container.LuckyBulletView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0g8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158130g8O implements InterfaceC1156090g56 {
    public final /* synthetic */ LuckyBulletView LIZ;
    public final /* synthetic */ Uri LIZIZ;
    public final /* synthetic */ Bundle LIZJ;
    public final /* synthetic */ IBulletLifeCycle LIZLLL;

    public C1158130g8O(LuckyBulletView luckyBulletView, Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        this.LIZ = luckyBulletView;
        this.LIZIZ = uri;
        this.LIZJ = bundle;
        this.LIZLLL = iBulletLifeCycle;
    }

    @Override // X.InterfaceC1156090g56
    public final void onSuccess() {
        String str = this.LIZ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyBulletView: ");
        sb.append(this.LIZ);
        C1160410gC4.LIZJ(str, StringBuilderCache.release(sb));
        LuckyBulletView luckyBulletView = this.LIZ;
        if (luckyBulletView != null) {
            TimonTransmit.android_view_View_post(luckyBulletView, new Runnable() { // from class: X.0g8R
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LuckyBulletView luckyBulletView2 = this.a.LIZ;
                    Context context = luckyBulletView2.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    Uri uriLJJIFFI = LuckyBulletView.LJJIFFI(context, this.a.LIZIZ);
                    C1158130g8O c1158130g8O = this.a;
                    super/*com.bytedance.ies.bullet.ui.common.BulletCardView*/.loadUri(uriLJJIFFI, c1158130g8O.LIZJ, c1158130g8O.LIZLLL);
                }
            });
        }
    }
}
