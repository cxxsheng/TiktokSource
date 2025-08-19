package X;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.bridge.helper.MaterialState;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520870KOc {
    public static final C520870KOc LIZ = new C520870KOc();
    public static final ConcurrentHashMap<String, C406000FpD> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(JSONObject jSONObject) {
        int i;
        C520630KNe c520630KNeLJ = C520610KNc.LJ();
        int i2 = 0;
        int iLIZLLL = 1;
        if (c520630KNeLJ != null && c520630KNeLJ.LIZJ() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = i ^ 1;
        C0KOP c0kopLJI = C520610KNc.LJI();
        if (c0kopLJI != null && c0kopLJI.LIZ() == 1) {
            i2 = 1;
        }
        int i4 = i2 ^ 1;
        try {
            jSONObject.put("video_compress", i3);
            C0KOP c0kopLJI2 = C520610KNc.LJI();
            if (c0kopLJI2 != null) {
                iLIZLLL = c0kopLJI2.LIZLLL();
            }
            jSONObject.put("socket_num", iLIZLLL);
            Result.m1866constructorimpl(jSONObject.put("big_file_opt", i4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi26", "aviconp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        long jCurrentTimeMillis = 0;
        long longExtra = intent.getLongExtra("key.poi.comment.save.edit.start.time", 0L);
        if (longExtra > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - longExtra;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String stringExtra = intent.getStringExtra("enter_from");
        if (stringExtra == null) {
            stringExtra = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", stringExtra);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("pic_count", i);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("finish_edit_compress", mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ(int r7, android.content.Intent r8) {
        /*
            if (r8 == 0) goto L6a
            java.lang.String r5 = "key.open.poi.comment.page.time"
            r0 = 0
            long r3 = r8.getLongExtra(r5, r0)
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 != 0) goto L31
            android.net.Uri r3 = r8.getData()
            if (r3 == 0) goto L4e
            java.lang.String r2 = "extra"
            java.lang.String r4 = r3.getQueryParameter(r2)
            if (r4 == 0) goto L4e
            int r2 = r4.length()
            if (r2 == 0) goto L4e
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = "UTF-8"
            java.lang.String r2 = java.net.URLDecoder.decode(r4, r2)     // Catch: java.lang.Throwable -> L3b
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3b
            long r3 = r3.optLong(r5)     // Catch: java.lang.Throwable -> L3b
        L31:
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 <= 0) goto L4e
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r3
            goto L4e
        L3b:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r3 = "c.s.a.u.aw.p.br.h.poi26"
            java.lang.String r2 = "gsttifscex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r5, r4)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r2)
        L4e:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r2 = "duration"
            r3.appendParam(r2, r0)
            java.lang.String r0 = "count"
            r3.appendParam(r0, r7)
            java.util.Map r1 = r3.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "finish_thumb_Image_load"
            X.C1002310c54.LIZJ(r0, r1)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C520870KOc.LJ(int, android.content.Intent):void");
    }

    public final void LJFF(int i, String videoType, String vid, long j, long j2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(vid, "vid");
        LJI(this, MaterialState.COMPRESS, i, j, i2, j2, videoType, i3, vid, null, 256);
    }

    public static void LIZJ(MaterialState materialState, int i, long j, int i2, long j2, String str, String str2, Map map) {
        JSONObject jSONObjectPut;
        JSONObject jSONObject = new JSONObject(map);
        try {
            jSONObject.put("current_state", materialState.getState());
            jSONObject.put("update_status", i);
            jSONObject.put("duration", System.currentTimeMillis() - j);
            jSONObject.put("enter_from", C688270QsQ.LIZ);
            jSONObject.put("error_code", i2);
            jSONObject.put("net_status", NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext()));
            jSONObject.put("material_size", j2 / 1024);
            jSONObject.put("material_extension", str2);
            jSONObject.put("material_type", 1);
            if (str == null) {
                jSONObjectPut = null;
            } else {
                jSONObjectPut = jSONObject.put("material_id", str);
            }
            Result.m1866constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi26", "miminn", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1002310c54.LIZLLL("poi_comment_uploadImage_to_toolService_state", jSONObject);
    }

    public static void LIZLLL(int i, long j, int i2, long j2, int i3, int i4, Integer num, Integer num2, String str, Map extParams, int i5) {
        if ((i5 & 64) != 0) {
            num = null;
        }
        if ((i5 & 128) != 0) {
            num2 = null;
        }
        if ((i5 & 256) != 0) {
            str = null;
        }
        if ((i5 & 512) != 0) {
            extParams = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(extParams, "extParams");
        JSONObject jSONObject = new JSONObject(extParams);
        try {
            jSONObject.put("current_state", i4);
            jSONObject.put("update_status", i);
            jSONObject.put("duration", System.currentTimeMillis() - j);
            jSONObject.put("enter_from", C688270QsQ.LIZ);
            jSONObject.put("error_code", i2);
            jSONObject.put("net_status", NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext()));
            jSONObject.put("material_size", j2 / 1024);
            jSONObject.put("material_extension", i3);
            if (num != null) {
                jSONObject.put("exif_location", num.intValue());
                jSONObject.put("is_exif_perm_on", ObjectExtKt.toInt(SettingServiceImpl.LIZ().isExifPermissionSwitchOn()));
            }
            if (num2 != null) {
                jSONObject.put("gps_location", num2.intValue());
            }
            if (str != null) {
                jSONObject.put("material_id", str);
            }
            Result.m1866constructorimpl(jSONObject.put("material_type", 1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi26", "mimup", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1002310c54.LIZLLL("poi_comment_uploadImage_to_toolService_state", jSONObject);
    }

    public static void LJI(C520870KOc c520870KOc, MaterialState materialState, int i, long j, int i2, long j2, String str, int i3, String str2, Map map, int i4) {
        JSONObject jSONObjectPut;
        if ((i4 & 128) != 0) {
            str2 = "";
        }
        if ((i4 & 256) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        c520870KOc.getClass();
        JSONObject jSONObject = new JSONObject(map);
        try {
            jSONObject.put("current_state", materialState.getState());
            jSONObject.put("update_status", i);
            jSONObject.put("duration", System.currentTimeMillis() - j);
            jSONObject.put("enter_from", C688270QsQ.LIZ);
            jSONObject.put("error_code", i2);
            jSONObject.put("net_status", NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext()));
            jSONObject.put("material_size", Float.valueOf((j2 / 1024.0f) / 1024.0f));
            jSONObject.put("material_extension", str);
            jSONObject.put("material_type", 2);
            jSONObject.put("material_id", str2);
            jSONObject.put("video_duration", i3);
            LIZ(jSONObject);
            C406000FpD c406000FpD = LIZIZ.get(str2);
            if (c406000FpD != null) {
                jSONObject.put("total_duration", System.currentTimeMillis() - c406000FpD.LIZ);
                jSONObjectPut = jSONObject.put("video_compress_type", c406000FpD.LIZIZ);
            } else {
                jSONObjectPut = null;
            }
            Result.m1866constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi26", "mviinn", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1002310c54.LIZLLL("poi_comment_uploadImage_to_toolService_state", jSONObject);
    }
}
