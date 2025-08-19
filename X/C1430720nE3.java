package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430720nE3 extends AbstractC1430730nE4 {
    public static final /* synthetic */ int LJFF = 0;
    public IWsClient LJ;

    @Override // X.InterfaceC1422200n0J
    public final String sendMessage(String msg) {
        int i;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        IWsClient iWsClient = this.LJ;
        if (iWsClient != null && iWsClient.isConnected()) {
            synchronized (this) {
                i = this.LIZLLL;
            }
            if (i == 1) {
                try {
                    IWsClient iWsClient2 = this.LJ;
                    if (iWsClient2 != null) {
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                        byte[] bytes = msg.getBytes(UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        boolValueOf = Boolean.valueOf(iWsClient2.sendMessage(bytes, 1));
                    } else {
                        boolValueOf = null;
                    }
                    Result.m1866constructorimpl(boolValueOf);
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.web3.ttn4", "senme", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
            return "the socket is disconnected";
        }
        return "the socket is disconnected";
    }

    @Override // X.InterfaceC1422200n0J
    public final String sendMessage(byte[] byteData) {
        int i;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(byteData, "byteData");
        IWsClient iWsClient = this.LJ;
        if (iWsClient != null && iWsClient.isConnected()) {
            synchronized (this) {
                i = this.LIZLLL;
            }
            if (i == 1) {
                try {
                    IWsClient iWsClient2 = this.LJ;
                    if (iWsClient2 != null) {
                        boolValueOf = Boolean.valueOf(iWsClient2.sendMessage(byteData, 2));
                    } else {
                        boolValueOf = null;
                    }
                    Result.m1866constructorimpl(boolValueOf);
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.web3.ttn4", "senme", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
            return "the socket is disconnected";
        }
        return "the socket is disconnected";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1430720nE3(Context context, C967890bBY requestTask) {
        super(context, requestTask);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
    }
}
