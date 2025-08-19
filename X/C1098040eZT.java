package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0eZT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098040eZT implements Handler.Callback {
    public static final TransmitHandler a;
    public static boolean b;
    public static boolean c;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    static {
        C1098040eZT c1098040eZT = new C1098040eZT();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("NLELogHandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), c1098040eZT);
        QmiHandler.setName2(transmitHandler, "NLELog_<clinit>_nleLogHandler");
        a = transmitHandler;
    }

    public static void LJI(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEMediaJ");
            sb.append(": ");
            sb.append(message);
            String strRelease = StringBuilderCache.release(sb);
            Message messageObtain = Message.obtain();
            messageObtain.what = 17;
            messageObtain.obj = strRelease;
            a.sendMessage(messageObtain);
        }
    }

    public static void LIZ(Message msg) {
        LogLevel level;
        String str;
        String strSubstring;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i != 1) {
            if (i != 17) {
                if (i != 273) {
                    level = LogLevel.LEVEL_DEBUG;
                } else {
                    level = LogLevel.LEVEL_ERROR;
                }
            } else {
                level = LogLevel.LEVEL_WARNING;
            }
        } else {
            level = LogLevel.LEVEL_DEBUG;
        }
        Object obj = msg.obj;
        if ((obj instanceof String) && (str = (String) obj) != null) {
            Intrinsics.checkNotNullParameter(level, "level");
            if (str.length() < 1000) {
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener != null) {
                    nLELoggerListener.onLog(level, str);
                    return;
                }
                return;
            }
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            if (4000 >= bytes.length) {
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 == null) {
                    return;
                }
                nLELoggerListener2.onLog(level, str);
                return;
            }
            int i2 = 1;
            while (4000 < bytes.length) {
                if (4000 >= bytes.length) {
                    strSubstring = new String(bytes, Charsets.UTF_8);
                } else {
                    byte[] bArrCopyOf = Arrays.copyOf(bytes, ReportExperiment.REPORT_RANDOM_MAX);
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(bytes, subLength)");
                    String str2 = new String(bArrCopyOf, Charsets.UTF_8);
                    strSubstring = str2.substring(0, str2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                int i3 = i2 + 1;
                String str3 = String.format("split(%s):%s", Arrays.copyOf(new Object[]{Integer.valueOf(i2), strSubstring}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
                NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                if (nLELoggerListener3 != null) {
                    nLELoggerListener3.onLog(level, str3);
                }
                Intrinsics.checkNotNull(strSubstring);
                byte[] bytes2 = strSubstring.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                bytes = ArraysKt___ArraysJvmKt.copyOfRange(bytes, bytes2.length, bytes.length);
                i2 = i3;
            }
            NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
            if (nLELoggerListener4 == null) {
                return;
            }
            String str4 = String.format("split(%s):%s", Arrays.copyOf(new Object[]{Integer.valueOf(i2), new String(bytes, Charsets.UTF_8)}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(format, *args)");
            nLELoggerListener4.onLog(level, str4);
        }
    }

    public static void LIZJ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZIZ(0, tag, message);
    }

    public static void LJ(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (b) {
            if (i < 0) {
                LJFF("NLEMediaJ", message);
                return;
            }
            return;
        }
        LJFF("NLEMediaJ", message);
    }

    public static void LIZLLL(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(": ");
            sb.append(message);
            String strRelease = StringBuilderCache.release(sb);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = strRelease;
            a.sendMessage(messageObtain);
        }
    }

    public static void LJFF(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(": ");
            sb.append(message);
            String strRelease = StringBuilderCache.release(sb);
            Message messageObtain = Message.obtain();
            messageObtain.what = 273;
            messageObtain.obj = strRelease;
            a.sendMessage(messageObtain);
        }
    }

    public static void LIZIZ(int i, String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (b) {
            if (i < 0) {
                LIZLLL(tag, message);
                return;
            }
            return;
        }
        LIZLLL(tag, message);
    }
}
