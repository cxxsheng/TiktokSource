package X;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.task.v2.LoadingTaskManagerImplV2;
import java.util.HashMap;

/* renamed from: X.1Bhg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216131Bhg {
    public static final /* synthetic */ C2216131Bhg LIZIZ = new C2216131Bhg();
    public static final HashMap<ReaderClient, InterfaceC2216111Bhe> LIZ = new HashMap<>();

    public final InterfaceC2216111Bhe LIZ(ReaderClient readerClient) {
        if (readerClient.l || readerClient.f8156m) {
            return null;
        }
        synchronized (this) {
            if (readerClient.l || readerClient.f8156m) {
                return null;
            }
            HashMap<ReaderClient, InterfaceC2216111Bhe> map = LIZ;
            InterfaceC2216111Bhe c2216651BiW = map.get(readerClient);
            if (c2216651BiW == null) {
                if (readerClient.getOptimizeConfig().getUseNewLoadingImpl()) {
                    c2216651BiW = new LoadingTaskManagerImplV2(readerClient);
                } else {
                    c2216651BiW = new C2216651BiW(readerClient);
                }
                map.put(readerClient, c2216651BiW);
            }
            return c2216651BiW;
        }
    }
}
