package X;

import android.os.Bundle;
import android.util.LongSparseArray;
import com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.feature.api.IFeedFeatureManager;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.push.BuildConfig;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ZhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910620ZhB implements InterfaceC911610Zim, IRoomLifecycleObserverAdapter {
    public static boolean c;
    public static JSONArray d;
    public static JSONObject e;
    public static Long f;
    public static long g;
    public static Long h;
    public static Integer i;
    public static Float j;
    public static boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f2681m;
    public static String n;
    public static String o;
    public static Bundle p;
    public static Long q;
    public static Integer r;
    public static Boolean s;
    public static final C910620ZhB a = new C910620ZhB();
    public static final C910640ZhD b = C910680ZhH.LIZ.getValue();
    public static final SimpleDateFormat k = new SimpleDateFormat("HH:mm", Locale.CHINA);

    /* renamed from: t, reason: collision with root package name */
    public static final Map<String, Integer> f2682t = MapsKt__MapsKt.mapOf(TuplesKt.to("preload", 0), TuplesKt.to(BuildConfig.BUILD_TYPE, 1), TuplesKt.to("reuse", 2), TuplesKt.to("wait", 3), TuplesKt.to("limit", 4), TuplesKt.to("abandon", 5), TuplesKt.to("timeout", 7), TuplesKt.to("other", -1));
    public static final RunnableC910630ZhC u = RunnableC910630ZhC.a;
    public static final RunnableC910660ZhF v = RunnableC910660ZhF.a;
    public static final RunnableC910670ZhG w = RunnableC910670ZhG.a;

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomBackground() {
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomExit(long j2, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    public final void LJII() {
        f = null;
        p = null;
        d = null;
        e = null;
        h = null;
        q = null;
        i = null;
        s = null;
        j = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF() {
        /*
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C910620ZhB.i = r0
            org.json.JSONArray r1 = X.C910620ZhB.d
            r2 = 0
            if (r1 == 0) goto L54
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            org.json.JSONObject r1 = r1.optJSONObject(r0)
            if (r1 == 0) goto L54
            java.lang.String r0 = "room_id"
            long r0 = r1.optLong(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L23:
            X.C910620ZhB.f = r0
            org.json.JSONObject r1 = X.C910620ZhB.e
            if (r1 == 0) goto L52
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r1 = r1.opt(r0)
        L31:
            boolean r0 = r1 instanceof android.os.Bundle
            if (r0 == 0) goto L38
            r2 = r1
            android.os.Bundle r2 = (android.os.Bundle) r2
        L38:
            X.C910620ZhB.p = r2
            X.0ZhD r0 = X.C910620ZhB.b
            long r0 = r0.LIZIZ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.C910620ZhB.h = r0
            X.0ZhC r1 = X.C910620ZhB.u
            if (r1 == 0) goto L51
            android.os.Handler r0 = com.bytedance.android.live.core.utils.GlobalHandler.LIZIZ()
            r0.post(r1)
        L51:
            return
        L52:
            r1 = r2
            goto L31
        L54:
            r0 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C910620ZhB.LJFF():void");
    }

    public final boolean LIZLLL() throws ParseException {
        C910640ZhD c910640ZhD = b;
        if (c910640ZhD.LIZLLL()) {
            String strLJIIIZ = n;
            if (strLJIIIZ == null) {
                strLJIIIZ = c910640ZhD.LJIIIZ();
            }
            int iLIZJ = LIZJ(strLJIIIZ);
            String strLJIIIIZZ = o;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = c910640ZhD.LJIIIIZZ();
            }
            int iLIZJ2 = LIZJ(strLJIIIIZZ);
            Calendar calendar = Calendar.getInstance();
            C630990OiE.LIZ.getClass();
            calendar.setTimeInMillis(C630990OiE.LIZIZ + System.currentTimeMillis());
            int i2 = (calendar.get(11) * 60) + calendar.get(12);
            if (iLIZJ < 0 || iLIZJ2 < 0 || i2 < 0 || (iLIZJ <= i2 && i2 < iLIZJ2)) {
                return true;
            }
        }
        return false;
    }

    public static int LIZJ(String str) throws ParseException {
        if (str != null) {
            try {
                Date date = k.parse(str);
                if (date != null) {
                    return (date.getHours() * 60) + date.getMinutes();
                }
                return -1;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.sky5.sky12", "glimti", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public final void LJI(boolean z) {
        RunnableC910630ZhC runnableC910630ZhC = u;
        if (runnableC910630ZhC != null) {
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), runnableC910630ZhC);
        }
        if (l) {
            RunnableC910660ZhF runnableC910660ZhF = v;
            if (runnableC910660ZhF != null) {
                if (!z) {
                    runnableC910660ZhF.run();
                }
                QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), runnableC910660ZhF);
            }
            l = false;
        }
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void LJL(IRoom room) {
        boolean z;
        ILivePlayerClient livePlayerClient;
        Intrinsics.checkNotNullParameter(room, "room");
        long id = room.getId();
        Long l2 = f;
        if (l2 != null && id == l2.longValue()) {
            z = true;
            if (l) {
                IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
                if (iPullStreamService != null && (livePlayerClient = iPullStreamService.getLivePlayerClient(room.getId(), p)) != null) {
                    livePlayerClient.setPreplayShow(1);
                }
                LJ("reuse");
            }
        } else {
            z = false;
            r = 1;
        }
        LJI(z);
        boolean z2 = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSameRoom: ");
        sb.append(z);
        C911390ZiQ.LIZLLL("LAI-SkylightPreloadPredictManager", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObject2;
        JSONObject feature;
        IFeedFeatureManager feedFeatureManager;
        LongSparseArray longSparseArray;
        JSONObject jSONObjectOptJSONObject;
        d = jSONObject.optJSONArray("room_params");
        e = jSONObject.optJSONObject("room_bundle");
        jSONObject.putOpt("live_skylight_preload_ab_params", C599802Fl.LIZIZ(b.LIZ()));
        ArrayList<String> arrayListLJII = C910680ZhH.LIZ.getValue().LJII();
        if (arrayListLJII != null && !arrayListLJII.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            jSONObject2 = null;
        } else {
            jSONObject2 = new JSONObject();
            for (int i2 = 0; i2 < arrayListLJII.size(); i2++) {
                String str = arrayListLJII.get(i2);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                String str2 = str;
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (feedFeatureManager = iFeatureService.getFeedFeatureManager()) != null) {
                    feature = feedFeatureManager.getFeature(str2);
                } else {
                    feature = null;
                }
                jSONObject2.putOpt(str2, feature);
            }
        }
        jSONObject.putOpt("aweme_feed_feature", jSONObject2);
        C910640ZhD c910640ZhD = b;
        if (c910640ZhD.LJIIZILJ() && c910640ZhD.LJI() && d != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Object objOpt = jSONObject.opt("room_id_to_anchor_id_map");
            if ((objOpt instanceof LongSparseArray) && (longSparseArray = (LongSparseArray) objOpt) != null) {
                for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
                    arrayList3.add(Long.valueOf(longSparseArray.keyAt(i3)));
                    arrayList2.add(longSparseArray.valueAt(i3));
                    JSONArray jSONArray = d;
                    if (jSONArray != null && (jSONObjectOptJSONObject = jSONArray.optJSONObject(i3)) != null) {
                        arrayList.add(Long.valueOf(jSONObjectOptJSONObject.optLong("anchor_id")));
                    }
                }
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty() && !arrayList.isEmpty()) {
                    jSONObject.remove("room_id_to_anchor_id_map");
                }
            }
        }
        jSONObject.putOpt("user_params", FeatureUtils.LJ());
        jSONObject.remove("room_bundle");
        f2681m = jSONObject.optBoolean("from_click");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    @Override // X.InterfaceC911610Zim
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.ai.api.InferResponse r6) {
        /*
            r5 = this;
            android.os.Handler r1 = com.bytedance.android.live.core.utils.GlobalHandler.LIZIZ()
            X.0ZhG r0 = X.C910620ZhB.w
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            boolean r0 = r6.LIZ
            r4 = 1
            if (r0 != r4) goto Lab
            boolean r0 = r6 instanceof X.C910690ZhI
            if (r0 == 0) goto Lab
            X.0ZhI r6 = (X.C910690ZhI) r6
            com.bytedance.android.live.ai.impl.services.skylightPreload.SkylightPreloadPredictResultStrategy r1 = r6.LJFF
            r3 = 0
            if (r1 == 0) goto L35
            java.lang.String r0 = r1.getLimitTimeStart()
        L1d:
            X.C910620ZhB.n = r0
            if (r1 == 0) goto L33
            java.lang.String r0 = r1.getLimitTimeEnd()
        L25:
            X.C910620ZhB.o = r0
            boolean r0 = r5.LIZLLL()
            if (r0 == 0) goto L37
            java.lang.String r0 = "limit"
            r5.LJ(r0)
            return
        L33:
            r0 = r3
            goto L25
        L35:
            r0 = r3
            goto L1d
        L37:
            if (r1 == 0) goto L92
            com.bytedance.android.live.ai.impl.services.skylightPreload.PredictResultStrategy r2 = r1.getPredictPreloadResult()
            if (r2 == 0) goto L93
            java.lang.Float r0 = r2.getPredictProb()
        L43:
            X.C910620ZhB.j = r0
            if (r2 == 0) goto L90
            java.lang.Long r0 = r2.getRoomId()
        L4b:
            X.C910620ZhB.f = r0
            if (r2 == 0) goto L8e
            java.lang.Long r0 = r2.getDuration()
        L53:
            X.C910620ZhB.h = r0
            if (r2 == 0) goto L8c
            java.lang.Integer r0 = r2.getIndex()
        L5b:
            X.C910620ZhB.i = r0
            if (r2 == 0) goto Lc2
            boolean r0 = r2.getValue()
            if (r0 != r4) goto Lc2
            java.lang.Long r0 = X.C910620ZhB.f
            if (r0 == 0) goto Lc2
            X.C910620ZhB.c = r4
            org.json.JSONObject r1 = X.C910620ZhB.e
            if (r1 == 0) goto L8a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r1 = r1.opt(r0)
        L77:
            boolean r0 = r1 instanceof android.os.Bundle
            if (r0 == 0) goto L7e
            r3 = r1
            android.os.Bundle r3 = (android.os.Bundle) r3
        L7e:
            X.C910620ZhB.p = r3
            if (r3 != 0) goto L95
            X.0ZhB r1 = X.C910620ZhB.a
            java.lang.String r0 = "other"
            r1.LJ(r0)
            return
        L8a:
            r1 = r3
            goto L77
        L8c:
            r0 = r3
            goto L5b
        L8e:
            r0 = r3
            goto L53
        L90:
            r0 = r3
            goto L4b
        L92:
            r2 = r3
        L93:
            r0 = r3
            goto L43
        L95:
            java.lang.Long r0 = r2.getStartTime()
            if (r0 == 0) goto Lcc
            long r2 = r0.longValue()
            X.0ZhC r1 = X.C910620ZhB.u
            if (r1 == 0) goto Lcc
            android.os.Handler r0 = com.bytedance.android.live.core.utils.GlobalHandler.LIZIZ()
            r0.postDelayed(r1, r2)
            return
        Lab:
            boolean r0 = X.C910620ZhB.c
            if (r0 != 0) goto Lcc
            X.0ZhD r0 = X.C910620ZhB.b
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto Lcc
            boolean r0 = r5.LIZLLL()
            if (r0 == 0) goto Lbe
            return
        Lbe:
            LJFF()
            return
        Lc2:
            X.C910620ZhB.c = r4
            java.lang.String r0 = "abandon"
            r5.LJ(r0)
            r5.LJII()
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C910620ZhB.LIZ(com.bytedance.android.live.ai.api.InferResponse):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJ(String str) {
        String string;
        String string2;
        String string3;
        Object obj;
        long jLongValue = 0;
        switch (str.hashCode()) {
            case -318476791:
                if (str.equals("preload")) {
                    q = 0L;
                    break;
                }
                break;
            case 3641717:
                if (str.equals("wait")) {
                    q = 0L;
                    break;
                }
                break;
            case 102976443:
                if (str.equals("limit")) {
                    q = 0L;
                    break;
                }
                break;
            case 108406388:
                if (str.equals("reuse")) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - g;
                    Long l2 = h;
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    }
                    q = Long.valueOf(Math.min(jCurrentTimeMillis, jLongValue));
                    break;
                }
                break;
            case 1090594823:
                if (str.equals(BuildConfig.BUILD_TYPE)) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - g;
                    Long l3 = h;
                    if (l3 != null) {
                        jLongValue = l3.longValue();
                    }
                    q = Long.valueOf(Math.min(jCurrentTimeMillis2, jLongValue));
                    if (r == null) {
                        r = 0;
                        break;
                    }
                }
                break;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("type", String.valueOf(f2682t.get(str)));
        Long l4 = f;
        if (l4 != null) {
            string = l4.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("room_id", string);
        Integer num = i;
        if (num != null) {
            string2 = num.toString();
        } else {
            string2 = null;
        }
        pairArr[2] = TuplesKt.to("index", string2);
        Long l5 = h;
        if (l5 != null) {
            string3 = l5.toString();
        } else {
            string3 = null;
        }
        pairArr[3] = TuplesKt.to("predict_duration", string3);
        boolean z = f2681m;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("from_click", obj);
        pairArr[5] = TuplesKt.to("release_reason", String.valueOf(r));
        if (!c) {
            str2 = "0";
        }
        pairArr[6] = TuplesKt.to("predict_ready", str2);
        pairArr[7] = TuplesKt.to("preload_duration", String.valueOf(q));
        pairArr[8] = TuplesKt.to("predict_prob", String.valueOf(j));
        iLiveLoggerLIZLLL.sendLog("livesdk_liveai_skylight_preload", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        r = null;
    }
}
