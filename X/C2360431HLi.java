package X;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import com.ss.android.ugc.aweme.qrcode.ab.ScanDispatchSettings;
import com.ss.android.ugc.aweme.qrcode.preprocess.CommonPreProcessStrategy;
import com.ss.android.ugc.aweme.qrcode.preprocess.ComplianceProcessStrategy;
import com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy;
import com.ss.android.ugc.aweme.qrcode.secure.ScanWakeRouteSettings;
import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360431HLi {
    public final List<AbstractC2360531HLs> LIZ;

    public final void LIZ(C20714915uy data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C2360451HLk.LIZIZ.getClass();
        C2360451HLk.LJ.LIZJ("开始预处理");
        ArrayList arrayList = new ArrayList();
        C1224500hrR c1224500hrR = (C1224500hrR) ScanDispatchSettings.LIZ.getValue();
        if (c1224500hrR == null) {
            c1224500hrR = ScanDispatchSettings.LIZIZ;
        }
        List<String> listLIZIZ = c1224500hrR.LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        String str = data.LIZ;
        List<AbstractC2360531HLs> list = this.LIZ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!listLIZIZ.contains(((AbstractC2360531HLs) obj).LIZ())) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AbstractC2360531HLs abstractC2360531HLs = (AbstractC2360531HLs) it.next();
            abstractC2360531HLs.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbstractPreProcessStrategy,");
            sb.append(abstractC2360531HLs);
            sb.append(" start pre process");
            C942670aWs.LIZ(StringBuilderCache.release(sb));
            abstractC2360531HLs.LIZIZ(data);
            if (data.LJFF) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AbstractPreProcessStrategy, ");
                sb2.append(abstractC2360531HLs);
                sb2.append(" process is intercepted");
                C942670aWs.LIZ(StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("AbstractPreProcessStrategy, ");
                sb3.append(abstractC2360531HLs);
                sb3.append(" process after uri ");
                sb3.append(data.LIZ);
                C942670aWs.LIZ(StringBuilderCache.release(sb3));
            }
            if (!Intrinsics.areEqual(data.LIZ, str)) {
                C2360451HLk.LIZIZ.getClass();
                ScanLoggerImpl scanLoggerImpl = C2360451HLk.LJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(abstractC2360531HLs.LIZ());
                sb4.append("修改url -> ");
                sb4.append(data.LIZ);
                scanLoggerImpl.LIZJ(StringBuilderCache.release(sb4));
            }
            if (data.LJFF) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("预处理被");
                sb5.append(abstractC2360531HLs.LIZ());
                sb5.append("拦截");
                C2360481HLn.LIZ(StringBuilderCache.release(sb5), AFLambdaS411S0000000_51.get$arr$(107)).LIZ();
                C2360451HLk.LIZIZ.getClass();
                ScanLoggerImpl scanLoggerImpl2 = C2360451HLk.LJ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("通过的预处理器=[");
                sb6.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                sb6.append(']');
                scanLoggerImpl2.LIZ(StringBuilderCache.release(sb6));
                return;
            }
            arrayList.add(abstractC2360531HLs.LIZ());
            str = data.LIZ;
        }
        C2360481HLn.LIZ("预处理完成", AFLambdaS411S0000000_51.get$arr$(108)).LIZ();
        C2360451HLk.LIZIZ.getClass();
        C2360451HLk.LJ.LIZ("通过的预处理器=[" + CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }

    public C2360431HLi(final InterfaceC2360561HLv presenter, final InterfaceC2360551HLu abilityInnerProvider) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(abilityInnerProvider, "abilityInnerProvider");
        List<AbstractC2360531HLs> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CommonPreProcessStrategy(presenter), new AbstractC2360531HLs() { // from class: X.1HLm
            public final String LIZ = "LocalTestProcessStrategy";

            @Override // X.C1HM1
            public final String LIZ() {
                return this.LIZ;
            }

            @Override // X.AbstractC2360531HLs
            public final void LIZIZ(C20714915uy data) {
                Intrinsics.checkNotNullParameter(data, "data");
                AppMonitor.INSTANCE.getCurrentActivity();
            }
        }, new AbstractC2360531HLs() { // from class: X.15t5
            public final String LIZ = "GetCodeDataProcessStrategy";

            @Override // X.C1HM1
            public final String LIZ() {
                return this.LIZ;
            }

            public static Map LIZJ(String str) {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                String strOptString;
                boolean z5;
                HashMap map = new HashMap();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString2 = jSONObject.optString("life_extra_info");
                    boolean z6 = false;
                    if (strOptString2 != null && strOptString2.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String str2 = null;
                    if (!(!z)) {
                        strOptString2 = null;
                    }
                    if (strOptString2 != null && (strOptString = new JSONObject(strOptString2).optString("life_share_ext")) != null) {
                        if (strOptString.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            map.put("life_share_ext", strOptString);
                        }
                    }
                    String strOptString3 = jSONObject.optString("life_reflux_info");
                    if (strOptString3 != null && strOptString3.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!(!z2)) {
                        strOptString3 = null;
                    }
                    if (strOptString3 != null) {
                        JSONObject jSONObject2 = new JSONObject(strOptString3);
                        String strOptString4 = jSONObject2.optString("play_id");
                        if (strOptString4 != null && strOptString4.length() != 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!(!z3)) {
                            strOptString4 = null;
                        }
                        if (strOptString4 != null) {
                            map.put("play_id", strOptString4);
                        }
                        String strOptString5 = jSONObject2.optString("play_share_id");
                        if (strOptString5 != null && strOptString5.length() != 0) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (!(!z4)) {
                            strOptString5 = null;
                        }
                        if (strOptString5 != null) {
                            map.put("play_share_id", strOptString5);
                        }
                        String strOptString6 = jSONObject2.optString("anchor_id");
                        if (strOptString6 == null || strOptString6.length() == 0) {
                            z6 = true;
                        }
                        if (!z6) {
                            str2 = strOptString6;
                        }
                        if (str2 != null) {
                            map.put("author_id", str2);
                            return map;
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.pre14.get4", "gloclifshrp", "org/json/JSONException", ProfileManager.VERSION);
                }
                return map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00eb  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00fe A[Catch: Exception -> 0x0185, TryCatch #2 {Exception -> 0x0185, blocks: (B:54:0x00ed, B:56:0x00fe, B:58:0x0106, B:60:0x0119, B:62:0x0121, B:65:0x0129, B:67:0x012f, B:77:0x015a, B:80:0x0166, B:82:0x016c, B:85:0x0174, B:87:0x017c, B:79:0x0162, B:69:0x0139, B:71:0x0142, B:73:0x0150), top: B:100:0x00ed }] */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0139 A[Catch: Exception -> 0x0185, TryCatch #2 {Exception -> 0x0185, blocks: (B:54:0x00ed, B:56:0x00fe, B:58:0x0106, B:60:0x0119, B:62:0x0121, B:65:0x0129, B:67:0x012f, B:77:0x015a, B:80:0x0166, B:82:0x016c, B:85:0x0174, B:87:0x017c, B:79:0x0162, B:69:0x0139, B:71:0x0142, B:73:0x0150), top: B:100:0x00ed }] */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0157  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0162 A[Catch: Exception -> 0x0185, TryCatch #2 {Exception -> 0x0185, blocks: (B:54:0x00ed, B:56:0x00fe, B:58:0x0106, B:60:0x0119, B:62:0x0121, B:65:0x0129, B:67:0x012f, B:77:0x015a, B:80:0x0166, B:82:0x016c, B:85:0x0174, B:87:0x017c, B:79:0x0162, B:69:0x0139, B:71:0x0142, B:73:0x0150), top: B:100:0x00ed }] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x016c A[Catch: Exception -> 0x0185, TryCatch #2 {Exception -> 0x0185, blocks: (B:54:0x00ed, B:56:0x00fe, B:58:0x0106, B:60:0x0119, B:62:0x0121, B:65:0x0129, B:67:0x012f, B:77:0x015a, B:80:0x0166, B:82:0x016c, B:85:0x0174, B:87:0x017c, B:79:0x0162, B:69:0x0139, B:71:0x0142, B:73:0x0150), top: B:100:0x00ed }] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0190  */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.qrcode.preprocess.GetCodeDataProcessStrategy$doProcessInter$1$implicitCodeParserResp$1] */
            @Override // X.AbstractC2360531HLs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.C20714915uy r17) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 434
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20703215t5.LIZIZ(X.15uy):void");
            }

            public static void LIZLLL(String str, Map map) throws NumberFormatException {
                int i;
                Set<String> setKeySet;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNull(uri);
                String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "schema_type");
                if (queryParameterSafely != null) {
                    try {
                        i = Integer.parseInt(queryParameterSafely);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.pre14.get4", "mobBackFlow", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    i = 11;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                Schema schema = new Schema();
                schema.setSchemaType(i);
                eventMapBuilderNewBuilder.appendParam("token_type", iShareUtilServiceLJJJLIIL.LJ(schema, null));
                eventMapBuilderNewBuilder.appendParam("token_form", "pic");
                eventMapBuilderNewBuilder.appendParam("enter_method", "scan");
                eventMapBuilderNewBuilder.appendParam("token_from", "scan");
                eventMapBuilderNewBuilder.appendParam("schema_type", queryParameterSafely);
                eventMapBuilderNewBuilder.appendParam("sec_did", RouterServiceKt.getQueryParameterSafely(uri, "did"));
                for (Map.Entry<String, String> entry : RelationService.INSTANCE.shareService().LIZ(null, str).entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
                if (map != null && (setKeySet = map.keySet()) != null) {
                    for (String str2 : setKeySet) {
                        String str3 = (String) map.get(str2);
                        if (str3 != null) {
                            eventMapBuilderNewBuilder.appendParam(str2, str3);
                        }
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("token_find", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.preprocess.GetCodeDataProcessStrategy", "com.ss.android.ugc.aweme.qrcode.preprocess.GetCodeDataProcessStrategy", "mobBackFlow", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        }, new AbstractC2360531HLs() { // from class: X.0jHK
            public final String LIZ = "ProcessMicroUriStrategy";

            @Override // X.C1HM1
            public final String LIZ() {
                return this.LIZ;
            }

            @Override // X.AbstractC2360531HLs
            public final void LIZIZ(C20714915uy data) {
                Intrinsics.checkNotNullParameter(data, "data");
                String microActualCode = ShareServiceImpl.LIZIZ().getMicroActualCode(data.LIZ);
                Intrinsics.checkNotNullParameter(microActualCode, "<set-?>");
                data.LIZ = microActualCode;
            }
        }, new ComplianceProcessStrategy(), new AbstractC2360531HLs() { // from class: X.0j5P
            public final String LIZ = "DyLiteReplaceStrategy";

            @Override // X.C1HM1
            public final String LIZ() {
                return this.LIZ;
            }

            @Override // X.AbstractC2360531HLs
            public final void LIZIZ(C20714915uy data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (AppContextManager.INSTANCE.isDouyinLite()) {
                    String strReplaceSchema = ProxySchemaDummyServiceImpl.LIZ().replaceSchema(data.LIZ);
                    Intrinsics.checkNotNullParameter(strReplaceSchema, "<set-?>");
                    data.LIZ = strReplaceSchema;
                }
            }
        }, new AbstractC2360531HLs() { // from class: X.0jHL
            public final String LIZ = "GradeEffectStrategy";

            @Override // X.C1HM1
            public final String LIZ() {
                return this.LIZ;
            }

            @Override // X.AbstractC2360531HLs
            public final void LIZIZ(C20714915uy data) {
                Intrinsics.checkNotNullParameter(data, "data");
                String str = data.LIZ;
                if (!TextUtils.isEmpty(str) && str.startsWith("ttschema://view_grade_resource")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("&schema_type=9&object_id=");
                    sb.append(C022H.LIZIZ(str, "app_effect_id"));
                    String strRelease = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                    data.LIZ = strRelease;
                }
            }
        }, new C20714815ux(false));
        this.LIZ = listMutableListOf;
        listMutableListOf.add(new SeclinkProcessStrategy(presenter));
        listMutableListOf.add(new AbstractC2360531HLs(presenter) { // from class: X.0j5e
            public final String LIZ;

            @Override // X.C1HM1
            public final String LIZ() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(presenter, "presenter");
                this.LIZ = "SecurityProcessStrategy";
            }

            @Override // X.AbstractC2360531HLs
            public final void LIZIZ(C20714915uy data) {
                String scheme;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LJFF) {
                    return;
                }
                C01O2 c01o2 = (C01O2) ScanWakeRouteSettings.LIZIZ.getValue();
                if (c01o2.LIZ()) {
                    Object objCreateFailure = null;
                    try {
                        Uri uri = Uri.parse(data.LIZ);
                        if (uri.isHierarchical() && (scheme = uri.getScheme()) != null) {
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                            objCreateFailure = scheme.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "toLowerCase(...)");
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.pre14.sec43", "dopr", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                        if (c01o2.LIZIZ() == null || !c01o2.LIZIZ().contains(objCreateFailure)) {
                            SecurityServiceImpl.LJIIIIZZ().LIZLLL();
                            if (!C1236000i9z.LIZ.LJIIL(data.LIZ, "qrcode")) {
                                data.LJFF = true;
                                data.LJIIIZ = "route_guard";
                            }
                        }
                    }
                }
            }
        });
        listMutableListOf.add(new AbstractC2360531HLs(abilityInnerProvider) { // from class: X.1HLj
            public final InterfaceC2360551HLu LIZ;

            @Override // X.C1HM1
            public final String LIZ() {
                return "InterceptScanProcessStrategy";
            }

            {
                Intrinsics.checkNotNullParameter(abilityInnerProvider, "abilityInnerProvider");
                this.LIZ = abilityInnerProvider;
            }

            @Override // X.AbstractC2360531HLs
            public final void LIZIZ(C20714915uy data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intent intent = this.LIZ.getIntent();
                if (intent != null && intent.getBooleanExtra("disable_scan_auto_jump", false)) {
                    C2360451HLk.LIZIZ.getClass();
                    C2360451HLk.LIZLLL.LIZ("get DISABLE_SCAN_AUTO_JUMP true");
                    data.LJFF = true;
                    data.LJIIIZ = "disable_jump";
                    data.LJIIJ = true;
                }
            }
        });
    }
}
