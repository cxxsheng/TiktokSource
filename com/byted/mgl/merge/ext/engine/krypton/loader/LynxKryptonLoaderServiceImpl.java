package com.byted.mgl.merge.ext.engine.krypton.loader;

import X.C485420Iu1;
import android.graphics.Bitmap;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLoaderService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS194S1200000_47;
import kotlin.jvm.internal.ALambdaS243S1100000_51;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class LynxKryptonLoaderServiceImpl extends KryptonLoaderService {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final ExecutorService ioThreadPool;
    public final JsLoaderBase jsLoaderBase;
    public final boolean useStreamLoad;

    public static final class Companion {
    }

    private final boolean hasScheme(String str) {
        if (Regex.find$default(new Regex("^[a-zA-Z]+://"), str, 0, 2, null) == null) {
            return false;
        }
        return true;
    }

    public final String truncatePath(String str) {
        if (str != null && str.length() > 200) {
            String strSubstring = str.substring(0, CameraPositionSearchWaitTime.DEFAULT);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }

    private final byte[] decodeDataUrl(String str) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "base64,", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            BdpLogger.w("KryptonLoaderServiceImpl", "data url decode not base64");
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strSubstring = str.substring(iIndexOf$default + 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data url decode cost ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("ms");
            BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            return bArrDecode;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data url decode throw exception ");
            sb2.append(e);
            BdpLogger.w("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2));
            return null;
        }
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public String redirectUrl(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_redirectUrl, null or empty url");
            return "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null)) {
            BdpLogger.i("KryptonLoaderServiceImpl", "loader_redirectUrl, data url");
            return str;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            String strValueOf = String.valueOf(this.jsLoaderBase.redirectUrl(str));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loader_redirectUrl, from ");
            sb.append(str);
            sb.append(", to ");
            sb.append(strValueOf);
            BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            return strValueOf;
        }
        BdpLogger.i("KryptonLoaderServiceImpl", "loader_redirectUrl, http or https url");
        return str;
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public byte[] loadUrlSync(String str) {
        boolean z;
        JsLoaderBase.AsyncLoadData orThrow;
        byte[] bArr;
        String string;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null)) {
            byte[] bArrDecodeDataUrl = decodeDataUrl(str);
            if (bArrDecodeDataUrl == null) {
                BdpLogger.e("KryptonLoaderServiceImpl", "loader_loadUrlSync data url decode null");
            }
            return bArrDecodeDataUrl;
        }
        if (hasScheme(str)) {
            try {
                orThrow = this.jsLoaderBase.asyncLoadPkgFile(str).getOrThrow();
                bArr = orThrow.data;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loader_loadUrlSync asyncLoadPkgFile, exception: ");
                sb.append(e);
                BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            }
            if (bArr != null) {
                return bArr;
            }
            if (orThrow.file != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loader_loadUrlSync asyncLoadPkgFile return file path: ");
                File file = orThrow.file;
                Intrinsics.checkNotNull(file);
                sb2.append(file.getPath());
                BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2));
                File file2 = orThrow.file;
                Intrinsics.checkNotNull(file2);
                return FilesKt__FileReadWriteKt.readBytes(file2);
            }
            IOException iOException = orThrow.err;
            if (iOException != null) {
                string = iOException.toString();
            } else {
                string = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loader_loadUrlSync asyncLoadPkgFile, path:");
            sb3.append(str);
            sb3.append(", error:");
            sb3.append(string);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("loader_loadUrlSync asyncLoadPkgFile url:");
            sb4.append(str);
            sb4.append(" fail");
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb4));
            return null;
        }
        try {
            byte[] bArr2 = this.jsLoaderBase.loadPkgFileData(str, true, false).getOrThrow().data;
            if (bArr2 != null) {
                return bArr2;
            }
        } catch (Exception e2) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("loader_loadUrlSync loadPkgFileData exception: ");
            sb5.append(e2);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb5));
        }
        BdpLogger.e("KryptonLoaderServiceImpl", "loader_loadUrlSync loadPkgFileData url:" + str + " fail");
        return null;
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public void loadUrlWithDataResolver(final String str, final KryptonLoaderService.DataResolver dataResolver) {
        this.ioThreadPool.execute(new Runnable() { // from class: com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonLoaderServiceImpl.loadUrlWithDataResolver.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LynxKryptonLoaderServiceImpl.this.loadUrlWithDataResolverOnIOThread(str, dataResolver);
            }
        });
    }

    public LynxKryptonLoaderServiceImpl(BdpAppContext appContext, JsLoaderBase jsLoaderBase) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsLoaderBase, "jsLoaderBase");
        this.appContext = appContext;
        this.jsLoaderBase = jsLoaderBase;
        this.ioThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(5);
        appContext.getApplicationContext();
        this.useStreamLoad = C485420Iu1.LIZ(false, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.KRYPTON_USE_STREAM_LOAD);
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public void loadUrlWithImageResolver(final String str, final KryptonLoaderService.ImageResolver imageResolver) {
        if (imageResolver == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithImageResolver resolver null");
        } else if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithImageResolver url empty");
            imageResolver.reject("url empty");
        } else {
            loadUrlWithDataResolver(str, new KryptonLoaderService.DataResolver() { // from class: com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonLoaderServiceImpl.loadUrlWithImageResolver.1
                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public void reject(String str2) {
                    imageResolver.reject(str2);
                }

                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public void resolve(byte[] bArr, int i, int i2) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                    if (bArr != null) {
                        try {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
                        } catch (Exception e) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("decode data url failed, throw exception ");
                            sb.append(e);
                            KryptonLLog.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
                        }
                    } else {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
                    }
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loader_loadUrlWithImageResolver success, url：");
                        sb2.append(LynxKryptonLoaderServiceImpl.this.truncatePath(str));
                        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2));
                        imageResolver.resolve(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("load image with empty bitmap, url: ");
                    sb3.append(LynxKryptonLoaderServiceImpl.this.truncatePath(str));
                    BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb3));
                    imageResolver.reject("Empty bitmap !!!");
                }
            });
        }
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public void loadUrlWithStreamDelegate(String str, final KryptonLoaderService.StreamDelegate streamDelegate) {
        if (streamDelegate == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate delegate null");
            return;
        }
        if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate url empty");
            streamDelegate.onError("url empty");
            return;
        }
        if (!this.useStreamLoad || (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null))) {
            loadUrlWithDataResolver(str, new KryptonLoaderService.DataResolver() { // from class: com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonLoaderServiceImpl.loadUrlWithStreamDelegate.1
                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public void reject(String str2) {
                    streamDelegate.onError(str2);
                }

                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public void resolve(byte[] bArr, int i, int i2) {
                    if (bArr != null) {
                        streamDelegate.onStart(bArr.length);
                        streamDelegate.onData(bArr, 0, bArr.length);
                        streamDelegate.onEnd();
                        return;
                    }
                    streamDelegate.onError("bytes empty");
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader_loadUrlWithStreamDelegate, url=");
        sb.append(str);
        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain<N> map = chainCreate.map(new ALambdaS194S1200000_47(this, str, streamDelegate, 0));
        final ALambdaS983S0100000_47 aLambdaS983S0100000_47 = new ALambdaS983S0100000_47(streamDelegate, 0);
        map.catchJava(Exception.class, new ICnCall() { // from class: com.byted.mgl.merge.ext.engine.krypton.loader.LynxKryptonLoaderServiceImpl$loadUrlWithStreamDelegate$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Exception param, Flow flow) {
                Function2 function2 = aLambdaS983S0100000_47;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void loadUrlWithDataResolverOnIOThread(String str, KryptonLoaderService.DataResolver dataResolver) {
        String realPath;
        if (dataResolver == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithDataResolver resolver null");
            return;
        }
        if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithDataResolver url empty");
            dataResolver.reject("url empty");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader_loadUrlWithDataResolver url：");
        sb.append(truncatePath(str));
        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
        if (StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null)) {
            byte[] bArrDecodeDataUrl = decodeDataUrl(str);
            if (bArrDecodeDataUrl != null) {
                dataResolver.resolve(bArrDecodeDataUrl, 0, bArrDecodeDataUrl.length);
                return;
            } else {
                dataResolver.reject("data url decode null");
                return;
            }
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            if (this.appContext.getAppInfo().isSCGame() && StringsKt__StringsJVMKt.startsWith$default(str, "scfile://", false, 2, null)) {
                try {
                    realPath = ((PathService) this.appContext.getService(PathService.class)).toRealPath(str);
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("convert ");
                        sb2.append(str);
                        sb2.append(" to ");
                        sb2.append(realPath);
                        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2));
                    } catch (Exception e) {
                        e = e;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("try to get realPath failed: ");
                        sb3.append(e);
                        BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb3));
                        JsLoaderBase jsLoaderBase = this.jsLoaderBase;
                        Intrinsics.checkNotNull(realPath);
                        jsLoaderBase.asyncLoadPkgFile(realPath).map(new ALambdaS243S1100000_51(dataResolver, str, 1)).start();
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    realPath = str;
                }
            } else {
                realPath = str;
            }
            JsLoaderBase jsLoaderBase2 = this.jsLoaderBase;
            Intrinsics.checkNotNull(realPath);
            jsLoaderBase2.asyncLoadPkgFile(realPath).map(new ALambdaS243S1100000_51(dataResolver, str, 1)).start();
            return;
        }
        this.jsLoaderBase.asyncLoadUrl(str).map(new ALambdaS243S1100000_51(dataResolver, str, 0)).start();
    }
}
