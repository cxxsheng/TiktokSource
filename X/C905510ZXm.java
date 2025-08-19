package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0ZXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905510ZXm {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0ZXs] */
    public static C905570ZXs LIZ(ILivePlayerClient iLivePlayerClient) {
        Object objectOption;
        JSONObject jSONObject = null;
        if (iLivePlayerClient != null) {
            objectOption = iLivePlayerClient.getObjectOption(225);
        } else {
            objectOption = null;
        }
        if (objectOption instanceof JSONObject) {
            jSONObject = (JSONObject) objectOption;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (jSONObject != null) {
            ?? c905570ZXs = new C905570ZXs();
            c905570ZXs.LIZIZ = jSONObject.optInt("enable_c2_codec", -1);
            c905570ZXs.LIZJ = jSONObject.optInt("enable_block_mode", -1);
            c905570ZXs.LIZLLL = jSONObject.optInt("enable_mediacodec_async_output", -1);
            c905570ZXs.LJ = jSONObject.optInt("media_codec_error", -1);
            c905570ZXs.LJFF = jSONObject.optLong("media_codec_error_timestamp", -1L);
            c905570ZXs.LJI = jSONObject.optInt("enable_hardwarebuffer_callback", -1);
            String strOptString = jSONObject.optString("actual_codec_name", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            c905570ZXs.LJII = strOptString;
            c905570ZXs.LIZ = jSONObject;
            objectRef.element = c905570ZXs;
        }
        return (C905570ZXs) objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.bytedance.android.livesdk.player.LivePlayerClient r8, X.C905570ZXs r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "player"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            r6 = 1
            r3 = 0
            if (r1 < r0) goto L1b
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r8.getRenderView()
            boolean r0 = r0 instanceof android.view.SurfaceView
            if (r0 != 0) goto L7e
            r6 = 2
        L1b:
            com.bytedance.android.live.player.api.IPlayerFeature$Companion r2 = com.bytedance.android.live.player.api.IPlayerFeature.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r10)
            java.lang.String r0 = "_reason"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.player.api.IPlayerFeature r0 = r2.featureIntValue(r0, r3, r6)
            r8.registerPlayerFeature(r0)
            if (r9 == 0) goto L9e
            org.json.JSONObject r0 = r9.LIZ
            if (r0 == 0) goto L9e
            java.util.Iterator r7 = r0.keys()
            if (r7 == 0) goto L9e
        L40:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r5 = r7.next()
            java.lang.String r5 = (java.lang.String) r5
            com.bytedance.android.live.player.api.IPlayerFeature$Companion r4 = com.bytedance.android.live.player.api.IPlayerFeature.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r10)
            r0 = 95
            r1.append(r0)
            r1.append(r5)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            org.json.JSONObject r0 = r9.LIZ
            if (r0 == 0) goto L6b
            java.lang.String r1 = r0.optString(r5)
            if (r1 != 0) goto L6d
        L6b:
            java.lang.String r1 = ""
        L6d:
            r4.getClass()
            java.lang.String r0 = "feature"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0ZYH r0 = new X.0ZYH
            r0.<init>(r2, r3, r1)
            r8.registerPlayerFeature(r0)
            goto L40
        L7e:
            int r0 = X.C915100ZoP.LIZIZ()
            if (r0 != 0) goto L86
            r6 = 3
            goto L1b
        L86:
            if (r9 == 0) goto L9b
            int r0 = r9.LIZ()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 == 0) goto L9b
            int r6 = r1.intValue()
            goto L1b
        L9b:
            r6 = 0
            goto L1b
        L9e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = " : "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905510ZXm.LIZIZ(com.bytedance.android.livesdk.player.LivePlayerClient, X.0ZXs, java.lang.String):java.lang.String");
    }
}
