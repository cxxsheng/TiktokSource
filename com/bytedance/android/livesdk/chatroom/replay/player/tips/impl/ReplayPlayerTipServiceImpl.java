package com.bytedance.android.livesdk.chatroom.replay.player.tips.impl;

import X.C1665706Xk;
import X.C1666406Xr;
import X.InterfaceC1734406jz;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPlayerTipServiceImpl implements InterfaceC1734406jz {
    public final Lazy mContext$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(144));
    public final String tag;

    @Override // X.InterfaceC1734406jz
    public C1666406Xr provideVSPlayTipsContext() {
        return getMContext();
    }

    private final C1666406Xr getMContext() {
        return (C1666406Xr) this.mContext$delegate.getValue();
    }

    public ReplayPlayerTipServiceImpl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IReplayPlayerTipService[");
        sb.append(hashCode());
        sb.append(']');
        this.tag = StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1734406jz
    public void hidePlayerTip(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start post hide event for ");
        sb.append(key);
        ALogger.d(str, StringBuilderCache.release(sb));
        getMContext().Zk1().LIZ(key);
    }

    @Override // X.InterfaceC1734406jz
    public void showPlayerTipWithCustomView(String key, View view) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        C1665706Xk c1665706Xk = new C1665706Xk(key, view);
        String str = this.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start post show custom tip for ");
        sb.append(key);
        ALogger.d(str, StringBuilderCache.release(sb));
        getMContext().al1().LIZ(c1665706Xk);
    }

    @Override // X.InterfaceC1734406jz
    public void showPlayerTip(String key, CharSequence content, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        C1665706Xk c1665706Xk = new C1665706Xk(key, 0, content, null, z);
        String str = this.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start post show default tip for ");
        sb.append(key);
        ALogger.d(str, StringBuilderCache.release(sb));
        getMContext().al1().LIZ(c1665706Xk);
    }
}
