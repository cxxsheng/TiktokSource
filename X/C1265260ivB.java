package X;

import O.O;
import android.app.ActivityManager;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ivB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265260ivB {
    public final String LIZ;
    public final boolean LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public String LJ;
    public final String LJFF;
    public String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final float[] LJIIIZ;
    public C1265340ivJ LJIIJ;
    public C1265340ivJ LJIIJJI;
    public C1265340ivJ LJIIL;

    public C1265260ivB() {
        this.LJIIIZ = new float[]{-1.0f, -1.0f, -1.0f};
        this.LIZ = null;
        LJI(null);
    }

    public final String LJ() {
        String str = this.LJFF;
        if (str != null && str.equals("Input dispatching timed out")) {
            String lowerCase = this.LJ.toLowerCase();
            if (!lowerCase.contains("no window has focus but there is a focused application") && !lowerCase.contains("does not have a focused window")) {
                if (lowerCase.contains("waiting to send non-key event because the touched window has not finished")) {
                    return "non-key event not finished";
                }
                if (lowerCase.contains("waiting to send key event because the focused window has not finished")) {
                    return "key event not finished";
                }
                if (lowerCase.contains("window is paused")) {
                    return "window is paused";
                }
                if (lowerCase.contains("window’s input channel is not registered")) {
                    return "input channel not registered";
                }
                if (lowerCase.contains("window’s input connection is")) {
                    return "window being removed";
                }
                if (lowerCase.contains("window’s input channel is full")) {
                    return "input channel is full";
                }
                if (lowerCase.contains("is not responding. waited")) {
                    return "activity is not responding";
                }
                return "invalid";
            }
            return "no focused window";
        }
        return "invalid";
    }

    public static String LIZ(float f) {
        if (f < 0.0f) {
            return "invalid";
        }
        if (f > 100.0f) {
            return "> 100";
        }
        return new String[]{"0~10", "10~20", "20~30", "30~40", "40~50", "50~60", "60~70", "70~80", "80~90", "90~100"}[((int) f) / 10];
    }

    public static String LIZLLL(ActivityManager.ProcessErrorStateInfo processErrorStateInfo) {
        return O.C("|------------- processErrorStateInfo--------------|\ncondition: ", Integer.valueOf(processErrorStateInfo.condition), "\nprocessName: ", processErrorStateInfo.processName, "\npid: ", Integer.valueOf(processErrorStateInfo.pid), "\nuid: ", Integer.valueOf(processErrorStateInfo.uid), "\ntag: ", processErrorStateInfo.tag, "\nshortMsg : ", processErrorStateInfo.shortMsg, "\nlongMsg : ", processErrorStateInfo.longMsg, "\n-----------------------end----------------------------");
    }

    public static String LIZJ(float f) {
        if (f < 0.0f) {
            return "invalid";
        }
        float[] fArr = {2000.0f, 3000.0f, 4000.0f, 5000.0f, 10000.0f, 20000.0f, 30000.0f, 40000.0f, 50000.0f, 60000.0f, 70000.0f, 80000.0f, 90000.0f, 100000.0f, 150000.0f, 200000.0f, 300000.0f, 400000.0f, 500000.0f};
        String[] strArr = {"0~2k", "2k~3k", "3k~4k", "4k~5k", "5k~1w", "1w~2w", "2w~3w", "3w~4w", "4w~5w", "5w~6w", "7w~8w", "8w~9w", "9w~10w", "10w~15w", "15w~20w", "20w~30w", "30w~40w", "40w~50w", "> 50w"};
        int i = 0;
        while (f > fArr[i]) {
            i++;
            if (i >= 19) {
                return strArr[18];
            }
        }
        return strArr[i];
    }

    public final void LJIIIIZZ(JSONObject jSONObject) {
        int iIndexOf;
        int i = this.LJII;
        while (i < this.LJIIIIZZ && (iIndexOf = this.LIZ.indexOf("\n", i)) >= 0) {
            if (this.LIZ.startsWith("Load: ", i)) {
                String strSubstring = this.LIZ.substring(i + 6, iIndexOf);
                if (strSubstring != null) {
                    String[] strArrSplit = strSubstring.split(" / ");
                    if (strArrSplit.length == 3) {
                        try {
                            double d = Double.parseDouble(strArrSplit[0].trim());
                            double d2 = Double.parseDouble(strArrSplit[1].trim());
                            double d3 = Double.parseDouble(strArrSplit[2].trim());
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(d);
                            jSONArray.put(d2);
                            jSONArray.put(d3);
                            jSONObject.put(TrackLoadSettingsAtom.TYPE, jSONArray);
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoParser", "putLoadsToJObject", "java/lang/Throwable", ProfileManager.VERSION);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            i = iIndexOf + 1;
        }
    }

    public C1265260ivB(File file) throws IOException {
        String strSubstring;
        this.LJIIIZ = new float[]{-1.0f, -1.0f, -1.0f};
        String strLJFF = C1265480ivX.LJFF(new File(file, "anr_info.txt"));
        if (strLJFF != null && !strLJFF.isEmpty()) {
            String strTrim = "unknown";
            if (strLJFF.equals("silent anr no anr info")) {
                this.LJFF = "silent anr";
            } else if (strLJFF.equals("close anr_info report")) {
                this.LJFF = "Not report anrInfo";
            } else {
                int iLJI = LJI(strLJFF);
                if (iLJI < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Anr Info Parse Error:");
                    sb.append(iLJI);
                    StringBuilderCache.release(sb);
                }
                if (TextUtils.isEmpty(this.LJ) || "null".equals(this.LJ)) {
                    strSubstring = "unknown";
                } else if (this.LJ.startsWith("ANR ")) {
                    strSubstring = "Input dispatching timed out";
                    if (this.LJ.startsWith("Input dispatching timed out", 4)) {
                        String str = this.LJ;
                        if (str.contains("Waiting to send non-key event") && str.contains("finished processing certain input events that were delivered")) {
                            strSubstring = "Input dispatching timed out (Waiting to send non-key event because the touched window has not finished processing certain input events that were delivered to it over xxms ago.  Wait queue length: xx.  Wait queue head age: xxms.)";
                        } else if (str.contains("Application does not have a focused window")) {
                            strSubstring = "Input dispatching timed out (Application does not have a focused window)";
                        } else if (str.contains("Waiting because no window has focus but there is a focused")) {
                            strSubstring = "Input dispatching timed out (Waiting because no window has focus but there is a focused application that may eventually add a window when it finishes starting up.)";
                        } else if (str.contains("window's input channel is full.")) {
                            strSubstring = "Input dispatching timed out (Waiting because the touched window input channel is full.Outbound queue length: XXX.Wait queue length: XX.)";
                        }
                    } else if (this.LJ.startsWith("executing service", 4)) {
                        strSubstring = "executing service";
                    } else if (this.LJ.startsWith("Broadcast of Intent", 4)) {
                        strSubstring = "Broadcast of Intent";
                    } else {
                        strSubstring = "keyDispatchingTimedOut";
                        if (!this.LJ.startsWith("keyDispatchingTimedOut", 4)) {
                            strSubstring = "not then call Service.startForeground";
                            if (!this.LJ.contains("not then call Service.startForeground")) {
                                strSubstring = this.LJ.substring(4);
                                if (strSubstring == null) {
                                    strSubstring = null;
                                } else {
                                    try {
                                        strSubstring = strSubstring.replaceAll("\\d+", "xxx");
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoParser", "replaceNumbersWithX", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    strSubstring = this.LJ;
                }
                this.LJFF = strSubstring;
            }
            if (!TextUtils.isEmpty(this.LJI) && !"null".equals(this.LJI)) {
                strTrim = this.LJI;
            } else if (!TextUtils.isEmpty(this.LJ) && !"null".equals(this.LJ)) {
                if (this.LJ.contains("executing service")) {
                    String str2 = this.LJ;
                    strTrim = str2.substring(str2.indexOf("service ") + 8).trim();
                    String[] strArrSplit = strTrim.split("/");
                    if (strArrSplit.length > 1) {
                        strTrim = strArrSplit[strArrSplit.length - 1];
                    }
                } else if (this.LJ.contains("Broadcast of Intent")) {
                    String str3 = this.LJ;
                    strTrim = str3.substring(str3.indexOf("{") + 1, this.LJ.indexOf("}")).trim();
                    String[] strArrSplit2 = strTrim.split("/");
                    if (strArrSplit2.length > 1) {
                        strTrim = strArrSplit2[strArrSplit2.length - 1];
                    }
                }
            }
            this.LJI = strTrim;
        }
        this.LIZ = strLJFF;
        this.LIZIZ = !new File(file, "from_external_flag").exists();
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0148, code lost:
    
        r0 = r11 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJI(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265260ivB.LJI(java.lang.String):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:26:0x0071, B:28:0x0078, B:29:0x007c, B:31:0x0080, B:32:0x0083, B:34:0x0087, B:36:0x0094, B:38:0x009e, B:39:0x00ab), top: B:76:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:26:0x0071, B:28:0x0078, B:29:0x007c, B:31:0x0080, B:32:0x0083, B:34:0x0087, B:36:0x0094, B:38:0x009e, B:39:0x00ab), top: B:76:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:26:0x0071, B:28:0x0078, B:29:0x007c, B:31:0x0080, B:32:0x0083, B:34:0x0087, B:36:0x0094, B:38:0x009e, B:39:0x00ab), top: B:76:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(org.json.JSONObject r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265260ivB.LJII(org.json.JSONObject):void");
    }

    public static boolean LIZIZ(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return str.equals(str2);
            }
            return false;
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(ActivityManager.ProcessErrorStateInfo processErrorStateInfo, ActivityManager.ProcessErrorStateInfo processErrorStateInfo2) {
        if (processErrorStateInfo.condition == processErrorStateInfo2.condition && processErrorStateInfo.pid == processErrorStateInfo2.pid && processErrorStateInfo.uid == processErrorStateInfo2.uid && LIZIZ(processErrorStateInfo.processName, processErrorStateInfo2.processName) && LIZIZ(processErrorStateInfo.tag, processErrorStateInfo2.tag) && LIZIZ(processErrorStateInfo.shortMsg, processErrorStateInfo2.shortMsg) && LIZIZ(processErrorStateInfo.longMsg, processErrorStateInfo2.longMsg)) {
            return true;
        }
        return false;
    }
}
