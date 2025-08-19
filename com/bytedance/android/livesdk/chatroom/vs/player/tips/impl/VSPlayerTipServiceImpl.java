package com.bytedance.android.livesdk.chatroom.vs.player.tips.impl;

import X.C1665706Xk;
import X.C1666406Xr;
import X.InterfaceC1665506Xi;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSPlayerTipServiceImpl implements InterfaceC1665506Xi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(232));
    public final String LIZIZ;

    @Override // X.InterfaceC1665506Xi
    public final C1666406Xr provideVSPlayTipsContext() {
        return (C1666406Xr) this.LIZ.getValue();
    }

    public VSPlayerTipServiceImpl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IVSPlayerTipService[");
        sb.append(hashCode());
        sb.append(']');
        this.LIZIZ = StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1665506Xi
    public final void hidePlayerTip(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start post hide event for ");
        sb.append(key);
        ALogger.d(str, StringBuilderCache.release(sb));
        ((C1666406Xr) this.LIZ.getValue()).Zk1().LIZ(key);
    }

    @Override // X.InterfaceC1665506Xi
    public final void showPlayerTipWithCustomView(String key, View view) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        C1665706Xk c1665706Xk = new C1665706Xk(key, view);
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start post show custom tip for ");
        sb.append(key);
        ALogger.d(str, StringBuilderCache.release(sb));
        ((C1666406Xr) this.LIZ.getValue()).al1().LIZ(c1665706Xk);
    }

    @Override // X.InterfaceC1665506Xi
    public final void showPlayerTip(String key, CharSequence content, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        C1665706Xk c1665706Xk = new C1665706Xk(key, 0, content, null, z);
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start post show default tip for ");
        sb.append(key);
        ALogger.d(str, StringBuilderCache.release(sb));
        ((C1666406Xr) this.LIZ.getValue()).al1().LIZ(c1665706Xk);
    }
}
