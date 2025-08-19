package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.SQLException;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21664719jm {
    public final C21664819jn LIZ;
    public final C21666919k8 LIZIZ;
    public final HashMap<String, AbstractC21665319js> LIZJ = new HashMap<>();
    public final AbstractC21665319js[] LIZLLL;
    public HandlerC1234350i7K LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public final Set<String> LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public final ArrayList<AbstractC21665319js> LJIIL;

    public final InterfaceC21668419kN LJII() {
        return this.LIZ.c.LJJLIL;
    }

    public final Handler LJIIIIZZ() {
        if (this.LJ == null && Looper.myLooper() != null) {
            final Looper looperMyLooper = Looper.myLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper) { // from class: X.0i7K
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        if (message.what == 0) {
                            this.r.LJJI(null, true);
                        }
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "DbStore_getWorkHandler_mWorkHandler");
            this.LJ = (HandlerC1234350i7K) transmitHandler;
        }
        return this.LJ;
    }

    public final void LJJIJIIJIL() {
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(null);
            if (i > 0 && i <= 8388608) {
                declaredField.setInt(null, i * 2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "tryIncreaseCursorWindowSize", "java/lang/Throwable", ProfileManager.VERSION);
            LJII().LJI(5, "tryIncreaseCursorWindowSize", th, new Object[0]);
        }
    }

    public final synchronized List<C21672219kz> LJIJJLI() {
        ArrayList arrayList;
        Cursor cursorRawQuery = null;
        if (this.LJFF) {
            LJJI(null, true);
        }
        arrayList = new ArrayList();
        try {
            cursorRawQuery = this.LIZIZ.getWritableDatabase().rawQuery("SELECT * FROM forward_eventv3 ORDER BY _id ASC LIMIT 1000", null);
            while (cursorRawQuery.moveToNext()) {
                C21672219kz c21672219kz = new C21672219kz();
                c21672219kz.LJIIZILJ(cursorRawQuery);
                arrayList.add(c21672219kz);
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    public final void LJJ(AbstractC21665319js abstractC21665319js) {
        this.LIZJ.put(abstractC21665319js.LJIILL(), abstractC21665319js);
    }

    public static boolean LJIIIZ(long[] jArr) {
        if (jArr[0] <= 0 && jArr[1] <= 0 && jArr[2] <= 0) {
            return false;
        }
        return true;
    }

    public final synchronized void LJJIJ(boolean z) {
        if (this.LJFF && !z) {
            LJJI(null, true);
        }
        this.LJFF = z;
    }

    public final boolean LJIIL(String str) {
        boolean z;
        if (!((HashSet) this.LJII).contains(str)) {
            ((HashSet) this.LJII).add(str);
            z = true;
        } else {
            z = false;
        }
        LJII().LIZIZ(5, "session id:{} needLaunch:{}", str, Boolean.valueOf(z));
        return z;
    }

    public final void LJ(List<C21672219kz> list) {
        Iterator it = ((ArrayList) list).iterator();
        long j = 0;
        while (it.hasNext()) {
            long j2 = ((AbstractC21665319js) it.next()).a;
            if (j2 > j) {
                j = j2;
            }
        }
        try {
            this.LIZIZ.getWritableDatabase().delete("forward_eventv3", "_id <= ?", new String[]{String.valueOf(j)});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "deleteForwardEvents", "java/lang/Throwable", ProfileManager.VERSION);
            ((C21668519kO) LJII()).LJI(5, "delete forward events failed", th, new Object[0]);
            this.LIZ.c.LJJJJL.LJIIJJI("deleteForwardEvents failed", th, true);
        }
    }

    public final void LJIILIIL(List<AbstractC21665319js> list) {
        if (this.LIZ.c.LIZIZ.LIZIZ(0)) {
            return;
        }
        for (AbstractC21665319js abstractC21665319js : list) {
            try {
                if ("event".equals(abstractC21665319js.LJIILL())) {
                    C21665819jx c21665819jx = (C21665819jx) abstractC21665319js;
                    this.LIZ.c.LIZIZ.onEvent(0, c21665819jx.x, c21665819jx.y, c21665819jx.z, c21665819jx.B, c21665819jx.C, c21665819jx.A);
                } else if ("eventv3".equals(abstractC21665319js.LJIILL())) {
                    C21665519ju c21665519ju = (C21665519ju) abstractC21665319js;
                    this.LIZ.c.LIZIZ.LIZJ(0, c21665519ju.z, c21665519ju.x);
                } else if ("event_misc".equals(abstractC21665319js.LJIILL())) {
                    C21666119k0 c21666119k0 = (C21666119k0) abstractC21665319js;
                    this.LIZ.c.LIZIZ.onMiscEvent(0, c21666119k0.y, c21666119k0.x);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "notifyEventObserver", "java/lang/Throwable", ProfileManager.VERSION);
                ((C21668519kO) LJII()).LJI(5, "notify event observer before store failed", th, new Object[0]);
                this.LIZ.c.LJJJJL.LJIIJJI("notify event observer failed", th, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #2 {all -> 0x0042, blocks: (B:12:0x0034, B:14:0x003d), top: B:61:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:18:0x0046, B:20:0x004c, B:21:0x0050, B:23:0x0056), top: B:59:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b6 A[Catch: all -> 0x00ec, LOOP:1: B:41:0x00b0->B:43:0x00b6, LOOP_END, TryCatch #6 {all -> 0x00ec, blocks: (B:40:0x00ac, B:41:0x00b0, B:43:0x00b6, B:44:0x00ca, B:45:0x00ce, B:47:0x00d4), top: B:69:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4 A[Catch: all -> 0x00ec, LOOP:2: B:45:0x00ce->B:47:0x00d4, LOOP_END, TRY_LEAVE, TryCatch #6 {all -> 0x00ec, blocks: (B:40:0x00ac, B:41:0x00b0, B:43:0x00b6, B:44:0x00ca, B:45:0x00ce, B:47:0x00d4), top: B:69:0x00ac }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(java.util.ArrayList<X.AbstractC21665319js> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664719jm.LJJIII(java.util.ArrayList):void");
    }

    public final List<C21664619jl> LJJIJIIJI(C21664619jl c21664619jl) {
        long length;
        long length2;
        String strValueOf;
        ArrayList arrayList = new ArrayList();
        if (this.LIZ.c.LJJJLL && this.LIZ.c.LJJJLZIJ != null) {
            DataIsolateKey dataIsolateKey = this.LIZ.c.LJJJLZIJ;
            c21664619jl.getClass();
            HashMap map = new HashMap();
            for (int i = 0; !C0WNT.LIZ(c21664619jl.z) && i < c21664619jl.z.length(); i++) {
                JSONObject jSONObjectOptJSONObject = c21664619jl.z.optJSONObject(i);
                String strLIZ = C19924212qj.LIZ(dataIsolateKey, jSONObjectOptJSONObject);
                if (!map.containsKey(strLIZ)) {
                    map.put(strLIZ, c21664619jl.LJJIIJ(dataIsolateKey, strLIZ));
                }
                ((C21664619jl) map.get(strLIZ)).z.put(jSONObjectOptJSONObject);
            }
            for (int i2 = 0; !C0WNT.LIZ(c21664619jl.B) && i2 < c21664619jl.B.length(); i2++) {
                JSONObject jSONObjectOptJSONObject2 = c21664619jl.B.optJSONObject(i2);
                String strLIZ2 = C19924212qj.LIZ(dataIsolateKey, jSONObjectOptJSONObject2);
                if (!map.containsKey(strLIZ2)) {
                    map.put(strLIZ2, c21664619jl.LJJIIJ(dataIsolateKey, strLIZ2));
                }
                ((C21664619jl) map.get(strLIZ2)).B.put(jSONObjectOptJSONObject2);
            }
            for (int i3 = 0; !C0WNT.LIZ(c21664619jl.I) && i3 < c21664619jl.I.length(); i3++) {
                JSONObject jSONObjectOptJSONObject3 = c21664619jl.I.optJSONObject(i3);
                String strLIZ3 = C19924212qj.LIZ(dataIsolateKey, jSONObjectOptJSONObject3);
                if (!map.containsKey(strLIZ3)) {
                    map.put(strLIZ3, c21664619jl.LJJIIJ(dataIsolateKey, strLIZ3));
                }
                ((C21664619jl) map.get(strLIZ3)).I.put(jSONObjectOptJSONObject3);
            }
            C21665919jy c21665919jy = c21664619jl.D;
            String strValueOf2 = "";
            if (c21665919jy != null) {
                if (dataIsolateKey == null || dataIsolateKey != DataIsolateKey.USER_ID) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(c21665919jy.e);
                }
                if (!map.containsKey(strValueOf)) {
                    map.put(strValueOf, c21664619jl.LJJIIJ(dataIsolateKey, strValueOf));
                }
                ((C21664619jl) map.get(strValueOf)).D = c21664619jl.D;
            }
            if (c21664619jl.F != null) {
                if (map.isEmpty()) {
                    C21666519k4 c21666519k4 = c21664619jl.F;
                    if (c21666519k4 != null && dataIsolateKey != null && dataIsolateKey == DataIsolateKey.USER_ID) {
                        strValueOf2 = String.valueOf(c21666519k4.e);
                    }
                    map.put(strValueOf2, c21664619jl.LJJIIJ(dataIsolateKey, strValueOf2));
                }
                Iterator it = map.keySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    ((C21664619jl) map.get(next)).F = c21664619jl.F;
                    if (!C0WNT.LIZ(c21664619jl.E)) {
                        ((C21664619jl) map.get(next)).E = c21664619jl.E;
                    }
                }
            }
            if (!map.isEmpty()) {
                if (map.size() == 1) {
                    c21664619jl.T = dataIsolateKey.getKey();
                    c21664619jl.U = ((String[]) map.keySet().toArray(new String[0]))[0];
                } else {
                    Collection collectionValues = map.values();
                    if (collectionValues != null) {
                        ((C21668519kO) LJII()).LJFF(5, null, "Pack split to {} packs for data isolate: {}", Integer.valueOf(collectionValues.size()), this.LIZ.c.LJJJLZIJ);
                        arrayList.addAll(collectionValues);
                    }
                }
                arrayList.add(c21664619jl);
            } else {
                arrayList.add(c21664619jl);
            }
        } else {
            arrayList.add(c21664619jl);
        }
        long j = 0;
        if (this.LIZ.d.LJ.getLong("max_pack_size", 0L) > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C21664619jl c21664619jl2 = (C21664619jl) it2.next();
                long j2 = this.LIZ.d.LJ.getLong("max_pack_size", j);
                c21664619jl2.getClass();
                ArrayList arrayList3 = new ArrayList();
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c21664619jl2.LJIL()).length() < j2) {
                    arrayList3.add(c21664619jl2);
                } else {
                    JSONObject jSONObject = c21664619jl2.H;
                    if (jSONObject != null) {
                        length = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).length();
                    } else {
                        length = 0;
                    }
                    C21664619jl c21664619jl3 = new C21664619jl();
                    c21664619jl3.LJJIJL(c21664619jl2.f4545m, c21664619jl2.H, c21664619jl2.D, c21664619jl2.F, c21664619jl2.E, new JSONArray[]{null, null, null}, new long[]{c21664619jl2.A, c21664619jl2.C, c21664619jl2.f4539J}, c21664619jl2.K, c21664619jl2.Q, c21664619jl2.P0);
                    c21664619jl3.d = c21664619jl2.d;
                    c21664619jl3.T = c21664619jl2.T;
                    c21664619jl3.U = c21664619jl2.U;
                    arrayList3.add(c21664619jl3);
                    long j3 = j2 - length;
                    if (c21664619jl2.D != null) {
                        length2 = j3 - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0.LJIL()).length();
                    } else {
                        length2 = j3;
                    }
                    if (c21664619jl2.F != null) {
                        length2 -= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0.LJIL()).length();
                    }
                    if (c21664619jl2.K != null) {
                        length2 -= r0.toString().length();
                    }
                    for (int i4 = 0; !C0WNT.LIZ(c21664619jl2.z) && i4 < c21664619jl2.z.length(); i4++) {
                        JSONObject jSONObjectOptJSONObject4 = c21664619jl2.z.optJSONObject(i4);
                        if (jSONObjectOptJSONObject4 != null) {
                            long length3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4).length();
                            length2 -= length3;
                            if (length2 > 0) {
                                if (c21664619jl3.z == null) {
                                    c21664619jl3.z = new JSONArray();
                                }
                                c21664619jl3.z.put(jSONObjectOptJSONObject4);
                            } else {
                                c21664619jl3 = c21664619jl2.LJJIIZ();
                                arrayList3.add(c21664619jl3);
                                JSONArray jSONArray = new JSONArray();
                                c21664619jl3.z = jSONArray;
                                jSONArray.put(jSONObjectOptJSONObject4);
                                length2 = j3 - length3;
                            }
                        }
                    }
                    for (int i5 = 0; !C0WNT.LIZ(c21664619jl2.B) && i5 < c21664619jl2.B.length(); i5++) {
                        JSONObject jSONObjectOptJSONObject5 = c21664619jl2.B.optJSONObject(i5);
                        if (jSONObjectOptJSONObject5 != null) {
                            long length4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject5).length();
                            length2 -= length4;
                            if (length2 > 0) {
                                if (c21664619jl3.B == null) {
                                    c21664619jl3.B = new JSONArray();
                                }
                                c21664619jl3.B.put(jSONObjectOptJSONObject5);
                            } else {
                                c21664619jl3 = c21664619jl2.LJJIIZ();
                                arrayList3.add(c21664619jl3);
                                JSONArray jSONArray2 = new JSONArray();
                                c21664619jl3.B = jSONArray2;
                                jSONArray2.put(jSONObjectOptJSONObject5);
                                length2 = j3 - length4;
                            }
                        }
                    }
                    for (int i6 = 0; !C0WNT.LIZ(c21664619jl2.I) && i6 < c21664619jl2.I.length(); i6++) {
                        JSONObject jSONObjectOptJSONObject6 = c21664619jl2.I.optJSONObject(i6);
                        if (jSONObjectOptJSONObject6 != null) {
                            long length5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject6).length();
                            length2 -= length5;
                            if (length2 > 0) {
                                if (c21664619jl3.I == null) {
                                    c21664619jl3.I = new JSONArray();
                                }
                                c21664619jl3.I.put(jSONObjectOptJSONObject6);
                            } else {
                                c21664619jl3 = c21664619jl2.LJJIIZ();
                                arrayList3.add(c21664619jl3);
                                JSONArray jSONArray3 = new JSONArray();
                                c21664619jl3.I = jSONArray3;
                                jSONArray3.put(jSONObjectOptJSONObject6);
                                length2 = j3 - length5;
                            }
                        }
                    }
                }
                arrayList2.addAll(arrayList3);
                j = 0;
            }
            return arrayList2;
        }
        return arrayList;
    }

    public static String LIZLLL(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DELETE FROM ");
        sb.append("eventv3");
        sb.append(" WHERE ");
        sb.append("_id");
        sb.append("<=");
        sb.append(j);
        sb.append(" AND ");
        sb.append("priority");
        sb.append("=");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LJJIIZ(String str, boolean z) {
        String str2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT * FROM page WHERE session_id");
        if (z) {
            str2 = "='";
        } else {
            str2 = "!='";
        }
        sb.append(str2);
        sb.append(str);
        sb.append("' ORDER BY ");
        if (z) {
            str3 = "session_id,";
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append("duration");
        sb.append(" DESC LIMIT 1000");
        return StringBuilderCache.release(sb);
    }

    public static String LJJIIZI(AbstractC21665319js abstractC21665319js, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT * FROM ");
        sb.append(abstractC21665319js.LJIILL());
        sb.append(" WHERE ");
        sb.append("priority");
        sb.append("=");
        sb.append(i);
        sb.append(" ORDER BY ");
        sb.append("_id");
        sb.append(" LIMIT ");
        sb.append(CameraPositionSearchWaitTime.DEFAULT);
        return StringBuilderCache.release(sb);
    }

    public final JSONArray LJI(String str, HashMap<String, JSONObject> map) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectRemove = map.remove(str);
        if (jSONObjectRemove == null || ((jSONArrayOptJSONArray = jSONObjectRemove.optJSONArray("item_impression")) != null && jSONArrayOptJSONArray.length() == 0)) {
            jSONArrayOptJSONArray = null;
        }
        if (C21658619in.LIZIZ(this.LIZ.c.LJIIIIZZ) && jSONArrayOptJSONArray != null) {
            C21658619in.LIZLLL(this.LIZ.c.LJIIIIZZ, jSONArrayOptJSONArray, "item_impression");
        }
        return jSONArrayOptJSONArray;
    }

    public static String LJJIIJZLJL(int i, C21670419kh c21670419kh) {
        StringBuilder sb = new StringBuilder("SELECT * FROM pack");
        if (c21670419kh != null) {
            int i2 = c21670419kh.LIZ;
            if (-1 == i2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" WHERE priority=");
                sb2.append(i2);
                sb2.append(" OR ");
                sb2.append("priority");
                sb2.append(">");
                sb2.append(c21670419kh.LIZIZ);
                sb.append(StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE priority=");
                sb3.append(i2);
                sb.append(StringBuilderCache.release(sb3));
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" ORDER BY _id DESC LIMIT ");
        sb4.append(i);
        sb.append(StringBuilderCache.release(sb4));
        return sb.toString();
    }

    public final JSONObject LIZ(C21665919jy c21665919jy, JSONObject jSONObject) throws JSONException {
        String strLJ;
        long jLJFF;
        String str = c21665919jy.y;
        C466050I9g c466050I9g = ((C21667719kG) this.LIZ.h.LIZ).LIZIZ;
        if (c466050I9g != null) {
            strLJ = c466050I9g.LJ();
        } else {
            strLJ = "";
        }
        if (TextUtils.equals(str, strLJ)) {
            long j = c21665919jy.x;
            C466050I9g c466050I9g2 = ((C21667719kG) this.LIZ.h.LIZ).LIZIZ;
            if (c466050I9g2 != null) {
                jLJFF = c466050I9g2.LJFF();
            } else {
                jLJFF = 0;
            }
            if (j == jLJFF) {
                return jSONObject;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            C12ZC.LJ(jSONObject2, jSONObject);
            jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, c21665919jy.y);
            jSONObject2.put("version_code", c21665919jy.x);
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.sto.DbStore", "chve", "org/json/JSONException", ProfileManager.VERSION);
            ((C21668519kO) LJII()).LJI(5, "check version failed", e, new Object[0]);
            return jSONObject;
        }
    }

    public final synchronized void LJJI(ArrayList<AbstractC21665319js> arrayList, boolean z) {
        int size;
        if (!this.LJFF) {
            LJJIII(arrayList);
            return;
        }
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        int size2 = this.LJIIL.size() + size;
        if (size2 == 0) {
            return;
        }
        if (!z && size2 < this.LIZ.c.LJJIZ) {
            this.LJIIL.addAll(arrayList);
            if (LJIIIIZZ() == null) {
                LJJI(null, true);
            } else if (!QmiHandler.hasMessages2(LJIIIIZZ(), 0)) {
                LJIIIIZZ().sendEmptyMessageDelayed(0, this.LIZ.c.LJJIL);
            }
        } else {
            ArrayList<AbstractC21665319js> arrayList2 = new ArrayList<>(this.LJIIL);
            this.LJIIL.clear();
            if (size > 0) {
                arrayList2.addAll(arrayList);
            }
            if (LJIIIIZZ() != null) {
                QmiHandler.removeCallbacksAndMessages2(LJIIIIZZ(), null);
            }
            LJJIII(arrayList2);
        }
    }

    public final void LIZIZ(SQLiteDatabase sQLiteDatabase, HashMap<String, JSONObject> map) {
        Cursor cursorRawQuery;
        AbstractC21665319js abstractC21665319js = this.LIZJ.get("launch");
        if (abstractC21665319js == null) {
            return;
        }
        char c = 0;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT * FROM launch ORDER BY _id DESC LIMIT ");
            sb.append(3);
            cursorRawQuery = sQLiteDatabase.rawQuery(StringBuilderCache.release(sb), null);
            try {
                boolean zMoveToLast = cursorRawQuery.moveToLast();
                while (zMoveToLast) {
                    abstractC21665319js.LJIIZILJ(cursorRawQuery);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        this.LIZ.c.LIZ.onSessionBatchEvent(abstractC21665319js.a, abstractC21665319js.d, jSONObject);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "collectImpression", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC21668419kN interfaceC21668419kNLJII = LJII();
                        Object[] objArr = new Object[1];
                        objArr[c] = th;
                        ((C21668519kO) interfaceC21668419kNLJII).LJFF(5, null, "onSessionBatchEvent failed", objArr);
                        this.LIZ.c.LJJJJL.LJIIJJI("collectImpression onSessionBatchEvent failed", th, true);
                    }
                    map.put(abstractC21665319js.d, jSONObject);
                    zMoveToLast = cursorRawQuery.moveToPrevious();
                    c = 0;
                }
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.app1.sto.DbStore", "collectImpression", "java/lang/Throwable", ProfileManager.VERSION);
                    InterfaceC21668419kN interfaceC21668419kNLJII2 = LJII();
                    Object[] objArr2 = new Object[1];
                    objArr2[c] = th2;
                    ((C21668519kO) interfaceC21668419kNLJII2).LJFF(5, null, "close cursor failed", objArr2);
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "collectImpression", "java/lang/Throwable", ProfileManager.VERSION);
                    ((C21668519kO) LJII()).LJFF(5, null, "collect impression failed", th);
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.COLLECT_IMPRESSION_ERROR_COUNT, 1);
                    this.LIZ.c.LJJJJL.LJIIJJI("collectImpression failed", th, true);
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.app1.sto.DbStore", "collectImpression", "java/lang/Throwable", ProfileManager.VERSION);
                            ((C21668519kO) LJII()).LJFF(5, null, "close cursor failed", th4);
                        }
                    }
                } catch (Throwable th5) {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                            throw th5;
                        } catch (Throwable th6) {
                            CatcherTrace.reportThrowable(th6, "c.b.app1.sto.DbStore", "collectImpression", "java/lang/Throwable", ProfileManager.VERSION);
                            ((C21668519kO) LJII()).LJFF(5, null, "close cursor failed", th6);
                            throw th5;
                        }
                    }
                    throw th5;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            cursorRawQuery = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    public C21664719jm(C21664819jn c21664819jn, String str) {
        Cursor cursorRawQuery;
        AbstractC21665319js[] abstractC21665319jsArrLJFF = AbstractC21665319js.LJFF();
        this.LIZLLL = abstractC21665319jsArrLJFF;
        Cursor cursorRawQuery2 = null;
        this.LJ = null;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = new HashSet();
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
        this.LJIIL = new ArrayList<>();
        this.LIZIZ = new C21666919k8(this, c21664819jn.c.LJIIIZ, str);
        this.LIZ = c21664819jn;
        LJJ(new C21666419k3());
        LJJ(new C21665919jy());
        LJJ(new C21666519k4());
        LJJ(new C21664619jl());
        LJJ(new C21672219kz());
        int i = 0;
        do {
            LJJ(abstractC21665319jsArrLJFF[i]);
            i++;
        } while (i < 3);
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
        try {
            SQLiteDatabase readableDatabase = this.LIZIZ.getReadableDatabase();
            cursorRawQuery = null;
            for (String str2 : Arrays.asList("event", "eventv3", "event_misc")) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select count(1) from ");
                    sb.append(str2);
                    try {
                        cursorRawQuery = readableDatabase.rawQuery(StringBuilderCache.release(sb), null);
                        if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                            this.LJIIIIZZ += cursorRawQuery.getInt(0);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "readPiledUpEventCount", "java/lang/Throwable", ProfileManager.VERSION);
                        C12ZC.LIZIZ(cursorRawQuery);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "readPiledUpEventCount", "java/lang/Throwable", ProfileManager.VERSION);
                        ((C21668519kO) LJII()).LJI(5, "count all events failed", th, new Object[0]);
                        this.LIZ.c.LJJJJL.LJIIJJI("readPiledUpEventCount failed", th, true);
                        C12ZC.LIZIZ(cursorRawQuery);
                        return;
                    } catch (Throwable th3) {
                        C12ZC.LIZIZ(cursorRawQuery);
                        throw th3;
                    }
                }
            }
            cursorRawQuery2 = readableDatabase.rawQuery("select _launch_count, _terminate_count, _event_v1_count, _event_v3_count, _event_misc_count, _impression_count from pack", null);
            if (cursorRawQuery2 != null) {
                this.LJIIJJI = cursorRawQuery2.getCount();
                while (cursorRawQuery2.moveToNext()) {
                    this.LJIIIZ += cursorRawQuery2.getInt(0);
                    this.LJIIJ += cursorRawQuery2.getInt(1);
                    int i2 = this.LJIIIIZZ + cursorRawQuery2.getInt(2);
                    this.LJIIIIZZ = i2;
                    int i3 = i2 + cursorRawQuery2.getInt(3);
                    this.LJIIIIZZ = i3;
                    this.LJIIIIZZ = i3 + cursorRawQuery2.getInt(4);
                }
            }
            C12ZC.LIZIZ(cursorRawQuery2);
        } catch (Throwable th4) {
            th = th4;
            cursorRawQuery = cursorRawQuery2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJII(C21664619jl c21664619jl, SQLiteDatabase sQLiteDatabase, int i) {
        try {
            Iterator it = ((ArrayList) LJJIJIIJI(c21664619jl)).iterator();
            while (it.hasNext()) {
                LJIIJJI(sQLiteDatabase, (C21664619jl) it.next(), false);
            }
            long j = c21664619jl.C;
            if (j > 0) {
                sQLiteDatabase.execSQL(LIZLLL(i, j));
            }
        } finally {
        }
    }

    public final synchronized void LJIILL(JSONObject jSONObject, C21670419kh c21670419kh, int i) {
        int length;
        SQLiteDatabase writableDatabase = null;
        char c = 1;
        if (this.LJFF) {
            LJJI(null, true);
        }
        try {
            JSONArray[] jSONArrayArr = new JSONArray[3];
            long[] jArr = new long[3];
            writableDatabase = this.LIZIZ.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                do {
                    LJIJI(writableDatabase, jSONArrayArr, jArr, c21670419kh.LIZ);
                    length = jSONArrayArr[c].length();
                    if (length == 0) {
                        break;
                    }
                    C21664619jl c21664619jl = new C21664619jl();
                    try {
                        c21664619jl.LJJIJL(this.LIZ.c.LJIIIIZZ, jSONObject, null, null, null, jSONArrayArr, jArr, null, c21670419kh, i);
                        LJJII(c21664619jl, writableDatabase, c21670419kh.LIZ);
                        c = 1;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "packByPriority", "java/lang/Throwable", ProfileManager.VERSION);
                            this.LIZ.c.LJJJJL.LJ(StatsCountKeys.PACK_ERROR_COUNT, 1);
                            this.LIZ.c.LJJJJL.LJIIJJI("packByPriority failed", th, true);
                            ((C21668519kO) LJII()).LJI(5, "pack by priority failed", th, new Object[0]);
                        } finally {
                            C12ZC.LJI(writableDatabase);
                        }
                    }
                } while (length >= 200);
                writableDatabase.setTransactionSuccessful();
                C12ZC.LJI(writableDatabase);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void LJIIJJI(SQLiteDatabase sQLiteDatabase, C21664619jl c21664619jl, boolean z) throws SQLException {
        boolean z2;
        JSONArray jSONArray;
        String str;
        if (c21664619jl.D == null && c21664619jl.F == null && c21664619jl.K == null && c21664619jl.A <= 0 && c21664619jl.C <= 0 && c21664619jl.f4539J <= 0 && c21664619jl.G == null && c21664619jl.V == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ((C21668519kO) LJII()).LJIIJ(5, null, "no need insert to db for empty pack: {}, matchSid: {}", c21664619jl, Boolean.valueOf(z));
            return;
        }
        if (this.LIZ.c.LJJJJL.LJIIIIZZ()) {
            Iterator it = ((ArrayList) c21664619jl.LJJIJIIJIL()).iterator();
            while (it.hasNext()) {
                C21667419kD.LIZJ(this.LIZ.c.LJJJJL, EventStage.PACK_INSERT_START, (C20468714wM) it.next());
            }
        }
        ContentValues contentValues = new ContentValues();
        c21664619jl.LJJ(contentValues);
        long jInsert = sQLiteDatabase.insert("pack", null, contentValues);
        if (jInsert < 0) {
            C21665919jy c21665919jy = c21664619jl.D;
            if (c21665919jy != null) {
                ((HashSet) this.LJII).remove(c21665919jy.d);
            }
            c21664619jl.LJJIJIL();
            ((C21668519kO) LJII()).LJIJI("insert to db failed, pack: {}, result: {}", c21664619jl, Long.valueOf(jInsert));
            this.LIZ.c.LJJJJL.LJ(StatsCountKeys.INSERT_PACK_FAILED_COUNT, 1);
            this.LIZ.c.LJJJJL.LJIIJJI("pack insert failed for db id < 0", null, true);
            throw new SQLiteException("insert pack to db failed for result id < 0.");
        }
        if (this.LIZ.c.LJJJJL.LJIIIIZZ()) {
            Iterator it2 = ((ArrayList) c21664619jl.LJJIJIIJIL()).iterator();
            while (it2.hasNext()) {
                C21667419kD.LIZJ(this.LIZ.c.LJJJJL, EventStage.PACK_INSERT_END, (C20468714wM) it2.next());
            }
        }
        c21664619jl.a = jInsert;
        ((C21668519kO) LJII()).LIZLLL(5, null, "pack: {} insert to db success!", c21664619jl, Long.valueOf(jInsert));
        if (c21664619jl.F != null && (jSONArray = c21664619jl.E) != null && jSONArray.length() > 0) {
            String str2 = c21664619jl.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DELETE FROM page WHERE session_id");
            if (z) {
                str = "='";
            } else {
                str = "!='";
            }
            sb.append(str);
            sb.append(str2);
            sb.append("'");
            sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
        }
    }

    public final void LJIJI(SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr, int i) {
        AbstractC21665319js abstractC21665319js = this.LIZLLL[1];
        JSONArray jSONArray = new JSONArray();
        Cursor cursorRawQuery = null;
        long j = 0;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(LJJIIZI(abstractC21665319js, i), null);
            for (int i2 = 0; cursorRawQuery.moveToNext() && i2 <= 200; i2++) {
                abstractC21665319js.LJIIZILJ(cursorRawQuery);
                jSONArray.put(abstractC21665319js.LJIL());
                long j2 = abstractC21665319js.a;
                if (j2 > j) {
                    j = j2;
                }
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "queryEventByPriority", "java/lang/Throwable", ProfileManager.VERSION);
                if (abstractC21665319js instanceof C21665519ju) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.QUERY_EVENT_V3_FAILED_COUNT, 1);
                } else if (abstractC21665319js instanceof C21665819jx) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.QUERY_EVENT_V1_FAILED_COUNT, 1);
                } else if (abstractC21665319js instanceof C21666119k0) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.QUERY_EVENT_MISC_FAILED_COUNT, 1);
                }
                this.LIZ.c.LJJJJL.LJIIJJI("queryEventByPriority failed", th, true);
                if (th instanceof SQLiteBlobTooBigException) {
                    LJJIJIIJIL();
                }
                ((C21668519kO) LJII()).LJI(5, "query event failed", th, new Object[0]);
            } finally {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        }
        jSONArrayArr[1] = jSONArray;
        jArr[1] = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(X.C21664619jl r18, boolean r19, android.database.sqlite.SQLiteDatabase r20, X.C21670419kh r21) {
        /*
            r17 = this;
            r1 = r20
            r2 = 1
            r10 = 0
            r0 = r17
            if (r1 != 0) goto L13
            X.19k8 r3 = r0.LIZIZ     // Catch: java.lang.Throwable -> L10
            android.database.sqlite.SQLiteDatabase r1 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L10
            r9 = 1
            goto L15
        L10:
            r7 = move-exception
            r9 = 0
            goto L74
        L13:
            r9 = 0
            goto L18
        L15:
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L73
        L18:
            r3 = r18
            java.util.List r4 = r0.LJJIJIIJI(r3)     // Catch: java.lang.Throwable -> L73
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.lang.Throwable -> L73
            java.util.Iterator r5 = r4.iterator()     // Catch: java.lang.Throwable -> L73
        L24:
            boolean r4 = r5.hasNext()     // Catch: java.lang.Throwable -> L73
            r13 = r19
            if (r4 == 0) goto L36
            java.lang.Object r4 = r5.next()     // Catch: java.lang.Throwable -> L73
            X.19jl r4 = (X.C21664619jl) r4     // Catch: java.lang.Throwable -> L73
            r0.LJIIJJI(r1, r4, r13)     // Catch: java.lang.Throwable -> L73
            goto L24
        L36:
            long r14 = r3.A     // Catch: java.lang.Throwable -> L73
            r5 = 0
            int r4 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            r16 = r21
            if (r4 <= 0) goto L4b
            java.lang.String r11 = "event"
            java.lang.String r12 = r3.d     // Catch: java.lang.Throwable -> L73
            java.lang.String r4 = LIZJ(r11, r12, r13, r14, r16)     // Catch: java.lang.Throwable -> L73
            r1.execSQL(r4)     // Catch: java.lang.Throwable -> L73
        L4b:
            long r14 = r3.C     // Catch: java.lang.Throwable -> L73
            int r4 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5c
            java.lang.String r11 = "eventv3"
            java.lang.String r12 = r3.d     // Catch: java.lang.Throwable -> L73
            java.lang.String r4 = LIZJ(r11, r12, r13, r14, r16)     // Catch: java.lang.Throwable -> L73
            r1.execSQL(r4)     // Catch: java.lang.Throwable -> L73
        L5c:
            long r14 = r3.f4539J     // Catch: java.lang.Throwable -> L73
            int r4 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r4 <= 0) goto L6d
            java.lang.String r11 = "event_misc"
            java.lang.String r12 = r3.d     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = LIZJ(r11, r12, r13, r14, r16)     // Catch: java.lang.Throwable -> L73
            r1.execSQL(r3)     // Catch: java.lang.Throwable -> L73
        L6d:
            if (r9 == 0) goto Lab
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L73
            goto La8
        L73:
            r7 = move-exception
        L74:
            java.lang.String r6 = "c.b.app1.sto.DbStore"
            java.lang.String r5 = "saveAndDeleteDataFromPack"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r5, r4, r3)     // Catch: java.lang.Throwable -> Lac
            X.19kN r8 = r0.LJII()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r6 = "delete pack data failed"
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Lac
            r5[r10] = r7     // Catch: java.lang.Throwable -> Lac
            X.19kO r8 = (X.C21668519kO) r8     // Catch: java.lang.Throwable -> Lac
            r4 = 0
            r3 = 5
            r8.LJFF(r3, r4, r6, r5)     // Catch: java.lang.Throwable -> Lac
            X.19jn r3 = r0.LIZ     // Catch: java.lang.Throwable -> Lac
            X.19jo r3 = r3.c     // Catch: java.lang.Throwable -> Lac
            X.14wQ r4 = r3.LJJJJL     // Catch: java.lang.Throwable -> Lac
            com.bytedance.applog.monitor.v3.StatsCountKeys r3 = com.bytedance.applog.monitor.v3.StatsCountKeys.DB_ERROR_COUNT     // Catch: java.lang.Throwable -> Lac
            r4.LJ(r3, r2)     // Catch: java.lang.Throwable -> Lac
            X.19jn r0 = r0.LIZ     // Catch: java.lang.Throwable -> Lac
            X.19jo r0 = r0.c     // Catch: java.lang.Throwable -> Lac
            X.14wQ r3 = r0.LJJJJL     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "saveAndDeleteDataFromPack failed"
            r3.LJIIJJI(r0, r7, r2)     // Catch: java.lang.Throwable -> Lac
            if (r9 == 0) goto Lab
        La8:
            X.C12ZC.LJI(r1)
        Lab:
            return
        Lac:
            r0 = move-exception
            if (r9 == 0) goto Lb2
            X.C12ZC.LJI(r1)
        Lb2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664719jm.LJJIFFI(X.19jl, boolean, android.database.sqlite.SQLiteDatabase, X.19kh):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJIILJJIL(org.json.JSONObject r39, X.C21670419kh r40, int r41, boolean r42) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664719jm.LJIILJJIL(org.json.JSONObject, X.19kh, int, boolean):void");
    }

    public final void LJFF(ArrayList<AbstractC21665319js> arrayList, ArrayList<C21665919jy> arrayList2, ArrayList<AbstractC21665319js> arrayList3, ArrayList<C21666519k4> arrayList4, SQLiteDatabase sQLiteDatabase) {
        arrayList2.clear();
        arrayList3.clear();
        arrayList4.clear();
        try {
            LJIIJ(arrayList, arrayList2, arrayList3, arrayList4, sQLiteDatabase);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "fallbackInsert", "java/lang/Throwable", ProfileManager.VERSION);
            ((C21668519kO) LJII()).LJI(5, "save db failed", th, new Object[0]);
            this.LIZ.c.LJJJJL.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
            this.LIZ.c.LJJJJL.LJIIJJI("save base data list failed", th, true);
        }
    }

    public static String LIZJ(String str, String str2, boolean z, long j, C21670419kh c21670419kh) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DELETE FROM ");
        sb.append(str);
        sb.append(" WHERE ");
        sb.append("session_id");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (z) {
            sb2.append("='");
        } else {
            sb2.append("!='");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str2);
        sb3.append("' AND ");
        sb3.append("_id");
        sb3.append("<=");
        sb3.append(j);
        sb2.append(StringBuilderCache.release(sb3));
        if (c21670419kh != null) {
            int i = c21670419kh.LIZ;
            if (-1 == i) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND (priority=");
                sb4.append(i);
                sb4.append(" OR ");
                sb4.append("priority");
                sb4.append(">");
                sb4.append(c21670419kh.LIZIZ);
                sb4.append(")");
                sb2.append(StringBuilderCache.release(sb4));
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND priority=");
                sb5.append(i);
                sb2.append(StringBuilderCache.release(sb5));
            }
        }
        return sb2.toString();
    }

    public static String LJJIIJ(AbstractC21665319js abstractC21665319js, String str, boolean z, int i, C21670419kh c21670419kh) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT * FROM ");
        sb.append(abstractC21665319js.LJIILL());
        sb.append(" WHERE ");
        sb.append("session_id");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (z) {
            sb2.append("='");
        } else {
            sb2.append("!='");
        }
        sb2.append(str);
        if (c21670419kh != null) {
            int i2 = c21670419kh.LIZ;
            if (-1 == i2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("' AND (priority=");
                sb3.append(i2);
                sb3.append(" OR ");
                sb3.append("priority");
                sb3.append(">");
                sb3.append(c21670419kh.LIZIZ);
                sb3.append(")");
                sb2.append(StringBuilderCache.release(sb3));
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("' AND priority=");
                sb4.append(i2);
                sb2.append(StringBuilderCache.release(sb4));
            }
        } else {
            sb2.append("'");
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(" ORDER BY _id LIMIT ");
        sb5.append(i);
        sb2.append(StringBuilderCache.release(sb5));
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(ArrayList<AbstractC21665319js> arrayList, ArrayList<C21665919jy> arrayList2, ArrayList<AbstractC21665319js> arrayList3, ArrayList<C21666519k4> arrayList4, SQLiteDatabase sQLiteDatabase) {
        boolean z;
        EventStage eventStage;
        Iterator<AbstractC21665319js> it = arrayList.iterator();
        ContentValues contentValues = null;
        while (it.hasNext()) {
            AbstractC21665319js next = it.next();
            if (TextUtils.isEmpty(next.f4545m)) {
                next.f4545m = this.LIZ.c.LJIIIIZZ;
            }
            if (next.s > 0) {
                C21667419kD.LIZIZ(this.LIZ.c.LJJJJL, EventStage.DB_INSERT_START, next);
            }
            String strLJIILL = next.LJIILL();
            if (contentValues == null) {
                contentValues = new ContentValues();
            } else {
                contentValues.clear();
            }
            next.LJJ(contentValues);
            long jInsert = sQLiteDatabase.insert(strLJIILL, null, contentValues);
            next.a = jInsert;
            if (jInsert >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (next.s > 0) {
                C20469114wQ c20469114wQ = this.LIZ.c.LJJJJL;
                if (z) {
                    eventStage = EventStage.DB_SAVE_END;
                } else {
                    eventStage = EventStage.DB_SAVE_FAILED;
                }
                C21667419kD.LIZIZ(c20469114wQ, eventStage, next);
            }
            if (!z) {
                this.LIZ.c.LJJJJL.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
            }
            if (next instanceof C21665819jx) {
                arrayList3.add(next);
                if (!z) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.INSERT_EVENT_V1_FAILED_COUNT, 1);
                }
            } else if (next instanceof C21665519ju) {
                arrayList3.add(next);
                if (!z) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.INSERT_EVENT_V3_FAILED_COUNT, 1);
                }
            } else if (next instanceof C21666119k0) {
                arrayList3.add(next);
                if (!z) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.INSERT_EVENT_MISC_FAILED_COUNT, 1);
                }
            } else if (next instanceof C21665919jy) {
                arrayList2.add(next);
                if (!z) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.INSERT_SESSION_FAILED_COUNT, 1);
                }
            } else if (next instanceof C21666519k4) {
                arrayList4.add(next);
                if (!z) {
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.INSERT_SESSION_FAILED_COUNT, 1);
                }
            } else if ((next instanceof C21666419k3) && !z) {
                this.LIZ.c.LJJJJL.LJ(StatsCountKeys.INSERT_PAGE_FAILED_COUNT, 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0117 A[DONT_GENERATE, PHI: r2 r8 r9 r16 r17
      0x0117: PHI (r2v9 long) = (r2v10 long), (r2v14 long) binds: [B:54:0x0115, B:97:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r8v2 java.lang.String) = (r8v3 java.lang.String), (r8v5 java.lang.String) binds: [B:54:0x0115, B:97:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r9v4 android.database.Cursor) = (r9v5 android.database.Cursor), (r9v6 android.database.Cursor) binds: [B:54:0x0115, B:97:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r16v2 java.lang.String) = (r16v3 java.lang.String), (r16v5 java.lang.String) binds: [B:54:0x0115, B:97:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r17v2 java.lang.String) = (r17v3 java.lang.String), (r17v5 java.lang.String) binds: [B:54:0x0115, B:97:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONArray LJIL(X.C21665919jy r25, boolean r26, X.C21666519k4 r27, X.C21666419k3 r28, android.database.sqlite.SQLiteDatabase r29, X.C21670419kh r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664719jm.LJIL(X.19jy, boolean, X.19k4, X.19k3, android.database.sqlite.SQLiteDatabase, X.19kh, boolean):org.json.JSONArray");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d7, code lost:
    
        r27.LJFF = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0159 A[LOOP:3: B:75:0x0156->B:77:0x0159, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJJ(int r20, android.database.sqlite.SQLiteDatabase r21, java.lang.String r22, boolean r23, org.json.JSONArray[] r24, long[] r25, X.C21670419kh r26, X.C21658519im r27) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664719jm.LJIJJ(int, android.database.sqlite.SQLiteDatabase, java.lang.String, boolean, org.json.JSONArray[], long[], X.19kh, X.19im):int");
    }

    public final void LJIILLIIL(JSONObject jSONObject, C21665919jy c21665919jy, C21664619jl c21664619jl, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr, HashMap<String, JSONObject> map, C21670419kh c21670419kh, int i) {
        C21665919jy c21665919jy2 = null;
        ((C21668519kO) LJII()).LJFF(5, null, "packCurrentData sid:{}", c21665919jy.d);
        C21658519im c21658519im = new C21658519im();
        c21658519im.LIZ(jSONObject);
        int iLJIJJ = LJIJJ(0, sQLiteDatabase, c21665919jy.d, true, jSONArrayArr, jArr, c21670419kh, c21658519im);
        boolean zLJIIL = LJIIL(c21665919jy.d);
        JSONArray jSONArrayLJI = LJI(c21665919jy.d, map);
        if (zLJIIL || LJIIIZ(jArr) || jSONArrayLJI != null) {
            String str = this.LIZ.c.LJIIIIZZ;
            if (zLJIIL) {
                c21665919jy2 = c21665919jy;
            }
            c21664619jl.LJJIJL(str, jSONObject, c21665919jy2, null, null, jSONArrayArr, jArr, jSONArrayLJI, c21670419kh, i);
            LJJIFFI(c21664619jl, true, sQLiteDatabase, c21670419kh);
        }
        while (iLJIJJ < this.LIZLLL.length) {
            c21658519im.LIZ(jSONObject);
            iLJIJJ = LJIJJ(iLJIJJ, sQLiteDatabase, c21665919jy.d, true, jSONArrayArr, jArr, c21670419kh, c21658519im);
            if (LJIIIZ(jArr)) {
                c21664619jl.LJJIJL(this.LIZ.c.LJIIIIZZ, jSONObject, null, null, null, jSONArrayArr, jArr, null, c21670419kh, i);
                LJJIFFI(c21664619jl, true, sQLiteDatabase, c21670419kh);
            }
        }
    }

    public final void LJIJ(JSONObject jSONObject, C21665919jy c21665919jy, C21666519k4 c21666519k4, C21666419k3 c21666419k3, C21664619jl c21664619jl, SQLiteDatabase sQLiteDatabase, String str, JSONArray[] jSONArrayArr, long[] jArr, C21670419kh c21670419kh, int i) {
        boolean z;
        boolean z2;
        C21666519k4 c21666519k42 = c21666519k4;
        JSONArray jSONArray = null;
        ((C21668519kO) LJII()).LJFF(5, null, "packLostData exclude sid:{}", str);
        c21665919jy.d = str;
        c21664619jl.d = str;
        C21658519im c21658519im = new C21658519im();
        c21658519im.LIZ(jSONObject);
        int iLJIJJ = LJIJJ(0, sQLiteDatabase, str, false, jSONArrayArr, jArr, c21670419kh, c21658519im);
        JSONArray jSONArrayLJIL = LJIL(c21665919jy, false, c21666519k42, c21666419k3, sQLiteDatabase, c21670419kh, LJIIIZ(jArr));
        if (jSONArrayLJIL.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        c21665919jy.z = !z;
        if (!LJIIIZ(jArr) && c21665919jy.z) {
            z2 = false;
        } else {
            String str2 = this.LIZ.c.LJIIIIZZ;
            if (!c21665919jy.z) {
                jSONArray = jSONArrayLJIL;
            } else {
                c21666519k42 = null;
            }
            c21664619jl.LJJIJL(str2, jSONObject, null, c21666519k42, jSONArray, jSONArrayArr, jArr, null, c21670419kh, i);
            z2 = false;
            LJJIFFI(c21664619jl, false, sQLiteDatabase, c21670419kh);
        }
        while (iLJIJJ < this.LIZLLL.length) {
            c21658519im.LIZ(jSONObject);
            iLJIJJ = LJIJJ(iLJIJJ, sQLiteDatabase, str, z2, jSONArrayArr, jArr, c21670419kh, c21658519im);
            if (LJIIIZ(jArr)) {
                c21664619jl.LJJIJL(this.LIZ.c.LJIIIIZZ, jSONObject, null, null, null, jSONArrayArr, jArr, null, c21670419kh, i);
                LJJIFFI(c21664619jl, false, sQLiteDatabase, c21670419kh);
            }
            z2 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(org.json.JSONObject r29, X.C21665919jy r30, X.C21664619jl r31, X.C21666419k3 r32, X.C21666519k4 r33, android.database.sqlite.SQLiteDatabase r34, org.json.JSONArray[] r35, long[] r36, java.util.HashMap<java.lang.String, org.json.JSONObject> r37, X.C21670419kh r38, int r39) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664719jm.LJIIZILJ(org.json.JSONObject, X.19jy, X.19jl, X.19k3, X.19k4, android.database.sqlite.SQLiteDatabase, org.json.JSONArray[], long[], java.util.HashMap, X.19kh, int):void");
    }
}
