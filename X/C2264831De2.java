package X;

import com.bytedance.ott.cast.entity.play.OnCastPlayResultInfo;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_impl.control.CastInnerControlHelper$onComplete$1$2;
import com.ss.android.ugc.aweme.projectscreen_impl.control.CastInnerControlHelper$onVideoSwitchFromTV$1$3;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;

/* renamed from: X.1De2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264831De2 implements ICastSourceUIPlayerListener {
    public float a;
    public boolean b;

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayCommandSuccess() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayError(int i, int i2, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayerDeviceChanged(ICastSourceUIDevice changedDevice) {
        Intrinsics.checkNotNullParameter(changedDevice, "changedDevice");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onResolutionChanged(ResolutionInfo resolutionInfo) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPaused() {
        C20848816bT<Integer> c20848816bT = C2264881De7.LJI;
        if (c20848816bT != null) {
            c20848816bT.setValue(2);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onLoading() {
        C20848816bT<Integer> c20848816bT = C2264881De7.LJI;
        if (c20848816bT != null) {
            c20848816bT.setValue(0);
        }
        this.a = 0.0f;
        C20848816bT<Float> c20848816bT2 = C2264881De7.LJ;
        if (c20848816bT2 != null) {
            c20848816bT2.setValue(Float.valueOf(0.0f));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlay() {
        this.b = false;
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            C2264801Ddz.LJFF.setValue(Boolean.FALSE);
            C2264801Ddz.LJIIJ.setValue(1);
            CastInnerPlayInfoHelper.LIZ(CastInnerDataHelper.LJIIIIZZ);
        }
        C20848816bT<Integer> c20848816bT = C2264881De7.LJI;
        if (c20848816bT != null) {
            c20848816bT.setValue(1);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onStopPlay() throws JSONException {
        C20848816bT<Float> c20848816bT = C2264881De7.LJ;
        if (c20848816bT != null) {
            c20848816bT.setValue(Float.valueOf(this.a));
        }
        if (this.b) {
            return;
        }
        C2264761Ddv.LJI("play_status_stopped");
        ICastInnerService.Companion companion = ICastInnerService.LIZ;
        if (companion.getInstance().LIZ()) {
            C2264801Ddz.LJIIJ.setValue(4);
            companion.getInstance().LJIIJJI("play_status_stopped");
            CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
            CastInnerDataHelper.LJIIJ = "play_status_stopped";
            return;
        }
        C20848816bT<Integer> c20848816bT2 = C2264881De7.LJI;
        if (c20848816bT2 != null) {
            c20848816bT2.setValue(3);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onComplete() throws JSONException {
        ICastSourceImpl castSourceImpl;
        String strLIZ;
        C2264901De9 value;
        C2264901De9 value2;
        Aweme aweme;
        Video video;
        VideoUrlModel playAddr;
        ICastSourceUIDevice castingDevice;
        Aweme aweme2;
        List<Aweme> list;
        ICastInnerService.Companion companion = ICastInnerService.LIZ;
        Aweme aweme3 = null;
        int i = 0;
        if (companion.getInstance().LIZ() && !this.b) {
            this.b = true;
            C2264861De5 c2264861De5 = C2264861De5.a;
            CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
            ICastSourceImpl castSourceImpl2 = castSourceUIManager.getCastSourceImpl();
            if ((castSourceImpl2 != null && castSourceImpl2.canContinuousPlay()) || ((castingDevice = castSourceUIManager.getCastingDevice()) != null && castingDevice.isSupportBdleCustomizedService())) {
                C2264901De9 value3 = C2264801Ddz.LIZLLL.getValue();
                if (value3 != null && (aweme2 = value3.LIZ) != null) {
                    C2264861De5.d.getClass();
                    if (Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boolean.TRUE)) {
                        list = CastInnerDataHelper.LIZLLL;
                    } else {
                        list = CastInnerDataHelper.LIZJ;
                    }
                    synchronized (list) {
                        Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = -1;
                        int i2 = 0;
                        for (Aweme aweme4 : list) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(aweme4.getAid(), aweme2.getAid())) {
                                intRef.element = i2;
                            }
                            i2 = i3;
                        }
                        if (intRef.element + 1 < list.size()) {
                            Aweme aweme5 = list.get(intRef.element + 1);
                            C2264861De5.d.getClass();
                            if (Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boolean.TRUE)) {
                                CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
                                if (CastInnerDataHelper.LJ(aweme5)) {
                                    ((ArrayList) CastInnerDataHelper.LIZJ).set(0, aweme5);
                                    return;
                                }
                            }
                            C2264861De5.c.LIZLLL(aweme5, false);
                            if (C2264821De1.LJ() && intRef.element >= list.size() - 6) {
                                BuildersKt__Builders_commonKt.launch$default(C2264861De5.a, null, null, new CastInnerControlHelper$onComplete$1$2(null), 3, null);
                            }
                        } else {
                            ICastSourceUIDevice castingDevice2 = CastSourceUIManager.INSTANCE.getCastingDevice();
                            if (castingDevice2 == null || !castingDevice2.isSupportBdleCustomizedService()) {
                                C2264801Ddz.LJIIJ.setValue(4);
                                ICastInnerService.LIZ.getInstance().LJIIJJI("already_play_all_videos");
                            }
                            CastInnerDataHelper castInnerDataHelper2 = CastInnerDataHelper.LIZ;
                            CastInnerDataHelper.LJIIJ = "already_play_all_videos";
                            C2264761Ddv.LJI("already_play_all_videos");
                        }
                        return;
                    }
                }
                return;
            }
            C2264801Ddz.LJIIJ.setValue(4);
            companion.getInstance().LJIIJJI("already_play_all_videos");
            C2264761Ddv.LJI("already_play_all_videos");
            CastInnerDataHelper castInnerDataHelper3 = CastInnerDataHelper.LIZ;
            CastInnerDataHelper.LJIIJ = "already_play_all_videos";
            return;
        }
        CastSourceUIManager castSourceUIManager2 = CastSourceUIManager.INSTANCE;
        ICastSourceUIDevice castingDevice3 = castSourceUIManager2.getCastingDevice();
        if (castingDevice3 != null && castingDevice3.isSupportBdleCustomizedService()) {
            return;
        }
        if (!this.b) {
            C20848816bT<Integer> c20848816bT = C2264881De7.LJI;
            if (c20848816bT != null) {
                c20848816bT.setValue(4);
            }
            this.b = true;
        }
        if (ActivityStack.isAppBackGround() && (castSourceImpl = castSourceUIManager2.getCastSourceImpl()) != null && castSourceImpl.canContinuousPlay()) {
            ICastSourceUIDevice castingDevice4 = castSourceUIManager2.getCastingDevice();
            if (castingDevice4 != null && castingDevice4.supportListPlay()) {
                return;
            }
            C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
            if (c2264931DeC == null || (value2 = c2264931DeC.getValue()) == null || (aweme = value2.LIZ) == null || (video = aweme.getVideo()) == null || (playAddr = video.getPlayAddr()) == null || (strLIZ = playAddr.getOriginUri()) == null) {
                int i4 = C20123913hq.LIZ;
                if (c2264931DeC != null && (value = c2264931DeC.getValue()) != null) {
                    aweme3 = value.LIZ;
                }
                strLIZ = C20123913hq.LIZ(aweme3);
            }
            if (!CastDataHelper.LIZJ.isEmpty()) {
                List<PlayInfo> list2 = CastDataHelper.LIZJ;
                if (list2 != null) {
                    int i5 = 0;
                    for (PlayInfo playInfo : list2) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (Intrinsics.areEqual(playInfo.getVideoId(), strLIZ)) {
                            i = i5;
                        }
                        i5 = i6;
                    }
                    if (i < 0) {
                        return;
                    }
                }
                if (i < CastDataHelper.LIZJ.size() - 1) {
                    PlayInfo playInfo2 = CastDataHelper.LIZJ.get(i + 1);
                    C2264931DeC<String> c2264931DeC2 = C2264881De7.LJIIL;
                    if (c2264931DeC2 != null) {
                        c2264931DeC2.setValue(playInfo2.getVideoId());
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onCastPlayResult(OnCastPlayResultInfo onCastPlayResultInfo) {
        ICastSourceUIPlayerListener.DefaultImpls.onCastPlayResult(this, onCastPlayResultInfo);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onDeviceParamsUpdate(String str) {
        ICastSourceUIPlayerListener.DefaultImpls.onDeviceParamsUpdate(this, str);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onReceiveMediaInfoChanged(PlayMediaInfo playMediaInfo) {
        ICastSourceUIPlayerListener.DefaultImpls.onReceiveMediaInfoChanged(this, playMediaInfo);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onSwitchDecodeTypeResult(int i) {
        ICastSourceUIPlayerListener.DefaultImpls.onSwitchDecodeTypeResult(this, i);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPositionUpdate(long j, long j2) {
        if (j > 0 && j2 > 0) {
            float f = (j2 / j) * 100.0f;
            this.a = f;
            C20848816bT<Float> c20848816bT = C2264881De7.LJ;
            if (c20848816bT != null) {
                c20848816bT.setValue(Float.valueOf(f));
            }
            C20848816bT<Integer> c20848816bT2 = C2264881De7.LJFF;
            if (c20848816bT2 != null) {
                c20848816bT2.setValue(Integer.valueOf((int) j2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onVideoSwitched(String videoId, String resolution, boolean z, int i) {
        String originUri;
        Aweme aweme;
        C2264901De9 value;
        C2264901De9 value2;
        Aweme aweme2;
        Video video;
        VideoUrlModel playAddr;
        Aweme aweme3;
        Aweme aweme4;
        List<Aweme> list;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        ICastSourceUIPlayerListener.DefaultImpls.onVideoSwitched(this, videoId, resolution, z, i);
        String value3 = null;
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            ICastService iCastService = C2264821De1.LIZ;
            C20848816bT<C2264901De9> c20848816bT = C2264801Ddz.LIZLLL;
            C2264901De9 value4 = c20848816bT.getValue();
            if (value4 != null) {
                aweme3 = value4.LIZ;
            } else {
                aweme3 = null;
            }
            if (!Intrinsics.areEqual(C2264821De1.LIZLLL(aweme3), videoId)) {
                CastDataHelper.LJII = true;
            }
            C2264861De5 c2264861De5 = C2264861De5.a;
            C2264901De9 value5 = c20848816bT.getValue();
            if (value5 != null && (aweme4 = value5.LIZ) != null && !Intrinsics.areEqual(C2264821De1.LIZLLL(aweme4), videoId)) {
                C2264861De5.d.getClass();
                if (Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boolean.TRUE)) {
                    list = CastInnerDataHelper.LIZLLL;
                } else {
                    list = CastInnerDataHelper.LIZJ;
                }
                synchronized (list) {
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = -1;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    int i2 = 0;
                    for (Aweme aweme5 : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme6 = aweme5;
                        if (Intrinsics.areEqual(C2264821De1.LIZLLL(aweme6), videoId)) {
                            objectRef.element = aweme6;
                            intRef.element = i2;
                        }
                        i2 = i3;
                    }
                    Aweme aweme7 = (Aweme) objectRef.element;
                    if (aweme7 != null) {
                        C2264861De5.d.getClass();
                        if (Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boolean.TRUE)) {
                            CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
                            if (CastInnerDataHelper.LJ((Aweme) objectRef.element)) {
                                ((ArrayList) CastInnerDataHelper.LIZJ).set(0, aweme7);
                                return;
                            }
                        }
                    }
                    C2264861De5.c.LIZLLL((Aweme) objectRef.element, true);
                    if (C2264821De1.LJ() && intRef.element >= list.size() - 6) {
                        BuildersKt__Builders_commonKt.launch$default(C2264861De5.a, null, null, new CastInnerControlHelper$onVideoSwitchFromTV$1$3(null), 3, null);
                    }
                    return;
                }
            }
            return;
        }
        C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
        if (c2264931DeC != null && (value2 = c2264931DeC.getValue()) != null && (aweme2 = value2.LIZ) != null && (video = aweme2.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
            originUri = playAddr.getOriginUri();
        } else {
            originUri = null;
        }
        if (!Intrinsics.areEqual(originUri, videoId)) {
            int i4 = C20123913hq.LIZ;
            if (c2264931DeC != null && (value = c2264931DeC.getValue()) != null) {
                aweme = value.LIZ;
            } else {
                aweme = null;
            }
            if (!Intrinsics.areEqual(C20123913hq.LIZ(aweme), videoId)) {
                CastDataHelper.LJII = true;
            }
        }
        C2264931DeC<String> c2264931DeC2 = C2264881De7.LJIIL;
        if (c2264931DeC2 != null) {
            value3 = c2264931DeC2.getValue();
        }
        if (!Intrinsics.areEqual(value3, videoId) && c2264931DeC2 != null) {
            c2264931DeC2.setValue(videoId);
        }
    }
}
