package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20017913Dy {
    public static final Keva LIZ = Keva.getRepo("pia-snapshot-index-repo");
    public static final Keva LIZIZ = Keva.getRepo("pia-snapshot-content-repo");

    public static void LIZIZ(String str) {
        Keva keva = LIZ;
        keva.erase(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_detail_id");
        keva.erase(StringBuilderCache.release(sb));
    }

    public static Keva LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_detail_id");
        String strRelease = StringBuilderCache.release(sb);
        Keva keva = LIZ;
        if (keva.contains(str) && keva.contains(strRelease)) {
            String uuid = keva.getString(strRelease, "");
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            if (uuid.length() > 0) {
                return Keva.getRepo(uuid);
            }
            return null;
        }
        return null;
    }

    public static ArrayList LIZLLL(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                arrayList.add(itKeys.next());
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        return arrayList;
    }

    public static void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SnapShot] remove all snapshots (Path = ");
        sb.append(str);
        sb.append(')');
        C1GBK.LIZ(6, StringBuilderCache.release(sb), null);
        Keva kevaLIZJ = LIZJ(str);
        if (kevaLIZJ != null) {
            Map<String, ?> all = kevaLIZJ.getAll();
            Intrinsics.checkNotNull(all, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                LIZIZ.erase(JSONObjectProtectorUtils.getString(new JSONObject((String) it.next().getValue()), "content_UUID"));
            }
            kevaLIZJ.clear();
        }
        LIZIZ(str);
    }

    public static String LIZ(String str, List list, JSONObject jSONObject) {
        if (jSONObject.length() == 0) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('?');
        String strRelease = StringBuilderCache.release(sb);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            ArrayList arrayList = (ArrayList) list;
            sb2.append((String) arrayList.get(i));
            sb2.append('=');
            sb2.append(jSONObject.opt((String) arrayList.get(i)));
            strRelease = StringBuilderCache.release(sb2);
            if (i < arrayList.size() - 1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append('&');
                strRelease = StringBuilderCache.release(sb3);
            }
        }
        return strRelease;
    }

    public static boolean LJFF(String str, ArrayList arrayList, JSONObject jSONObject) {
        Object objCreateFailure;
        Keva kevaLIZJ = LIZJ(str);
        if (kevaLIZJ != null) {
            String strLIZ = LIZ(str, arrayList, jSONObject);
            if (kevaLIZJ.contains(strLIZ)) {
                try {
                    objCreateFailure = new JSONObject(kevaLIZJ.getString(strLIZ, ""));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.snapshot.sto1.SnapshotStore", "removeEntityForPath", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                    String strOptString = ((JSONObject) objCreateFailure).optString("content_UUID");
                    Keva keva = LIZIZ;
                    if (keva.contains(strOptString)) {
                        keva.erase(strOptString);
                        kevaLIZJ.erase(strLIZ);
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(String str, JSONObject jSONObject, ArrayList arrayList, String str2, String str3, long j, String str4, int i) {
        Object objCreateFailure;
        try {
            Keva keva = LIZ;
            if (!keva.contains(str)) {
                String[] strArr = new String[0];
                if (!arrayList.isEmpty()) {
                    Object[] array = arrayList.toArray(strArr);
                    Intrinsics.checkNotNullExpressionValue(array, "sortQueryKeys.toArray(array)");
                    strArr = (String[]) array;
                }
                keva.storeStringArray(str, strArr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_detail_id");
                keva.storeString(StringBuilderCache.release(sb), UUID.randomUUID().toString());
            }
            Keva kevaLIZJ = LIZJ(str);
            if (kevaLIZJ != null) {
                String strLIZ = LIZ(str, arrayList, jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("expire_time", j);
                jSONObject2.put("snapshot_version", str4);
                jSONObject2.put("protocol_version", i);
                jSONObject2.put("content_UUID", UUID.randomUUID().toString());
                String strOptString = jSONObject2.optString("content_UUID");
                Intrinsics.checkNotNullExpressionValue(strOptString, "detailValue.optString(NAME_CONTENT_UUID)");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(MiPushMessage.KEY_CONTENT, str2);
                if (str3 != null) {
                    jSONObject3.put("head", str3);
                }
                LIZIZ.storeString(strOptString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                kevaLIZJ.storeString(strLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.snapshot.sto1.SnapshotStore", "saveSnapShotForPath", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            C1GBK.LIZ(6, "[SnapShot] save snapshot success", null);
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[SnapShot] save snapshot failed. (Reason: ");
        sb2.append(thM1869exceptionOrNullimpl.getMessage());
        sb2.append(')');
        C1GBK.LJIIIZ(6, StringBuilderCache.release(sb2), null);
        return false;
    }
}
