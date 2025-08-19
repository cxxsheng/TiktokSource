package X;

import android.util.Base64;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.ab.LocalLifeBcmChainConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0cR6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015970cR6 extends AbstractC8145030a {
    public static final C1015970cR6 c = new C1015970cR6();
    public static final String d = "local_life_bcm";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        BcmRawChain bcmRawChainLJII;
        boolean zLIZJ;
        String str;
        JSONObject json;
        String string;
        Throwable thM1869exceptionOrNullimpl;
        KotlinNothingValueException kotlinNothingValueException;
        BufferedWriter bufferedWriter;
        Pair pair;
        C961260b0r c961260b0r;
        BcmRawChain.Item item;
        BcmParams bcmParams;
        BcmRawChain.Item item2;
        String btmShowId;
        C961260b0r c961260b0r2;
        BcmParams bcmParams2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LocalLifeBcmChainConfig.LIZ().LJI().contains(context.LIZ)) {
            System.out.println((Object) "LocalLifeBcmProviderpaths = false");
            return;
        }
        Object topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        String str2 = context.LIZ;
        boolean zBooleanValue = false;
        if (LocalLifeBcmChainConfig.LIZ().LJII() == 1) {
            bcmRawChainLJII = BtmSDK.INSTANCE.getBcmChainByFinder(C1008860cFd.LJIIJ(topActivity), 20, false);
        } else {
            Object currentResumedPage = BtmSDK.INSTANCE.getCurrentResumedPage();
            if (currentResumedPage != null) {
                topActivity = currentResumedPage;
            }
            bcmRawChainLJII = C1008860cFd.LJII(0, 6, topActivity);
        }
        C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
        if (c1014920cPPLIZIZ != null) {
            zLIZJ = c1014920cPPLIZIZ.LIZJ();
        } else {
            zLIZJ = true;
        }
        Throwable th = null;
        JSONObject json2 = null;
        if (zLIZJ && bcmRawChainLJII != null && !bcmRawChainLJII.getList().isEmpty() && (item2 = (BcmRawChain.Item) CollectionsKt___CollectionsKt.first((List) bcmRawChainLJII.getList())) != null && (btmShowId = item2.getBtmShowId()) != null && (c961260b0r2 = (C961260b0r) ((LinkedHashMap) C970530bFo.LIZ).get(btmShowId)) != null) {
            item2.setBtm(c961260b0r2.LIZ);
            BcmRawChain.Item.Content content = item2.getContent();
            if (content == null || (bcmParams2 = content.getUnit()) == null) {
                bcmParams2 = new BcmParams();
            }
            for (Map.Entry<String, Object> entry : c961260b0r2.LIZIZ.entrySet()) {
                bcmParams2.putIfNull(entry.getKey(), entry.getValue());
            }
            BcmRawChain.Item.Content content2 = item2.getContent();
            if (content2 != null) {
                content2.LIZIZ = bcmParams2;
            }
        }
        Map<String, String> map = context.LIZLLL;
        if (map != null) {
            str = map.get("Life-Btm-Virtual-Token");
        } else {
            str = null;
        }
        String str3 = "";
        if (StringExtKt.isNotNullOrEmpty(str) && C1014910cPO.LIZ()) {
            if (str == null) {
                str = "";
            }
            if (str.length() == 0 || (c961260b0r = (C961260b0r) ((LinkedHashMap) C970560bFr.LIZ).get(str)) == null || bcmRawChainLJII == null || bcmRawChainLJII.getList().isEmpty() || (item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.first((List) bcmRawChainLJII.getList())) == null || !Intrinsics.areEqual(C01XN.LIZ(item.getBtm()), C01XN.LIZ(c961260b0r.LIZ))) {
                pair = TuplesKt.to(bcmRawChainLJII, Boolean.FALSE);
            } else {
                item.setBtm(c961260b0r.LIZ);
                BcmRawChain.Item.Content content3 = item.getContent();
                if (content3 == null || (bcmParams = content3.getUnit()) == null) {
                    bcmParams = new BcmParams();
                }
                for (Map.Entry<String, Object> entry2 : c961260b0r.LIZIZ.entrySet()) {
                    bcmParams.putIfNull(entry2.getKey(), entry2.getValue());
                }
                BcmRawChain.Item.Content content4 = item.getContent();
                if (content4 != null) {
                    content4.LIZIZ = bcmParams;
                }
                C970560bFr.LIZ.remove(str);
                pair = TuplesKt.to(bcmRawChainLJII, Boolean.TRUE);
            }
            bcmRawChainLJII = (BcmRawChain) pair.getFirst();
            zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLifeBcmProviderbcmChain = ");
        sb.append(bcmRawChainLJII);
        sb.append("  needAppendPreloadFlag = ");
        sb.append(zBooleanValue);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (!LocalLifeBcmChainConfig.LIZ().LIZIZ().contains(str2)) {
            if (bcmRawChainLJII != null) {
                json2 = bcmRawChainLJII.toJSON();
            }
            JSONArray jSONArrayLJIIJ = LJIIJ(str2, json2, zBooleanValue);
            if (jSONArrayLJIIJ != null) {
                this.a.LIZ(jSONArrayLJIIJ);
                return;
            }
            return;
        }
        if (bcmRawChainLJII != null) {
            json = bcmRawChainLJII.toJSON();
        } else {
            json = null;
        }
        JSONArray jSONArrayLJIIJ2 = LJIIJ(str2, json, zBooleanValue);
        if (jSONArrayLJIIJ2 != null) {
            string = jSONArrayLJIIJ2.toString();
        } else {
            string = null;
        }
        if (string != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new GZIPOutputStream(byteArrayOutputStream), Charsets.UTF_8);
                if (outputStreamWriter instanceof BufferedWriter) {
                    bufferedWriter = (BufferedWriter) outputStreamWriter;
                } else {
                    bufferedWriter = new BufferedWriter(outputStreamWriter, 8192);
                }
                try {
                    bufferedWriter.write(string);
                    CloseableKt.closeFinally(bufferedWriter, null);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                    str3 = strEncodeToString;
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.pla1.bu.exp2.uti.GzipUtil", "com3", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(bufferedWriter, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } finally {
                if (thM1869exceptionOrNullimpl == null) {
                }
            }
        }
        if (!StringExtKt.isNotNullOrEmpty(str3)) {
            return;
        }
        this.a.LIZ(str3);
    }

    public static JSONArray LJIIJ(String str, JSONObject jSONObject, boolean z) {
        Object objCreateFailure;
        JSONArray jSONArray;
        int length;
        int iLIZLLL;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objOpt = null;
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("chain");
            if (jSONArrayOptJSONArray != null) {
                length = jSONArrayOptJSONArray.length();
            } else {
                length = 0;
            }
            if (length > LocalLifeBcmChainConfig.LIZ().LIZLLL()) {
                iLIZLLL = LocalLifeBcmChainConfig.LIZ().LIZLLL();
                z2 = true;
            } else {
                iLIZLLL = length;
                z2 = false;
            }
            int i = 0;
            while (i < iLIZLLL) {
                if (jSONArrayOptJSONArray != null) {
                    objOpt = jSONArrayOptJSONArray.opt(i);
                }
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject5 = (JSONObject) objOpt;
                jSONObject2.put("btm", jSONObject5.opt("btm"));
                Object objOpt2 = jSONObject5.opt(MiPushMessage.KEY_CONTENT);
                if (objOpt2 instanceof JSONObject) {
                    Object objOpt3 = ((JSONObject) objOpt2).opt("page");
                    String str2 = "error";
                    if (objOpt3 instanceof JSONObject) {
                        Iterator<String> itKeys = ((JSONObject) objOpt3).keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (LocalLifeBcmChainConfig.LIZ().LJFF().contains(next)) {
                                Object objOpt4 = ((JSONObject) objOpt3).opt(next);
                                boolean z5 = true;
                                if (LocalLifeBcmChainConfig.LIZ().LIZ() != 1) {
                                    z5 = false;
                                }
                                if (!z5) {
                                    if (objOpt4 != null) {
                                        if (objOpt4 instanceof String) {
                                            if (((CharSequence) objOpt4).length() == 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (!z4) {
                                            }
                                        }
                                        jSONObject3.put(next, objOpt4);
                                    }
                                } else {
                                    jSONObject3.put(next, objOpt4);
                                }
                            }
                        }
                    } else {
                        C1015970cR6 c1015970cR6 = c;
                        String string = jSONArrayOptJSONArray.toString();
                        if (string == null) {
                            string = "error";
                        }
                        LJIIJJI(c1015970cR6, str, 0, 0, 0, string, 1, 30);
                    }
                    Object objOpt5 = ((JSONObject) objOpt2).opt("unit");
                    if (objOpt5 instanceof JSONObject) {
                        Iterator<String> itKeys2 = ((JSONObject) objOpt5).keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            if (LocalLifeBcmChainConfig.LIZ().LJIIIZ().contains(next2)) {
                                jSONObject4.put(next2, ((JSONObject) objOpt5).opt(next2));
                            }
                        }
                    } else {
                        C1015970cR6 c1015970cR62 = c;
                        String string2 = jSONArrayOptJSONArray.toString();
                        if (string2 != null) {
                            str2 = string2;
                        }
                        LJIIJJI(c1015970cR62, str, 0, 0, 0, str2, 2, 30);
                    }
                }
                if (jSONObject3.length() > 0) {
                    jSONObject2.put("page", jSONObject3);
                }
                if (jSONObject4.length() > 0) {
                    jSONObject2.put("unit", jSONObject4);
                }
                if (z && i == 0) {
                    jSONObject2.put("is_virtual_node", 1);
                }
                jSONArray2.put(jSONObject2);
                i++;
                objOpt = null;
            }
            String string3 = jSONArray2.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            byte[] bytes = string3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length2 = bytes.length;
            if (length2 > LocalLifeBcmChainConfig.LIZ().LIZJ()) {
                jSONArray2 = new JSONArray();
                z3 = true;
            } else {
                z3 = false;
                jSONArray2 = jSONArray2;
            }
            if (z2 || z3) {
                LJIIJJI(c, str, length, iLIZLLL, length2, null, 0, 96);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            jSONArray = jSONArray2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.lo.loc61", "com14bc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            jSONArray = jSONArray2;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LJIIJJI(c, str, 0, 0, 0, ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl), 0, 94);
        }
        return jSONArray;
    }

    public static void LJIIJJI(C1015970cR6 c1015970cR6, final String str, int i, int i2, int i3, String str2, int i4, int i5) {
        final int i6;
        final String str3 = str2;
        final int i7 = i4;
        final int i8 = i3;
        final int i9 = i2;
        final int i10 = i;
        if ((i5 & 2) != 0) {
            i10 = -1;
        }
        if ((i5 & 4) != 0) {
            i9 = -1;
        }
        if ((i5 & 8) != 0) {
            i8 = -1;
        }
        if ((i5 & 16) != 0) {
            i6 = -1;
        } else {
            i6 = 0;
        }
        if ((i5 & 32) != 0) {
            str3 = "";
        }
        if ((i5 & 64) != 0) {
            i7 = -1;
        }
        c1015970cR6.getClass();
        AwemeAdRankUtilsKt.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.LocalLifeBcmProvider$sendException$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                int i11 = i10;
                if (i11 != -1) {
                    eventMapBuilder.appendParam("origin_node_length", i11);
                }
                int i12 = i9;
                if (i12 != -1) {
                    eventMapBuilder.appendParam("cut_node_length", i12);
                }
                int i13 = i8;
                if (i13 != -1) {
                    eventMapBuilder.appendParam("origin_bcm_size", i13);
                }
                int i14 = i6;
                if (i14 != -1) {
                    eventMapBuilder.appendParam("cut_bcm_size", i14);
                }
                if (str3.length() > 0) {
                    eventMapBuilder.appendParam("exception_stack", str3);
                }
                int i15 = i7;
                if (i15 != -1) {
                    eventMapBuilder.appendParam("null_check", i15);
                }
                eventMapBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("local_life_exception", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.LocalLifeBcmProvider", "com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.LocalLifeBcmProvider$sendException$1", "invoke", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }
}
