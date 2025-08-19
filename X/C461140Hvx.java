package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0Hvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461140Hvx implements InterfaceC461240Hw7 {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ CountDownLatch LIZIZ;
    public final /* synthetic */ C461120Hvv LIZJ;

    public final void LIZ(List<String> list) {
        C461510HwY.LIZIZ("DataUnionHelper", "doGetUnionValue() IGetClipboardCallback on Callback();");
        String str = this.LIZ;
        C461510HwY.LIZIZ("DataUnionClipboardUtils", "extractUnionValue()");
        String strLIZ = null;
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            String upperCase = str.toUpperCase();
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                String str2 = list.get(size);
                if (!TextUtils.isEmpty(str2) && str2.startsWith(upperCase) && str2.endsWith(upperCase)) {
                    String strSubstring = str2.substring(upperCase.length(), str2.length() - upperCase.length());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("extractUnionValue() res = ");
                    sb.append(strSubstring);
                    C461510HwY.LIZIZ("DataUnionClipboardUtils", StringBuilderCache.release(sb));
                    if (!TextUtils.isEmpty(strSubstring)) {
                        strLIZ = C461020Hvl.LIZ(strSubstring.getBytes());
                        break;
                    }
                }
            }
        } else {
            C461510HwY.LIZIZ("DataUnionClipboardUtils", "extractUnionValue() array is empty return null;");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doGetUnionValue() DataUnionClipboardUtils 获取成功： value = ");
        sb2.append(strLIZ);
        C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(strLIZ)) {
            C461110Hvu.onDataUnionEvent(this.LIZ, strLIZ, "clipboard", DataUnionStrategy.UNION_CLIPBOARD);
            this.LIZJ.LIZLLL(this.LIZ, strLIZ);
            this.LIZIZ.countDown();
        }
        this.LIZIZ.countDown();
    }

    public C461140Hvx(C461120Hvv c461120Hvv, String str, CountDownLatch countDownLatch) {
        this.LIZJ = c461120Hvv;
        this.LIZ = str;
        this.LIZIZ = countDownLatch;
    }
}
