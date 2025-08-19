package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.message.SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1317, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1317 extends SmartService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static final /* synthetic */ int o = 0;
    public boolean e;
    public boolean f;
    public SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel g;
    public int h;
    public SmartService i;
    public C131T j;
    public String k;
    public SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel l;

    /* renamed from: m, reason: collision with root package name */
    public float f4036m;
    public int n;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.i;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.i;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public AnonymousClass1317() {
        super("smart_interactive_notice_preload");
        this.k = "";
        this.f4036m = 0.5f;
        this.n = 1;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Map<String, Object> map;
        Map<? extends String, ? extends Object> map2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "exit_from_homepage_notification")) {
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            if (c19948512ue != null && (map = c19948512ue.LIZ) != null && (map2 = MapsKt__MapsKt.toMap(map)) != null) {
                smartInputData.LIZLLL().putAll(map2);
            }
            SmartDataTrackerService.Companion.getClass();
            C131S.LIZ.onSceneRealCheckAndReport(this.k, smartInputData);
            this.n = 1;
            C131T c131t = this.j;
            if (c131t != null) {
                c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent ");
            sb.append(type);
            sb.append(" report truth, inputData = ");
            sb.append(smartInputData);
            sb.append(' ');
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Integer num;
        String strRelease;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        Object obj = monitorData.LIZIZ.LIZLLL().get("session_predict_time");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            JSONObject jSONObject2 = new JSONObject();
            Map<String, Object> map = realExtData.LIZ;
            if (map != null) {
                for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
                    if (!(entry.getValue() instanceof Aweme) && !(entry.getValue() instanceof User) && entry.getValue() != null) {
                        jSONObject2.putOpt((String) entry.getKey(), JSONObject.wrap(entry.getValue()));
                    }
                }
            }
            jSONObject.putOpt("real_ext_data_stay", jSONObject2);
            if (iIntValue == 1) {
                strRelease = "enter_message_1";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive_unread_");
                sb.append(iIntValue - 1);
                strRelease = StringBuilderCache.release(sb);
            }
            Object objLIZIZ = realExtData.LIZIZ(strRelease);
            if (objLIZIZ != null) {
                jSONObject.put("ss_result", objLIZIZ.toString());
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r5.f != false) goto L16;
     */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r6, com.ss.ugc.clientai.core.api.SmartInputData r8, final com.ss.ugc.clientai.core.api.SmartService.Callback r9) {
        /*
            r5 = this;
            int r0 = r5.h
            r2 = 1
            int r0 = r0 + 1
            r5.h = r0
            X.12tC r0 = X.AbstractC19939512tC.LJIILJJIL
            r3 = 0
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.LIZIZ
        Le:
            X.12tC r0 = X.C19939612tD.LJ(r0)
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LJIIJJI()
            if (r4 == 0) goto L48
            com.ss.android.ugc.aweme.ml.impl.message.SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel r1 = r5.g
            boolean r0 = r5.enable()
            if (r0 == 0) goto L35
            if (r1 == 0) goto L35
            com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig r1 = r1.getFilters()
            if (r1 == 0) goto L40
            X.0vnN r0 = com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig.Companion
            r0.getClass()
            boolean r0 = X.C1760140vnN.LIZ(r1)
            if (r0 != 0) goto L40
        L35:
            if (r9 == 0) goto L3f
            com.ss.ugc.clientai.core.api.SmartOutputData r0 = new com.ss.ugc.clientai.core.api.SmartOutputData
            r0.<init>(r3)
            r9.onSmartResult(r0)
        L3f:
            return
        L40:
            boolean r0 = r5.f
            if (r0 == 0) goto L48
            goto L35
        L45:
            r0 = r3
            goto Le
        L47:
            r4 = r3
        L48:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startSmartPreloadJudge enabled:"
            r1.append(r0)
            boolean r0 = r5.enable()
            r1.append(r0)
            java.lang.String r0 = " aid:"
            r1.append(r0)
            if (r4 == 0) goto Lbe
            java.lang.String r0 = r4.getAid()
        L63:
            r1.append(r0)
            r0 = 45
            r1.append(r0)
            if (r4 == 0) goto Lbc
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.getNickname()
        L77:
            r1.append(r0)
            java.lang.String r0 = " runCount:"
            r1.append(r0)
            int r0 = r5.h
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.f = r2
            if (r8 == 0) goto Lad
            java.util.Map r2 = r8.LIZLLL()
            if (r2 == 0) goto Lad
            if (r4 == 0) goto L9d
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto L9d
            java.lang.String r3 = r0.getNickname()
        L9d:
            java.lang.String r0 = "predict_nick_name"
            r2.put(r0, r3)
            int r0 = r5.n
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "session_predict_time"
            r2.put(r0, r1)
        Lad:
            com.ss.ugc.clientai.core.api.SmartService r3 = r5.i
            if (r3 == 0) goto Lbb
            X.1316 r2 = new X.1316
            r2.<init>()
            r0 = 0
            r3.LJIIJJI(r0, r8, r2)
        Lbb:
            return
        Lbc:
            r0 = r3
            goto L77
        Lbe:
            r0 = r3
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1317.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }
}
