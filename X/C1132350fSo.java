package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132350fSo extends AbstractC1133610fUq implements InterfaceC1132150fSU {
    public C1130260fPR c;
    public volatile int d;
    public C1894850zIe e;
    public C1132970fTo f;

    @Override // X.InterfaceC1132150fSU
    public final boolean LLLLIILLL() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1132150fSU
    public final void LIZ() {
        this.b = false;
        LJJLJ();
        InterfaceC1132370fSq interfaceC1132370fSqLLIFFJFJJ = LLIFFJFJJ();
        if (interfaceC1132370fSqLLIFFJFJJ != null) {
            interfaceC1132370fSqLLIFFJFJJ.hide();
        }
    }

    public final InterfaceC1132370fSq LLIFFJFJJ() {
        return (InterfaceC1132370fSq) this.a.LJJ(InterfaceC1132370fSq.class);
    }

    @Override // X.InterfaceC1132150fSU
    public final boolean LLILLL() {
        if (this.d == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1132150fSU
    public final String getTaskId() {
        Long lLJI;
        C1130270fPS c1130270fPSLIZ;
        C1130260fPR c1130260fPR = this.c;
        if (c1130260fPR != null && (c1130270fPSLIZ = c1130260fPR.LIZ()) != null) {
            lLJI = c1130270fPSLIZ.LJI();
        } else {
            lLJI = null;
        }
        return String.valueOf(lLJI);
    }

    public final void LJJLJ() {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1132370fSq.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1133400fUV) it.next()).hide();
            }
        }
        this.c = null;
        this.d = 1;
        C1894850zIe c1894850zIe = this.e;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        this.e = null;
    }

    @Override // X.InterfaceC1132150fSU
    public final void enable() {
        this.b = true;
        if (this.d == 2) {
            InterfaceC1132370fSq interfaceC1132370fSqLLIFFJFJJ = LLIFFJFJJ();
            if (interfaceC1132370fSqLLIFFJFJJ != null) {
                interfaceC1132370fSqLLIFFJFJJ.LLLLLJIL(this.c, null);
            }
            InterfaceC1132370fSq interfaceC1132370fSqLLIFFJFJJ2 = LLIFFJFJJ();
            if (interfaceC1132370fSqLLIFFJFJJ2 != null) {
                interfaceC1132370fSqLLIFFJFJJ2.LLJJJ();
                return;
            }
            return;
        }
        if (this.c == null) {
            this.d = 1;
            return;
        }
        if (this.d == 2) {
            enable();
            return;
        }
        InterfaceC1132370fSq interfaceC1132370fSqLLIFFJFJJ3 = LLIFFJFJJ();
        if (interfaceC1132370fSqLLIFFJFJJ3 != null) {
            interfaceC1132370fSqLLIFFJFJJ3.LLLLLJIL(this.c, this.f);
        }
        InterfaceC1132370fSq interfaceC1132370fSqLLIFFJFJJ4 = LLIFFJFJJ();
        if (interfaceC1132370fSqLLIFFJFJJ4 == null) {
            return;
        }
        interfaceC1132370fSqLLIFFJFJJ4.LJLJJL(new ALambdaS856S0100000_25(this, 474));
    }

    @Override // X.InterfaceC1132150fSU
    public final void LLLLLLJ() {
        String strLIZJ;
        String strLIZIZ;
        String enterFrom;
        C1130270fPS c1130270fPSLIZ;
        C1130270fPS c1130270fPSLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExtendAreaClick, taskExtendAreaInfo=");
        sb.append(this.c);
        C779860Ubl.LIZJ("schedule_component", StringBuilderCache.release(sb));
        C1130260fPR c1130260fPR = this.c;
        if (c1130260fPR != null && (c1130270fPSLIZ2 = c1130260fPR.LIZ()) != null) {
            strLIZJ = c1130270fPSLIZ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C1130260fPR c1130260fPR2 = this.c;
        if (c1130260fPR2 != null && (c1130270fPSLIZ = c1130260fPR2.LIZ()) != null) {
            strLIZIZ = c1130270fPSLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (Intrinsics.areEqual(strLIZJ, "task_page") && StringUtilsKt.isNonNullOrEmpty(strLIZIZ) && currentActivity != null) {
            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1128920fNH.class);
            if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                enterFrom = "";
            }
            C1132100fSP.LJI(enterFrom, null, false);
            IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
            if (iAdsUriJumperServiceLIZ != null) {
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                iAdsUriJumperServiceLIZ.startAdsAppActivity(currentActivity, strLIZIZ, null);
            }
            LJJLJ();
            InterfaceC1132030fSI interfaceC1132030fSI = (InterfaceC1132030fSI) this.a.query(InterfaceC1132030fSI.class);
            if (interfaceC1132030fSI != null) {
                interfaceC1132030fSI.LJJJJIZL();
                return;
            }
            return;
        }
        InterfaceC1128920fNH interfaceC1128920fNH = (InterfaceC1128920fNH) this.a.query(InterfaceC1128920fNH.class);
        if (interfaceC1128920fNH == null) {
            return;
        }
        interfaceC1128920fNH.LLLJ("pendant_schedule_extend", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132350fSo(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        this.d = 1;
    }

    @Override // X.InterfaceC1132150fSU
    public final void LLJILJIL(C1130260fPR c1130260fPR) {
        InterfaceC1132030fSI interfaceC1132030fSI;
        LLLFF(c1130260fPR, null);
        if (this.c != null && (interfaceC1132030fSI = (InterfaceC1132030fSI) this.a.query(InterfaceC1132030fSI.class)) != null) {
            interfaceC1132030fSI.LJJJJIZL();
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        String strLIZIZ;
        C1130260fPR c1130260fPRLJIJ;
        C1130260fPR c1130260fPRLJIJ2;
        C1130260fPR c1130260fPRLJIJ3;
        C1132970fTo c1132970fToLJFF = null;
        if (c1133640fUt != null && (c1130260fPRLJIJ3 = c1133640fUt.LJIJ()) != null) {
            strLIZIZ = c1130260fPRLJIJ3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"reaching", "props"}), strLIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTaskDone, info=");
            if (c1133640fUt != null) {
                c1130260fPRLJIJ = c1133640fUt.LJIJ();
            } else {
                c1130260fPRLJIJ = null;
            }
            sb.append(c1130260fPRLJIJ);
            C779860Ubl.LIZJ("schedule_component", StringBuilderCache.release(sb));
            if (c1133640fUt != null) {
                c1130260fPRLJIJ2 = c1133640fUt.LJIJ();
                C1132990fTq c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL();
                if (c1132990fTqLJIILIIL != null) {
                    c1132970fToLJFF = c1132990fTqLJIILIIL.LJFF();
                }
            } else {
                c1130260fPRLJIJ2 = null;
            }
            LLLFF(c1130260fPRLJIJ2, c1132970fToLJFF);
        }
    }

    @Override // X.InterfaceC1132150fSU
    public final void LJIL(String clickEnterFrom) throws JSONException {
        InterfaceC1132390fSs interfaceC1132390fSs;
        String strLJII;
        C1130270fPS c1130270fPSLIZ;
        C1130270fPS c1130270fPSLIZ2;
        String strLIZ;
        Intrinsics.checkNotNullParameter(clickEnterFrom, "clickEnterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickPendant, enterFrom=");
        sb.append(clickEnterFrom);
        C779860Ubl.LIZJ("schedule_component", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(clickEnterFrom, "pendant_schedule_extend")) {
            JSONObject jSONObject = null;
            if (this.c != null && this.d == 2) {
                C1130260fPR c1130260fPR = this.c;
                if (c1130260fPR != null && (c1130270fPSLIZ2 = c1130260fPR.LIZ()) != null && (strLIZ = c1130270fPSLIZ2.LIZ()) != null && !Intrinsics.areEqual(strLIZ, "")) {
                    try {
                        jSONObject = new JSONObject(strLIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pre.pen7", "str8json", "java/lang/Throwable", ProfileManager.VERSION);
                        C779860Ubl.LIZIZ("schedule_component", "str2JSON: parse json, e=" + th);
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                if (!jSONObject.has("positions")) {
                    C1130260fPR c1130260fPR2 = this.c;
                    if (c1130260fPR2 == null || (c1130270fPSLIZ = c1130260fPR2.LIZ()) == null || (strLJII = c1130270fPSLIZ.LJII()) == null) {
                        strLJII = "daily_read_20s";
                    }
                    jSONObject.put("positions", strLJII);
                }
                if (!jSONObject.has("targetPosition")) {
                    jSONObject.put("targetPosition", 1);
                }
                if (!jSONObject.has("is_feed_redirect")) {
                    jSONObject.put("is_feed_redirect", true);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onClickPendant, params=");
            sb2.append(jSONObject);
            C779860Ubl.LIZJ("schedule_component", StringBuilderCache.release(sb2));
            if (jSONObject != null && (interfaceC1132390fSs = (InterfaceC1132390fSs) GoldService.INSTANCE.query(InterfaceC1132390fSs.class)) != null) {
                interfaceC1132390fSs.sendEvent("scroll_to", jSONObject);
            }
        }
        if (this.d == 2) {
            LJJLJ();
            InterfaceC1132030fSI interfaceC1132030fSI = (InterfaceC1132030fSI) this.a.query(InterfaceC1132030fSI.class);
            if (interfaceC1132030fSI != null) {
                interfaceC1132030fSI.LJJJJIZL();
            }
        }
    }

    public final void LLLFF(C1130260fPR c1130260fPR, C1132970fTo c1132970fTo) {
        C1130270fPS c1130270fPSLIZ;
        String strLJIIIIZZ;
        C1130270fPS c1130270fPSLIZ2;
        String strLJFF;
        C1130270fPS c1130270fPSLIZ3;
        String strLJII;
        C1130270fPS c1130270fPSLIZ4;
        Long lLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectTaskExtendInfo, info=");
        sb.append(c1130260fPR);
        C779860Ubl.LIZJ("schedule_component", StringBuilderCache.release(sb));
        if (this.c == null && c1130260fPR != null && c1130260fPR.LIZ() != null && (c1130270fPSLIZ = c1130260fPR.LIZ()) != null && (strLJIIIIZZ = c1130270fPSLIZ.LJIIIIZZ()) != null && strLJIIIIZZ.length() != 0 && (c1130270fPSLIZ2 = c1130260fPR.LIZ()) != null && (strLJFF = c1130270fPSLIZ2.LJFF()) != null && strLJFF.length() != 0 && (c1130270fPSLIZ3 = c1130260fPR.LIZ()) != null && (strLJII = c1130270fPSLIZ3.LJII()) != null && strLJII.length() != 0 && (c1130270fPSLIZ4 = c1130260fPR.LIZ()) != null && (lLJ = c1130270fPSLIZ4.LJ()) != null && lLJ.longValue() > 0) {
            this.c = c1130260fPR;
            this.f = c1132970fTo;
        }
    }

    @Override // X.InterfaceC1132150fSU
    public final String LLIIIILZ(String schema, String enterFrom) {
        String strLJII;
        String strLIZ;
        C1130270fPS c1130270fPSLIZ;
        C1130270fPS c1130270fPSLIZ2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendScrollParam, enterFrom=");
        sb.append(enterFrom);
        C779860Ubl.LIZJ("schedule_component", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(enterFrom, "pendant_schedule_extend") && LLILLL()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1130260fPR c1130260fPR = this.c;
            if (c1130260fPR == null || (c1130270fPSLIZ2 = c1130260fPR.LIZ()) == null || (strLJII = c1130270fPSLIZ2.LJII()) == null) {
                strLJII = "daily_read_20s";
            }
            linkedHashMap.put("scroll_to", strLJII);
            linkedHashMap.put("targetPosition", ProfileManager.VERSION);
            linkedHashMap.put("is_feed_redirect", ProfileManager.VERSION);
            C1130260fPR c1130260fPR2 = this.c;
            LinkedHashMap linkedHashMap2 = null;
            if (c1130260fPR2 != null && (c1130270fPSLIZ = c1130260fPR2.LIZ()) != null) {
                strLIZ = c1130270fPSLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            if (strLIZ != null && !Intrinsics.areEqual(strLIZ, "")) {
                linkedHashMap2 = new LinkedHashMap();
                try {
                    JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(strLIZ, JsonObject.class);
                    Set<String> setKeySet = jsonObject.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    for (String str : setKeySet) {
                        String asString = jsonObject.get(str).getAsString();
                        if (StringUtilsKt.isNonNullOrEmpty(str) && StringUtilsKt.isNonNullOrEmpty(asString)) {
                            linkedHashMap2.put(str, asString);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pre.pen7", "str8ma", "java/lang/Throwable", ProfileManager.VERSION);
                    C779860Ubl.LIZIZ("schedule_component", "str2Map, e=" + th);
                }
            }
            if (linkedHashMap2 != null) {
                linkedHashMap.putAll(linkedHashMap2);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(schema);
                sb2.append('&');
                sb2.append((String) entry.getKey());
                sb2.append('=');
                sb2.append((String) entry.getValue());
                schema = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("appendScrollParam, schema=");
            sb3.append(schema);
            C779860Ubl.LIZJ("schedule_component", StringBuilderCache.release(sb3));
        }
        return schema;
    }
}
