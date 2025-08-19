package X;

import Y.ACallableS109S0200000_12;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535670Kss implements WeakHandler.IHandler, ActivityResultListener {
    public static final String k;
    public Context a;
    public String b;
    public JSONArray c;
    public BaseCommonJavaMethod.IReturn h;
    public long j;
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public final String i = Build.MODEL;

    public static List LIZ(PackageManager packageManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, 0);
        }
        Object[] objArr = {intent, 0};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-2036044071);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, 0);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CommonConstants.LIZIZ);
        sb.append("/aweme/v1/music/upload/");
        k = StringBuilderCache.release(sb);
    }

    public C535670Kss(Context context) {
        this.a = context;
    }

    public static String LIZIZ(NetworkUtils.NetworkType networkType) {
        switch (C2177191A2o.LIZ[networkType.ordinal()]) {
            case 1:
                return "none";
            case 2:
                return "mobile";
            case 3:
                return "2g";
            case 4:
                return "3g";
            case 5:
                return "4g";
            case 6:
                return "wifi";
            default:
                return "";
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        Object obj2;
        String message2 = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof ApiServerException) {
            Object obj3 = message.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
            LIZJ(11, ((ApiServerException) obj3).getResponse());
            return;
        }
        if (obj instanceof String) {
            Object obj4 = message.obj;
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj4;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("time", System.currentTimeMillis() - this.j);
                jSONObject.put("errorCode", 0);
                jSONObject.put("type", this.g);
                jSONObject.put("fileSize", this.f);
                jSONObject.put("fileName", this.d);
                jSONObject.put("duration", this.e);
                jSONObject.put("model", this.i);
                Context context = this.a;
                if (context != null) {
                    NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(context);
                    Intrinsics.checkNotNullExpressionValue(networkType, "getNetworkType(...)");
                    jSONObject.put("net", LIZIZ(networkType));
                }
                if (str != null) {
                    jSONObject.put("serverResponse", new JSONObject(str));
                }
                jSONObject.put("msg", "uploadSuccess");
                jSONObject2.put("code", 1);
                jSONObject2.put("data", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.mus9", "sensuetjsbr", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            BaseCommonJavaMethod.IReturn iReturn = this.h;
            if (iReturn == null) {
                return;
            }
            iReturn.onRawSuccess(jSONObject2);
            return;
        }
        if (message != null) {
            obj2 = message.obj;
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Exception) {
            Object obj5 = message.obj;
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type java.lang.Exception");
            message2 = ((Throwable) obj5).getMessage();
        }
        LIZJ(11, message2);
    }

    public final void LIZJ(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("errorCode", i);
            jSONObject.put("fileName", this.d);
            jSONObject.put("model", this.i);
            Context context = this.a;
            if (context != null) {
                NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(context);
                Intrinsics.checkNotNullExpressionValue(networkType, "getNetworkType(...)");
                jSONObject.put("net", LIZIZ(networkType));
            }
            if (str != null) {
                jSONObject.put("serverResponse", str);
            }
            jSONObject.put("msg", "uploadCancel");
            jSONObject2.put("code", 1);
            jSONObject2.put("data", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.br.mus9", "sencan1etjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        BaseCommonJavaMethod.IReturn iReturn = this.h;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        InputStream inputStreamOpenInputStream;
        String type;
        String string;
        String str;
        Long longOrNull;
        Long longOrNull2;
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        try {
            if (this.a != null && i == 100 && i2 == -1) {
                if (intent != null && intent.getData() != null) {
                    Uri data = intent.getData();
                    if (data == null) {
                        return true;
                    }
                    Context context = this.a;
                    if (context != null && (contentResolver2 = context.getContentResolver()) != null) {
                        inputStreamOpenInputStream = contentResolver2.openInputStream(data);
                    } else {
                        inputStreamOpenInputStream = null;
                    }
                    this.d = "";
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        mediaMetadataRetriever.setDataSource(this.a, data);
                        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                        MimeTypeMap singleton = MimeTypeMap.getSingleton();
                        Context context2 = this.a;
                        if (context2 != null && (contentResolver = context2.getContentResolver()) != null) {
                            type = contentResolver.getType(data);
                        } else {
                            type = null;
                        }
                        String extensionFromMimeType = singleton.getExtensionFromMimeType(type);
                        if (extensionFromMimeType == null) {
                            LIZJ(10, null);
                        }
                        if (inputStreamOpenInputStream == null) {
                            string = null;
                        } else {
                            string = Integer.valueOf(inputStreamOpenInputStream.available()).toString();
                        }
                        this.f = string;
                        if (string == null) {
                            LIZJ(9, null);
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        String str2 = this.f;
                        if (str2 != null && StringsKt__StringNumberConversionsKt.toLongOrNull(str2) != null && (str = this.b) != null && StringsKt__StringNumberConversionsKt.toLongOrNull(str) != null) {
                            String str3 = this.b;
                            if (str3 != null) {
                                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3);
                            } else {
                                longOrNull = null;
                            }
                            Intrinsics.checkNotNull(longOrNull);
                            long jLongValue = longOrNull.longValue();
                            String str4 = this.f;
                            if (str4 != null) {
                                longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str4);
                            } else {
                                longOrNull2 = null;
                            }
                            Intrinsics.checkNotNull(longOrNull2);
                            if (jLongValue < longOrNull2.longValue()) {
                                LIZJ(5, null);
                                return true;
                            }
                        }
                        JSONArray jSONArray = this.c;
                        if (jSONArray != null) {
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                if (extensionFromMimeType != null) {
                                    String string2 = JSONArrayProtectorUtils.getString(jSONArray, i3);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    if (StringsKt__StringsJVMKt.endsWith$default(extensionFromMimeType, string2, false, 2, null)) {
                                        this.g = JSONArrayProtectorUtils.getString(jSONArray, i3);
                                    }
                                }
                            }
                            LIZJ(6, null);
                            return true;
                        }
                        C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
                        WeakHandler weakHandler = new WeakHandler(this);
                        QmiHandler.setName2(weakHandler, "MusicUploadHelper_onActivityResult");
                        c1008460cEzLIZIZ.LIZ(weakHandler, new ACallableS109S0200000_12(data, this, 6), 1000);
                        this.j = System.currentTimeMillis();
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.mus9", "oacres", "java/lang/Throwable", ProfileManager.VERSION);
                        LIZJ(4, null);
                        return true;
                    }
                }
                LIZJ(3, null);
                return true;
            }
            LIZJ(8, null);
            return true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.br.mus9", "oacres", "java/lang/Throwable", ProfileManager.VERSION);
            LIZJ(12, null);
            return true;
        }
    }
}
