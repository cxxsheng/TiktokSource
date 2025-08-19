package X;

import android.accounts.Account;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.bdinstall.util.DeviceCategory;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0I9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466060I9h {
    public boolean LIZIZ;
    public C0I9U LIZJ;
    public boolean LIZLLL;
    public C0I9G LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public InterfaceC466670IBq LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public InterfaceC444260HNl LJIIJJI;
    public Context LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public C0IBS LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public JSONObject LJJIIJ;
    public Map<String, Object> LJJIIJZLJL;
    public Account LJJIIZ;
    public boolean LJJIIZI;
    public InterfaceC453450HjY LJJIJ;
    public boolean LJJIJIIJI;
    public DeviceCategory LJJIZ;
    public C453300HjJ LJJJ;
    public TelephonyManager LJJJI;
    public boolean LIZ = true;
    public final C0I90 LJJIJIIJIL = new C0I90();
    public boolean LJJIJIL = true;
    public boolean LJJIJL = false;
    public boolean LJJIJLIJ = true;
    public boolean LJJIL = false;

    public final C466050I9g LIZ() {
        boolean z;
        if (this.LJIIL != null && this.LJIIJ > 0 && !TextUtils.isEmpty(this.LJIJJLI)) {
            if (!TextUtils.isEmpty(this.LJIJJ)) {
                if (this.LJIIJJI != null) {
                    if (this.LJ != null) {
                        if (TextUtils.isEmpty(this.LJIL)) {
                            this.LJIL = this.LJIJJLI;
                        }
                        if (this.LJJJI == null) {
                            this.LJJJI = (TelephonyManager) this.LJIIL.getSystemService("phone");
                        }
                        C466080I9j c466080I9jLIZIZ = C466080I9j.LIZIZ();
                        int i = this.LJIIJ;
                        c466080I9jLIZIZ.getClass();
                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                        concurrentHashMap.put(MiPushClient.COMMAND_REGISTER, new C466130I9o());
                        concurrentHashMap.put("activate", new C466140I9p());
                        concurrentHashMap.put("params", new C0IAZ());
                        ((ConcurrentHashMap) c466080I9jLIZIZ.LIZ).put(String.valueOf(i), concurrentHashMap);
                        return new C466050I9g(this);
                    }
                    throw new IllegalArgumentException("please set event depend");
                }
                throw new IllegalArgumentException("please set network client");
            }
            throw new IllegalArgumentException("appName is empty");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parameters error:");
        if (this.LJIIL == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        sb.append(this.LJIIJ);
        sb.append(", ");
        sb.append(this.LJIJJLI);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
