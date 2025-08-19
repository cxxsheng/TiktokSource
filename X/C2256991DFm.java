package X;

import android.content.ComponentName;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1DFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256991DFm {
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

    public final LiveWsMessage LIZIZ() {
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

    public C2256991DFm(int i) {
        this.LIZ = i;
    }

    public final void LIZ(String str, String str2) {
        ((HashMap) this.LIZIZ).put(str, str2);
    }
}
