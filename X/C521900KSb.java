package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521900KSb extends AbstractC521910KSc {
    public final void LIZIZ(Context context, final C521950KSg c521950KSg, final C0KSY c0ksy) throws Throwable {
        final LinkedHashMap linkedHashMapLinkedMapOf;
        List<C521990KSk> list = c521950KSg.LJ;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C521990KSk c521990KSk : list) {
                File fileLIZ = LIZ(context, c521990KSk.LIZIZ, c0ksy, c521990KSk.LIZ);
                if (fileLIZ != null) {
                    arrayList.add(new Pair(c521990KSk.LIZ, fileLIZ));
                } else {
                    return;
                }
            }
            linkedHashMapLinkedMapOf = new LinkedHashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                linkedHashMapLinkedMapOf.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            String str = c521950KSg.LIZIZ;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filePath");
                str = null;
            }
            if (str.length() > 0) {
                String str2 = c521950KSg.LIZIZ;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filePath");
                    str2 = null;
                }
                File fileLIZ2 = LIZ(context, str2, c0ksy, "filePath");
                if (fileLIZ2 == null || (linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", fileLIZ2))) == null) {
                    return;
                }
            } else {
                c0ksy.LIZ(-3, "filePath or formDataBody can not be null.", null);
                return;
            }
        }
        provideContext(XBaseRuntime.class);
        XBaseRuntime.Companion.getINSTANCE();
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
        normalExecutor.execute(new Runnable() { // from class: X.0KSa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XBaseRuntime instance;
                IHostNetworkDepend c1525120pgJ;
                C0KYX c0kyx = C0KYX.LIZ;
                XReadableMap xReadableMap = c521950KSg.LIZLLL;
                c0kyx.getClass();
                LinkedHashMap linkedHashMapLJI = C0KYX.LJI(xReadableMap);
                Map mapLIZJ = C0KYX.LIZJ(c521950KSg.LIZJ);
                final C0KSY c0ksy2 = c0ksy;
                C08DJ c08dj = new C08DJ() { // from class: X.0KSV
                    @Override // X.C08DJ
                    public final void LIZJ(int i, Integer num, Throwable throwable) {
                        int i2;
                        Integer num2;
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        if (throwable instanceof NetworkNotAvailabeException) {
                            i2 = -1001;
                        } else {
                            i2 = 0;
                        }
                        C0KSY c0ksy3 = c0ksy2;
                        String message = throwable.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        C0KSW c0ksw = new C0KSW();
                        int iIntValue = -408;
                        if (num == null) {
                            num2 = -408;
                        } else {
                            num2 = num;
                        }
                        c0ksw.LIZJ = num2;
                        c0ksw.LIZLLL = Integer.valueOf(i);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        linkedHashMap.put("errCode", Integer.valueOf(iIntValue));
                        String message2 = throwable.getMessage();
                        if (message2 == null) {
                            message2 = "";
                        }
                        linkedHashMap.put("message", message2);
                        linkedHashMap.put("prompts", "");
                        c0ksw.LJ = linkedHashMap;
                        c0ksy3.LIZ(i2, message, c0ksw);
                    }

                    @Override // X.C08DJ
                    public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                        int iIntValue;
                        List<String> listLIZ;
                        Intrinsics.checkNotNullParameter(body, "body");
                        Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                        if (num == null) {
                            iIntValue = -1;
                        } else {
                            try {
                                iIntValue = num.intValue();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.xb.med.br.XUploadFileMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                return;
                            }
                        }
                        Gson gson = C1146710fpy.LIZ;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                        C521670KRe c521670KReLIZ = ((C0KRC) C1146710fpy.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0KRC.class)).LIZ();
                        if (c521670KReLIZ != null && (listLIZ = c521670KReLIZ.LIZ()) != null && (!listLIZ.isEmpty())) {
                            C0KSY c0ksy3 = c0ksy2;
                            C0KSW c0ksw = new C0KSW();
                            c0ksw.LIZ = listLIZ.get(0);
                            c0ksw.LIZIZ = c521670KReLIZ.toString();
                            c0ksw.LIZJ = Integer.valueOf(iIntValue);
                            c0ksw.LIZLLL = Integer.valueOf(i);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<String> itKeys = body.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "body.keys()");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                Object obj = body.get(key);
                                Intrinsics.checkNotNullExpressionValue(obj, "body.get(key)");
                                linkedHashMap.put(key, obj);
                            }
                            c0ksw.LJ = linkedHashMap;
                            c0ksy3.LIZIZ(c0ksw, "");
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                        c0ksy2.LIZ(0, "urlList is empty", null);
                    }

                    @Override // X.C08DJ
                    public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap, String str3, Throwable th, Integer num, int i) {
                        C0KRB.LIZ(jSONObject, linkedHashMap, str3, th);
                        return null;
                    }
                };
                String str3 = c521950KSg.LIZ;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("url");
                    str3 = null;
                }
                LinkedHashMap<String, File> linkedHashMap = linkedHashMapLinkedMapOf;
                C521900KSb c521900KSb = this;
                c521900KSb.getClass();
                XBaseRuntime xBaseRuntime = (XBaseRuntime) c521900KSb.provideContext(XBaseRuntime.class);
                if ((xBaseRuntime == null || (c1525120pgJ = xBaseRuntime.LJIIIIZZ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance.LJIIIIZZ) == null)) {
                    c1525120pgJ = new C1525120pgJ();
                }
                C0KYX.LJIILJJIL(c0kyx, str3, linkedHashMapLJI, linkedHashMap, mapLIZJ, c08dj, c1525120pgJ);
            }
        });
    }

    public static File LIZ(Context context, String str, C0KSY c0ksy, String str2) throws Throwable {
        boolean z;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The file path should not be empty.The key is ");
            sb.append(str2);
            c0ksy.LIZ(-3, StringBuilderCache.release(sb), null);
            return null;
        }
        C531740KmX.LIZ.getClass();
        String strLIZ = C531740KmX.LIZ(context, str);
        if (strLIZ == null || strLIZ.length() == 0) {
            z2 = true;
        }
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("File is not exist.The key is ");
            sb2.append(str2);
            c0ksy.LIZ(-9, StringBuilderCache.release(sb2), null);
            return null;
        }
        File file = new File(strLIZ);
        if (!file.exists()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("File is not exist.The key is ");
            sb3.append(str2);
            c0ksy.LIZ(-9, StringBuilderCache.release(sb3), null);
            return null;
        }
        if (!file.isFile()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("File is not file.The key is ");
            sb4.append(str2);
            c0ksy.LIZ(-9, StringBuilderCache.release(sb4), null);
            return null;
        }
        return file;
    }
}
