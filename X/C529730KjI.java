package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529730KjI {
    public final String LIZ;
    public int LIZIZ;
    public SyncCMD LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public Boolean LJFF;
    public Boolean LJI;
    public Boolean LJII;
    public C526470Ke2 LJIIIIZZ;
    public C529610Kj6 LJIIIZ;
    public C529900KjZ LJIIJ;
    public long LJIIJJI;
    public long LJIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PartHandleResult(type='");
        sb.append(this.LIZ);
        sb.append("', resultAction=");
        sb.append(this.LIZIZ);
        sb.append(", respCmd=");
        sb.append(this.LIZJ);
        sb.append(", notUpdateSyncTime=");
        sb.append(this.LJ);
        sb.append(", isDataEquals=");
        sb.append(this.LJFF);
        sb.append(", isOppositeForceRequestSelfData=");
        sb.append(this.LIZLLL);
        sb.append(", effectGenMemory=");
        sb.append(this.LJI);
        sb.append(", effectPullDeleteRecord=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(SyncCMD syncCMD) {
        Intrinsics.checkNotNullParameter(syncCMD, "<set-?>");
        this.LIZJ = syncCMD;
    }

    public C529730KjI(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZJ = SyncCMD.ACK;
    }
}
