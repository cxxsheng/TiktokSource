package X;

import android.graphics.Bitmap;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0hqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223860hqP extends AbstractC1223870hqQ implements StatefulMethod {
    public final int d = 2;
    public int e;

    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    public final void LIZJ(final String str, final CompletionBlock<InterfaceC1223900hqT> completionBlock) throws Throwable {
        ScreenshotBitmapEditor.INSTANCE.getClass();
        float f = ScreenshotBitmapEditor.LIZLLL / ScreenshotBitmapEditor.LIZJ;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(Math.sqrt(528384.0d / f));
        Bitmap bitmapLIZIZ = ScreenshotBitmapEditor.LIZIZ(iRoundToInt, MathKt__MathJVMKt.roundToInt(iRoundToInt * f), str, true);
        if (bitmapLIZIZ == null) {
            int i = this.e + 1;
            this.e = i;
            if (i <= this.d) {
                QExecutor.INSTANCE.main().postDelayed(new Runnable() { // from class: X.0hqR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.a.LIZJ(str, completionBlock);
                    }
                }, ScreenshotBitmapEditor.LJ);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decodeImage2Base64 bitmap is null after retry ");
            sb.append(this.e);
            sb.append(" times");
            String strRelease = StringBuilderCache.release(sb);
            ALog.e("SSPanelIDL", strRelease);
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, strRelease, null, 4, null);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = null;
        try {
            bitmapLIZIZ.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            ?? EncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(EncodeToString, "encodeToString(...)");
            objectRef.element = EncodeToString;
            bitmapLIZIZ.recycle();
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, new InterfaceC1223900hqT() { // from class: X.01a6
                public String LIZ;

                @Override // X.InterfaceC1223900hqT
                public final String getScreenshot() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    return new JSONObject();
                }

                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("screenshot", objectRef.element));
                }

                @Override // X.InterfaceC1223900hqT
                public final void setScreenshot(String str2) {
                    this.LIZ = str2;
                }
            }, null, 2, null);
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.scr7.js.get106", "decima2bas2", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th;
            }
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws Throwable {
        String strLIZJ;
        InterfaceC1223890hqS params = (InterfaceC1223890hqS) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String ssKey = params.getSsKey();
        if (ssKey.length() != 0 && !Intrinsics.areEqual(ssKey, "9527")) {
            strLIZJ = C781560UeV.LIZJ(ssKey);
        } else {
            Object obj = C781560UeV.LIZ.getSecond().get("ss_path");
            if (obj instanceof String) {
                strLIZJ = (String) obj;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("image path is null, key: ");
            sb.append(ssKey);
            String strRelease = StringBuilderCache.release(sb);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -2, strRelease, null, 4, null);
            ALog.e("SSPanelIDL", strRelease);
        }
        if (strLIZJ != null && strLIZJ.length() != 0) {
            LIZJ(strLIZJ, callback);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("image path is null, key: ");
        sb2.append(ssKey);
        String strRelease2 = StringBuilderCache.release(sb2);
        CompletionBlock.DefaultImpls.onFailure$default(callback, -2, strRelease2, null, 4, null);
        ALog.e("SSPanelIDL", strRelease2);
    }
}
