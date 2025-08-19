package X;

import android.text.TextUtils;
import com.bytedance.bdinstall.util.DeviceCategory;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21658919iq {
    public final String LIZ;
    public final String LIZJ;
    public String LIZLLL;
    public C0I9R LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public C21659119is LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public InterfaceC444260HNl LJIJI;
    public boolean LJIJJ;
    public String LJJ;
    public String LJJI;
    public C0I9U LJJIFFI;
    public boolean LJJII;
    public C0IBS LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public InterfaceC21673219l9 LJJIIZ;
    public DeviceCategory LJJIIZI;
    public boolean LIZIZ = true;
    public boolean LJIJJLI = true;
    public boolean LJIL = true;

    public final String LIZ() {
        if (TextUtils.isEmpty(this.LJJ)) {
            StringBuilder sb = StringBuilderCache.get();
            String str = this.LIZ;
            if (str != null) {
                str.toString();
            } else {
                str = "";
            }
            sb.append(str);
            sb.append("@");
            sb.append("bd_tea_agent.db");
            return StringBuilderCache.release(sb);
        }
        return this.LJJ;
    }

    public C21658919iq(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                this.LIZ = str;
                this.LIZJ = str2;
                return;
            }
            throw new IllegalStateException("Channel must not be empty!");
        }
        throw new IllegalStateException("App id must not be empty!");
    }
}
