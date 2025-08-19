package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.model.DataType;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.ConsumeType;
import com.bytedance.sync.v4.protocal.PacketCtrl;
import com.bytedance.sync.v4.protocal.PacketStatus;
import com.bytedance.sync.v4.protocal.TopicType;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.14aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20334614aj {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public byte[] LJ;
    public String LJFF;
    public long LJI;
    public ConsumeType LJII;
    public DataType LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public Bucket LJIIJJI;
    public String LJIIL;
    public TopicType LJIILIIL;
    public PacketStatus LJIILJJIL;
    public long LJIILL;
    public PacketCtrl LJIILLIIL;
    public Map<String, String> LJIIZILJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncHistoryLog{syncId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", did='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", uid='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", syncCursor=");
        sb.append(this.LIZLLL);
        sb.append(", data=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(", md5='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", business=");
        sb.append(this.LJI);
        sb.append(", consumeType=");
        sb.append(this.LJII);
        sb.append(", dataType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", publishTs=");
        sb.append(this.LJIIIZ);
        sb.append(", receiveTs=");
        sb.append(this.LJIIJ);
        sb.append(", bucket=");
        sb.append(this.LJIIJJI);
        sb.append(", reqId='");
        sb.append(this.LJIIL);
        sb.append('\'');
        sb.append(", topicType=");
        sb.append(this.LJIILIIL);
        sb.append(", packetStatus=");
        sb.append(this.LJIILJJIL);
        sb.append(", expireTs=");
        sb.append(this.LJIILL);
        sb.append(", packetCtrl");
        sb.append(this.LJIILLIIL);
        sb.append(", extra=");
        sb.append(this.LJIIZILJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
