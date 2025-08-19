package X;

import X.C146D;
import X.C191X;
import X.C192P;
import X.C20262514Aa;
import X.C2032307qw;
import X.C21539019Az;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ComponentShowSecondsAB;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21539019Az implements C19B6 {
    public static final /* synthetic */ int LIZIZ = 0;
    public C191Y LIZ;

    @Override // X.C19B6
    public final void clear() {
    }

    @Override // X.C19B6
    public final void LIZ(final C146D provider, Aweme aweme, String modelName, final Function1 result) throws JSONException {
        int adSourceType;
        String type;
        int videoLength;
        boolean zIsRealAuthor;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(result, "result");
        String logExtra = null;
        if (AnonymousClass1916.LIZ(provider, true, true) != -1) {
            result.invoke(new C192P(true, null));
            return;
        }
        Fragment fragment = provider.getFragment();
        if (fragment != null) {
            this.LIZ = C1569790qqM.LIZ(fragment);
        }
        final C191X c191xLIZJ = C191S.LIZJ(aweme);
        if (c191xLIZJ.LIZ > 0 && C191S.LJFF(aweme)) {
            C2032307qw.LIZ("start", null);
            if (((C19B3) ComponentShowSecondsAB.LIZIZ.getValue()).LIZLLL() > 0) {
                C20262514Aa.LIZIZ("SHOW_SECONDS", "in ab settings");
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS318S0300000_44(this, c191xLIZJ, provider, 10));
                return;
            }
            C20262514Aa.LIZIZ("SHOW_SECONDS", "in model prediction");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            JSONObject jSONObject = new JSONObject();
            try {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                int length = 0;
                if (awemeRawAdLIZIZ != null) {
                    adSourceType = awemeRawAdLIZIZ.getAdSourceType();
                } else {
                    adSourceType = 0;
                }
                jSONObject.put("ad_source_type", adSourceType);
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 == null || (type = awemeRawAdLIZIZ2.getType()) == null) {
                    type = "";
                }
                jSONObject.put("type", type);
                Video video = aweme.getVideo();
                if (video != null) {
                    videoLength = video.getVideoLength();
                } else {
                    videoLength = 0;
                }
                jSONObject.put("video_length", videoLength);
                jSONObject.put("extra_info", aweme.extraInfo);
                jSONObject.put("sati_param_for_pitaya", aweme.satiParamForPitaya);
                jSONObject.put("last_sequences", C20262514Aa.LIZ(provider));
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ3 != null) {
                    logExtra = awemeRawAdLIZIZ3.getLogExtra();
                }
                jSONObject.put("log_extra", logExtra);
                jSONObject.put("show_button_seconds", c191xLIZJ.LIZ);
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ4 != null) {
                    zIsRealAuthor = awemeRawAdLIZIZ4.isRealAuthor();
                } else {
                    zIsRealAuthor = false;
                }
                jSONObject.put("is_real_author", zIsRealAuthor);
                jSONObject.put("component_type", c191xLIZJ.LJIIIZ);
                jSONObject.put("component_size", c191xLIZJ.LJIIIIZZ);
                jSONObject.put("component_refer", c191xLIZJ.LJIIL);
                String desc = aweme.getDesc();
                if (desc != null) {
                    length = desc.length();
                }
                jSONObject.put("desc_length", Float.valueOf(length));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.con2.ComponentShowModelController", "tricom2ssec2", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init PTYTaskData : ");
                sb.append(e.getMessage());
                C20262514Aa.LIZIZ("SHOW_SECONDS", StringBuilderCache.release(sb));
            }
            IPitayaCore.DefaultImpls.runTask$default(core, modelName, new PTYTaskData(jSONObject), null, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.controller.ComponentShowModelController$triggerComponentShowSeconds$3
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) throws JSONException {
                    final int iOptInt;
                    final boolean zOptBoolean;
                    String strOptString;
                    Object objOpt;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    JSONObject params;
                    JSONObject params2;
                    JSONObject params3;
                    JSONObject params4;
                    JSONObject params5;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (pTYTaskData != null && (params5 = pTYTaskData.getParams()) != null) {
                        iOptInt = params5.optInt("show_seconds_res");
                    } else {
                        iOptInt = -1;
                    }
                    boolean z2 = false;
                    if (pTYTaskData != null && (params4 = pTYTaskData.getParams()) != null) {
                        zOptBoolean = params4.optBoolean("is_increase_seconds");
                    } else {
                        zOptBoolean = false;
                    }
                    Pair[] pairArr = new Pair[6];
                    if (pTYTaskData == null || (params3 = pTYTaskData.getParams()) == null || (strOptString = params3.optString("msg")) == null) {
                        strOptString = "empty msg";
                    }
                    pairArr[0] = TuplesKt.to("msg", strOptString);
                    if (pTYTaskData != null && (params2 = pTYTaskData.getParams()) != null) {
                        objOpt = params2.opt("show_seconds_res");
                    } else {
                        objOpt = null;
                    }
                    if (objOpt != null) {
                        z2 = true;
                    }
                    pairArr[1] = TuplesKt.to("is_success", Boolean.valueOf(z2));
                    pairArr[2] = TuplesKt.to("show_seconds_res", Integer.valueOf(iOptInt));
                    pairArr[3] = TuplesKt.to("origin_show_seconds", Integer.valueOf(c191xLIZJ.LIZ));
                    pairArr[4] = TuplesKt.to("is_increase_seconds", Boolean.valueOf(zOptBoolean));
                    pairArr[5] = TuplesKt.to("package_duration", Long.valueOf(jCurrentTimeMillis2));
                    C2032307qw.LIZ("package_callback", MapsKt__MapsKt.mapOf(pairArr));
                    if (pTYTaskData == null || (params = pTYTaskData.getParams()) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "empty response";
                    }
                    C20262514Aa.LIZIZ("SHOW_SECONDS", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    result.invoke(new C192P(z, pTYTaskData));
                    final C21539019Az c21539019Az = this;
                    final C191X c191x = c191xLIZJ;
                    final C146D c146d = provider;
                    MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.controller.ComponentShowModelController$triggerComponentShowSeconds$3$onResult$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            c21539019Az.LIZIZ(c191x, iOptInt, c146d.getAweme(), true, c146d, zOptBoolean);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }, 4, null);
            return;
        }
        C20262514Aa.LIZIZ("SHOW_SECONDS", "data don't need request model");
    }

    public final void LIZIZ(C191X c191x, int i, Aweme aweme, boolean z, C146D c146d, boolean z2) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<Boolean> c1673830tYA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("originSecondsData: ");
        sb.append(c191x);
        C20262514Aa.LIZIZ("SHOW_SECONDS", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("resultSeconds: ");
        sb2.append(i);
        C20262514Aa.LIZIZ("SHOW_SECONDS", StringBuilderCache.release(sb2));
        C191Y c191y = this.LIZ;
        if (c191y != null) {
            Intrinsics.checkNotNullParameter(c191x, "<set-?>");
            c191y.e = c191x;
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("origin_seconds", Integer.valueOf(c191x.LIZ)), TuplesKt.to("result_seconds", Integer.valueOf(i)), TuplesKt.to("loki_seconds", Integer.valueOf(c191x.LJFF)), TuplesKt.to("mannor_seconds", Integer.valueOf(c191x.LIZLLL)), TuplesKt.to("mixcard_seconds", Integer.valueOf(c191x.LJI)), TuplesKt.to("button_seconds", Integer.valueOf(c191x.LJII)), TuplesKt.to("is_model_predict", Boolean.valueOf(z)), TuplesKt.to("is_increase_seconds", Boolean.valueOf(z2)));
        if (i == -1) {
            mapMutableMapOf.put("fail_reason", "package_fail");
            C2032307qw.LIZ("fail", mapMutableMapOf);
            return;
        }
        int i2 = c191x.LIZ - i;
        mapMutableMapOf.put("decrease_seconds", Integer.valueOf(i2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("decreaseSeconds: ");
        sb3.append(i2);
        C20262514Aa.LIZIZ("SHOW_SECONDS", StringBuilderCache.release(sb3));
        Fragment fragment = c146d.getFragment();
        if (fragment != null && (c1673740tY1LIZ = C08OV.LIZ(fragment, 6)) != null && (c1673830tYA = c1673740tY1LIZ.d) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
            C20262514Aa.LIZIZ("SHOW_SECONDS", "current aweme is selected, cannot modify");
            mapMutableMapOf.put("fail_reason", "has_selected");
            C2032307qw.LIZ("fail", mapMutableMapOf);
            return;
        }
        if (i2 == 0) {
            C20262514Aa.LIZIZ("SHOW_SECONDS", "decreaseSeconds is zero, don't need change");
            mapMutableMapOf.put("fail_reason", "do_not_need_change");
            C2032307qw.LIZ("fail", mapMutableMapOf);
            return;
        }
        if (i2 <= 0 ? z2 : !z2) {
            C191Y c191y2 = this.LIZ;
            if (c191y2 != null) {
                c191y2.c = i2;
                c191y2.d = z2;
            }
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                awemeRawAdLIZIZ.setModelPredictSecond(i);
            }
            C2032307qw.LIZ("success", mapMutableMapOf);
            return;
        }
        C20262514Aa.LIZIZ("SHOW_SECONDS", "decreaseSeconds is invalid, return");
        mapMutableMapOf.put("fail_reason", "decrease_invalid");
        C2032307qw.LIZ("fail", mapMutableMapOf);
    }
}
