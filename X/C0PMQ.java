package X;

import com.bytedance.android.livesdk.link.model.ILinkMicSignalMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.Regex;

/* renamed from: X.0PMQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMQ {
    public static final C20895016iv LIZ(ILinkMicSignalMessage iLinkMicSignalMessage) {
        String strReplace;
        Intrinsics.checkNotNullParameter(iLinkMicSignalMessage, "<this>");
        String signal = iLinkMicSignalMessage.getSignal();
        if (signal != null && (strReplace = new Regex("\\\\").replace(signal, "")) != null) {
            try {
                return (C20895016iv) Json.getGson().fromJson(strReplace, TypesJVMKt.getJavaType(Reflection.typeOf(C20895016iv.class)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.lin.mo.ili", "glinmic1sig1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return null;
    }
}
