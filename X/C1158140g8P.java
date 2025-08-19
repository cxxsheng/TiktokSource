package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.container.LuckyBulletView;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0g8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158140g8P implements InterfaceC1156090g56 {
    public final /* synthetic */ LuckyBulletView LIZ;
    public final /* synthetic */ Uri LIZIZ;
    public final /* synthetic */ Bundle LIZJ;
    public final /* synthetic */ BulletContext LIZLLL;
    public final /* synthetic */ ContextProviderFactory LJ;
    public final /* synthetic */ IBulletLifeCycle LJFF;

    public C1158140g8P(LuckyBulletView luckyBulletView, Uri uri, Bundle bundle, BulletContext bulletContext, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        this.LIZ = luckyBulletView;
        this.LIZIZ = uri;
        this.LIZJ = bundle;
        this.LIZLLL = bulletContext;
        this.LJ = contextProviderFactory;
        this.LJFF = iBulletLifeCycle;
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
            TimonTransmit.android_view_View_post(luckyBulletView, new Runnable() { // from class: X.0g8Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C823050WAi.LIZ(this.a.LIZIZ);
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    if (luckyCatConfigManager.isDebug() && Intrinsics.areEqual(this.a.LIZIZ.getQueryParameter("enable_lucky_start_memory_collect"), ProfileManager.VERSION)) {
                        LuckyCatConfigManager.getInstance().startMemoryCollect();
                    }
                    LuckyBulletView luckyBulletView2 = this.a.LIZ;
                    Context context = luckyBulletView2.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    Uri uriLJJIFFI = LuckyBulletView.LJJIFFI(context, this.a.LIZIZ);
                    C1158140g8P c1158140g8P = this.a;
                    super/*com.bytedance.ies.bullet.ui.common.BulletContainerView*/.loadUri(uriLJJIFFI, c1158140g8P.LIZJ, c1158140g8P.LIZLLL, c1158140g8P.LJ, c1158140g8P.LJFF);
                }
            });
        }
    }
}
