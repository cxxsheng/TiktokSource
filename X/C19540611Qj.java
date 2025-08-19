package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19540611Qj implements C120X {
    public final Context a;
    public C11N4 b;
    public final C11OZ c;
    public final Map<Integer, Integer> d;

    @Override // X.C120X
    public final void LJJJJLL(Object cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (cb instanceof C11N4) {
            this.b = (C11N4) cb;
        }
    }

    @Override // X.C120X
    public final boolean LJLIL(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.c.LJFF(this.a, data);
    }

    public C19540611Qj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = new C11OZ(this.a, null);
        this.d = new LinkedHashMap();
    }

    @Override // X.C120X
    public final void LLILLJJLI(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C19540711Qk.LIZ.LIZLLL(this.a, new C11N9() { // from class: X.11NA
            @Override // X.C11N9
            public final void LIZIZ(List<C19545211Sd> downloadList) {
                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
            }

            @Override // X.C11N9
            public final void LIZ(JSONObject jSONObject) {
                C11N4 c11n4 = this.LIZ.b;
                if (c11n4 != null && jSONObject != null) {
                    c11n4.LJ("gsdk.downloadListEvent", jSONObject);
                }
            }
        }, data, true);
    }

    @Override // X.C120X
    public final void LJJZZIII(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iOptInt = data.optInt("token");
        Integer numRemove = this.d.remove(Integer.valueOf(iOptInt));
        if (numRemove == null) {
            numRemove = Integer.valueOf(iOptInt);
        }
        C19540711Qk.LIZ.LJIIJ(this.a, C19545411Sf.LIZ(numRemove.intValue(), data));
    }

    @Override // X.C120X
    public final void cancelDownloadApp(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iOptInt = data.optInt("token");
        Integer numRemove = this.d.remove(Integer.valueOf(iOptInt));
        if (numRemove == null) {
            numRemove = Integer.valueOf(iOptInt);
        }
        C19540711Qk.LIZ.LIZIZ(this.a, C19545411Sf.LIZ(numRemove.intValue(), data));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(X.C19545211Sd r7) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.android.gamecp.business.download.DownloadListManager.LIZ
            java.lang.String r0 = r7.LJJLIIIJLLLLLLLZ
            java.lang.String r3 = ""
            if (r0 != 0) goto L9
            r0 = r3
        L9:
            X.11Sd r0 = com.bytedance.android.gamecp.business.download.DownloadListManager.LIZJ(r0)
            if (r0 == 0) goto L12
            int r0 = r0.LJJZZIII
            return r0
        L12:
            android.util.LruCache<java.lang.String, kotlin.Triple<java.lang.Integer, java.lang.Object, java.lang.Boolean>> r0 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZ
            java.lang.Long r0 = r7.LJJJIL
            boolean r0 = X.C11U6.LJII(r0)
            if (r0 != 0) goto L28
            r0 = -2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L21:
            if (r0 == 0) goto L41
            int r0 = r0.intValue()
            return r0
        L28:
            boolean r0 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZIZ()
            if (r0 == 0) goto L41
            android.util.LruCache<java.lang.String, kotlin.Triple<java.lang.Integer, java.lang.Object, java.lang.Boolean>> r1 = com.bytedance.android.gamecp.business.download.GameStatusCacheHelper.LIZ
            java.lang.String r0 = r7.LJIIJ
            java.lang.Object r0 = r1.get(r0)
            kotlin.Triple r0 = (kotlin.Triple) r0
            if (r0 == 0) goto L41
            java.lang.Object r0 = r0.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L21
        L41:
            java.lang.String r2 = r7.LJJJLL
            java.lang.String r0 = r7.LJJLIIIJLLLLLLLZ
            if (r0 == 0) goto L48
            r3 = r0
        L48:
            int r0 = r7.LJJLIIIJILLIZJL
            java.lang.String r4 = r7.LJJLIIIJJIZ
            java.lang.Long r1 = r7.LJJJIL
            java.util.List<com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg> r6 = r7.LIZ
            java.lang.String r5 = r7.LJIJ
            X.11R2 r0 = X.C11R0.LIZ(r0, r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L61
            java.lang.Integer r0 = r0.LIZ
            if (r0 == 0) goto L61
            int r0 = r0.intValue()
            return r0
        L61:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19540611Qj.LIZ(X.11Sd):int");
    }

    @Override // X.C120X
    public final void LJJIIZ(final JSONObject data) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        C19540311Qg.LIZIZ(data);
        int iOptInt = data.optInt("token");
        Integer num = (Integer) ((LinkedHashMap) this.d).get(Integer.valueOf(iOptInt));
        if (num != null) {
            iLJFF = num.intValue();
        } else {
            DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
            iLJFF = DownloadInfoFactory.LJFF();
        }
        this.d.put(Integer.valueOf(iOptInt), Integer.valueOf(iLJFF));
        final C19545211Sd c19545211SdLIZ = C19545411Sf.LIZ(iLJFF, data);
        c19545211SdLIZ.LJJZZIII = LIZ(c19545211SdLIZ);
        C19540711Qk.LIZ.LJIIIZ(this.a, c19545211SdLIZ, new IGameDownloadListener() { // from class: X.11Pk
            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJIJJ(int i) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LLJJ(int i) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void R(int i) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onReady() throws JSONException {
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str == null) {
                    str = "";
                }
                c19540611Qj.LIZIZ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "idle")), jSONObject);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onUpdate() throws JSONException {
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str == null) {
                    str = "";
                }
                c19540611Qj.LIZIZ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "update")), jSONObject);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onCancel() throws JSONException {
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str == null) {
                    str = "";
                }
                c19540611Qj.LIZIZ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "cancel_download"), TuplesKt.to("total_bytes", String.valueOf(c19545211SdLIZ.LJLJJLL.LIZIZ)), TuplesKt.to("current_bytes", String.valueOf(c19545211SdLIZ.LJLJJLL.LIZJ))), jSONObject);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onInstalled(InstalledFinishData installedFinishData) throws JSONException {
                Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str == null) {
                    str = "";
                }
                c19540611Qj.LIZIZ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "installed")), jSONObject);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJI(String str) throws JSONException {
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str2 = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str2 == null) {
                    str2 = "";
                }
                c19540611Qj.LIZIZ(str2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "download_finished"), TuplesKt.to("total_bytes", String.valueOf(c19545211SdLIZ.LJLJJLL.LIZIZ)), TuplesKt.to("current_bytes", String.valueOf(c19545211SdLIZ.LJLJJLL.LIZJ))), jSONObject);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIIJ(ProgressData progressData) throws JSONException {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str == null) {
                    str = "";
                }
                c19540611Qj.LIZIZ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "download_paused"), TuplesKt.to("total_bytes", String.valueOf(progressData.getTotalBytes())), TuplesKt.to("current_bytes", String.valueOf(progressData.getRealCurrentBytes()))), jSONObject);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIJJI(ProgressData progressData) throws JSONException {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str == null) {
                    str = "";
                }
                c19540611Qj.LIZIZ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "download_active"), TuplesKt.to("total_bytes", String.valueOf(progressData.getTotalBytes())), TuplesKt.to("current_bytes", String.valueOf(progressData.getRealCurrentBytes()))), jSONObject);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onError(int i) throws JSONException {
                C19540611Qj c19540611Qj = this.a;
                JSONObject jSONObject = data;
                String str = c19545211SdLIZ.LJJLIIIJLLLLLLLZ;
                if (str == null) {
                    str = "";
                }
                c19540611Qj.LIZIZ(str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "download_failed"), TuplesKt.to("total_bytes", String.valueOf(c19545211SdLIZ.LJLJJLL.LIZIZ)), TuplesKt.to("current_bytes", String.valueOf(c19545211SdLIZ.LJLJJLL.LIZJ)), TuplesKt.to("fail_status", String.valueOf(i))), jSONObject);
            }
        }, false);
    }

    @Override // X.C120X
    public final void LLIILZL(JSONObject data) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        C19540311Qg.LIZIZ(data);
        int iOptInt = data.optInt("token");
        Integer num = (Integer) ((LinkedHashMap) this.d).get(Integer.valueOf(iOptInt));
        if (num != null) {
            iLJFF = num.intValue();
        } else {
            DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
            iLJFF = DownloadInfoFactory.LJFF();
        }
        this.d.put(Integer.valueOf(iOptInt), Integer.valueOf(iLJFF));
        C19545211Sd c19545211SdLIZ = C19545411Sf.LIZ(iLJFF, data);
        c19545211SdLIZ.LJJZZIII = LIZ(c19545211SdLIZ);
        C19540711Qk.LIZ.LIZ(this.a, c19545211SdLIZ);
    }

    public final void LIZIZ(String str, Map map, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("message", "success");
            jSONObject2.put("appad", jSONObject);
            jSONObject2.put("hit_group", str);
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            C19540311Qg.LIZ(jSONObject);
            C11N4 c11n4 = this.b;
            if (c11n4 != null) {
                c11n4.LJ("app_ad_event", jSONObject2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam1.MiniAppGameCenterServiceOpt", "sencalbac", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
