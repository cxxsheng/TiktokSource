package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.live.livecontainer.meta.metainfo.JSONHelperKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wH4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778550wH4 {
    public C1778560wH5 LIZ;
    public final File LIZIZ;

    public C1778550wH4(File file) {
        this.LIZIZ = file;
    }

    public static C1778560wH5 LIZ(File file) {
        List<JSONObject> listAsJSONList;
        Throwable th = null;
        C1778570wH6 c1778570wH6 = null;
        if (file.exists()) {
            if (file.isFile()) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    JSONObject jSONObject = new JSONObject(text);
                    C1778560wH5 c1778560wH5 = new C1778560wH5();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("current");
                    if (jSONObjectOptJSONObject != null) {
                        String md5 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "md5");
                        long j = JSONObjectProtectorUtils.getLong(jSONObjectOptJSONObject, "timeStamp");
                        Intrinsics.checkExpressionValueIsNotNull(md5, "md5");
                        c1778570wH6 = new C1778570wH6(md5, j);
                    }
                    c1778560wH5.LIZ = c1778570wH6;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("history");
                    if (jSONArrayOptJSONArray != null && (listAsJSONList = JSONHelperKt.asJSONList(jSONArrayOptJSONArray)) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsJSONList, 10));
                        for (JSONObject jSONObject2 : listAsJSONList) {
                            String md52 = JSONObjectProtectorUtils.getString(jSONObject2, "md5");
                            long j2 = JSONObjectProtectorUtils.getLong(jSONObject2, "timeStamp");
                            Intrinsics.checkExpressionValueIsNotNull(md52, "md5");
                            arrayList.add(new C1778570wH6(md52, j2));
                        }
                        c1778560wH5.LIZIZ.addAll(arrayList);
                    }
                    return c1778560wH5;
                } finally {
                }
            } else {
                FilesKt__UtilsKt.deleteRecursively(file);
            }
        }
        return null;
    }

    public final void LIZIZ(C1778560wH5 c1778560wH5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C1778570wH6 c1778570wH6 = c1778560wH5.LIZ;
        if (c1778570wH6 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("md5", c1778570wH6.LIZ);
            jSONObject2.put("timeStamp", c1778570wH6.LIZIZ);
            jSONObject.put("current", jSONObject2);
        }
        List<C1778570wH6> list = c1778560wH5.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1778570wH6 c1778570wH62 : list) {
            c1778570wH62.getClass();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("md5", c1778570wH62.LIZ);
            jSONObject3.put("timeStamp", c1778570wH62.LIZIZ);
            arrayList.add(jSONObject3);
        }
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(i, arrayList.get(i));
        }
        jSONObject.put("history", jSONArray);
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.LIZIZ)));
        Throwable th = null;
        try {
            bufferedWriter.write(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            CloseableKt.closeFinally(bufferedWriter, null);
        } finally {
        }
    }

    public final void LIZJ(String str) {
        Object next;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1778560wH5 c1778560wH5LIZ = this.LIZ;
        File file = this.LIZIZ;
        if (file.exists() && !file.isFile()) {
            FilesKt__UtilsKt.deleteRecursively(file);
        }
        if (c1778560wH5LIZ == null) {
            if (file.exists()) {
                try {
                    c1778560wH5LIZ = LIZ(this.LIZIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.met3.act8.MetaPkgInfoHolder", "useActiveItem", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZIZ);
                }
                if (c1778560wH5LIZ == null) {
                    c1778560wH5LIZ = new C1778560wH5();
                }
            } else {
                c1778560wH5LIZ = new C1778560wH5();
            }
        }
        this.LIZ = c1778560wH5LIZ;
        C1778570wH6 c1778570wH6 = c1778560wH5LIZ.LIZ;
        if (c1778570wH6 == null) {
            c1778560wH5LIZ.LIZ = new C1778570wH6(str, jCurrentTimeMillis);
        } else {
            c1778570wH6.LIZ = str;
            c1778570wH6.LIZIZ = jCurrentTimeMillis;
        }
        List<C1778570wH6> list = c1778560wH5LIZ.LIZIZ;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1778570wH6) next).LIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1778570wH6 c1778570wH62 = (C1778570wH6) next;
        if (c1778570wH62 != null) {
            c1778570wH62.LIZ = str;
            c1778570wH62.LIZIZ = jCurrentTimeMillis;
        } else {
            list.add(new C1778570wH6(str, jCurrentTimeMillis));
        }
        try {
            LIZIZ(c1778560wH5LIZ);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.l.livecontainer.met3.act8.MetaPkgInfoHolder", "useActiveItem", "org/json/JSONException", ProfileManager.VERSION);
            this.LIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZIZ);
        }
    }
}
