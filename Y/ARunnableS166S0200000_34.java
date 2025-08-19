package Y;

import X.C1724830usQ;
import X.C1727060uw1;
import X.C1736770vBg;
import X.C1744700vOT;
import X.C1744800vOd;
import X.C1744950vOs;
import X.C1744960vOt;
import X.C1744970vOu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC558370LoO;
import X.InterfaceC559030LpS;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;

/* loaded from: classes29.dex */
public class ARunnableS166S0200000_34 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS166S0200000_34 aRunnableS166S0200000_34) {
        C1744700vOT c1744700vOT = (C1744700vOT) aRunnableS166S0200000_34.l0;
        InterfaceC558370LoO interfaceC558370LoO = (InterfaceC558370LoO) aRunnableS166S0200000_34.l1;
        if (interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZIZ(c1744700vOT.n);
        } else {
            c1744700vOT.getClass();
        }
    }

    public static final void run$1(ARunnableS166S0200000_34 aRunnableS166S0200000_34) {
        C1744960vOt c1744960vOt = (C1744960vOt) aRunnableS166S0200000_34.l0;
        EncryptUrlModel encryptUrlModel = (EncryptUrlModel) aRunnableS166S0200000_34.l1;
        C1736770vBg.LJIL(c1744960vOt.i);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message = c1744960vOt.i;
        if (message != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", c1744960vOt.i.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(encryptUrlModel));
        c1849320y7D2.LJJIFFI("upload_method", c1744960vOt.LJIILJJIL());
        c1849320y7D2.LJIJJLI(c1744960vOt.n, "upload_duration");
        c1849320y7D2.LJI(Double.valueOf(c1744960vOt.o), "upload_size");
        c1849320y7D2.LJI(Boolean.valueOf(c1744960vOt.d), "is_auto_retry");
        c1849320y7D2.LJI(Double.valueOf(c1744960vOt.o), "origin_size");
        c1849320y7D2.LJJIFFI("upload_type", "tt_uploader");
        C1724830usQ.LIZIZ("encrypt_audio", true, c1849320y7D2);
    }

    public static final void run$2(ARunnableS166S0200000_34 aRunnableS166S0200000_34) {
        C1744970vOu c1744970vOu = (C1744970vOu) aRunnableS166S0200000_34.l0;
        EncryptUrlModel encryptUrlModel = (EncryptUrlModel) aRunnableS166S0200000_34.l1;
        C1736770vBg.LJIL(c1744970vOu.i);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message = c1744970vOu.i;
        if (message != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", c1744970vOu.i.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(encryptUrlModel));
        c1849320y7D2.LJJIFFI("upload_method", c1744970vOu.LJIILJJIL());
        c1849320y7D2.LJIJJLI(c1744970vOu.n, "upload_duration");
        c1849320y7D2.LJI(Double.valueOf(c1744970vOu.o), "upload_size");
        c1849320y7D2.LJI(Boolean.valueOf(c1744970vOu.d), "is_auto_retry");
        c1849320y7D2.LJI(Double.valueOf(c1744970vOu.o), "origin_size");
        c1849320y7D2.LJJIFFI("upload_type", "tt_uploader");
        C1724830usQ.LIZIZ("audio", true, c1849320y7D2);
    }

    public static final void run$3(ARunnableS166S0200000_34 aRunnableS166S0200000_34) {
        C1744950vOs c1744950vOs = (C1744950vOs) aRunnableS166S0200000_34.l0;
        EncryptUrlModel encryptUrlModel = (EncryptUrlModel) aRunnableS166S0200000_34.l1;
        c1744950vOs.getClass();
        LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
        C1744800vOd c1744800vOdLIZ = C1727060uw1.LIZ(c1744950vOs.l.getUuid());
        c1744800vOdLIZ.LIZ = Long.valueOf(c1744950vOs.e);
        c1744800vOdLIZ.LJ = Long.valueOf(c1744950vOs.p);
        c1744800vOdLIZ.LJIILJJIL = c1744950vOs.d;
        if (c1744800vOdLIZ.LIZ != null) {
            c1744800vOdLIZ.LJFF = Long.valueOf(System.currentTimeMillis() - c1744800vOdLIZ.LIZ.longValue());
        }
        c1744800vOdLIZ.LJI = Double.valueOf(c1744950vOs.q);
        c1744800vOdLIZ.LJII = Double.valueOf(c1744950vOs.q);
        C1727060uw1.LIZJ(c1744950vOs.l.getUuid(), c1744800vOdLIZ);
        C1736770vBg.LJIL(c1744950vOs.l);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message = c1744950vOs.l;
        if (message != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", c1744950vOs.l.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(encryptUrlModel));
        c1849320y7D2.LJJIFFI("upload_method", c1744950vOs.LJIILJJIL());
        c1849320y7D2.LJIJJLI(c1744950vOs.p, "upload_duration");
        c1849320y7D2.LJI(Double.valueOf(c1744950vOs.q), "upload_size");
        c1849320y7D2.LJI(Boolean.valueOf(c1744950vOs.d), "is_auto_retry");
        c1849320y7D2.LJI(Double.valueOf(c1744950vOs.q), "origin_size");
        c1849320y7D2.LJJIFFI("upload_type", "rx_uploader");
        C1724830usQ.LIZIZ("encrypt_audio", true, c1849320y7D2);
    }

    public ARunnableS166S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
