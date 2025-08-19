package com.bytedance.android.live.livelink.multilink.media;

import X.InterfaceC316300CLh;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livelinksdk.Client;
import kotlin.jvm.internal.ALambdaS3S0301100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkMediaManager$mRtcListener$2$1 implements InterfaceC316300CLh {
    public final /* synthetic */ LinkMediaManager a;

    public LinkMediaManager$mRtcListener$2$1(LinkMediaManager linkMediaManager) {
        this.a = linkMediaManager;
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJLJLI(Client client, int i, long j, Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS3S0301100_6(i, j, params, this.a, client, 1));
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJZ(Client client, int i, long j, Exception exc) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS3S0301100_6(i, j, exc, this.a, client, 0));
    }
}
