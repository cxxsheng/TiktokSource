package X;

import android.text.TextUtils;
import com.bytedance.gamecenter.base.order.OrderConstant$RESERVE_TYPE;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11OS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OS {
    public int LIZJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZLLL = "";
    public int LJ = OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType();

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        String strRelease;
        if (TextUtils.isEmpty(this.LIZ)) {
            strRelease = LIZIZ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ());
            sb.append(this.LIZ);
            strRelease = StringBuilderCache.release(sb);
        }
        if (this.LJ == OrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('r');
            sb2.append(this.LJ);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }
}
