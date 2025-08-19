package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469540IMr {
    public static C469540IMr LIZIZ = null;
    public static int LIZJ = -1;
    public static int LIZLLL = 100;
    public final ConcurrentHashMap<String, C469550IMs> LIZ = new ConcurrentHashMap<>();

    public static C469540IMr LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C469540IMr.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C469540IMr();
                }
            }
        }
        return LIZIZ;
    }

    public static void LJI(int i) {
        LIZLLL = i;
    }

    public static void LJII(int i) {
        LIZJ = i;
    }

    public final synchronized void LJFF(String str, String str2) {
        if (this.LIZ != null) {
            String strLIZJ = LIZJ(str, str2);
            if (TextUtils.isEmpty(strLIZJ)) {
            } else {
                this.LIZ.remove(strLIZJ);
            }
        }
    }

    public final synchronized C469550IMs LIZ(String str, String str2) {
        if (this.LIZ != null) {
            String strLIZJ = LIZJ(str, str2);
            if (TextUtils.isEmpty(strLIZJ)) {
                return null;
            }
            C469550IMs c469550IMs = this.LIZ.get(strLIZJ);
            if (c469550IMs != null) {
                int videoRefInt = LIZJ;
                if (videoRefInt <= 0) {
                    VideoModel videoModel = c469550IMs.LIZ;
                    if (videoModel != null) {
                        videoRefInt = (videoModel.getVideoRefInt(3) + 3600) - 300;
                    } else {
                        videoRefInt = 3600;
                    }
                }
                if (SystemClock.elapsedRealtime() - c469550IMs.LIZIZ > videoRefInt * 1000) {
                    c469550IMs.LIZJ = true;
                } else {
                    c469550IMs.LIZJ = false;
                }
                return c469550IMs;
            }
        }
        return null;
    }

    public static String LIZJ(String str, String str2) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String strSubstring4;
        String strSubstring5;
        String strSubstring6;
        String strSubstring7;
        char c;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String strSubstring8 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str2.split("[?]");
        if (strArrSplit.length >= 2) {
            String[] strArrSplit2 = strArrSplit[1].split("&");
            strSubstring = null;
            strSubstring2 = null;
            strSubstring3 = null;
            strSubstring4 = null;
            strSubstring5 = null;
            strSubstring6 = null;
            strSubstring7 = null;
            for (String str3 : strArrSplit2) {
                if (str3.indexOf("codec_type") == 0) {
                    strSubstring8 = str3.substring(11);
                } else if (str3.indexOf("CodecType") == 0) {
                    strSubstring8 = str3.substring(10);
                } else if (str3.indexOf("Codec") == 0) {
                    strSubstring8 = str3.substring(6);
                } else if (str3.indexOf("format_type") == 0) {
                    strSubstring = str3.substring(12);
                } else if (str3.indexOf("FormatType") == 0) {
                    strSubstring = str3.substring(11);
                } else if (str3.indexOf("Format") == 0) {
                    strSubstring = str3.substring(7);
                } else if (str3.indexOf("ptoken") == 0) {
                    strSubstring2 = str3.substring(7);
                } else if (str3.indexOf("PToken") == 0) {
                    strSubstring2 = str3.substring(7);
                } else if (str3.indexOf("ssl") == 0) {
                    strSubstring3 = str3.substring(4);
                } else if (str3.indexOf("Ssl") == 0) {
                    strSubstring3 = str3.substring(4);
                } else if (str3.indexOf("HDRDefinition") == 0) {
                    strSubstring4 = str3.substring(14);
                } else if (str3.indexOf("FileType") == 0) {
                    strSubstring5 = str3.substring(9);
                } else if (str3.indexOf("UnionInfo") == 0) {
                    strSubstring6 = str3.substring(10);
                } else if (str3.indexOf("DrmExpireTimestamp") == 0) {
                    strSubstring7 = str3.substring(19);
                }
            }
        } else {
            strSubstring = null;
            strSubstring2 = null;
            strSubstring3 = null;
            strSubstring4 = null;
            strSubstring5 = null;
            strSubstring6 = null;
            strSubstring7 = null;
        }
        sb.append(str);
        if (!TextUtils.isEmpty(strSubstring8)) {
            c = 0;
            sb.append(String.format("/%s", strSubstring8));
        } else {
            c = 0;
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            Object[] objArr = new Object[1];
            objArr[c] = strSubstring;
            sb.append(String.format("/%s", objArr));
        }
        if (!TextUtils.isEmpty(strSubstring2)) {
            Object[] objArr2 = new Object[1];
            objArr2[c] = strSubstring2;
            sb.append(String.format("/%s", objArr2));
        }
        if (!TextUtils.isEmpty(strSubstring3)) {
            Object[] objArr3 = new Object[1];
            objArr3[c] = strSubstring3;
            sb.append(String.format("/%s", objArr3));
        }
        if (!TextUtils.isEmpty(strSubstring4)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hdr_");
            sb2.append(strSubstring4);
            String strRelease = StringBuilderCache.release(sb2);
            c = 0;
            sb.append(String.format("/%s", strRelease));
        }
        if (!TextUtils.isEmpty(strSubstring5)) {
            Object[] objArr4 = new Object[1];
            objArr4[c] = strSubstring5;
            sb.append(String.format("/%s", objArr4));
        }
        if (!TextUtils.isEmpty(strSubstring6)) {
            Object[] objArr5 = new Object[1];
            objArr5[c] = strSubstring6;
            sb.append(String.format("/%s", objArr5));
        }
        if (!TextUtils.isEmpty(strSubstring7)) {
            Object[] objArr6 = new Object[1];
            objArr6[c] = strSubstring7;
            sb.append(String.format("/%s", objArr6));
        }
        return sb.toString();
    }

    public final synchronized void LJ(String str, String str2, VideoModel videoModel) {
        if (this.LIZ != null && str != null && str2 != null) {
            C469550IMs c469550IMs = new C469550IMs();
            c469550IMs.LIZ = videoModel;
            c469550IMs.LIZIZ = SystemClock.elapsedRealtime();
            LIZLLL(str, str2, c469550IMs);
        }
    }

    public final synchronized void LIZLLL(String str, String str2, C469550IMs c469550IMs) {
        String strLIZJ = LIZJ(str, str2);
        if (TextUtils.isEmpty(strLIZJ)) {
            return;
        }
        this.LIZ.put(strLIZJ, c469550IMs);
        if (this.LIZ.size() > LIZLLL) {
            long j = Long.MAX_VALUE;
            String key = null;
            for (Map.Entry<String, C469550IMs> entry : this.LIZ.entrySet()) {
                long j2 = entry.getValue().LIZIZ;
                if (j2 < j) {
                    key = entry.getKey();
                    j = j2;
                }
            }
            if (key != null) {
                this.LIZ.remove(key);
            }
        }
    }
}
