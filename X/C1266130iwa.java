package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.json.JSONArray;

/* renamed from: X.0iwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266130iwa extends C1266070iwU {
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public int LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;

    @Override // X.C1266070iwU
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorType=");
        sb.append(this.LJIIJJI);
        sb.append("\nwaterLineMB=");
        sb.append(this.LJII);
        sb.append("\ndumpSizeMB=");
        sb.append(this.LJIIIIZZ);
        sb.append("\nmprotectProts=");
        sb.append(this.LJIIJ);
        sb.append("\nmemType=");
        sb.append(this.LJIILJJIL);
        sb.append("\nmemSize=");
        sb.append(this.LJIILL);
        sb.append("\nbacktraceRules=");
        sb.append(this.LJIILLIIL);
        sb.append("\nmonitorRules=");
        sb.append(this.LJIIZILJ);
        sb.append("\nsleepTime=");
        sb.append(this.LJIIIZ);
        sb.append("\ndebug=");
        sb.append(this.LJIIL);
        sb.append("\npEnable=");
        sb.append(this.LJIILIIL);
        sb.append("\n");
        return StringBuilderCache.release(sb);
    }

    public C1266130iwa(int i, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4) {
        Long lValueOf;
        int i2;
        super(23, 35, 3);
        this.LJII = 350;
        this.LJIIIIZZ = 650;
        this.LJIIIZ = 3000;
        this.LJIILJJIL = "test";
        this.LJIILL = "0";
        this.LJIILLIIL = "0";
        this.LJIIZILJ = "0";
        if (C1264610iu8.LIZIZ()) {
            this.LJIIJJI = 3;
            this.LJII = 0;
            this.LJIIIIZZ = CameraPositionSearchWaitTime.DEFAULT;
            this.LJIIIZ = 1000;
            this.LJIILJJIL = "new_test";
            this.LJIILLIIL = "3";
            this.LJIIZILJ = "5";
            this.LJIIJ = 32;
            this.LJIILIIL = true;
            this.LJIIL = true;
            return;
        }
        this.LJIIJJI = i;
        if (jSONArray != null && jSONArray.length() == 2) {
            this.LJII = jSONArray.optInt(0);
            this.LJIIIIZZ = jSONArray.optInt(1);
        }
        if (jSONArray2 != null && jSONArray2.length() == 5) {
            int i3 = 0;
            for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                String strOptString = jSONArray2.optString(i4);
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    this.LJIIZILJ = strOptString;
                                }
                            } else {
                                i2 = Integer.parseInt(strOptString) << 1;
                            }
                        } else {
                            i2 = Integer.parseInt(strOptString) << 0;
                        }
                        i3 |= i2;
                    } else {
                        String string = null;
                        if (strOptString != null) {
                            try {
                                if (strOptString.endsWith("M")) {
                                    lValueOf = Long.valueOf(Long.parseLong(strOptString.substring(0, strOptString.indexOf("M"))) * 1024 * 1024);
                                } else if (strOptString.endsWith("G")) {
                                    lValueOf = Long.valueOf(Long.parseLong(strOptString.substring(0, strOptString.indexOf("G"))) * 1024 * 1024 * 1024);
                                } else if (strOptString.endsWith("K")) {
                                    lValueOf = Long.valueOf(Long.parseLong(strOptString.substring(0, strOptString.indexOf("K"))) * 1024);
                                }
                                if (lValueOf != null) {
                                    string = lValueOf.toString();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.cr.res2.vmmonitor.VmMonitorConfig", "getMonitorMmapSize", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        this.LJIILL = string;
                    }
                } else {
                    this.LJIILJJIL = strOptString;
                }
            }
            this.LJIILLIIL = String.valueOf(i3);
        }
        if (jSONArray3 != null) {
            this.LJIIJ = 0;
            for (int i5 = 0; i5 < jSONArray3.length(); i5++) {
                this.LJIIJ |= 1 << jSONArray3.optInt(i5);
            }
        }
        if (jSONArray4 == null || jSONArray4.length() != 2) {
            return;
        }
        for (int i6 = 0; i6 < jSONArray4.length(); i6++) {
            String strOptString2 = jSONArray4.optString(i6);
            if (i6 != 0) {
                if (i6 == 1 && this.LJIILIIL) {
                    this.LJIILJJIL = strOptString2;
                }
            } else {
                this.LJIILIIL = ProfileManager.VERSION.equals(strOptString2);
            }
        }
    }
}
