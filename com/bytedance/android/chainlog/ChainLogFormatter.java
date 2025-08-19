package com.bytedance.android.chainlog;

import X.C1670340tSX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class ChainLogFormatter {
    public static String LIZ(C1670340tSX info) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = new StringBuilder();
        sb.append(info.LIZIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("<scope:");
        sb2.append(info.LIZJ.getToLog());
        sb2.append('>');
        sb.append(StringBuilderCache.release(sb2));
        if (!StringsKt__StringsKt.isBlank(sb)) {
            sb.append(" ");
        }
        if (!info.LJFF.isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<submsg:");
            sb3.append(CollectionsKt___CollectionsKt.joinToString$default(info.LJFF, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (ChainLogFormatter$format$1$1$1) new Function1<String, CharSequence>() { // from class: com.bytedance.android.chainlog.ChainLogFormatter$format$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('\"');
                    sb4.append(it);
                    sb4.append('\"');
                    return StringBuilderCache.release(sb4);
                }
            }, 30, null));
            sb3.append('>');
            sb.append(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("<module:");
        sb4.append(info.LIZLLL);
        sb4.append('>');
        sb.append(StringBuilderCache.release(sb4));
        if (!info.LJI.LIZ.isEmpty()) {
            try {
                objCreateFailure = new JSONObject(info.LJI.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.chainlog.ChainLogFormatter", "for", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("<params:");
                sb5.append(objCreateFailure);
                sb5.append('>');
                sb.append(StringBuilderCache.release(sb5));
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("<uuid:");
        sb6.append(info.LJIIIIZZ);
        sb6.append('>');
        sb.append(StringBuilderCache.release(sb6));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
