package X;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0jyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1306020jyv extends TeenBaseFragmentComponent implements InterfaceC1314900kDF, InterfaceC1304910jx8, InterfaceC1306040jyx {
    public String b;
    public boolean d;
    public int e;
    public boolean c = true;
    public final C943540aYH f = new OnUIPlayListener() { // from class: X.0aYH
        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str, int i) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPause(String str) {
            OnUIPlayListener.CC.$default$onPlayPause(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepare(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepared(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(float f) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayRelease(String str) {
            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, boolean z) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str) {
            OnUIPlayListener.CC.$default$onPlaying(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekEnd(String str, boolean z) {
            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekStart(String str, int i, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            String strLLILII = this.a.LLILII();
            if (strLLILII == null) {
                return;
            }
            AbstractC1306020jyv abstractC1306020jyv = this.a;
            abstractC1306020jyv.getClass();
            C1311260k7N.LIZ(2, strLLILII, "play fail");
            abstractC1306020jyv.LLIL(strLLILII);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            String strLLILII = this.a.LLILII();
            if (strLLILII != null) {
                C1311260k7N.LIZLLL(strLLILII, "video_play_duration");
            }
            AbstractC1306020jyv abstractC1306020jyv = this.a;
            String strLLILII2 = abstractC1306020jyv.LLILII();
            if (strLLILII2 != null) {
                C1311260k7N.LIZJ(strLLILII2);
                abstractC1306020jyv.LLIL(strLLILII2);
            }
        }
    };

    @Override // X.InterfaceC1314900kDF
    public final void onTimeLockStop(int i) {
    }

    @Override // X.InterfaceC1306040jyx
    public final void onStartPlay() {
        String strLLILII = LLILII();
        if (strLLILII != null) {
            C1311260k7N.LJ(strLLILII, "video_play_duration");
        }
    }

    @Override // X.InterfaceC1304910jx8
    public final void rF() {
        String strLLILII = LLILII();
        if (strLLILII == null) {
            return;
        }
        LLIIZ(10003, strLLILII, "profile pop up");
    }

    public final String LLILII() {
        if (!this.d && StringUtilsKt.isNonNullOrEmpty(this.b)) {
            return this.b;
        }
        StringUtilsKt.isNonNullOrEmpty(null);
        return null;
    }

    public final void LLILLIZIL() {
        if (C20058113Tk.LJIIIZ()) {
            C13J7.LIZ().LJJJJLI(LLILL());
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        super.onDestroyView();
        if (C20058113Tk.LJIIIZ()) {
            C13J7.LIZ().LJJJJJL(LLILL());
        }
        C1314760kD1.LIZIZ.LIZ(this);
    }

    private final String LLILL() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scene_teen_");
        sb2.append(((C1306160jz9) ((C1304850jx2) this).g.getValue()).LJI());
        sb2.append('_');
        sb2.append(getClass().getSimpleName());
        sb.append(StringBuilderCache.release(sb2));
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIIZ() {
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC1308480k2t interfaceC1308480k2t;
        if (C20058113Tk.LJIIIZ()) {
            C13J7.LIZ().LJIJ(LLILL(), C20058113Tk.LIZLLL());
        }
        this.c = true;
        LLI(new ALambdaS912S0100000_28(this, 435));
        C1304850jx2 c1304850jx2 = (C1304850jx2) this;
        C1305840jyd c1305840jydDp = c1304850jx2.Dp();
        if (c1305840jydDp != null && (interfaceC1308480k2t = c1305840jydDp.a) != null) {
            interfaceC1308480k2t.LIZ(this.f);
        }
        C1304650jwi feedVM = c1304850jx2.getFeedVM();
        MutableLiveData<Integer> mutableLiveData2 = null;
        if (feedVM != null) {
            mutableLiveData = feedVM.d;
        } else {
            mutableLiveData = null;
        }
        LLIILZL(mutableLiveData, new ALambdaS912S0100000_28(this, 433));
        C1304650jwi feedVM2 = c1304850jx2.getFeedVM();
        if (feedVM2 != null) {
            mutableLiveData2 = feedVM2.e;
        }
        LLIILZL(mutableLiveData2, new ALambdaS912S0100000_28(this, 434));
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJI(Bundle bundle) {
        String string = bundle.getString("enter_quality_session_id");
        if (string == null) {
            string = "";
        }
        this.b = string;
    }

    public final void LLIL(String str) {
        if (Intrinsics.areEqual(str, this.b)) {
            this.d = true;
            this.b = null;
        }
        Intrinsics.areEqual(str, (Object) null);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1314760kD1.LIZIZ.LJFF(this);
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.LJI(this);
        }
    }

    @Override // X.InterfaceC1314900kDF
    public final void onTimeLockStart(int i) {
        String strLLILII = LLILII();
        if (strLLILII == null) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                LLIIZ(BuildConfig.VERSION_CODE, strLLILII, "curfew");
                return;
            }
            return;
        }
        LLIIZ(10001, strLLILII, "time_limit");
    }

    public final void LLILLJJLI(Integer num) {
        List<Aweme> value;
        List<Aweme> listSubList;
        MutableLiveData<List<Aweme>> mutableLiveData;
        if (num != null && num.intValue() == 0) {
            C1304850jx2 c1304850jx2 = (C1304850jx2) this;
            C1304650jwi feedVM = c1304850jx2.getFeedVM();
            if (feedVM != null && (mutableLiveData = feedVM.a) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (value == null) {
                this.e = 0;
                return;
            }
            int size = value.size();
            int i = this.e;
            if (size > i) {
                listSubList = value.subList(i, value.size());
            } else {
                listSubList = value;
            }
            if ((!listSubList.isEmpty()) && C20058113Tk.LJIIIZ()) {
                C13S7.LIZ(LLILL(), ((C1306160jz9) c1304850jx2.g.getValue()).LJI(), listSubList, false, false);
            }
            this.e = value.size();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILLL(java.lang.Integer r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L49
            int r0 = r7.intValue()
            if (r0 != 0) goto L49
            r5 = r6
            X.0jx2 r5 = (X.C1304850jx2) r5
            X.0jwi r0 = r5.getFeedVM()
            if (r0 == 0) goto L47
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r0 = r0.a
            if (r0 == 0) goto L47
            java.lang.Object r4 = r0.getValue()
            java.util.List r4 = (java.util.List) r4
        L1b:
            r3 = 0
            r2 = 1
            if (r4 == 0) goto L44
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L40
            boolean r0 = X.C20058113Tk.LJIIIZ()
            if (r0 == 0) goto L3e
            java.lang.String r1 = r6.LLILL()
            kotlin.Lazy r0 = r5.g
            java.lang.Object r0 = r0.getValue()
            X.0jz9 r0 = (X.C1306160jz9) r0
            java.lang.String r0 = r0.LJI()
            X.C13S7.LIZ(r1, r0, r4, r2, r2)
        L3e:
            if (r4 == 0) goto L44
        L40:
            int r3 = r4.size()
        L44:
            r6.e = r3
            return
        L47:
            r4 = 0
            goto L1b
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1306020jyv.LLILLL(java.lang.Integer):void");
    }

    public final void LLIIZ(int i, String str, String str2) {
        C1311260k7N.LIZIZ(Integer.valueOf(i), str, str2);
        LLIL(str);
    }
}
