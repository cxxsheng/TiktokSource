package com.bytedance.android.live.network.impl.handler;

import X.C1485580oeX;
import X.C651402Zh;
import Y.AConsumerS109S0100000_22;
import android.net.Uri;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_ROOM_SIGNATURE_PARAM;
import com.bytedance.android.livesdk.config.RoomSessionConfig;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import io.reactivex.Flowable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RoomParamHandler {
    public static final RoomParamHandler LIZ = new RoomParamHandler();
    public static final C651402Zh LIZIZ = new C651402Zh(5);
    public static boolean LIZJ;

    @JvmStatic
    public static final String LIZ(String str, String str2) {
        Uri uri;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        String string;
        if (str != null && str2 != null && (uri = Uri.parse(str)) != null && (builderBuildUpon = uri.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("r_signature", str2)) != null && (string = builderAppendQueryParameter.toString()) != null) {
            return string;
        }
        return str;
    }

    @JvmStatic
    public static final String handleGetRequest(String str, String str2) {
        RoomSessionConfig value;
        String queryParameter;
        C651402Zh c651402Zh;
        String str3;
        if (str != null && (value = LIVE_ROOM_SIGNATURE_PARAM.INSTANCE.getValue()) != null && value.LIZ(str2)) {
            Uri uri = Uri.parse(str);
            if (uri == null || uri.isOpaque() || (queryParameter = uri.getQueryParameter("room_id")) == null) {
                queryParameter = "";
            }
            if (queryParameter.length() != 0 && (c651402Zh = LIZIZ) != null && (str3 = (String) c651402Zh.get(queryParameter)) != null && str3.length() > 0) {
                return LIZ(str, str3);
            }
            return str;
        }
        return str;
    }

    @JvmStatic
    public static final void updateRoomSignature(long j, String signature) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Flowable<C1485580oeX> flowableCurrentUserStateChange;
        Intrinsics.checkNotNullParameter(signature, "signature");
        C651402Zh c651402Zh = LIZIZ;
        if (c651402Zh != null) {
            c651402Zh.put(String.valueOf(j), signature);
        }
        LIZ.getClass();
        if (!LIZJ) {
            LIZJ = true;
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (flowableCurrentUserStateChange = iMiddlewareUserCenterUser.currentUserStateChange()) != null) {
                flowableCurrentUserStateChange.LJJI().subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(41), 20), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(42), 20));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0108  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String handlePostRequest(com.bytedance.retrofit2.mime.TypedOutput r11, byte[] r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.network.impl.handler.RoomParamHandler.handlePostRequest(com.bytedance.retrofit2.mime.TypedOutput, byte[], java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
