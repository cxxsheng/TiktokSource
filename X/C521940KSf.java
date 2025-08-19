package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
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

/* renamed from: X.0KSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521940KSf extends AbstractC521930KSe {
    public final void LIZIZ(Context context, final C521960KSh c521960KSh, final C0KST c0kst) throws Throwable {
        final LinkedHashMap linkedHashMapLinkedMapOf;
        List<C522000KSl> list = c521960KSh.LJ;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C522000KSl c522000KSl : list) {
                File fileLIZ = LIZ(context, c522000KSl.LIZIZ, c0kst, c522000KSl.LIZ);
                if (fileLIZ != null) {
                    arrayList.add(new Pair(c522000KSl.LIZ, fileLIZ));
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
            String str = c521960KSh.LIZIZ;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filePath");
                str = null;
            }
            if (str.length() > 0) {
                String str2 = c521960KSh.LIZIZ;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filePath");
                    str2 = null;
                }
                File fileLIZ2 = LIZ(context, str2, c0kst, "filePath");
                if (fileLIZ2 == null || (linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", fileLIZ2))) == null) {
                    return;
                }
            } else {
                c0kst.onFailure(-3, "filePath or formDataBody can not be null.");
                return;
            }
        }
        provideContext(XBaseRuntime.class);
        XBaseRuntime.Companion.getINSTANCE();
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
        normalExecutor.execute(new Runnable() { // from class: X.0KSd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XBaseRuntime instance;
                IHostNetworkDepend c1525120pgJ;
                C0KYX c0kyx = C0KYX.LIZ;
                XReadableMap xReadableMap = c521960KSh.LIZLLL;
                c0kyx.getClass();
                LinkedHashMap linkedHashMapLJI = C0KYX.LJI(xReadableMap);
                Map mapLIZJ = C0KYX.LIZJ(c521960KSh.LIZJ);
                final C0KST c0kst2 = c0kst;
                C08DJ c08dj = new C08DJ() { // from class: X.0KSQ
                    @Override // X.C08DJ
                    public final void LIZJ(int i, Integer num, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        C0KST c0kst3 = c0kst2;
                        String message = throwable.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        c0kst3.onFailure(0, message);
                    }

                    @Override // X.C08DJ
                    public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                        List<String> listLIZ;
                        Intrinsics.checkNotNullParameter(body, "body");
                        Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                        try {
                            Gson gson = C1146710fpy.LIZ;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                            C521670KRe c521670KReLIZ = ((C0KRC) C1146710fpy.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0KRC.class)).LIZ();
                            if (c521670KReLIZ != null && (listLIZ = c521670KReLIZ.LIZ()) != null && (!listLIZ.isEmpty())) {
                                C0KST c0kst3 = c0kst2;
                                C0KSR c0ksr = new C0KSR();
                                c0ksr.LIZ = listLIZ.get(0);
                                c0ksr.LIZIZ = c521670KReLIZ.toString();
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
                                c0ksr.LIZJ = linkedHashMap;
                                c0kst3.LIZ(c0ksr, "");
                                if (Unit.INSTANCE != null) {
                                    return;
                                }
                            }
                            c0kst2.onFailure(0, "urlList is empty");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.xb.med.br.XUploadImageMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }

                    @Override // X.C08DJ
                    public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap, String str3, Throwable th, Integer num, int i) {
                        C0KRB.LIZ(jSONObject, linkedHashMap, str3, th);
                        return null;
                    }
                };
                String str3 = c521960KSh.LIZ;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("url");
                    str3 = null;
                }
                LinkedHashMap<String, File> linkedHashMap = linkedHashMapLinkedMapOf;
                C521940KSf c521940KSf = this;
                c521940KSf.getClass();
                XBaseRuntime xBaseRuntime = (XBaseRuntime) c521940KSf.provideContext(XBaseRuntime.class);
                if ((xBaseRuntime == null || (c1525120pgJ = xBaseRuntime.LJIIIIZZ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance.LJIIIIZZ) == null)) {
                    c1525120pgJ = new C1525120pgJ();
                }
                C0KYX.LJIILJJIL(c0kyx, str3, linkedHashMapLJI, linkedHashMap, mapLIZJ, c08dj, c1525120pgJ);
            }
        });
    }

    public static File LIZ(Context context, String str, C0KST c0kst, String str2) throws Throwable {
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
            c0kst.onFailure(-3, StringBuilderCache.release(sb));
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
            c0kst.onFailure(-9, StringBuilderCache.release(sb2));
            return null;
        }
        File file = new File(strLIZ);
        if (!file.exists()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("File is not exist.The key is ");
            sb3.append(str2);
            c0kst.onFailure(-9, StringBuilderCache.release(sb3));
            return null;
        }
        if (!file.isFile()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("File is not file.The key is ");
            sb4.append(str2);
            c0kst.onFailure(-9, StringBuilderCache.release(sb4));
            return null;
        }
        return file;
    }
}
