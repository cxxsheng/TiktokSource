package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.v4.protocal.BsyncProtocol;

/* renamed from: X.14ZA, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14ZA extends AbstractC20330114a0 {
    public final Configuration b;
    public final InterfaceC20312514Tg c;
    public final C14ZD d;

    @Override // X.C14ZD
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC20330114a0
    public final int LJLJJLL() {
        return 2;
    }

    @Override // X.C14ZD
    public final void LJIILJJIL(C14Z7 c14z7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SendMsgV4] send msg with https : ");
        sb.append(C14Z5.LJJIIZI(c14z7.LIZ));
        sb.append(", can fallback: ");
        sb.append(c14z7.LIZIZ);
        C20332614aP.LIZ(StringBuilderCache.release(sb));
        if (c14z7.LIZ != null) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(this.b.LJI).buildUpon().appendPath("v2/bytesync/api/pipeline").appendQueryParameter("device_id", ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo().LIZ).appendQueryParameter("platform", "0");
            if (builderAppendQueryParameter != null) {
                builderAppendQueryParameter.appendQueryParameter("aid", this.b.LIZ);
                int iIntValue = C20330414a3.LIZ(c14z7.LIZ).intValue();
                BsyncProtocol bsyncProtocolLJLJJL = ((InterfaceC20329414Zt) C0HKM.LIZ(InterfaceC20329414Zt.class)).LJLJJL(c14z7.LIZ);
                int i = 1;
                if (bsyncProtocolLJLJJL != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[SendMsgV4] send payload success with https ");
                    sb2.append(C14Z5.LJJIIZI(c14z7.LIZ));
                    C20332614aP.LIZ(StringBuilderCache.release(sb2));
                    this.c.LIZ(1, bsyncProtocolLJLJJL);
                } else {
                    if (c14z7.LIZIZ && this.d != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[SendMsgV4] send payload failed with https ");
                        sb3.append(C14Z5.LJJIIZI(c14z7.LIZ));
                        sb3.append(",do fallback");
                        C20332614aP.LIZ(StringBuilderCache.release(sb3));
                        c14z7.LIZIZ = false;
                        this.d.LJIILJJIL(c14z7);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[SendMsgV4] send payload failed with https ");
                        sb4.append(C14Z5.LJJIIZI(c14z7.LIZ));
                        sb4.append(", throw it");
                        C20332614aP.LIZIZ(StringBuilderCache.release(sb4));
                    }
                    if (c14z7.LIZIZ && this.d != null) {
                        return;
                    } else {
                        i = 2;
                    }
                }
                LJLJLJ(c14z7, i, iIntValue, this.b.LIZJ.isConnect());
                LJLJL(c14z7);
                return;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[SendMsgV4] mismatch url with payload:");
        sb5.append(C14Z5.LJJIIZI(c14z7.LIZ));
        C20332614aP.LIZIZ(StringBuilderCache.release(sb5));
    }

    public C14ZA(Context context, InterfaceC20312514Tg interfaceC20312514Tg, C14Z4 c14z4) {
        super(context);
        this.b = ((C14TW) C0HKM.LIZ(C14TW.class)).config();
        this.c = interfaceC20312514Tg;
        this.d = c14z4;
    }
}
