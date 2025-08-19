package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* renamed from: X.0ivR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265420ivR {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final ArrayList<String> LJIIIZ;
    public JSONArray LJIIJ;
    public final HashMap<String, JSONArray> LJIIJJI;

    public final boolean LIZ() throws NumberFormatException {
        int i;
        int length = 0;
        if (this.LJIIIZ.size() <= 5) {
            return false;
        }
        String str = this.LJIIIZ.get(0);
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\"(.*)\"(?: daemon)? prio=-?\\d+ (.*)$");
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("tid=(\\d+) ([a-zA-Z]+)$");
        Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str);
        if (matcher.find() && matcher.groupCount() == 2) {
            this.LIZ = matcher.group(1);
            String strGroup = matcher.group(2);
            Matcher matcher2 = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2.matcher(strGroup);
            if (matcher2.find() && matcher2.groupCount() == 2) {
                Integer.parseInt(matcher2.group(1));
                this.LIZIZ = matcher2.group(2);
                this.LJII = true;
            } else if ("(not attached)".equals(strGroup)) {
                this.LJII = false;
            }
            if (this.LJII) {
                if (!this.LJIIIZ.get(1).startsWith("  | group=")) {
                    return false;
                }
                i = 2;
            } else {
                i = 1;
            }
            int i2 = i + 1;
            Matcher matcher3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^  \\| sysTid=(\\d+) nice=(-?)(\\d+) .*$").matcher(this.LJIIIZ.get(i));
            if (!matcher3.find() || matcher3.groupCount() != 3) {
                return false;
            }
            this.LJ = Integer.parseInt(matcher3.group(1));
            this.LJFF = Integer.parseInt(matcher3.group(3));
            if (Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(matcher3.group(2))) {
                this.LJFF = -this.LJFF;
            }
            HashMap<String, JSONArray> map = this.LJIIJJI;
            if (map != null) {
                this.LJIIJ = map.get(matcher3.group(1));
            }
            int i3 = i2 + 1;
            Matcher matcher4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^  \\| state=([A-Z?]) schedstat=\\((.*)\\) utm=(\\d+) stm=(\\d+) core=(\\d+) HZ=\\d+$").matcher(this.LJIIIZ.get(i2));
            if (!matcher4.find() || matcher4.groupCount() != 5) {
                return false;
            }
            matcher4.group(1);
            this.LIZJ = Long.parseLong(matcher4.group(3));
            this.LIZLLL = Long.parseLong(matcher4.group(4));
            Integer.parseInt(matcher4.group(5));
            String strGroup2 = matcher4.group(2);
            if (strGroup2 != null) {
                String[] strArrSplit = strGroup2.trim().split(" ");
                if (strArrSplit.length == 3) {
                    Long.parseLong(strArrSplit[0]);
                    Long.parseLong(strArrSplit[1]);
                    Long.parseLong(strArrSplit[2]);
                }
            }
            if (this.LJII) {
                int i4 = i3 + 1;
                if (!this.LJIIIZ.get(i3).startsWith("  | stack=")) {
                    return false;
                }
                i3 = i4;
            }
            if (this.LJII && this.LJIIIZ.get(i3).startsWith("  | held mutexes=")) {
                i3++;
            }
            ArrayList<String> arrayList = this.LJIIIZ;
            if (i3 < arrayList.size()) {
                String str2 = arrayList.get(i3);
                if (this.LJIIJ != null && str2.contains("Unwind failed for thread")) {
                    this.LJIIIIZZ = true;
                    try {
                        this.LJIIIZ.remove(i3);
                        int i5 = 0;
                        int i6 = i3;
                        while (i5 < this.LJIIJ.length()) {
                            this.LJIIIZ.add(i6, JSONArrayProtectorUtils.getString(this.LJIIJ, i5));
                            i5++;
                            i6++;
                        }
                        length = this.LJIIJ.length();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrTraceParser$ThreadBlock", "parseNativeFailLine", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            this.LJI = i3 + length;
            return true;
        }
        return false;
    }

    public C1265420ivR(ArrayList<String> arrayList, HashMap<String, JSONArray> map) {
        this.LJIIIZ = arrayList;
        this.LJIIJJI = map;
    }
}
