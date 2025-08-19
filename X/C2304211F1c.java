package X;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.comment.experiment.CommentDetectorExp;
import com.ss.android.ugc.aweme.monitor.Error;
import com.ss.android.ugc.aweme.monitor.FrequencyType;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304211F1c {
    public static final HandlerC2304201F1b LIZ;
    public static final Map<String, C2301771EwW> LIZIZ;

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1F1b
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                Intrinsics.checkNotNullParameter(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "looper");
            }

            public static void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Object obj = msg.getData().get("key");
                if ((obj instanceof String) && obj != null) {
                    Map<String, C2301771EwW> map = C2304211F1c.LIZIZ;
                    C2301771EwW c2301771EwW = (C2301771EwW) ((LinkedHashMap) map).get(obj);
                    if (c2301771EwW == null) {
                        return;
                    }
                    if (C08H4.LIZ[c2301771EwW.LIZIZ.LIZIZ.ordinal()] == 1) {
                        c2301771EwW.LIZLLL.invoke(c2301771EwW.LIZ, Error.NOT_REACH);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CommentDetector: command not reached (");
                        sb.append(c2301771EwW.LIZ);
                        sb.append(')');
                        C1053000dOp.LJFF(StringBuilderCache.release(sb));
                    }
                    map.remove(obj);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CommentDetector_<clinit>_handler");
        LIZ = (HandlerC2304201F1b) transmitHandler;
        LIZIZ = new LinkedHashMap();
    }

    public static String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZJ(String type, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!CommentDetectorExp.LIZ()) {
            return;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentDetector: cancelCommand(");
            sb.append(type);
            sb.append("), but key is null");
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            return;
        }
        String strLIZIZ = LIZIZ(type, str);
        Map<String, C2301771EwW> map = LIZIZ;
        C2301771EwW c2301771EwW = (C2301771EwW) ((LinkedHashMap) map).get(strLIZIZ);
        if (c2301771EwW != null) {
            QmiHandler.removeMessages2(LIZ, c2301771EwW.LIZ.hashCode());
        }
        map.remove(strLIZIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CommentDetector: cancelCommand(");
        sb2.append(strLIZIZ);
        sb2.append(')');
        C1053000dOp.LJ(StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final void LIZLLL(String type, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!CommentDetectorExp.LIZ()) {
            return;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentDetector: reachCommand(");
            sb.append(type);
            sb.append("), but key is null");
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            return;
        }
        String strLIZIZ = LIZIZ(type, str);
        Map<String, C2301771EwW> map = LIZIZ;
        C2301771EwW c2301771EwW = (C2301771EwW) ((LinkedHashMap) map).get(strLIZIZ);
        if (c2301771EwW == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommentDetector: reachCommand(");
            sb2.append(strLIZIZ);
            sb2.append("), not founded");
            C1053000dOp.LJ(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CommentDetector: reachCommand(");
        sb3.append(strLIZIZ);
        sb3.append(')');
        C1053000dOp.LJI(StringBuilderCache.release(sb3));
        if (c2301771EwW.LIZIZ.LIZIZ == FrequencyType.AT_LEAST_ONCE) {
            QmiHandler.removeMessages2(LIZ, c2301771EwW.LIZ.hashCode());
            map.remove(strLIZIZ);
        }
    }

    @JvmStatic
    public static final void LIZ(String type, String str, HashMap<String, String> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!CommentDetectorExp.LIZ()) {
            return;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentDetector: beginDetect(");
            sb.append(type);
            sb.append("), but key is null");
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            return;
        }
        String key = LIZIZ(type, str);
        Map<String, C2301771EwW> map2 = LIZIZ;
        C2301771EwW c2301771EwW = (C2301771EwW) ((LinkedHashMap) map2).get(key);
        if (c2301771EwW == null) {
            Intrinsics.checkNotNullParameter(key, "key");
            AbstractC2304221F1d abstractC2304221F1d = (AbstractC2304221F1d) ((LinkedHashMap) C2304231F1e.LIZ).get(type);
            if (abstractC2304221F1d != null) {
                C2301771EwW c2301771EwWLIZ = abstractC2304221F1d.LIZ(key, map);
                map2.put(key, c2301771EwWLIZ);
                Message messageObtain = Message.obtain();
                messageObtain.what = c2301771EwWLIZ.LIZ.hashCode();
                Bundle bundle = new Bundle();
                bundle.putString("key", c2301771EwWLIZ.LIZ);
                messageObtain.setData(bundle);
                LIZ.sendMessageDelayed(messageObtain, c2301771EwWLIZ.LIZIZ.LIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CommentDetector: beginDetect(");
                sb2.append(type);
                sb2.append(", ");
                sb2.append(key);
                sb2.append(')');
                C1053000dOp.LJI(StringBuilderCache.release(sb2));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("not found type(");
            sb3.append(type);
            sb3.append(") in register table!!");
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
        if (c2301771EwW.LIZIZ.LIZIZ != FrequencyType.AT_MOST_ONCE) {
            return;
        }
        c2301771EwW.LIZLLL.invoke(c2301771EwW.LIZ, Error.MORE_THAN_ONCE);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CommentDetector: command involve more than once in a short time (");
        sb4.append(type);
        sb4.append(", ");
        sb4.append(str);
        sb4.append(')');
        C1053000dOp.LJFF(StringBuilderCache.release(sb4));
        QmiHandler.removeMessages2(LIZ, c2301771EwW.LIZ.hashCode());
        map2.remove(key);
    }
}
