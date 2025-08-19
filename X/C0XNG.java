package X;

import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.business.viewinfo.model.ReplayViewNode;
import com.bytedance.android.replay.util.StackUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0XNG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNG {
    public static final int LIZJ(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0;
    }

    public static final String LIZIZ(Map<String, Integer> printSelf) {
        Intrinsics.checkNotNullParameter(printSelf, "$this$printSelf");
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, Integer> entry : printSelf.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue().intValue());
            sb.append(',');
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer().apply {\n …       }\n    }.toString()");
        return string;
    }

    public static final void LIZLLL(ByteArrayOutputStream write, C0XNS r) throws IOException {
        Intrinsics.checkNotNullParameter(write, "$this$write");
        Intrinsics.checkNotNullParameter(r, "r");
        try {
            String string = r.toString();
            Charset charset = Charsets.UTF_8;
            if (string != null) {
                byte[] bytes = string.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                write.write(bytes);
                write.write(10);
                String string2 = r.LIZ.toString();
                if (string2 != null) {
                    byte[] bytes2 = string2.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
                    write.write(bytes2);
                    write.write(10);
                    ReplayViewNode.LJJJJJ.getClass();
                    String strLIZIZ = LIZIZ(ReplayViewNode.LJJJJI);
                    if (strLIZIZ != null) {
                        byte[] bytes3 = strLIZIZ.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes3, "(this as java.lang.String).getBytes(charset)");
                        write.write(bytes3);
                        write.write(10);
                        C0XN9.LJIIZILJ.getClass();
                        String strLIZIZ2 = LIZIZ(C0XN9.LJIILLIIL);
                        if (strLIZIZ2 != null) {
                            byte[] bytes4 = strLIZIZ2.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes4, "(this as java.lang.String).getBytes(charset)");
                            write.write(bytes4);
                            write.write(10);
                            byte[] bytes5 = "customized start".getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes5, "(this as java.lang.String).getBytes(charset)");
                            write.write(bytes5);
                            write.write(10);
                            for (C437370Gyi c437370Gyi : r.LIZIZ) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(c437370Gyi.LIZ);
                                sb.append(" start");
                                String strRelease = StringBuilderCache.release(sb);
                                Charset charset2 = Charsets.UTF_8;
                                if (strRelease != null) {
                                    byte[] bytes6 = strRelease.getBytes(charset2);
                                    Intrinsics.checkNotNullExpressionValue(bytes6, "(this as java.lang.String).getBytes(charset)");
                                    write.write(bytes6);
                                    write.write(10);
                                    String string3 = c437370Gyi.toString();
                                    if (string3 != null) {
                                        byte[] bytes7 = string3.getBytes(charset2);
                                        Intrinsics.checkNotNullExpressionValue(bytes7, "(this as java.lang.String).getBytes(charset)");
                                        write.write(bytes7);
                                        write.write(10);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(c437370Gyi.LIZ);
                                        sb2.append(" end");
                                        String strRelease2 = StringBuilderCache.release(sb2);
                                        if (strRelease2 != null) {
                                            byte[] bytes8 = strRelease2.getBytes(charset2);
                                            Intrinsics.checkNotNullExpressionValue(bytes8, "(this as java.lang.String).getBytes(charset)");
                                            write.write(bytes8);
                                            write.write(10);
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                        }
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                }
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.rep2.uti.ExtKt", "wr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Object obj, Object obj2, String actionName) {
        AFLambdaS378S0000000_20 valueToString = AFLambdaS378S0000000_20.get$arr$(21);
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(valueToString, "valueToString");
        if (ReplayContext.LJFF.LJIIIZ && (!Intrinsics.areEqual(obj, obj2))) {
            String strLIZIZ = StackUtil.LIZIZ(30);
            Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(actionName);
            sb.append(" with ");
            sb.append((String) valueToString.invoke(obj2));
            sb.append(", ");
            sb.append(strLIZIZ);
            function3.invoke(4, "replay", StringBuilderCache.release(sb));
        }
        if (!Intrinsics.areEqual(obj, obj2)) {
            C0XNK.LJII.LJIILIIL(actionName, ReplayContext.LJFF.LJIIIZ, valueToString.invoke(obj2));
        }
    }
}
