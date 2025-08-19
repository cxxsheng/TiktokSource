package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.cast.entity.play.PlayConfig;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastUiOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1De6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264871De6 extends AbstractC2264811De0 {
    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getMaxRoomResolution() {
        ICastService iCastService = CastDataHelper.LIZ;
        return 0;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getOnlySupportXsgConfig() {
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        C2264901De9 castParams = this.a;
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        return 2;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Map<Integer, Object> getOptions() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(100000, Boolean.TRUE), TuplesKt.to(100004, Boolean.valueOf(CastUiOptExperiment.LIZ())), TuplesKt.to(100006, Boolean.valueOf(this.a.LJIIJJI)), TuplesKt.to(100003, Boolean.FALSE));
    }

    @Override // X.AbstractC2264811De0, com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onChangeResolution(ResolutionInfo resolutionInfo) {
        super.onChangeResolution(resolutionInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2264871De6(C2264901De9 castParams) {
        super(castParams);
        Intrinsics.checkNotNullParameter(castParams, "castParams");
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void getPlayInfo(final IGetPlayInfoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ICastService iCastService = CastDataHelper.LIZ;
        CastDataHelper.LIZJ(this.a.LIZ, new InterfaceC2265001DeJ() { // from class: X.1DeG
            @Override // X.InterfaceC2265001DeJ
            public final void LIZ(PlayInfo playInfo) {
                Integer value;
                int i;
                JSONObject metaJson;
                String strOptString;
                C2264991DeI c2264991DeI;
                Video video;
                Intrinsics.checkNotNullParameter(playInfo, "playInfo");
                Aweme aweme = this.LIZ.a.LIZ;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    video.getDuration();
                }
                C2264901De9 c2264901De9 = this.LIZ.a;
                Long lValueOf = c2264901De9.LJIILJJIL;
                if (lValueOf == null) {
                    WeakReference<C2264991DeI> weakReference = c2264901De9.LJIIIZ;
                    if (weakReference != null && (c2264991DeI = weakReference.get()) != null) {
                        lValueOf = Long.valueOf(c2264991DeI.LIZ());
                    } else {
                        lValueOf = null;
                    }
                }
                playInfo.setStartPosition(lValueOf);
                Aweme aweme2 = this.LIZ.a.LIZ;
                if (aweme2 != null && (metaJson = aweme2.getMetaJson()) != null && (strOptString = metaJson.optString("video_meta")) != null) {
                    try {
                        String strOptString2 = new JSONObject(strOptString).optString("extra_info");
                        String str = "";
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        String strOptString3 = new JSONObject(strOptString2).optString("seek_ts");
                        if (strOptString3 != null) {
                            str = strOptString3;
                        }
                        JSONObject jSONObject = new JSONObject(str);
                        playInfo.setSeekTsMsec(jSONObject.optLong("opening", -1L));
                        playInfo.setSeekTsEndMsec(jSONObject.optLong("ending", -1L));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro20.dep.LVCastSourceUIDepend$getPlayInfo$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        CastSourceUILog.INSTANCE.d("LVCastSourceUIDepend", "parse seekTs failed!");
                    }
                }
                int iIntValue = 0;
                if (ICastInnerService.LIZ.getInstance().LIZ()) {
                    PlayConfig playConfig = playInfo.getPlayConfig();
                    if (CastInnerPlayInfoHelper.LIZJ == 0) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    playConfig.LIZJ(i);
                    if (CastDataHelper.LJII) {
                        playInfo.setFrom(1);
                        CastDataHelper.LJII = false;
                    } else {
                        playInfo.setFrom(0);
                    }
                }
                C20848816bT<Integer> c20848816bT = C2264881De7.LJI;
                if (c20848816bT != null && (value = c20848816bT.getValue()) != null && value.intValue() == 4) {
                    playInfo.setAutoPlay(true);
                }
                Integer value2 = C2264881De7.LJIL.getValue();
                if (value2 != null) {
                    iIntValue = value2.intValue();
                }
                playInfo.setLongVideoFocusMode(iIntValue);
                callback.setPlayInfo(playInfo);
            }

            @Override // X.InterfaceC2265001DeJ
            public final void onFailed(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                callback.error(i, msg);
            }
        });
    }
}
