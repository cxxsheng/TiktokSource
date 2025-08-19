package X;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ug.sdk.luckycat.impl.xbridge.BridgeScheduleStrategy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152410fzA extends XCoreBridgeMethod {
    public static final Map<String, String> b = MapsKt__MapsKt.mapOf(TuplesKt.to("mp4", "video/mp4"), TuplesKt.to("jpg", "image/jpeg"), TuplesKt.to("png", "image/png"));
    public final String a = "luckyDogSaveMediaToPhotosAlbum";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final boolean canRunInBackground() {
        List<String> listLIZ;
        C541650L6a strategySettings = BridgeScheduleStrategy.INSTANCE.getStrategySettings();
        if (strategySettings != null && (listLIZ = strategySettings.LIZ()) != null) {
            return listLIZ.contains(this.a);
        }
        return super.canRunInBackground();
    }

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str == null) {
            Intrinsics.throwNpe();
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0) {
            return "";
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(final XReadableMap xReadableMap, final XBridgeMethod.Callback callback, final XBridgePlatformType xBridgePlatformType) {
        RunnableC436420GxB.LIZ(new Runnable(xReadableMap, callback, xBridgePlatformType) { // from class: X.0fzC
            public CallbackRunnable _d_p;
            public final /* synthetic */ XReadableMap b;
            public final /* synthetic */ XBridgeMethod.Callback c;

            /* JADX WARN: Removed duplicated region for block: B:66:0x01cd  */
            /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 488
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1152430fzC.run():void");
            }
        });
    }
}
