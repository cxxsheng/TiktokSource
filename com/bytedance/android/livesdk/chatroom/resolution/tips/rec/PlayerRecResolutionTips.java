package com.bytedance.android.livesdk.chatroom.resolution.tips.rec;

import X.C06N3;
import X.C0ZXJ;
import X.C1946507d6;
import X.InterfaceC1946407d5;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;

/* loaded from: classes34.dex */
public final class PlayerRecResolutionTips implements C0ZXJ {
    public static final TokenCert LJFF = TokenCert.Companion.with("bpea-audience_stall_monitor_get_network_type");
    public LiveNetworkBroadcastReceiver LIZ;
    public C1946507d6 LIZIZ;
    public InterfaceC1946407d5 LIZJ;
    public Disposable LIZLLL;
    public long LJ;

    @Override // X.C0ZXJ
    public final void onRoomExit(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerRecResolutionTips onRoomExit roomId:");
        sb.append(j);
        ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb));
        if (this.LJ != j) {
            return;
        }
        C1946507d6 c1946507d6 = this.LIZIZ;
        if (c1946507d6 != null) {
            LiveNetworkBroadcastReceiver liveNetworkBroadcastReceiver = this.LIZ;
            if (liveNetworkBroadcastReceiver != null) {
                liveNetworkBroadcastReceiver.unBind();
            }
            LiveNetworkBroadcastReceiver liveNetworkBroadcastReceiver2 = this.LIZ;
            if (liveNetworkBroadcastReceiver2 != null) {
                liveNetworkBroadcastReceiver2.removeChangeListener(c1946507d6);
            }
        }
        InterfaceC1946407d5 interfaceC1946407d5 = this.LIZJ;
        if (interfaceC1946407d5 != null) {
            interfaceC1946407d5.LJZL();
        }
        this.LIZJ = null;
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LIZ(Context context, C06N3 c06n3) {
        InterfaceC1946407d5 interfaceC1946407d5;
        if (c06n3.LIZ == 0 && (interfaceC1946407d5 = this.LIZJ) != null) {
            interfaceC1946407d5.LIZ(context, LJFF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.07d6] */
    @Override // X.C0ZXJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRoomEnter(android.content.Context r8, androidx.lifecycle.LifecycleOwner r9, long r10, com.bytedance.ies.sdk.widgets.DataCenter r12) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.tips.rec.PlayerRecResolutionTips.onRoomEnter(android.content.Context, androidx.lifecycle.LifecycleOwner, long, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
