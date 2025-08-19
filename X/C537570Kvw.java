package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0Kvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537570Kvw extends AbstractC537530Kvs {
    public final int d = 2;
    public int e;
    public final TransmitHandler f;

    public C537570Kvw() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CaptureScreenshotMethodIDL_<init>_mainHandler");
        this.f = transmitHandler;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
    public final void LIZJ(final CompletionBlock completionBlock, final String str, final String str2) throws Throwable {
        int fixedScreenWidth = ScreenUtils.getFixedScreenWidth(C840820Wrt.LIZJ());
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(C840820Wrt.LIZJ());
        AhaUtil.Companion.getClass();
        Bitmap bitmapLJII = C2293861Ejl.LJII(fixedScreenWidth, fullScreenHeight, str2);
        if (bitmapLJII == null) {
            int i = this.e + 1;
            this.e = i;
            if (i <= this.d) {
                this.f.postDelayed(new Runnable() { // from class: X.0Kvx
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.a.LIZJ(completionBlock, str, str2);
                    }
                }, 1000L);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decodeImage2Base64 bitmap is null after retry ");
            sb.append(this.e);
            sb.append(" times");
            String strRelease = StringBuilderCache.release(sb);
            ALog.e("CaptureScreenshotMethodIDL", strRelease);
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, strRelease, null, 4, null);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = null;
        try {
            bitmapLJII.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            ?? EncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(EncodeToString, "encodeToString(...)");
            objectRef.element = EncodeToString;
            bitmapLJII.recycle();
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, new InterfaceC537540Kvt(str, objectRef) { // from class: X.01a4
                public String LIZ;
                public String LIZIZ;
                public final /* synthetic */ String LIZJ;
                public final /* synthetic */ Ref.ObjectRef<String> LIZLLL;

                @Override // X.InterfaceC537540Kvt
                public final String getKey() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC537540Kvt
                public final String getScreenshot() {
                    return this.LIZIZ;
                }

                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    JSONObject jSONObject;
                    Map<String, Object> mapConvert = convert();
                    if (mapConvert == null || (jSONObject = FormatExtensionKtKt.toJSONObject(mapConvert)) == null) {
                        return new JSONObject();
                    }
                    return jSONObject;
                }

                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("key", this.LIZJ), TuplesKt.to("screenshot", this.LIZLLL.element));
                }

                @Override // X.InterfaceC537540Kvt
                public final void setKey(String str3) {
                    this.LIZ = str3;
                }

                @Override // X.InterfaceC537540Kvt
                public final void setScreenshot(String str3) {
                    this.LIZIZ = str3;
                }

                {
                    this.LIZJ = str;
                    this.LIZLLL = objectRef;
                    this.LIZ = str;
                    this.LIZIZ = objectRef.element;
                }
            }, null, 2, null);
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.ah.uti.scr.cap5", "decima2bas2", "java/lang/Throwable", ProfileManager.VERSION);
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
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) throws Throwable {
        byte[] bArrDecode;
        byte[] bArrDecode2;
        InterfaceC537560Kvv params = (InterfaceC537560Kvv) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Number type2 = params.getType();
        if (Intrinsics.areEqual((Object) type2, (Object) 0)) {
            AhaUtil.Companion.getClass();
            C0WV5.LIZ(new C0WV7() { // from class: X.0Kvr
                @Override // X.C0WV7
                public final void onFailure() {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "capture failed", null, 4, null);
                }

                @Override // X.C0WV7
                public final void onSuccess(Bitmap bitmap) {
                    String input;
                    byte[] bArrEncode;
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    C537570Kvw c537570Kvw = this.LIZ;
                    Context contextLIZJ = C840820Wrt.LIZJ();
                    c537570Kvw.getClass();
                    if (contextLIZJ != null) {
                        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextLIZJ), "screenshot");
                        file.mkdirs();
                        try {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("screen_shot");
                            sb.append('_');
                            sb.append(System.currentTimeMillis());
                            sb.append(".png");
                            File file2 = new File(file, StringBuilderCache.release(sb));
                            C1120920fAN.LIZLLL(100, Bitmap.CompressFormat.PNG, bitmap, file2);
                            input = file2.getPath();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.scr.cap5", "saimg", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else {
                        input = null;
                    }
                    if (input != null && input.length() != 0) {
                        AhaUtil.Companion.getClass();
                        Intrinsics.checkNotNullParameter(input, "input");
                        byte[] bytes = input.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        if (bytes.length == 0) {
                            bArrEncode = new byte[0];
                        } else {
                            bArrEncode = Base64.encode(bytes, 2);
                            Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC537540Kvt(StringsKt__StringsJVMKt.decodeToString(bArrEncode)) { // from class: X.01a3
                            public String LIZ;
                            public String LIZIZ;
                            public final /* synthetic */ String LIZJ;

                            @Override // X.InterfaceC537540Kvt
                            public final String getKey() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC537540Kvt
                            public final String getScreenshot() {
                                return this.LIZIZ;
                            }

                            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key", this.LIZJ));
                            }

                            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                JSONObject jSONObject;
                                Map<String, Object> mapConvert = convert();
                                if (mapConvert == null || (jSONObject = FormatExtensionKtKt.toJSONObject(mapConvert)) == null) {
                                    return new JSONObject();
                                }
                                return jSONObject;
                            }

                            @Override // X.InterfaceC537540Kvt
                            public final void setKey(String str) {
                                this.LIZ = str;
                            }

                            @Override // X.InterfaceC537540Kvt
                            public final void setScreenshot(String str) {
                                this.LIZIZ = str;
                            }

                            {
                                this.LIZJ = str;
                                this.LIZ = str;
                            }
                        }, null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "save screenshot failed", null, 4, null);
                }
            });
            return;
        }
        if (Intrinsics.areEqual((Object) type2, (Object) 1)) {
            String key = params.getKey();
            if (key != null && key.length() != 0) {
                AhaUtil.Companion.getClass();
                if (key != null && key.length() != 0) {
                    bArrDecode2 = Base64.decode(key, 2);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
                } else {
                    bArrDecode2 = new byte[0];
                }
                String strDecodeToString = StringsKt__StringsJVMKt.decodeToString(bArrDecode2);
                if (strDecodeToString.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "path is empty", null, 4, null);
                    return;
                } else {
                    LIZJ(callback, key, strDecodeToString);
                    return;
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "key is empty", null, 4, null);
            return;
        }
        if (Intrinsics.areEqual((Object) type2, (Object) 2)) {
            final String key2 = params.getKey();
            if (key2 != null && key2.length() != 0) {
                AhaUtil.Companion.getClass();
                if (key2 != null && key2.length() != 0) {
                    bArrDecode = Base64.decode(key2, 2);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                } else {
                    bArrDecode = new byte[0];
                }
                String strDecodeToString2 = StringsKt__StringsJVMKt.decodeToString(bArrDecode);
                if (strDecodeToString2.length() != 0 && new File(strDecodeToString2).exists()) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strDecodeToString2))) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "file delete fail", null, 4, null);
                        return;
                    } else {
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC537540Kvt(key2) { // from class: X.01a5
                            public String LIZ;
                            public String LIZIZ;

                            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                return null;
                            }

                            @Override // X.InterfaceC537540Kvt
                            public final String getKey() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC537540Kvt
                            public final String getScreenshot() {
                                return this.LIZIZ;
                            }

                            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                return new JSONObject();
                            }

                            @Override // X.InterfaceC537540Kvt
                            public final void setKey(String str) {
                                this.LIZ = str;
                            }

                            @Override // X.InterfaceC537540Kvt
                            public final void setScreenshot(String str) {
                                this.LIZIZ = str;
                            }

                            {
                                this.LIZ = key2;
                            }
                        }, null, 2, null);
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "path is empty or file is not exist", null, 4, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "key is empty", null, 4, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type ");
        sb.append(params.getType());
        sb.append(" is not support");
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
    }
}
