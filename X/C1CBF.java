package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CBF, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CBF extends C1CBG {
    public static final /* synthetic */ int Z = 0;
    public final C2230331CAy W;

    /* renamed from: X, reason: collision with root package name */
    public final C1CB7 f4619X;

    /* renamed from: Y, reason: collision with root package name */
    public C1CB3 f4620Y;

    @Override // X.C1CBH, X.C1CBK
    public final void LJIIJ() {
        super.LJIIJ();
        this.b.onEvent(new C1CBU() { // from class: X.1CBc
        });
    }

    @Override // X.C1CBG
    public final void LJIL() {
        super.LJIL();
        Boolean bool = this.K;
        if (bool != null) {
            final boolean zAreEqual = Intrinsics.areEqual(Boolean.TRUE, bool);
            AppBrandLogger.d("PatchAdVideoController", "onVideoAdClose", "isPreRollAd", Boolean.valueOf(zAreEqual));
            LJJIFFI(zAreEqual, true);
            this.b.onEvent(new C1CBX(zAreEqual) { // from class: X.1CBa
            });
            this.K = null;
        }
    }

    @Override // X.C1CBH, X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onPrepare(engine);
    }

    @Override // X.C1CBG, X.C1CBH, X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onCompletion(engine);
        this.b.onEvent(new C1CBU() { // from class: X.1CBV
        });
    }

    @Override // X.C1CBH, X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(error, "error");
        super.onError(error);
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(error.toMap()));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(error.toMap()).toString()");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.con2.bas62", "oer", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_video_error", this.D, null, null);
        c473260IaPLIZ.LIZ.kv("error_msg", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c473260IaPLIZ.LIZ();
        this.b.onEvent(new C1CBU(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString) { // from class: X.1BtV
            public final String LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("onVideoError");
                Intrinsics.checkNotNullParameter(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "errMsg");
                this.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }

            @Override // X.C1CBU
            public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.LIZIZ);
                return jsonObject;
            }
        });
    }

    @Override // X.C1CBG, X.C1CBH, X.C1CBK
    public final void LJIIJJI(final int i, final int i2) {
        super.LJIIJJI(i, i2);
        this.b.onEvent(new C1CBU(i, i2) { // from class: X.1CAt
            public final int LIZIZ;
            public final int LIZJ;

            @Override // X.C1CBU
            public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                jsonObject.put("currentTime", this.LIZIZ);
                jsonObject.put("duration", this.LIZJ);
                return jsonObject;
            }

            {
                super("onVideoTimeUpdate");
                this.LIZIZ = i;
                this.LIZJ = i2;
            }
        });
    }

    @Override // X.C1CBH, X.InterfaceC2230391CBe
    public final void onFullScreen(final boolean z, final int i) {
        super.onFullScreen(z, i);
        this.b.onEvent(new C1CBU(z, i) { // from class: X.1BtU
            public final boolean LIZIZ;
            public final int LIZJ;

            @Override // X.C1CBU
            public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                String str;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                jsonObject.put("fullScreen", this.LIZIZ);
                int i2 = this.LIZJ;
                if (i2 != 0 && i2 != 8) {
                    str = "vertical";
                } else {
                    str = "horizontal";
                }
                jsonObject.put("direction", str);
                return jsonObject;
            }

            {
                super("onVideoFullScreenChange");
                this.LIZIZ = z;
                this.LIZJ = i;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CBF(C2230331CAy videoView, C1CB7 component) {
        super(component.a, videoView.getVideoModel().videoPlayerId, videoView);
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(component, "component");
        this.W = videoView;
        this.f4619X = component;
    }

    @Override // X.C1CBG
    public final void LJJIFFI(final boolean z, boolean z2) {
        super.LJJIFFI(z, true);
        if (this.f4621J) {
            final boolean z3 = false;
            this.f4621J = false;
            this.b.onEvent(new C1CBX(z, z3) { // from class: X.1CBZ
                public final boolean LIZJ;

                @Override // X.C1CBX, X.C1CBU
                public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    super.LIZ(jsonObject);
                    jsonObject.put("hidden", this.LIZJ);
                    return jsonObject;
                }

                {
                    this.LIZJ = z3;
                }
            });
        }
    }

    @Override // X.C1CBH, X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onPlaybackStateChanged(engine, i);
        if (i != 1) {
            if (i == 2) {
                this.b.onEvent(new C1CBU() { // from class: X.1CBW
                });
                return;
            }
            return;
        }
        this.b.onEvent(new C1CBU() { // from class: X.1CBb
        });
    }

    @Override // X.C1CBG
    public final void LJJII(final boolean z, int i, String str) {
        super.LJJII(z, 1003, "feature is not supported in app");
        this.b.onEvent(new C1CBX(z) { // from class: X.1CBY
            public final int LIZJ = 1003;
            public final String LIZLLL = "feature is not supported in app";

            @Override // X.C1CBX, X.C1CBU
            public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                super.LIZ(jsonObject);
                jsonObject.put("errCode", this.LIZJ);
                jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.LIZLLL);
                return jsonObject;
            }
        });
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine engine, int i, int i2) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onVideoSizeChanged(engine, i, i2);
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.u);
            jSONObject.put("height", this.v);
            jSONObject.put("duration", this.h.getDuration());
            VideoModel videoModel = this.A;
            if (videoModel != null) {
                VideoRef videoRef = videoModel.getVideoRef();
                JSONObject jsonInfo = videoModel.getJsonInfo();
                if (jsonInfo != null && videoRef != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("ttExtra", jSONObject2);
                    if (videoRef.getVersion() != 1) {
                        if (videoRef.getVersion() == 2) {
                            jSONObject2.put("videoModel", jsonInfo);
                        }
                    } else {
                        JSONObject jSONObjectOptJSONObject2 = jsonInfo.optJSONObject("video_info");
                        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) != null) {
                            jSONObject2.put("videoModel", jSONObjectOptJSONObject);
                        }
                    }
                    if (TextUtils.isEmpty(jSONObject2.optString("videoModel"))) {
                        jSONObject2.put("videoModel", jsonInfo);
                    }
                }
            }
            this.b.onEvent(new C1CBU(jSONObject) { // from class: X.1CBS
                public final JSONObject LIZIZ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("onVideoLoadedMetaData");
                    Intrinsics.checkNotNullParameter(jSONObject, "data");
                    this.LIZIZ = jSONObject;
                }

                @Override // X.C1CBU
                public final JSONObject LIZ(JSONObject jsonObject) {
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    JSONObject jsonObject2 = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(jsonObject2, "jsonObject");
                    return jsonObject2;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.con2.bas62", "senviloa2met1de", "java/lang/Exception", ProfileManager.VERSION);
            C0JTV.LIZJ("BaseVideoViewController", "Failed to send onVideoLoadedMetaData", e);
        }
    }
}
