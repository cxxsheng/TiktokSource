package X;

import X.C0RVH;
import X.C699860RQn;
import X.C702280RZv;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.panel.guide.DefaultStickerGuideFactory;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob;
import com.ss.android.ugc.aweme.sticker.panel.guide.SdkExtraParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702280RZv {
    public static final SdkExtraParams LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        String sdkExtra = effect.getSdkExtra();
        if (TextUtils.isEmpty(sdkExtra)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(sdkExtra);
            String strOptString = jSONObject.optString("guide_video_path");
            if (strOptString == null || strOptString.length() == 0) {
                return null;
            }
            return new SdkExtraParams(jSONObject.optString("guide_video_path"), jSONObject.optInt("guide_video_threshold_count"), jSONObject.optBoolean("isTC21RedEnvelope"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.gu.rec158", "pasdex", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final DefaultStickerGuideFactory LIZIZ(final ShortVideoContext shortVideoContext, final C0RBT stickerLoader, final Function1 function1, final Function1 function12) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(stickerLoader, "stickerLoader");
        DefaultStickerGuideFactory defaultStickerGuideFactoryCreate = DefaultStickerGuideFactory.LJI.create(AFLambdaS314S0000000_16.get$arr$(667), C0RR1.LIZ, C0RR1.LIZIZ);
        ALambdaS1003S0100000_16 aLambdaS1003S0100000_16 = new ALambdaS1003S0100000_16(shortVideoContext, 13);
        defaultStickerGuideFactoryCreate.getClass();
        ((ArrayList) defaultStickerGuideFactoryCreate.LIZLLL).add(aLambdaS1003S0100000_16);
        ((ArrayList) defaultStickerGuideFactoryCreate.LIZLLL).add(0, new Function3<Effect, ExtraParams, Gson, C0RVH>() { // from class: com.ss.android.ugc.aweme.sticker.panel.guide.RecordStickerGuideFactoryKt$recordStickerGuideFactory$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ C0RVH invoke(Effect effect, ExtraParams extraParams, Gson gson) {
                SdkExtraParams sdkExtraParamsLIZ;
                boolean z;
                Effect effect2 = effect;
                Intrinsics.checkNotNullParameter(effect2, "effect");
                Intrinsics.checkNotNullParameter(gson, "<unused var>");
                SdkExtraParams sdkExtraParamsLIZ2 = C702280RZv.LIZ(effect2);
                if (sdkExtraParamsLIZ2 != null) {
                    sdkExtraParamsLIZ = sdkExtraParamsLIZ2;
                } else {
                    sdkExtraParamsLIZ = C702280RZv.LIZ(effect2);
                }
                if (C699860RQn.LJIJ(effect2) && Keva.getRepo("tc_effect_repo").getBoolean("multi_segment_prop_showed", false)) {
                    z = true;
                } else {
                    z = false;
                }
                if (sdkExtraParamsLIZ != null && !z && sdkExtraParamsLIZ2 != null) {
                    return new VideoStickerGuide(effect2, sdkExtraParamsLIZ2, shortVideoContext, stickerLoader, function1, function12);
                }
                return null;
            }
        });
        defaultStickerGuideFactoryCreate.LJ = new IStickerGuideMob() { // from class: X.0Ra6
            @Override // com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob
            public final void LIZ(IStickerGuideMob.StickerGuideType stickerType, Effect effect, boolean z) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(stickerType, "stickerType");
                CreativeMonitorExperiment.LJII("load_prop_hint_end", new ALambdaS44S0210000_16(stickerType, effect, z, 18));
            }
        };
        return defaultStickerGuideFactoryCreate;
    }
}
