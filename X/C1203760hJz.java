package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiQueryKeepLiveExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryModelExt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0hJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203760hJz {
    public static AiCardClientDataHolder LIZ;
    public static C1203930hKG LIZIZ;

    public static C1197360h9f LJ() {
        C1203930hKG c1203930hKGLIZLLL = LIZLLL();
        if (c1203930hKGLIZLLL != null) {
            return c1203930hKGLIZLLL.LIZ;
        }
        return null;
    }

    public static Integer LJFF() {
        C1203930hKG c1203930hKGLIZLLL = LIZLLL();
        if (c1203930hKGLIZLLL != null) {
            return Integer.valueOf(c1203930hKGLIZLLL.LJFF);
        }
        return null;
    }

    public static void LIZIZ() {
        C1197020h97.LIZJ(LJI(LIZLLL()));
        LIZ = null;
        LIZIZ = null;
    }

    public static C1203930hKG LIZLLL() {
        C1203930hKG c1203930hKG;
        long intervalKeepTimeTime;
        String str;
        if (!AiQueryKeepLiveExperiment.LIZ() || (c1203930hKG = LIZIZ) == null) {
            return null;
        }
        if (StringExtKt.isNotNullOrEmpty(c1203930hKG.LJIIL)) {
            C1203930hKG c1203930hKG2 = LIZIZ;
            if (c1203930hKG2 != null) {
                str = c1203930hKG2.LJIIL;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, AccountProxyService.get().userService().getCurUserId())) {
                LIZ = null;
                LIZIZ = null;
                return null;
            }
        }
        long jLIZ = C1210650hV6.LIZ();
        C1203930hKG c1203930hKG3 = LIZIZ;
        Intrinsics.checkNotNull(c1203930hKG3);
        long j = (jLIZ - c1203930hKG3.LJIIIZ) / 1000;
        AiQueryKeepLiveExperiment.Config config = (AiQueryKeepLiveExperiment.Config) ABManager.getInstance().getValueSafely(true, "search_ai_query_keep_live_manager", 31744, AiQueryKeepLiveExperiment.Config.class, AiQueryKeepLiveExperiment.LIZ);
        if (config != null) {
            intervalKeepTimeTime = config.getIntervalKeepTimeTime();
        } else {
            intervalKeepTimeTime = 0;
        }
        if (j > intervalKeepTimeTime) {
            return null;
        }
        return LIZIZ;
    }

    public static String LJI(C1203930hKG c1203930hKG) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        String str2 = null;
        if (c1203930hKG != null) {
            str = c1203930hKG.LIZLLL;
        } else {
            str = null;
        }
        sb.append(str);
        if (c1203930hKG != null) {
            str2 = c1203930hKG.LJ;
        }
        sb.append(str2);
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public static void LJIIJJI(InterfaceC1203340hJJ interfaceC1203340hJJ) {
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL;
        C1203930hKG c1203930hKGLIZLLL = LIZLLL();
        if (c1203930hKGLIZLLL != null && interfaceC1203340hJJ != null && (interfaceC1197140h9JLJIILL = interfaceC1203340hJJ.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL.r0(c1203930hKGLIZLLL.LJFF, LJI(c1203930hKGLIZLLL));
        }
    }

    public static boolean LJII(C1189250gwa c1189250gwa) {
        String str;
        C1203930hKG c1203930hKGLIZLLL = LIZLLL();
        if (c1203930hKGLIZLLL == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" query ");
        sb.append(c1203930hKGLIZLLL.LIZLLL);
        sb.append(" sid=");
        sb.append(c1203930hKGLIZLLL.LJ);
        sb.append("  token=");
        sb.append(c1203930hKGLIZLLL.LJFF);
        sb.append(" config=");
        sb.append(c1189250gwa.LIZIZ);
        sb.append(" extra=");
        sb.append(c1189250gwa.LIZJ);
        C1200500hEj.LJII("RestoreQueryManager", StringBuilderCache.release(sb));
        String str2 = c1189250gwa.LIZJ;
        if (!Intrinsics.areEqual(c1203930hKGLIZLLL.LIZLLL, c1189250gwa.LIZIZ) || !Intrinsics.areEqual(c1203930hKGLIZLLL.LJ, str2) || (((str = c1189250gwa.LIZIZ) != null && StringsKt__StringsKt.isBlank(str)) || c1203930hKGLIZLLL.LJII)) {
            return false;
        }
        return true;
    }

    public static int LIZJ(C1202560hI3 c1202560hI3) {
        String str;
        String preSearchId;
        String groupId;
        String str2;
        C1202540hI1 c1202540hI1;
        String str3;
        String str4;
        C1202540hI1 c1202540hI12;
        C1202540hI1 c1202540hI13;
        EnterMobParams enterMobParams;
        EnterMobParams enterMobParams2;
        C1202540hI1 c1202540hI14;
        C1203930hKG c1203930hKGLIZLLL = LIZLLL();
        if (c1203930hKGLIZLLL == null) {
            return Integer.MIN_VALUE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAutoSendQueryHitLastRound: queryKey ");
        sb.append(c1203930hKGLIZLLL.LJIIJ);
        sb.append("  sid=");
        sb.append(c1203930hKGLIZLLL.LIZJ);
        sb.append("  token=");
        sb.append(c1203930hKGLIZLLL.LJFF);
        sb.append("  newQuery:  queryKey =");
        String str5 = null;
        if (c1202560hI3 != null && (c1202540hI14 = c1202560hI3.LIZIZ) != null) {
            str = c1202540hI14.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("     sid=");
        if (c1202560hI3 != null && (enterMobParams2 = c1202560hI3.LIZ) != null) {
            preSearchId = enterMobParams2.getPreSearchId();
        } else {
            preSearchId = null;
        }
        sb.append(preSearchId);
        sb.append(" gid=");
        if (c1202560hI3 != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            groupId = enterMobParams.getGroupId();
        } else {
            groupId = null;
        }
        sb.append(groupId);
        sb.append("extra=");
        if (c1202560hI3 != null && (c1202540hI13 = c1202560hI3.LIZIZ) != null) {
            str2 = c1202540hI13.LIZJ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (c1202560hI3 != null && (c1202540hI1 = c1202560hI3.LIZIZ) != null && (str3 = c1202540hI1.LIZIZ) != null && (!StringsKt__StringsKt.isBlank(str3))) {
            C1197360h9f c1197360h9f = c1203930hKGLIZLLL.LIZ;
            if (c1197360h9f != null) {
                str4 = c1197360h9f.LJIIJJI;
            } else {
                str4 = null;
            }
            if (c1202560hI3 != null && (c1202540hI12 = c1202560hI3.LIZIZ) != null) {
                str5 = c1202540hI12.LIZIZ;
            }
            if (Intrinsics.areEqual(str4, str5) && !c1203930hKGLIZLLL.LJII) {
                return c1203930hKGLIZLLL.LJFF;
            }
        }
        return Integer.MIN_VALUE;
    }

    public static void LJIIJ(List stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = stream.iterator();
        while (it.hasNext()) {
            String source = (String) it.next();
            Intrinsics.checkNotNullParameter(source, "source");
            final StringBuffer stringBuffer2 = new StringBuffer();
            try {
                if (JSONObjectProtectorUtils.getJSONObject(new JSONObject(source), "display").has("generation_spans")) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(source), "display"), "generation_spans");
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                    C0Z1B.LIZ(jSONArray, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiRestoreQueryManager$getGenerationSpan$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                            JSONObject item = jSONObject;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (item.has("text")) {
                                String string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(item, "text"), MiPushMessage.KEY_CONTENT);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\n", "", false, 4, (Object) null);
                                StringBuffer stringBuffer3 = stringBuffer2;
                                stringBuffer3.append(strReplace$default);
                                stringBuffer3.append(" ");
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.ut.SearchAiRestoreQueryManager", "getGenerationSpan", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGenerationSpan:error,whole text= ");
                sb.append((Object) stringBuffer2);
                sb.append("  ,");
                sb.append(e);
                sb.append(" , source=");
                sb.append(source);
                C1200500hEj.LJ("RestoreQueryManager", StringBuilderCache.release(sb), null);
            }
            String string = stringBuffer2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            stringBuffer.append(string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final X.InterfaceC1203340hJJ r21) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1203760hJz.LIZ(X.0hJJ):void");
    }

    public static boolean LJIIIZ(String str, String str2) {
        C1203930hKG c1203930hKGLIZLLL = LIZLLL();
        if (c1203930hKGLIZLLL == null) {
            return false;
        }
        if (Intrinsics.areEqual(c1203930hKGLIZLLL.LIZJ, str2) && StringExtKt.isNotNullOrEmpty(c1203930hKGLIZLLL.LIZJ)) {
            return true;
        }
        if (!StringExtKt.isNotNullOrEmpty(c1203930hKGLIZLLL.LIZIZ) || !Intrinsics.areEqual(c1203930hKGLIZLLL.LIZIZ, str)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ(SearchAiHistoryModel searchAiHistoryModel, C1197360h9f c1197360h9f) {
        String searchId;
        String str;
        Map<String, List<String>> mapLJIIIIZZ;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(searchAiHistoryModel, "searchAiHistoryModel");
        String clientId = searchAiHistoryModel.getClientId();
        SearchAiHistoryModelExt ext = searchAiHistoryModel.getExt();
        String str4 = null;
        if (ext != null) {
            searchId = ext.getSearchId();
        } else {
            searchId = null;
        }
        if (LJIIIZ(clientId, searchId)) {
            return true;
        }
        C1203930hKG c1203930hKGLIZLLL = LIZLLL();
        if (c1203930hKGLIZLLL == null) {
            return false;
        }
        C1197360h9f c1197360h9f2 = c1203930hKGLIZLLL.LIZ;
        if (c1197360h9f2 != null && (str2 = c1197360h9f2.LJIIJJI) != null && (!StringsKt__StringsKt.isBlank(str2)) && c1197360h9f != null && (str3 = c1197360h9f.LJIIJJI) != null && (!StringsKt__StringsKt.isBlank(str3)) && !Intrinsics.areEqual(c1197360h9f.LJIIJJI, c1203930hKGLIZLLL.LJIIJ)) {
            return false;
        }
        String str5 = c1203930hKGLIZLLL.LIZLLL;
        if (c1197360h9f != null) {
            str = c1197360h9f.LJIILJJIL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str5, str)) {
            String str6 = c1203930hKGLIZLLL.LJ;
            if (c1197360h9f != null) {
                str4 = c1197360h9f.LIZ;
            }
            if (Intrinsics.areEqual(str6, str4) && !c1203930hKGLIZLLL.LJII) {
                return true;
            }
        }
        AiCardClientDataHolder aiCardClientDataHolder = LIZ;
        if (aiCardClientDataHolder != null && aiCardClientDataHolder.h != null && aiCardClientDataHolder != null && (mapLJIIIIZZ = aiCardClientDataHolder.LJIIIIZZ()) != null) {
            mapLJIIIIZZ.isEmpty();
        }
        return false;
    }
}
