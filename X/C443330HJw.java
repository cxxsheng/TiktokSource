package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.openplatform.network.CommonTTNetApi;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HJw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443330HJw {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            String name = header.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = name.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = str.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (TextUtils.equals(lowerCase, lowerCase2)) {
                return header.getValue();
            }
        }
        return null;
    }

    public static void LIZIZ(Uri uri, final C444150HNa c444150HNa) throws IOException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme != null && StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null)) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string = uri.toString();
            if (!StringUtils.isEmpty(string)) {
                try {
                    Uri uri2 = Uri.parse(string);
                    StringBuilder sb = new StringBuilder();
                    String scheme2 = uri2.getScheme();
                    String host = uri2.getHost();
                    int port = uri2.getPort();
                    if (host != null) {
                        if (scheme2 != null) {
                            sb.append(scheme2);
                            sb.append("://");
                        }
                        sb.append(host);
                        if (port > 0) {
                            sb.append(':');
                            sb.append(port);
                        }
                    }
                    String string2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    String encodedPath = uri2.getEncodedPath();
                    String encodedQuery = uri2.getEncodedQuery();
                    if (encodedQuery != null) {
                        for (String str : (String[]) StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "=", 0, false, 6, (Object) null);
                            if (iIndexOf$default >= 0) {
                                String strSubstring = str.substring(0, iIndexOf$default);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                                String strSubstring2 = str.substring(iIndexOf$default + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                linkedHashMap.put(strDecode, URLDecoder.decode(strSubstring2, "UTF-8"));
                            } else {
                                linkedHashMap.put(URLDecoder.decode(str, "UTF-8"), "");
                            }
                        }
                    }
                    final Pair pair = new Pair(string2, encodedPath);
                    ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HNZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException, IOException {
                            SsResponse<TypedInput> ssResponseExecute;
                            InputStream inputStreamIn;
                            try {
                                ArrayList arrayList = new ArrayList();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("StaticResource/video/OpenPlatform aid/");
                                AppContextManager appContextManager = AppContextManager.INSTANCE;
                                sb2.append(appContextManager.getAppId());
                                sb2.append('/');
                                sb2.append(appContextManager.getChannel());
                                sb2.append("/Android");
                                arrayList.add(new Header("x-security-argus", StringBuilderCache.release(sb2)));
                                Object first = pair.first;
                                Intrinsics.checkNotNullExpressionValue(first, "first");
                                Call<TypedInput> stream = ((CommonTTNetApi) RetrofitFactoryExtKt.createRetrofitBuilder((String) first).skipCommonBusiness().build().create(CommonTTNetApi.class)).getStream(UserPublishActiveness.INVALID_VALUE, (String) pair.second, linkedHashMap, arrayList, null, false);
                                if (stream != null && (ssResponseExecute = stream.execute()) != null && ssResponseExecute.isSuccessful()) {
                                    List<Header> listHeaders = ssResponseExecute.headers();
                                    Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
                                    String strLIZ = C443330HJw.LIZ("content-type", listHeaders);
                                    List<Header> listHeaders2 = ssResponseExecute.headers();
                                    Intrinsics.checkNotNullExpressionValue(listHeaders2, "headers(...)");
                                    String strLIZ2 = C443330HJw.LIZ("content-length", listHeaders2);
                                    InterfaceC444160HNb<JSONObject> interfaceC444160HNb = c444150HNa;
                                    if (interfaceC444160HNb != null) {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("content-type", strLIZ);
                                        jSONObject.put("content-length", strLIZ2);
                                        interfaceC444160HNb.onResult(jSONObject);
                                    }
                                    try {
                                        TypedInput typedInputBody = ssResponseExecute.body();
                                        if (typedInputBody != null && (inputStreamIn = typedInputBody.in()) != null) {
                                            inputStreamIn.close();
                                            return;
                                        }
                                        return;
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.OpenNetUtils$getContentTypeFromHttp$1$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                        ALog.e("OpenNetUtils", e);
                                        return;
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ut.OpenNetUtils$getContentTypeFromHttp$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e("OpenNetUtils", e2);
                            }
                            InterfaceC444160HNb<JSONObject> interfaceC444160HNb2 = c444150HNa;
                            if (interfaceC444160HNb2 != null) {
                                interfaceC444160HNb2.onResult(null);
                            }
                        }
                    });
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.ut.ope99", "paur", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new IOException("parseUrl url is fail !!!");
                }
            }
            throw new IOException("parseUrl url is null !!!");
        }
        c444150HNa.onResult(null);
    }
}
