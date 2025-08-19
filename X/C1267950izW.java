package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.http.legacy.client.HttpResponseException;
import java.io.File;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0izW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267950izW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, String str, String str2, String str3, String str4) throws Throwable {
        Throwable th;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(null)) {
            try {
                JSONArray jSONArray = new JSONArray((String) null);
                int length = jSONArray.length();
                if (length > 3) {
                    length = 3;
                }
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "url");
                    if (!TextUtils.isEmpty(string)) {
                        C1267960izX c1267960izX = new C1267960izX(string);
                        arrayList.add(c1267960izX);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string2 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, next);
                                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                                    ((ArrayList) c1267960izX.LIZIZ).add(new C2376871HuM(next, string2));
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg.do.leg5", "extimurli", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (arrayList.isEmpty() && !TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase(Locale.getDefault());
            if (!TextUtils.isEmpty(lowerCase) && (lowerCase.startsWith("http://") || lowerCase.startsWith("https://"))) {
                arrayList.add(new C1267960izX(str));
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                C1267960izX c1267960izX2 = (C1267960izX) it.next();
                if (c1267960izX2 != null) {
                    String str5 = c1267960izX2.LIZ;
                    if (!StringUtils.isEmpty(str5)) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        }
                        String[] strArr = new String[1];
                        int[] iArr = new int[1];
                        System.currentTimeMillis();
                        if (context != null) {
                            try {
                                if (!NetworkUtils.isNetworkAvailable(context)) {
                                    break;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg.do.leg5", "dowimwret", "java/lang/Throwable", ProfileManager.VERSION);
                                if ((th instanceof SocketException) && !(th instanceof IOException) && !(th instanceof SocketTimeoutException) && !(th instanceof HttpResponseException)) {
                                    throw th;
                                }
                                if (context == null || !NetworkUtils.isNetworkAvailable(context)) {
                                    break;
                                    return false;
                                }
                            }
                        }
                        boolean zDownloadFile = NetworkUtils.downloadFile(20971520, str5, str2, str3, str4, null, str4, null, c1267960izX2.LIZIZ, strArr, iArr);
                        System.currentTimeMillis();
                        try {
                            if (zDownloadFile) {
                                try {
                                    try {
                                        File file = new File(str2, str4);
                                        if (file.isFile()) {
                                            long length2 = file.length();
                                            if (length2 > 0) {
                                                try {
                                                    if (iArr[0] <= 0 && length2 < 2147483647L) {
                                                        iArr[0] = (int) length2;
                                                        return zDownloadFile;
                                                    }
                                                    return zDownloadFile;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg.do.leg5", "dowimwret", "java/lang/Exception", ProfileManager.VERSION);
                                                    return zDownloadFile;
                                                }
                                            }
                                            return zDownloadFile;
                                        }
                                        return zDownloadFile;
                                    } catch (Exception e3) {
                                        e = e3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg.do.leg5", "dowimwret", "java/lang/Throwable", ProfileManager.VERSION);
                                        if (th instanceof SocketException) {
                                        }
                                        if (context == null) {
                                            break;
                                        }
                                        break;
                                        return false;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            } else {
                                return zDownloadFile;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }
}
