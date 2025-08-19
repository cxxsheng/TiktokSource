package X;

import android.util.LruCache;
import com.bytedance.ott.cast.entity.play.PlayConfig;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1De4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264851De4 extends AbstractC2264811De0 {
    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getAuthorId() {
        Aweme aweme;
        C2264901De9 c2264901De9 = this.a;
        if (c2264901De9 != null && (aweme = c2264901De9.LIZ) != null) {
            return aweme.getAuthorUid();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getOnlySupportXsgConfig() {
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        C2264901De9 castParams = this.a;
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        return 2;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isLongVideo() {
        Aweme aweme = this.a.LIZ;
        if (aweme != null) {
            return aweme.isCopyRightLongVideo();
        }
        return false;
    }

    @Override // X.AbstractC2264811De0, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getAlbumId() {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Aweme aweme = this.a.LIZ;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            return albumInfoStruct.albumId;
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Map<Integer, Object> getOptions() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(100000, Boolean.TRUE), TuplesKt.to(100004, Boolean.valueOf(((Boolean) SVCastIconShowExperiment.LJFF.getValue()).booleanValue())), TuplesKt.to(100005, Boolean.valueOf(SVCastIconShowExperiment.LIZ())), TuplesKt.to(100006, Boolean.valueOf(this.a.LJIIJJI)), TuplesKt.to(100007, Boolean.valueOf(C1D7C.LIZ())));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2264851De4(C2264901De9 castParams) {
        super(castParams);
        Intrinsics.checkNotNullParameter(castParams, "castParams");
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void getPlayInfo(final IGetPlayInfoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ICastService iCastService = CastDataHelper.LIZ;
        C2264901De9 c2264901De9 = this.a;
        CastDataHelper.LIZLLL(c2264901De9.LIZ, c2264901De9.LJI, new InterfaceC2265001DeJ() { // from class: X.1DeF
            @Override // X.InterfaceC2265001DeJ
            public final void LIZ(PlayInfo playInfo) {
                int duration;
                C2264991DeI c2264991DeI;
                Long lValueOf;
                long jLongValue;
                int i;
                Integer value;
                int i2;
                Video video;
                Intrinsics.checkNotNullParameter(playInfo, "playInfo");
                Aweme aweme = this.LIZ.a.LIZ;
                int iIntValue = 0;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                LruCache<String, String> lruCache = CastSettingHelper.LIZ;
                Integer numValueOf = null;
                if (duration <= CastSettingsManager.LIZ().optInt("limit_start_position_video_duration", 30000)) {
                    playInfo.setStartPosition(0L);
                } else {
                    C2264901De9 c2264901De92 = this.LIZ.a;
                    Long l = c2264901De92.LJIILJJIL;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        WeakReference<C2264991DeI> weakReference = c2264901De92.LJIIIZ;
                        if (weakReference != null && (c2264991DeI = weakReference.get()) != null && (lValueOf = Long.valueOf(c2264991DeI.LIZ())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        playInfo.setStartPosition(0L);
                    }
                    if (jLongValue > 5000 && duration - jLongValue > 5000) {
                        playInfo.setStartPosition(Long.valueOf(jLongValue));
                    } else {
                        playInfo.setStartPosition(0L);
                    }
                }
                if (ICastInnerService.LIZ.getInstance().LIZ()) {
                    PlayConfig playConfig = playInfo.getPlayConfig();
                    if (CastInnerPlayInfoHelper.LIZJ == 0) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    playConfig.LIZJ(i2);
                    if (CastDataHelper.LJII) {
                        playInfo.setFrom(1);
                        CastDataHelper.LJII = false;
                    } else {
                        playInfo.setFrom(0);
                    }
                } else {
                    Integer[] numArr = {101, 109};
                    C2264901De9 c2264901De93 = this.LIZ.a;
                    if (c2264901De93 != null) {
                        numValueOf = Integer.valueOf(c2264901De93.LJI);
                    }
                    if (ArraysKt___ArraysKt.contains(numArr, numValueOf)) {
                        PlayConfig playConfig2 = playInfo.getPlayConfig();
                        if (CastDataHelper.LJI == 0) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        playConfig2.LIZJ(i);
                        if (CastDataHelper.LJII) {
                            playInfo.setFrom(1);
                            CastDataHelper.LJII = false;
                        } else {
                            playInfo.setFrom(0);
                        }
                    }
                }
                C20848816bT<Integer> c20848816bT = C2264881De7.LJI;
                if (c20848816bT != null && (value = c20848816bT.getValue()) != null && value.intValue() == 4) {
                    playInfo.setAutoPlay(true);
                }
                playInfo.setSceneId(this.LIZ.a.LJI);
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
