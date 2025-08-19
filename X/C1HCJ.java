package X;

import com.bytedance.bdp.appbase.base.log.BdpAppLogServiceImpl;

/* renamed from: X.1HCJ, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HCJ {
    public final long LIZ;
    public final long LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C1HCJ(BdpAppLogServiceImpl bdpAppLogServiceImpl) {
        int iIntValue;
        Integer num = bdpAppLogServiceImpl.b.get();
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        this.LIZ = iIntValue;
        this.LIZIZ = System.currentTimeMillis();
    }
}
