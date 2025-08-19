package com.bytedance.android.live.broadcastgame.api.xplay;

import X.C639320Ovf;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveCoreUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS312S0000000_15.get$arr$(38));

    public static final void LIZIZ(LiveCore liveCore, C639320Ovf params) {
        Intrinsics.checkNotNullParameter(liveCore, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        JsonObject jsonObject = new JsonObject();
        Lazy lazy = LIZ;
        jsonObject.add("PushBase", GsonProtectorUtils.toJsonTree((Gson) lazy.getValue(), params));
        final String json = GsonProtectorUtils.toJson((Gson) lazy.getValue(), (JsonElement) jsonObject);
        liveCore.updateSdkParams(json, new ILiveStream.ISdkParamsUpdateCallback() { // from class: X.0Oiu
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ISdkParamsUpdateCallback
            public final void onSdkParamsUpdate(ILiveStream.SdkParamsUpdateStatus sdkParamsUpdateStatus) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSdkParams ");
                sb.append(sdkParamsUpdateStatus);
                sb.append(": ");
                sb.append(json);
                sb.append(", stack = ");
                sb.append(Log.getStackTraceString(new Exception()));
                ALogger.i("XplayLiveCoreUtils", StringBuilderCache.release(sb));
            }
        });
    }

    public static final void LIZ(LiveCore liveCore, C639320Ovf out) {
        Intrinsics.checkNotNullParameter(liveCore, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        LiveCore.Builder builder = liveCore.getBuilder();
        out.LJIIJ(Integer.valueOf(builder.getVideoWidth()));
        out.LJII(Integer.valueOf(builder.getVideoHeight()));
        out.LJIIIZ(Integer.valueOf(builder.getVideoCaptureWidth()));
        out.LJIIIIZZ(Integer.valueOf(builder.getVideoCaptureHeight()));
        out.LJFF(Integer.valueOf(builder.getPushBase().capAdaptedQuirks));
        out.LJI(Integer.valueOf(builder.getVideoCaptureWidth()));
        out.LJ(Integer.valueOf(builder.getVideoCaptureHeight()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectSdkParams: ");
        sb.append(out);
        sb.append(", stack = ");
        sb.append(Log.getStackTraceString(new Exception()));
        ALogger.i("XplayLiveCoreUtils", StringBuilderCache.release(sb));
    }
}
