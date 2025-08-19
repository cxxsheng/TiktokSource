package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.super_resolution.SmartSuperResolutionConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.132n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199882132n extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int v = 0;
    public boolean e;
    public SmartSuperResolutionConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public C131T j;
    public float k;
    public Object l;

    /* renamed from: m, reason: collision with root package name */
    public long f4043m;
    public String n;
    public long o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4044t;
    public SmartOutputData u;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025d A[PHI: r32
      0x025d: PHI (r32v8 float) = (r32v7 float), (r32v21 float), (r32v7 float) binds: [B:100:0x020e, B:114:0x025b, B:106:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x07c0 A[EDGE_INSN: B:415:0x07c0->B:374:0x07c0 BREAK  A[LOOP:5: B:362:0x0774->B:419:0x0774], SYNTHETIC] */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r46) {
        /*
            Method dump skipped, instructions count: 2073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199882132n.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C199882132n() {
        super("smart_super_resolution_predict");
        this.k = 0.5f;
        this.l = 0;
        this.f4043m = 500L;
        this.u = new SmartOutputData((Object) null);
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        if (this.i) {
            return null;
        }
        if (this.f4044t && this.s) {
            return this.u;
        }
        SmartService smartService = this.g;
        if (smartService == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        Object obj = this.l;
        JSONObject jSONObject2 = monitorData.LJFF;
        if (jSONObject2.has("threshold")) {
            double dOptDouble = jSONObject2.optDouble("threshold", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("f_result", 0.0d);
            if (dOptDouble2 >= dOptDouble) {
                str = "true";
            } else {
                str = "false";
            }
            jSONObject.put("s_result", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("threshold:");
            sb.append(dOptDouble);
            sb.append(" score:");
            sb.append(dOptDouble2);
            sb.append(" s_result:");
            sb.append(jSONObject.opt("s_result"));
            StringBuilderCache.release(sb);
        }
        InputFeaturesConfig realConfig = monitorData.LIZ.getRealConfig();
        if (realConfig != null && realConfig.getFeatureFilterKeys() != null) {
            C19956312vu.LIZIZ(monitorData, realExtData, C199875132g.LJFF(C19948912ui.LIZ(String.valueOf(obj)), null));
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Object objLIZIZ;
        String aid;
        String nickname;
        Aweme awemeLIZ;
        User author;
        Aweme awemeLIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1877535187:
                if (type.equals("play_stop")) {
                    if (c19948512ue != null && (awemeLIZ2 = C19947612uV.LIZ(c19948512ue)) != null) {
                        aid = awemeLIZ2.getAid();
                    } else {
                        aid = null;
                    }
                    this.l = aid;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("curAid: ");
                    sb.append(this.l);
                    sb.append(" authorname:");
                    if (c19948512ue != null && (awemeLIZ = C19947612uV.LIZ(c19948512ue)) != null && (author = awemeLIZ.getAuthor()) != null) {
                        nickname = author.getNickname();
                    } else {
                        nickname = null;
                    }
                    sb.append(nickname);
                    StringBuilderCache.release(sb);
                    C131T c131t = this.j;
                    if (c131t != null) {
                        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                        break;
                    }
                }
                break;
            case 424721235:
                if (type.equals("app_enter_background")) {
                    this.r = 0;
                    break;
                }
                break;
            case 956314680:
                if (type.equals("video_play_quality")) {
                    if (c19948512ue == null || (objLIZIZ = c19948512ue.LIZIZ("is_sr")) == null) {
                        objLIZIZ = 0;
                    }
                    if (Intrinsics.areEqual(objLIZIZ, (Object) 1)) {
                        this.p = 0;
                    } else {
                        this.p++;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cur aweme isSr: ");
                    sb2.append(objLIZIZ);
                    sb2.append(", lastSrGap: ");
                    sb2.append(this.p);
                    StringBuilderCache.release(sb2);
                    break;
                }
                break;
            case 1274399484:
                if (type.equals("play_prepare")) {
                    this.q++;
                    this.r++;
                    break;
                }
                break;
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        if (!enable()) {
            return;
        }
        C20010613Bd.LIZJ(j, new Runnable() { // from class: X.132o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartOutputData smartOutputDataRunSync = this.a.runSync(smartInputData);
                SmartService.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onSmartResult(smartOutputDataRunSync);
                }
            }
        });
    }

    public final boolean LJIILJJIL(float f, float f2, float f3, float f4, int i, int i2, int i3, int i4) {
        float fLIZJ;
        float f5;
        InterfaceC1013140cMX interfaceC1013140cMXLIZIZ = C134J.LIZIZ();
        if (interfaceC1013140cMXLIZIZ != null) {
            fLIZJ = interfaceC1013140cMXLIZIZ.LIZJ();
        } else {
            fLIZJ = 0.0f;
        }
        boolean zLJIILIIL = C199923134c.LJIILIIL();
        SmartSuperResolutionConfig smartSuperResolutionConfig = this.f;
        if (smartSuperResolutionConfig != null && smartSuperResolutionConfig.getSrPythiaOpt()) {
            if (zLJIILIIL) {
                f5 = f2;
            } else {
                f5 = f4;
            }
            if (fLIZJ >= f5) {
                return true;
            }
        }
        int iLIZ = C199923134c.LIZ();
        float fLIZIZ = C199923134c.LIZIZ();
        C199925134e.LIZJ();
        float f6 = (float) C199925134e.LIZIZ;
        if (zLJIILIIL) {
            if (iLIZ < i || fLIZIZ > i2 || f6 > f || (fLIZJ > 0.0f && fLIZJ < f2)) {
                return false;
            }
        } else if (iLIZ < i3 || fLIZIZ > i4 || f6 > f3 || (fLIZJ > 0.0f && fLIZJ < f4)) {
            return false;
        }
        return true;
    }
}
