package X;

import android.media.MediaCodecInfo;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.0wgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794480wgl {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ = "video/avc";
    public final MediaCodecInfo.CodecProfileLevel LJFF = null;

    public final String toString() throws SecurityException {
        SparseArray<String> sparseArray;
        String strValueOf;
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoEncodeConfig{width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", bitrate=");
        sb.append(this.LIZJ);
        sb.append(", framerate=");
        sb.append(30);
        sb.append(", iframeInterval=");
        sb.append(1);
        sb.append(", codecName='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mimeType='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", codecProfileLevel=");
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = this.LJFF;
        if (codecProfileLevel == null) {
            strRelease = "";
        } else {
            String strValueOf2 = null;
            if (C1794110wgA.LIZIZ.size() == 0 || C1794110wgA.LIZJ.size() == 0) {
                for (Field field : MediaCodecInfo.CodecProfileLevel.class.getFields()) {
                    if ((field.getModifiers() & 24) != 0) {
                        String name = field.getName();
                        if (name.startsWith("AVCProfile")) {
                            sparseArray = C1794110wgA.LIZIZ;
                        } else if (name.startsWith("AVCLevel")) {
                            sparseArray = C1794110wgA.LIZJ;
                        } else if (name.startsWith("AACObject")) {
                            sparseArray = C1794110wgA.LIZ;
                        }
                        try {
                            sparseArray.put(field.getInt(null), name);
                        } catch (IllegalAccessException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.ScreenRecordUtils", "initProfileLevels", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                            BdpLogger.printStacktrace(e);
                        }
                    }
                }
            }
            SparseArray<String> sparseArray2 = C1794110wgA.LIZIZ;
            int iIndexOfKey = sparseArray2.indexOfKey(codecProfileLevel.profile);
            if (iIndexOfKey >= 0) {
                strValueOf = sparseArray2.valueAt(iIndexOfKey);
            } else {
                strValueOf = null;
            }
            SparseArray<String> sparseArray3 = C1794110wgA.LIZJ;
            int iIndexOfKey2 = sparseArray3.indexOfKey(codecProfileLevel.level);
            if (iIndexOfKey2 >= 0) {
                strValueOf2 = sparseArray3.valueAt(iIndexOfKey2);
            }
            if (strValueOf == null) {
                strValueOf = String.valueOf(codecProfileLevel.profile);
            }
            if (strValueOf2 == null) {
                strValueOf2 = String.valueOf(codecProfileLevel.level);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strValueOf);
            sb2.append('-');
            sb2.append(strValueOf2);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1794480wgl(int i, int i2, int i3, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
    }
}
