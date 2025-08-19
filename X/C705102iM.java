package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C705102iM {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static JsonObject LIZIZ;

    public static JsonObject LIZ(Context context, String str) {
        AtomicBoolean atomicBoolean = LIZ;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            System.nanoTime();
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                Intrinsics.checkExpressionValueIsNotNull(inputStreamOpen, "assetManager.open(configFileName)");
                LIZIZ = (JsonObject) new Gson().fromJson(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpen))), JsonObject.class);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.loc50", "gcon2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return LIZIZ;
    }
}
