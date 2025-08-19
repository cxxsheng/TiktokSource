package X;

import Y.ARunnableS386S0100000_50;
import Y.ARunnableS98S0300000_50;
import android.webkit.WebView;
import com.bytedance.pia.core.metrics.MetricsType;
import com.bytedance.pia.core.metrics.PvEventType;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1GBk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332371GBk implements C1FSC {
    public final String LIZIZ;
    public final Set<C0WA5> LIZJ = new HashSet();
    public boolean LIZLLL = false;
    public final Map<String, Object> LJ = new HashMap();
    public WeakReference<WebView> LJFF = null;

    @Override // X.C1FSC
    public final void release() {
        ThreadUtil.LIZLLL(new ARunnableS386S0100000_50(this, 13));
    }

    public C2332371GBk(String str) {
        this.LIZIZ = str;
    }

    public final void LIZ(String str, int i) {
        LIZIZ(str, i, "");
    }

    public void onPvEvent(PvEventType pvEventType, Object obj) {
        ThreadUtil.LIZLLL(new ARunnableS98S0300000_50(this, pvEventType, obj, 3));
    }

    public final void LIZIZ(final String str, final int i, final String str2) {
        ThreadUtil.LIZLLL(new Runnable() { // from class: X.1GBj
            @Override // java.lang.Runnable
            public final void run() {
                C2332371GBk c2332371GBk = this.a;
                String str3 = str;
                int i2 = i;
                String str4 = str2;
                c2332371GBk.getClass();
                HashMap map = new HashMap();
                map.put("error_from", "client");
                map.put(PushMessageHelper.ERROR_TYPE, str3);
                map.put("error_code", Integer.valueOf(i2));
                map.put("error_detail", str4);
                map.put("url", c2332371GBk.LIZIZ);
                map.put("pia_sdk_version", "2.0.0");
                ThreadUtil.LIZLLL(new C0WAO(c2332371GBk, MetricsType.EXCEPTION, map));
            }
        });
    }
}
