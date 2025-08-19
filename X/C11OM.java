package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$RESERVE_TYPE;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11OM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OM {
    public int LIZIZ;
    public String LIZ = "";
    public String LIZJ = "";
    public int LIZLLL = GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType();

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game");
        sb.append(this.LIZJ);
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
        if (this.LIZLLL == GameOrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('r');
            sb2.append(this.LIZLLL);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }
}
