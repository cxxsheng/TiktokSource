package X;

import com.bytedance.android.live.ai.impl.services.dynamicsr.DsrReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910540Zh3 implements InterfaceC910580Zh7 {
    public final ILivePlayerClient LIZ;
    public boolean LIZIZ;
    public DsrReason LIZJ;
    public final C906540Zab LIZLLL;

    public final boolean LIZLLL() {
        return this.LIZLLL.LJIIIIZZ(LJFF().getFirst());
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.identifier());
        sb.append('_');
        sb.append(this.LIZ.hashCode());
        return StringBuilderCache.release(sb);
    }

    public final Pair<String, String> LJFF() {
        return new Pair<>(this.LIZ.context().LIZIZ.LIZ(), this.LIZ.context().LIZJ.LIZ());
    }

    @Override // X.InterfaceC910580Zh7
    public final Map<String, String> LIZ() {
        Integer numValueOf;
        HashMap map = new HashMap();
        map.put("sr_status", String.valueOf(this.LIZ.isSrUsed()));
        map.put("infer_sr_result", String.valueOf(this.LIZIZ));
        map.put("create_scene", LJFF().getFirst());
        map.put("use_scene", LJFF().getSecond());
        map.put("index", LJ());
        DsrReason dsrReason = this.LIZJ;
        if (dsrReason != null) {
            numValueOf = Integer.valueOf(dsrReason.getCode());
        } else {
            numValueOf = null;
        }
        map.put("reason_code", String.valueOf(numValueOf));
        return map;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id=");
        sb.append(LJ());
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(", current_sr=");
        sb.append(this.LIZ.isSrUsed());
        sb.append(", expire_sr=");
        sb.append(this.LIZIZ);
        sb.append(", default_sr=");
        sb.append(LIZLLL());
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public C910540Zh3(ILivePlayerClient player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = player;
        this.LIZLLL = C908210ZdI.LIZ.getValue();
    }

    @Override // X.InterfaceC910580Zh7
    public final boolean LIZIZ(ILivePlayerClient playerClient) {
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        if (Intrinsics.areEqual(this.LIZ, playerClient)) {
            return true;
        }
        return false;
    }

    public final void LIZJ(DsrReason reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZJ = reason;
        if (reason != DsrReason.AI_ERROR && reason != DsrReason.AI_SKIP) {
            this.LIZIZ = z;
            this.LIZ.setDsr(z);
        } else {
            this.LIZ.setDsr(LIZLLL());
        }
    }
}
