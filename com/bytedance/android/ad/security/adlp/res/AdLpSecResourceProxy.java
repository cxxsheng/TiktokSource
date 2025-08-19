package com.bytedance.android.ad.security.adlp.res;

import O.O;
import X.AbstractC1518490pVc;
import X.C0HQ6;
import X.C0OCU;
import X.C0WA0;
import X.C1513960pOJ;
import X.C1544500qBZ;
import X.C1545720qDX;
import X.C1561650qdE;
import X.C1572190quE;
import X.C21328318Ry;
import X.C839770WqC;
import X.C839780WqD;
import X.InterfaceC785260UkT;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.security.api.adlp.IAdMobileAISecService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.android.base.runtime.depend.IALogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS103S1300000_44;
import kotlin.jvm.internal.ALambdaS21S1500000_44;
import kotlin.jvm.internal.ALambdaS24S1500000_44;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS620S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdLpSecResourceProxy implements IAdLpSecResourceProxy {
    public static final /* synthetic */ int LJJIIJZLJL = 0;
    public long LIZ;
    public WebView LIZIZ;
    public String LIZJ;
    public String LJ;
    public int LJIIJJI;
    public float LJIIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final List<C21328318Ry> LJIIZILJ;
    public final ReentrantLock LJIJ;
    public String LJIJI;
    public final AtomicBoolean LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final String LJJ;
    public final Lazy LJJI;
    public final AdLpSecResourceManager LJJIFFI;
    public final String LJJII;
    public final String LJJIII;
    public final String LJJIIJ;
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final List<String> LJFF = new ArrayList();
    public final JSONArray LJI = new JSONArray();
    public final JSONArray LJII = new JSONArray();
    public final Map<String, JSONObject> LJIIIIZZ = new LinkedHashMap();
    public final Map<String, JSONObject> LJIIIZ = new LinkedHashMap();
    public final List<Map<String, Object>> LJIIJ = new ArrayList();
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(18));
    public final AtomicBoolean LJIILJJIL = new AtomicBoolean(false);

    public final boolean LJIILIIL() {
        C839780WqD c839780WqD = this.LJJIFFI.LIZ.LIZIZ;
        if (c839780WqD != null && c839780WqD.LIZ) {
            return true;
        }
        return false;
    }

    public final boolean LJIILJJIL() {
        C0OCU c0ocu = this.LJJIFFI.LIZ.LIZJ;
        if (c0ocu != null && c0ocu.LIZ) {
            return true;
        }
        return false;
    }

    public final class SendBase64Image2AdSec {
        public SendBase64Image2AdSec() {
        }

        @JavascriptInterface
        public final void send(String str) {
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "adsec_base64:", false, 2, (Object) null)) {
                String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, "adsec_base64:", 0, false, 6, (Object) null) + 13);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                final String str2 = AdLpSecResourceProxy.this.LJ;
                if (str2 == null) {
                    str2 = "";
                }
                final byte[] it = Base64.decode(strSubstring, 0);
                AdLpSecResourceProxy adLpSecResourceProxy = AdLpSecResourceProxy.this;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                Function2<Boolean, Map<String, ? extends JSONObject>, Unit> function2 = new Function2<Boolean, Map<String, ? extends JSONObject>, Unit>() { // from class: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy$SendBase64Image2AdSec$send$$inlined$let$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Map<String, ? extends JSONObject> map) {
                        Context context;
                        boolean zBooleanValue = bool.booleanValue();
                        Map<String, ? extends JSONObject> map2 = map;
                        WebView webView = AdLpSecResourceProxy.this.LIZIZ;
                        if (webView != null) {
                            context = webView.getContext();
                        } else {
                            context = null;
                        }
                        if (zBooleanValue && context != null) {
                            AdLpSecResourceProxy adLpSecResourceProxy2 = AdLpSecResourceProxy.this;
                            String str3 = str2;
                            byte[] it2 = it;
                            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                            adLpSecResourceProxy2.getClass();
                            try {
                                String strLJIIL = adLpSecResourceProxy2.LJIIL(context);
                                if (strLJIIL != null) {
                                    String fileMd5Name = DigestUtils.md5Hex(it2);
                                    File file = new File(strLJIIL, fileMd5Name);
                                    if (file.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                        file.createNewFile();
                                    }
                                    byte[] bArrLJIIJJI = adLpSecResourceProxy2.LJIIJJI(it2);
                                    if (bArrLJIIJJI != null && FileUtils.saveInputStream(new ByteArrayInputStream(bArrLJIIJJI), strLJIIL, fileMd5Name)) {
                                        if (adLpSecResourceProxy2.LJIILJJIL()) {
                                            Map<String, JSONObject> map3 = adLpSecResourceProxy2.LJIIIIZZ;
                                            Intrinsics.checkExpressionValueIsNotNull(fileMd5Name, "fileMd5Name");
                                            adLpSecResourceProxy2.LJFF(str3, fileMd5Name, map3, map2);
                                        } else if (adLpSecResourceProxy2.LJIILIIL()) {
                                            Map<String, JSONObject> map4 = adLpSecResourceProxy2.LJIIIZ;
                                            Intrinsics.checkExpressionValueIsNotNull(fileMd5Name, "fileMd5Name");
                                            adLpSecResourceProxy2.LJFF(str3, fileMd5Name, map4, map2);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "storeBase64Res", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (!adLpSecResourceProxy.LJIILIIL()) {
                    function2.invoke(Boolean.valueOf(adLpSecResourceProxy.LJIILJJIL()), null);
                    return;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    Bitmap bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(it, 0, it.length);
                    Intrinsics.checkExpressionValueIsNotNull(bitmap, "bitmap");
                    adLpSecResourceProxy.LJIIIIZZ(null, jElapsedRealtime, bitmap, new ALambdaS620S0200000_44(adLpSecResourceProxy, function2, 0));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "shouldStoreBase64Res", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    IALogDepend iALogDepend = C1544500qBZ.LJIIJJI;
                    if (iALogDepend != null) {
                        iALogDepend.e("AdLpSecResourceProxy", message, th);
                    }
                    function2.invoke(Boolean.FALSE, null);
                }
            }
        }
    }

    @Override // com.bytedance.android.ad.security.adlp.res.IAdLpSecResourceProxy
    public final void LIZ(String str) {
        if (str == null) {
            return;
        }
        this.LJ = str;
        if (((ArrayList) this.LJFF).contains(str)) {
            return;
        }
        ((ArrayList) this.LJFF).add(str);
    }

    @Override // com.bytedance.android.ad.security.adlp.res.IAdLpSecResourceProxy
    public final void LIZIZ(WebView webView) {
        C1572190quE.LIZ("AdLpSecResourceProxy", "onCreate");
        this.LIZIZ = webView;
        if (webView != null) {
            webView.addJavascriptInterface(new SendBase64Image2AdSec(), "SendBase64Image2AdSec");
        }
        LJJ(new ALambdaS552S0200000_27(this, webView, 0));
    }

    @Override // com.bytedance.android.ad.security.adlp.res.IAdLpSecResourceProxy
    public final void LIZJ(WebView webView) {
        C1572190quE.LIZ("AdLpSecResourceProxy", "onPageStarted");
        if (this.LJIILL && webView != null) {
            this.LJIJJ.set(false);
        }
    }

    public final void LJJ(final Function0<Unit> function0) {
        ((ExecutorService) this.LJJI.getValue()).submit(new Runnable() { // from class: X.18Fg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a.LJJI.getValue()) {
                    try {
                        function0.invoke();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy$submitIOTaskSafely$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        IALogDepend iALogDepend = C1544500qBZ.LJIIJJI;
                        if (iALogDepend != null) {
                            iALogDepend.e("AdLpSecResourceProxy", "error in io thread", th);
                        }
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.ad.security.adlp.res.IAdLpSecResourceProxy
    public final void LJ(WebView webView) {
        String str;
        C1572190quE.LIZ("AdLpSecResourceProxy", "onPageFinished");
        C839780WqD c839780WqD = this.LJJIFFI.LIZ.LIZIZ;
        if (c839780WqD != null && (str = c839780WqD.LIZLLL) != null && webView != null) {
            webView.evaluateJavascript(str, null);
        }
        if (this.LJIILL && webView != null) {
            this.LJIJJ.set(true);
            LJJ(new ALambdaS569S0200000_44(this, webView, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.LJIJI
            int r0 = r0.length()
            r3 = 0
            if (r0 != 0) goto L21
            java.lang.String r0 = r4.LJJIIJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L1f
            java.lang.String r2 = r4.LJJIIJ
            if (r2 != 0) goto L17
            java.lang.String r2 = ""
        L17:
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r2, r3, r1, r0)
            if (r0 == 0) goto L21
        L1f:
            r4.LJIJI = r5
        L21:
            java.lang.String r0 = r4.LJIJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy.LJIILL(java.lang.String):boolean");
    }

    public final byte[] LJIIJJI(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C0WA0 c0wa0;
        String str;
        if (bArr == null || (c0wa0 = this.LJJIFFI.LIZ.LIZ) == null || (str = c0wa0.LIZ) == null) {
            return null;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(secretKeySpec.getEncoded(), 0, 12);
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArr2 = new byte[bArrDoFinal.length + 12];
        System.arraycopy(ivParameterSpec.getIV(), 0, bArr2, 0, 12);
        System.arraycopy(bArrDoFinal, 0, bArr2, 12, bArrDoFinal.length);
        return bArr2;
    }

    public final String LJIIL(Context context) {
        String absolutePath;
        String str = this.LIZJ;
        if (str != null) {
            return str;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getAbsolutePath()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            String str2 = File.separator;
            sb.append(str2);
            sb.append(".ad_lp_temp_cache");
            sb.append(str2);
            sb.append(this.LJIILIIL.getValue());
            sb.append('-');
            sb.append(this.LJJII);
            String strRelease = StringBuilderCache.release(sb);
            this.LIZJ = strRelease;
            return strRelease;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJIIIZ(android.webkit.WebResourceResponse r11) {
        /*
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream
            r6.<init>()
            r9 = 0
            java.io.InputStream r1 = r11.getData()     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = "response.data"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L29
            int r1 = X.C0HQ6.LIZ(r1, r6)     // Catch: java.lang.Throwable -> L29
            r0 = -1
            if (r1 == r0) goto L27
            byte[] r0 = r6.toByteArray()     // Catch: java.lang.Throwable -> L29
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L29
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L29
            java.io.ByteArrayInputStream r10 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L25
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L25
            goto L45
        L25:
            r0 = move-exception
            goto L2b
        L27:
            r10 = r9
            goto L46
        L29:
            r0 = move-exception
            r5 = r9
        L2b:
            java.lang.String r4 = "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy"
            java.lang.String r3 = "copyWebResponseResource"
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            r6.close()     // Catch: java.lang.Throwable -> L3d
            goto L44
        L3d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L44:
            r10 = r9
        L45:
            r9 = r5
        L46:
            kotlin.Pair r1 = new kotlin.Pair
            android.webkit.WebResourceResponse r3 = new android.webkit.WebResourceResponse
            java.lang.String r4 = r11.getMimeType()
            java.lang.String r5 = r11.getEncoding()
            int r6 = r11.getStatusCode()
            java.lang.String r7 = r11.getReasonPhrase()
            java.util.Map r8 = r11.getResponseHeaders()
            r0 = 0
            if (r9 != 0) goto L68
            java.io.ByteArrayInputStream r9 = new java.io.ByteArrayInputStream
            byte[] r2 = new byte[r0]
            r9.<init>(r2)
        L68:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            android.webkit.WebResourceResponse r4 = new android.webkit.WebResourceResponse
            java.lang.String r5 = r11.getMimeType()
            java.lang.String r6 = r11.getEncoding()
            int r7 = r11.getStatusCode()
            java.lang.String r8 = r11.getReasonPhrase()
            java.util.Map r9 = r11.getResponseHeaders()
            if (r10 != 0) goto L8a
            java.io.ByteArrayInputStream r10 = new java.io.ByteArrayInputStream
            byte[] r0 = new byte[r0]
            r10.<init>(r0)
        L8a:
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r1.<init>(r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy.LJIIIZ(android.webkit.WebResourceResponse):kotlin.Pair");
    }

    public final boolean LJII(MediaType mediaType) {
        C839780WqD c839780WqD;
        ArrayList<String> arrayList;
        boolean zContains$default;
        ArrayList<String> arrayList2;
        boolean zContains$default2;
        if (LJIILJJIL()) {
            C0OCU c0ocu = this.LJJIFFI.LIZ.LIZJ;
            if (c0ocu != null && (arrayList2 = c0ocu.LIZIZ) != null && !arrayList2.isEmpty()) {
                Iterator<String> it = arrayList2.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    String strType = mediaType.type();
                    Intrinsics.checkExpressionValueIsNotNull(strType, "mediaType.type()");
                    String string = StringsKt__StringsKt.trim((CharSequence) strType).toString();
                    if (string != null) {
                        String lowerCase = string.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (Intrinsics.areEqual(lowerCase, "image")) {
                            zContains$default2 = StringsKt__StringsKt.contains$default((CharSequence) next, (CharSequence) "image", false, 2, (Object) null);
                        } else {
                            String strType2 = mediaType.type();
                            Intrinsics.checkExpressionValueIsNotNull(strType2, "mediaType.type()");
                            String string2 = StringsKt__StringsKt.trim((CharSequence) strType2).toString();
                            if (string2 != null) {
                                String lowerCase2 = string2.toLowerCase();
                                Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase()");
                                zContains$default2 = StringsKt__StringsKt.contains$default((CharSequence) next, (CharSequence) lowerCase2, false, 2, (Object) null);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                        if (zContains$default2) {
                            return true;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                return false;
            }
            return false;
        }
        if (LJIILIIL() && (c839780WqD = this.LJJIFFI.LIZ.LIZIZ) != null && (arrayList = c839780WqD.LIZIZ) != null && !arrayList.isEmpty()) {
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                String strType3 = mediaType.type();
                Intrinsics.checkExpressionValueIsNotNull(strType3, "mediaType.type()");
                String string3 = StringsKt__StringsKt.trim((CharSequence) strType3).toString();
                if (string3 != null) {
                    String lowerCase3 = string3.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase3, "(this as java.lang.String).toLowerCase()");
                    if (Intrinsics.areEqual(lowerCase3, "image")) {
                        zContains$default = StringsKt__StringsKt.contains$default((CharSequence) next2, (CharSequence) "image", false, 2, (Object) null);
                    } else {
                        String strType4 = mediaType.type();
                        Intrinsics.checkExpressionValueIsNotNull(strType4, "mediaType.type()");
                        String string4 = StringsKt__StringsKt.trim((CharSequence) strType4).toString();
                        if (string4 != null) {
                            String lowerCase4 = string4.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(lowerCase4, "(this as java.lang.String).toLowerCase()");
                            zContains$default = StringsKt__StringsKt.contains$default((CharSequence) next2, (CharSequence) lowerCase4, false, 2, (Object) null);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                    if (zContains$default) {
                        return true;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[Catch: all -> 0x00d9, TryCatch #0 {all -> 0x00d9, blocks: (B:13:0x0048, B:15:0x0053, B:17:0x0059, B:19:0x005f, B:21:0x0067, B:31:0x0090, B:33:0x0096, B:35:0x00a0, B:22:0x006e, B:24:0x0076, B:25:0x007d, B:27:0x0085), top: B:40:0x0048 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<android.webkit.WebResourceResponse, okhttp3.MediaType> LJIJ(android.webkit.WebResourceRequest r14) {
        /*
            r13 = this;
            X.0qdE r2 = new X.0qdE
            android.net.Uri r0 = r14.getUrl()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "it.url.toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            r2.<init>(r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            java.util.Map r0 = r14.getRequestHeaders()
            r1.<init>(r0)
            r2.LIZIZ = r1
            r0 = 0
            r2.LIZJ = r0
            X.11d9 r0 = new com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter<X.C01JT>() { // from class: X.11d9
                @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
                public final java.lang.String getSettingsKey() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "bdacs_sdk_settings_android"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19585211d9.getSettingsKey():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19585211d9.<init>():void");
                }

                @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
                public final java.lang.Class<X.C01JT> getSettingsModelClass() {
                    /*
                        r1 = this;
                        java.lang.Class<X.01JT> r0 = X.C01JT.class
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19585211d9.getSettingsModelClass():java.lang.Class");
                }

                static {
                    /*
                        X.11d9 r0 = new X.11d9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.11d9) X.11d9.LIZ X.11d9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19585211d9.<clinit>():void");
                }

                @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
                public final X.InterfaceC19585311dA obtainSettingsManager() {
                    /*
                        r1 = this;
                        java.lang.Class<X.11aJ> r0 = X.InterfaceC19567611aJ.class
                        kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                        java.lang.Object r0 = com.bytedance.android.ad.sdk.utils.ExtensionsKt.LIZIZ(r0)
                        X.11aJ r0 = (X.InterfaceC19567611aJ) r0
                        if (r0 == 0) goto L13
                        X.11dA r0 = r0.LIZ()
                        return r0
                    L13:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19585211d9.obtainSettingsManager():X.11dA");
                }
            }
            java.lang.Object r0 = r0.get()
            X.01JT r0 = (X.C01JT) r0
            java.lang.String r4 = "1"
            if (r0 == 0) goto L47
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L47
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r0 = r2.LIZIZ
            if (r0 != 0) goto L3e
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.LIZIZ = r0
        L3e:
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r1 = r2.LIZIZ
            if (r1 == 0) goto L47
            java.lang.String r0 = "x-uc-bypass-token"
            r1.put(r0, r4)
        L47:
            r5 = 0
            com.bytedance.ies.android.base.runtime.network.RequestMethod r1 = com.bytedance.ies.android.base.runtime.network.RequestMethod.GET     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r0 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> Ld9
            com.bytedance.ies.android.base.runtime.depend.INetworkDepend r0 = X.C1561650qdE.LJIIIIZZ     // Catch: java.lang.Throwable -> Ld9
            if (r0 == 0) goto Le6
            X.0qdC r3 = r0.requestForStream(r1, r2)     // Catch: java.lang.Throwable -> Ld9
            if (r3 == 0) goto Le6
            java.util.LinkedHashMap r2 = r3.LIZLLL()     // Catch: java.lang.Throwable -> Ld9
            if (r2 == 0) goto L8e
            java.lang.String r1 = "Content-Type"
            boolean r0 = r2.containsKey(r1)     // Catch: java.lang.Throwable -> Ld9
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r2.get(r1)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Ld9
            goto L8b
        L6e:
            java.lang.String r1 = "content-type"
            boolean r0 = r2.containsKey(r1)     // Catch: java.lang.Throwable -> Ld9
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r2.get(r1)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Ld9
            goto L8b
        L7d:
            java.lang.String r1 = "CONTENT-TYPE"
            boolean r0 = r2.containsKey(r1)     // Catch: java.lang.Throwable -> Ld9
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r2.get(r1)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Ld9
        L8b:
            if (r0 == 0) goto L8e
            goto L90
        L8e:
            java.lang.String r0 = "text/html; charset=UTF-8"
        L90:
            okhttp3.MediaType r2 = okhttp3.MediaType.parse(r0)     // Catch: java.lang.Throwable -> Ld9
            if (r2 == 0) goto Le6
            int r0 = r3.LIZJ()     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r10 = X.C2395081Iid.LIZ(r0)     // Catch: java.lang.Throwable -> Ld9
            if (r10 == 0) goto Le6
            android.webkit.WebResourceResponse r6 = new android.webkit.WebResourceResponse     // Catch: java.lang.Throwable -> Ld9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r0 = r2.type()     // Catch: java.lang.Throwable -> Ld9
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld9
            r0 = 47
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r0 = r2.subtype()     // Catch: java.lang.Throwable -> Ld9
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ld9
            java.nio.charset.Charset r0 = r2.charset()     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r8 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> Ld9
            int r9 = r3.LIZJ()     // Catch: java.lang.Throwable -> Ld9
            java.util.LinkedHashMap r11 = r3.LIZLLL()     // Catch: java.lang.Throwable -> Ld9
            java.io.InputStream r12 = r3.LIZIZ()     // Catch: java.lang.Throwable -> Ld9
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Ld9
            kotlin.Pair r5 = kotlin.TuplesKt.to(r6, r2)     // Catch: java.lang.Throwable -> Ld9
            return r5
        Ld9:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy"
            java.lang.String r0 = "re"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        Le6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy.LJIJ(android.webkit.WebResourceRequest):kotlin.Pair");
    }

    @Override // com.bytedance.android.ad.security.adlp.res.IAdLpSecResourceProxy
    public final void destroy(WebView webView) {
        JSONArray jSONArray;
        String str;
        C1572190quE.LIZ("AdLpSecResourceProxy", "onDestroy");
        this.LJIILJJIL.set(true);
        if (this.LIZLLL.compareAndSet(false, true)) {
            final Context context = webView.getContext();
            LJJ(new Function0<Unit>() { // from class: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy.destroy.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:76:0x026b  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws java.io.IOException, com.bytedance.android.ad.security.adlp.res.IAdLpSecResourceProxy.UploadFileStatusException {
                    /*
                        Method dump skipped, instructions count: 726
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy.AnonymousClass1.invoke():java.lang.Object");
                }
            });
        }
        IAdMobileAISecService iAdMobileAISecService = (IAdMobileAISecService) ServiceManager.getService(IAdMobileAISecService.class);
        if (iAdMobileAISecService != null) {
            C839780WqD c839780WqD = this.LJJIFFI.LIZ.LIZIZ;
            if (c839780WqD == null || (str = c839780WqD.LIZJ) == null) {
                str = "";
            }
            iAdMobileAISecService.release(str);
        }
        this.LIZIZ = null;
        if (LJIILIIL()) {
            String str2 = this.LJJIII;
            String str3 = this.LJJII;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONArray = new JSONArray((Collection) this.LJIIJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "des", "java/lang/Throwable", ProfileManager.VERSION);
                jSONArray = new JSONArray();
            }
            C1513960pOJ.LIZ("web_inspect_status", str2, str3, jSONObject.putOpt("inspect_info", jSONArray.toString()).putOpt("porn_count", Integer.valueOf(this.LJIIJJI)).put("max_score", Float.valueOf(this.LJIIL)));
        }
    }

    public static JSONArray LJIIZILJ(String str, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            JSONArray jSONArray = new JSONArray();
            jSONObject.putOpt(str, jSONArray);
            return jSONArray;
        }
        return jSONArrayOptJSONArray;
    }

    public final JSONObject LJIILLIIL(String str, Map<String, JSONObject> map) throws JSONException {
        JSONObject jSONObject = map.get(str);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("jump_url", str);
                int iIndexOf = ((ArrayList) this.LJFF).indexOf(str);
                if (iIndexOf >= 0) {
                    jSONObject.putOpt("jump_number", Integer.valueOf(iIndexOf + 1));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "obtainInspectJson", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            map.put(str, jSONObject);
        }
        return jSONObject;
    }

    public final AbstractC1518490pVc LJIIJ(byte[] bArr, int i) {
        AbstractC1518490pVc abstractC1518490pVcLIZIZ;
        Integer numLIZJ;
        Integer numLIZJ2;
        String str = this.LJJ;
        if ((!TextUtils.isEmpty(str)) && str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("?encrypt_version=1&report_version=1");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start real upload, retry time == ");
            sb2.append(i);
            sb2.append(", url == ");
            sb2.append(strRelease);
            C1572190quE.LIZ("AdLpSecResourceProxy", StringBuilderCache.release(sb2));
            try {
                C1561650qdE c1561650qdE = new C1561650qdE(strRelease);
                LinkedHashMap<String, Pair<byte[], String>> postBytesPart = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", TuplesKt.to(bArr, "file")));
                Intrinsics.checkNotNullParameter(postBytesPart, "postBytesPart");
                c1561650qdE.LJII = postBytesPart;
                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.put("x-tt-request-tag", "t=1");
                c1561650qdE.LIZIZ = linkedHashMap;
                c1561650qdE.LIZJ = true;
                abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "doUpload", "java/lang/Throwable", ProfileManager.VERSION);
                IALogDepend iALogDepend = C1544500qBZ.LJIIJJI;
                if (iALogDepend != null) {
                    iALogDepend.e("AdLpSecResourceProxy", null, th);
                }
                abstractC1518490pVcLIZIZ = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("request end try time == ");
            sb3.append(i);
            sb3.append(", code == ");
            if (abstractC1518490pVcLIZIZ != null) {
                numLIZJ = abstractC1518490pVcLIZIZ.LIZJ();
            } else {
                numLIZJ = null;
            }
            sb3.append(numLIZJ);
            C1572190quE.LIZ("AdLpSecResourceProxy", StringBuilderCache.release(sb3));
            if (abstractC1518490pVcLIZIZ != null && (numLIZJ2 = abstractC1518490pVcLIZIZ.LIZJ()) != null && numLIZJ2.intValue() == 200) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("upload success, log_id == ");
                sb4.append(abstractC1518490pVcLIZIZ.LIZLLL().get("X-Tt-Logid"));
                C1572190quE.LIZ("AdLpSecResourceProxy", StringBuilderCache.release(sb4));
                return abstractC1518490pVcLIZIZ;
            }
            if (i != 0) {
                return LJIIJ(bArr, i - 1);
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ad.security.adlp.res.IAdLpSecResourceProxy
    public final WebResourceResponse LIZLLL(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
        if (webView != null && webResourceResponse == null && webResourceRequest != null) {
            String method = webResourceRequest.getMethod();
            Intrinsics.checkExpressionValueIsNotNull(method, "request.method");
            Intrinsics.checkExpressionValueIsNotNull(method.toLowerCase(), "(this as java.lang.String).toLowerCase()");
            if (!(!Intrinsics.areEqual(r1, FetchV3Method.METHOD_GET))) {
                C839770WqC c839770WqC = this.LJJIFFI.LIZ.LIZLLL;
                if (c839770WqC != null && c839770WqC.LIZ) {
                    Context context = webView.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
                    String str = this.LJ;
                    if (str == null) {
                        str = "";
                    }
                    WebResourceResponse webResourceResponseLJIJI = LJIJI(context, str, webResourceRequest);
                    if (webResourceResponseLJIJI != null) {
                        Map<String, String> responseHeaders = webResourceResponseLJIJI.getResponseHeaders();
                        Intrinsics.checkExpressionValueIsNotNull(responseHeaders, "responseHeaders");
                        responseHeaders.put("Access-Control-Allow-Origin", "*");
                        return webResourceResponseLJIJI;
                    }
                } else {
                    if (this.LJIILL && !this.LJIJJ.get()) {
                        LJJ(new ALambdaS318S0300000_44(this, webView, webResourceRequest, 0));
                        return webResourceResponse;
                    }
                    LJJ(new ALambdaS103S1300000_44(this.LJ, this, webView, webResourceRequest, 0));
                }
            }
        }
        return webResourceResponse;
    }

    public final WebResourceResponse LJIJI(Context context, String str, WebResourceRequest webResourceRequest) throws JSONException {
        WebResourceResponse first;
        int statusCode;
        WebResourceResponse first2;
        String string = webResourceRequest.getUrl().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "webResourceRequest.url.toString()");
        if (LJIILL(string)) {
            C1572190quE.LIZ("AdLpSecResourceProxy", "requestEntryUrl");
            C1513960pOJ.LIZ("web_report_request_url", this.LJJIII, this.LJJII, new JSONObject().putOpt("request_url", webResourceRequest.getUrl().toString()));
        }
        C1545720qDX.LIZ.put("requestProxy", Long.valueOf(System.currentTimeMillis()));
        Pair<WebResourceResponse, MediaType> pairLJIJ = LJIJ(webResourceRequest);
        C1545720qDX.LIZ("requestProxy");
        String string2 = webResourceRequest.getUrl().toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "webResourceRequest.url.toString()");
        if (LJIILL(string2)) {
            String str2 = this.LJJIII;
            String str3 = this.LJJII;
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("request_url", webResourceRequest.getUrl().toString());
            if (pairLJIJ != null && (first2 = pairLJIJ.getFirst()) != null) {
                statusCode = first2.getStatusCode();
            } else {
                statusCode = 0;
            }
            C1513960pOJ.LIZ("web_report_request_success", str2, str3, jSONObjectPutOpt.putOpt("request_status", Integer.valueOf(statusCode)));
        }
        if (pairLJIJ != null && (first = pairLJIJ.getFirst()) != null) {
            Pair pairLJIIIZ = LJIIIZ(first);
            Pair pairLJIIIZ2 = LJIIIZ((WebResourceResponse) pairLJIIIZ.getSecond());
            LJIJJLI(webResourceRequest, (WebResourceResponse) pairLJIIIZ2.getFirst(), pairLJIJ.getSecond(), new ALambdaS24S1500000_44(pairLJIIIZ2, this, webResourceRequest, pairLJIJ, context, str, 0));
            return (WebResourceResponse) pairLJIIIZ.getFirst();
        }
        return null;
    }

    public final void LJIJJ(Context context, String str, WebResourceRequest webResourceRequest) throws JSONException {
        WebResourceResponse first;
        int statusCode;
        WebResourceResponse first2;
        String string = webResourceRequest.getUrl().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "webResourceRequest.url.toString()");
        if (LJIILL(string)) {
            C1572190quE.LIZ("AdLpSecResourceProxy", "requestEntryUrl");
            C1513960pOJ.LIZ("web_report_request_url", this.LJJIII, this.LJJII, new JSONObject().putOpt("request_url", webResourceRequest.getUrl().toString()));
        }
        C1545720qDX.LIZ.put("asyncRequestProxy", Long.valueOf(System.currentTimeMillis()));
        Pair<WebResourceResponse, MediaType> pairLJIJ = LJIJ(webResourceRequest);
        C1545720qDX.LIZ("asyncRequestProxy");
        String string2 = webResourceRequest.getUrl().toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "webResourceRequest.url.toString()");
        if (LJIILL(string2)) {
            String str2 = this.LJJIII;
            String str3 = this.LJJII;
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("request_url", webResourceRequest.getUrl().toString());
            if (pairLJIJ != null && (first2 = pairLJIJ.getFirst()) != null) {
                statusCode = first2.getStatusCode();
            } else {
                statusCode = 0;
            }
            C1513960pOJ.LIZ("web_report_request_success", str2, str3, jSONObjectPutOpt.putOpt("request_status", Integer.valueOf(statusCode)));
        }
        if (pairLJIJ == null || (first = pairLJIJ.getFirst()) == null || !LJII(pairLJIJ.getSecond())) {
            return;
        }
        if (!LJIILIIL() && LJIILJJIL()) {
            String strType = pairLJIJ.getSecond().type();
            Intrinsics.checkExpressionValueIsNotNull(strType, "response.second.type()");
            String string3 = StringsKt__StringsKt.trim((CharSequence) strType).toString();
            if (string3 != null) {
                Intrinsics.checkExpressionValueIsNotNull(string3.toLowerCase(), "(this as java.lang.String).toLowerCase()");
                if (!Intrinsics.areEqual(r1, "image")) {
                    LJJ(new ALambdaS21S1500000_44(first, this, pairLJIJ, context, str, webResourceRequest, 0));
                    return;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        Pair pairLJIIIZ = LJIIIZ(first);
        LJIJJLI(webResourceRequest, (WebResourceResponse) pairLJIIIZ.getFirst(), pairLJIJ.getSecond(), new ALambdaS24S1500000_44(pairLJIIIZ, this, pairLJIJ, context, str, webResourceRequest, 1));
    }

    public final void LJFF(String str, String str2, Map map, Map map2) throws JSONException {
        Set<Map.Entry> setEntrySet;
        if (LJIILIIL()) {
            JSONObject jSONObjectLJIILLIIL = LJIILLIIL(str, map);
            try {
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("type", "base64").putOpt("name", str2);
                if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                    for (Map.Entry entry : setEntrySet) {
                        jSONObjectPutOpt.putOpt((String) entry.getKey(), entry.getValue());
                    }
                }
                LJIIZILJ("sub_pic", jSONObjectLJIILLIIL).put(jSONObjectPutOpt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "appendBase64FileToIndexJson", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public AdLpSecResourceProxy(AdLpSecResourceManager adLpSecResourceManager, String str, String str2, String str3) {
        boolean z;
        String str4;
        this.LJJIFFI = adLpSecResourceManager;
        this.LJJII = str;
        this.LJJIII = str2;
        this.LJJIIJ = str3;
        C839770WqC c839770WqC = adLpSecResourceManager.LIZ.LIZLLL;
        if (c839770WqC != null && c839770WqC.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILL = z;
        this.LJIILLIIL = c839770WqC != null && c839770WqC.LIZLLL;
        this.LJIIZILJ = new ArrayList();
        this.LJIJ = new ReentrantLock();
        String str5 = "";
        this.LJIJI = "";
        this.LJIJJ = new AtomicBoolean(false);
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 5));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 4));
        C0WA0 c0wa0 = adLpSecResourceManager.LIZ.LIZ;
        if (c0wa0 != null && (str4 = c0wa0.LJ) != null) {
            str5 = str4;
        }
        this.LJJ = str5;
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 3));
    }

    public final void LJIIIIZZ(final String str, final long j, Bitmap bitmap, final Function2<? super Boolean, ? super Float, Unit> function2) {
        int i;
        String str2;
        int width = bitmap.getWidth();
        C0WA0 c0wa0 = this.LJJIFFI.LIZ.LIZ;
        int i2 = 100;
        if (c0wa0 != null) {
            i = c0wa0.LIZIZ;
        } else {
            i = 100;
        }
        if (width > i) {
            int height = bitmap.getHeight();
            C0WA0 c0wa02 = this.LJJIFFI.LIZ.LIZ;
            if (c0wa02 != null) {
                i2 = c0wa02.LIZJ;
            }
            if (height > i2) {
                if (this.LJIILJJIL.get()) {
                    function2.invoke(Boolean.FALSE, Float.valueOf(0.0f));
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                IAdMobileAISecService iAdMobileAISecService = (IAdMobileAISecService) ServiceManager.getService(IAdMobileAISecService.class);
                if (iAdMobileAISecService == null) {
                    if (!linkedHashMap.isEmpty()) {
                        ((ArrayList) this.LJIIJ).add(linkedHashMap);
                    }
                    function2.invoke(Boolean.FALSE, Float.valueOf(0.0f));
                    return;
                } else {
                    C839780WqD c839780WqD = this.LJJIFFI.LIZ.LIZIZ;
                    if (c839780WqD == null || (str2 = c839780WqD.LIZJ) == null) {
                        str2 = "";
                    }
                    iAdMobileAISecService.checkPornScene(str2, bitmap, new Function1<InterfaceC785260UkT, Unit>() { // from class: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy$checkPornScene$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC785260UkT interfaceC785260UkT) {
                            float f;
                            InterfaceC785260UkT interfaceC785260UkT2 = interfaceC785260UkT;
                            try {
                                if (!Float.isNaN(interfaceC785260UkT2.getScore())) {
                                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("check_score", Float.valueOf(interfaceC785260UkT2.getScore())), TuplesKt.to("check_duration", Long.valueOf(SystemClock.elapsedRealtime() - j)));
                                    String str3 = str;
                                    if (str3 != null) {
                                        mapMutableMapOf.put("pic_url", str3);
                                    }
                                    ((ArrayList) this.this$0.LJIIJ).add(mapMutableMapOf);
                                    AdLpSecResourceProxy adLpSecResourceProxy = this.this$0;
                                    adLpSecResourceProxy.LJIIL = Math.max(adLpSecResourceProxy.LJIIL, interfaceC785260UkT2.getScore());
                                    float score = interfaceC785260UkT2.getScore();
                                    C839780WqD c839780WqD2 = this.this$0.LJJIFFI.LIZ.LIZIZ;
                                    if (c839780WqD2 != null) {
                                        f = c839780WqD2.LJ;
                                    } else {
                                        f = 1.1f;
                                    }
                                    if (score > f && interfaceC785260UkT2.getScore() <= 1.0f) {
                                        this.this$0.LJIIJJI++;
                                        function2.invoke(Boolean.TRUE, Float.valueOf(interfaceC785260UkT2.getScore()));
                                    } else {
                                        function2.invoke(Boolean.FALSE, Float.valueOf(interfaceC785260UkT2.getScore()));
                                    }
                                } else {
                                    function2.invoke(Boolean.FALSE, Float.valueOf(0.0f));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy$checkPornScene$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                function2.invoke(Boolean.FALSE, Float.valueOf(0.0f));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
            }
        }
        function2.invoke(Boolean.FALSE, Float.valueOf(0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:13:0x004b, B:15:0x0051, B:17:0x0062, B:19:0x0071, B:22:0x0076, B:24:0x0083), top: B:36:0x004b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(android.webkit.WebResourceRequest r12, android.webkit.WebResourceResponse r13, okhttp3.MediaType r14, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.util.Map<java.lang.String, ? extends org.json.JSONObject>, kotlin.Unit> r15) {
        /*
            r11 = this;
            r5 = r11
            boolean r0 = r5.LJIILIIL()
            r6 = 0
            if (r0 != 0) goto L14
            boolean r0 = r5.LJIILJJIL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r15.invoke(r0, r6)
            return
        L14:
            java.lang.String r1 = r14.type()
            java.lang.String r0 = "mediaType.type()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r1)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto Lc1
            java.lang.String r2 = r0.toLowerCase()
            java.lang.String r1 = "(this as java.lang.String).toLowerCase()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r1)
            java.lang.String r0 = "image"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r4 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L47
            boolean r0 = r5.LJIILJJIL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r15.invoke(r0, r6)
            return
        L47:
            long r7 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r0 = r14.subtype()     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L83
            java.lang.String r3 = r0.toLowerCase()     // Catch: java.lang.Throwable -> La6
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r1)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "gif"
            r0 = 2
            r2 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r1, r2, r0, r6)     // Catch: java.lang.Throwable -> La6
            if (r0 != r4) goto L83
            X.18SJ r1 = new X.18SJ     // Catch: java.lang.Throwable -> La6
            r1.<init>()     // Catch: java.lang.Throwable -> La6
            java.io.InputStream r0 = r13.getData()     // Catch: java.lang.Throwable -> La6
            int r0 = r1.LIZ(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 != 0) goto L82
            int r0 = r1.LJIIIIZZ     // Catch: java.lang.Throwable -> La6
            if (r0 > 0) goto L76
            goto L8c
        L76:
            int r2 = r2 % r0
            java.util.ArrayList<X.18Rz> r0 = r1.LJII     // Catch: java.lang.Throwable -> La6
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> La6
            X.18Rz r0 = (X.C21328418Rz) r0     // Catch: java.lang.Throwable -> La6
            android.graphics.Bitmap r9 = r0.LIZ     // Catch: java.lang.Throwable -> La6
            goto L8d
        L82:
            return
        L83:
            java.io.InputStream r0 = r13.getData()     // Catch: java.lang.Throwable -> La6
            android.graphics.Bitmap r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r0)     // Catch: java.lang.Throwable -> La6
            goto L8d
        L8c:
            r9 = r6
        L8d:
            android.net.Uri r0 = r12.getUrl()
            if (r0 == 0) goto L97
            java.lang.String r6 = r0.toString()
        L97:
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r9, r0)
            kotlin.jvm.internal.ALambdaS620S0200000_44 r10 = new kotlin.jvm.internal.ALambdaS620S0200000_44
            r0 = 1
            r10.<init>(r5, r15, r0)
            r5.LJIIIIZZ(r6, r7, r9, r10)
            return
        La6:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy"
            java.lang.String r2 = "shouldStoreRequestRes"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            boolean r0 = r5.LJIILJJIL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r15.invoke(r0, r6)
            return
        Lc1:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy.LJIJJLI(android.webkit.WebResourceRequest, android.webkit.WebResourceResponse, okhttp3.MediaType, kotlin.jvm.functions.Function2):void");
    }

    public final void LJIL(Context context, String str, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse, MediaType mediaType, Map<String, ? extends JSONObject> map) {
        String strLJIIL;
        Object objCreateFailure;
        try {
            if (LJII(mediaType) && (strLJIIL = LJIIL(context)) != null) {
                String string = webResourceRequest.getUrl().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "webResourceRequest.url.toString()");
                String fileMd5Name = DigestUtils.md5Hex(string);
                File file = new File(strLJIIL, fileMd5Name);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    file.createNewFile();
                }
                try {
                    InputStream data = webResourceResponse.getData();
                    Intrinsics.checkExpressionValueIsNotNull(data, "webResourceResponse.data");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    C0HQ6.LIZ(data, byteArrayOutputStream);
                    objCreateFailure = byteArrayOutputStream.toByteArray();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "storeRequestRes", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                byte[] bArrLJIIJJI = LJIIJJI((byte[]) objCreateFailure);
                if (bArrLJIIJJI != null && FileUtils.saveInputStream(new ByteArrayInputStream(bArrLJIIJJI), strLJIIL, fileMd5Name)) {
                    C1572190quE.LIZ("AdLpSecResourceProxy", O.C("store file ", fileMd5Name, " success"));
                    if (LJIILJJIL()) {
                        Map<String, JSONObject> map2 = this.LJIIIIZZ;
                        Intrinsics.checkExpressionValueIsNotNull(fileMd5Name, "fileMd5Name");
                        Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
                        Intrinsics.checkExpressionValueIsNotNull(responseHeaders, "webResourceResponse.responseHeaders");
                        LJI(map2, str, mediaType, fileMd5Name, string, responseHeaders, map);
                    } else if (LJIILIIL()) {
                        Map<String, JSONObject> map3 = this.LJIIIZ;
                        Intrinsics.checkExpressionValueIsNotNull(fileMd5Name, "fileMd5Name");
                        Map<String, String> responseHeaders2 = webResourceResponse.getResponseHeaders();
                        Intrinsics.checkExpressionValueIsNotNull(responseHeaders2, "webResourceResponse.responseHeaders");
                        LJI(map3, str, mediaType, fileMd5Name, string, responseHeaders2, map);
                    }
                    String string2 = webResourceRequest.getUrl().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string2, "webResourceRequest.url.toString()");
                    if (LJIILL(string2)) {
                        C1513960pOJ.LIZ("web_report_store_success", this.LJJIII, this.LJJII, new JSONObject().putOpt("request_url", webResourceRequest.getUrl().toString()));
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "storeRequestRes", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public final void LJI(Map<String, JSONObject> map, String str, MediaType mediaType, String str2, String str3, Map<String, String> map2, Map<String, ? extends JSONObject> map3) throws JSONException {
        Set<Map.Entry<String, ? extends JSONObject>> setEntrySet;
        JSONObject jSONObjectLJIILLIIL = LJIILLIIL(str, map);
        try {
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("type", "url").putOpt("url", str3).putOpt("name", str2);
            String str4 = map2.get("content-type");
            if (str4 == null) {
                str4 = "";
            }
            JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("content_type", str4);
            if (map3 != null && (setEntrySet = map3.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    jSONObjectPutOpt2.putOpt((String) entry.getKey(), entry.getValue());
                }
            }
            String string = mediaType.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "mediaType.toString()");
            String lowerCase = string.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "image", false, 2, (Object) null)) {
                LJIIZILJ("sub_pic", jSONObjectLJIILLIIL).put(jSONObjectPutOpt2);
                return;
            }
            String string2 = mediaType.toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "mediaType.toString()");
            String lowerCase2 = string2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "html", false, 2, (Object) null)) {
                LJIIZILJ("html", jSONObjectLJIILLIIL).put(jSONObjectPutOpt2);
                return;
            }
            String string3 = mediaType.toString();
            Intrinsics.checkExpressionValueIsNotNull(string3, "mediaType.toString()");
            String lowerCase3 = string3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase3, "(this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "js", false, 2, (Object) null)) {
                LJIIZILJ("js", jSONObjectLJIILLIIL).put(jSONObjectPutOpt2);
                return;
            }
            String string4 = mediaType.toString();
            Intrinsics.checkExpressionValueIsNotNull(string4, "mediaType.toString()");
            String lowerCase4 = string4.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase4, "(this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) "javascript", false, 2, (Object) null)) {
                LJIIZILJ("js", jSONObjectLJIILLIIL).put(jSONObjectPutOpt2);
                return;
            }
            String string5 = mediaType.toString();
            Intrinsics.checkExpressionValueIsNotNull(string5, "mediaType.toString()");
            String lowerCase5 = string5.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase5, "(this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase5, (CharSequence) "css", false, 2, (Object) null)) {
                LJIIZILJ("css", jSONObjectLJIILLIIL).put(jSONObjectPutOpt2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy", "appendFileToIndexJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
