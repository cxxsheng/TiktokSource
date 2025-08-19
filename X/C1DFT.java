package X;

import android.content.ComponentName;
import com.bytedance.ug.sdk.luckydog.link.ws.LiveWsMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1DFT, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DFT {
    public final int LIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public byte[] LJFF;
    public long LJIIIIZZ;
    public ComponentName LJIIIZ;
    public int LJIIJ;
    public final Map<String, String> LIZIZ = new HashMap();
    public String LJI = "";
    public String LJII = "";

    public final LiveWsMessage LIZ() {
        if (this.LIZ > 0) {
            if (this.LIZLLL > 0) {
                if (this.LJ > 0) {
                    if (this.LJFF != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : ((HashMap) this.LIZIZ).entrySet()) {
                            LiveWsMessage.MsgHeader msgHeader = new LiveWsMessage.MsgHeader();
                            msgHeader.a = (String) entry.getKey();
                            msgHeader.b = (String) entry.getValue();
                            arrayList.add(msgHeader);
                        }
                        return new LiveWsMessage(this.LIZ, this.LJIIIIZZ, this.LIZJ, this.LIZLLL, this.LJ, arrayList, this.LJII, this.LJI, this.LJFF, this.LJIIJ, this.LJIIIZ);
                    }
                    throw new IllegalArgumentException("illegal payload");
                }
                throw new IllegalArgumentException("illegal method");
            }
            throw new IllegalArgumentException("illegal service");
        }
        throw new IllegalArgumentException("illegal channelId");
    }

    public C1DFT(int i) {
        this.LIZ = i;
    }
}
