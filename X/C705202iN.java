package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C705202iN {
    public static boolean LIZ;
    public static JsonObject LIZIZ;

    public static JsonObject LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZ) {
            LIZ = true;
            long jNanoTime = System.nanoTime();
            LIZ = true;
            try {
                InputStream inputStreamOpen = context.getAssets().open("ruler_config.json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                LIZIZ = (JsonObject) GsonUtil.getGson().fromJson(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpen))), JsonObject.class);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.pro4.loc50", "gcon2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load config from local cost:");
            sb.append((System.nanoTime() - jNanoTime) / 1000000.0f);
            sb.append("ms");
            StringBuilderCache.release(sb);
        }
        return LIZIZ;
    }
}
