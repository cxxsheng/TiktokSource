package com.bytedance.android.livesdk.chatroom.replay.cache;

import X.AnonymousClass0701;
import X.AnonymousClass0710;
import X.C071T;
import X.C073D;
import X.C07VH;
import X.C1739306km;
import X.C18372071j;
import X.InterfaceC2266921DhP;
import X.InterfaceC2266981DhV;
import Y.AConsumerS91S0100000_3;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class ReplayPlayServiceImp implements InterfaceC2266921DhP, C07VH {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(94));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC2266921DhP
    public final C073D LIZIZ() {
        C071T c071tLIZLLL = C1739306km.LIZLLL();
        if (c071tLIZLLL != null) {
            return c071tLIZLLL.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC2266921DhP
    public final InterfaceC2266981DhV LIZJ() {
        AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) this.a.getValue();
        if (anonymousClass0710 != null) {
            anonymousClass0710.LJIIIIZZ();
            return C18372071j.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC2266921DhP
    public final void LIZ(long j, Bundle bundle) {
        C071T c071tLIZLLL = C1739306km.LIZLLL();
        if (c071tLIZLLL != null) {
            c071tLIZLLL.LIZ(j, bundle);
        }
    }

    @Override // X.InterfaceC2266921DhP
    public final void LIZLLL(long j, long j2, String str, IEnterReplayCallback iEnterReplayCallback) {
        String str2 = str;
        AConsumerS91S0100000_3 aConsumerS91S0100000_3 = new AConsumerS91S0100000_3(iEnterReplayCallback, 144);
        AConsumerS91S0100000_3 aConsumerS91S0100000_32 = new AConsumerS91S0100000_3(iEnterReplayCallback, 143);
        String str3 = "pre_load_video_info";
        if (j2 > 0) {
            ReplayInfoApi replayInfoApi = (ReplayInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayInfoApi.class);
            if (str2 != null) {
                str3 = str2;
            }
            replayInfoApi.getReplayInfoByRoomIdWithMatch(j, j2, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(aConsumerS91S0100000_3, aConsumerS91S0100000_32);
            return;
        }
        ReplayInfoApi replayInfoApi2 = (ReplayInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayInfoApi.class);
        if (str2 == null) {
            str2 = "pre_load_video_info";
        }
        replayInfoApi2.getReplayInfoByRoomId(j, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(aConsumerS91S0100000_3, aConsumerS91S0100000_32);
    }
}
