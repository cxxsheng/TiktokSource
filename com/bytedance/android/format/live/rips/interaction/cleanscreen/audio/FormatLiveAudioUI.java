package com.bytedance.android.format.live.rips.interaction.cleanscreen.audio;

import X.C1484260ocP;
import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import X.InterfaceC833930Wgm;
import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioRecordingAnimView;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioUI;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveAudioUI extends RipsUI<FormatLiveAudioLogic, C1708080uRP> implements IFormatLiveAudioUiApi {
    public final long MAX_DURATION;
    public final String TAG;
    public int actualTextHeight;
    public int asrErrorCode;
    public final Map<Integer, Integer> audioHeightMap;
    public FormatLiveAudioRecordingAnimView audioRecordAnimView;
    public final StringBuilder bubbleTextWithNoSuffix;
    public boolean isASRFinish;
    public boolean isRecording;
    public String lastInfo;
    public int lastLineCount;
    public final StringBuilder loadingSuffix;
    public int maxTextHeight;
    public long recordDuration;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1237;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi
    public void onSpeechEngineStop(int i) {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi
    public void notifyAlready60s() {
        FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView = this.audioRecordAnimView;
        if (formatLiveAudioRecordingAnimView != null && formatLiveAudioRecordingAnimView.j) {
            formatLiveAudioRecordingAnimView.LIZIZ();
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi
    public boolean isSlideUpReleaseState() {
        FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView = this.audioRecordAnimView;
        boolean z = true;
        if (formatLiveAudioRecordingAnimView != null) {
            z = true ^ formatLiveAudioRecordingAnimView.g;
        }
        C1484260ocP.LIZLLL(this.TAG, String.valueOf(z), false);
        return z;
    }

    public final void resetASRDataState() {
        this.isRecording = true;
        this.asrErrorCode = 0;
        this.isASRFinish = false;
        this.lastLineCount = 1;
        this.lastInfo = "";
        StringBuilder sb = this.loadingSuffix;
        sb.delete(0, sb.length());
        StringBuilder sb2 = this.bubbleTextWithNoSuffix;
        sb2.delete(0, sb2.length());
        this.audioHeightMap.clear();
        this.actualTextHeight = 0;
        this.maxTextHeight = 0;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi
    public void setCountDownFrom10s(long j) {
        FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView = this.audioRecordAnimView;
        if (formatLiveAudioRecordingAnimView != null) {
            formatLiveAudioRecordingAnimView.setCountDownFrom10s(j);
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi
    public void setVolumeLevel(float f) {
        FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView = this.audioRecordAnimView;
        if (formatLiveAudioRecordingAnimView != null) {
            formatLiveAudioRecordingAnimView.setVolumeLevel(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveAudioUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.TAG = "FormatLiveAudioUI";
        this.MAX_DURATION = 60000L;
        this.lastLineCount = 1;
        this.lastInfo = "";
        this.loadingSuffix = new StringBuilder("");
        this.bubbleTextWithNoSuffix = new StringBuilder("");
        this.audioHeightMap = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView = (FormatLiveAudioRecordingAnimView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.a9o);
        this.audioRecordAnimView = formatLiveAudioRecordingAnimView;
        if (formatLiveAudioRecordingAnimView != null) {
            formatLiveAudioRecordingAnimView.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(formatLiveAudioRecordingAnimView, new ATListenerS653S0100000_49(this, 0));
        }
        FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView2 = this.audioRecordAnimView;
        if (formatLiveAudioRecordingAnimView2 != null) {
            formatLiveAudioRecordingAnimView2.setListener(new InterfaceC833930Wgm() { // from class: X.1E1F
                @Override // X.InterfaceC833930Wgm
                public final void LIZ() {
                    this.LIZ.resetASRDataState();
                    EventBusWrapper.post(new C960280azH(true));
                    this.LIZ.getLogic().startRecord();
                }

                @Override // X.InterfaceC833930Wgm
                public final void stopRecord() {
                    long jLongValue;
                    FormatLiveAudioUI formatLiveAudioUI = this.LIZ;
                    Long recordingTime = formatLiveAudioUI.getLogic().getRecordingTime();
                    if (recordingTime != null) {
                        jLongValue = recordingTime.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    formatLiveAudioUI.recordDuration = jLongValue;
                    FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView3 = this.LIZ.audioRecordAnimView;
                    if (formatLiveAudioRecordingAnimView3 != null) {
                        formatLiveAudioRecordingAnimView3.setVisibility(8);
                    }
                    FormatLiveAudioUI formatLiveAudioUI2 = this.LIZ;
                    formatLiveAudioUI2.isRecording = false;
                    formatLiveAudioUI2.getLogic().stopRecord();
                    EventBusWrapper.post(new C960280azH(false));
                }
            });
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi
    public void onTouch(View view, MotionEvent motionEvent) {
        FormatLiveAudioRecordingAnimView formatLiveAudioRecordingAnimView;
        if (motionEvent != null && (formatLiveAudioRecordingAnimView = this.audioRecordAnimView) != null) {
            boolean z = false;
            if (motionEvent.getAction() == 0) {
                formatLiveAudioRecordingAnimView.setVisibility(0);
            }
            Integer numValueOf = Integer.valueOf(motionEvent.getAction());
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    formatLiveAudioRecordingAnimView.g = true;
                    if (!formatLiveAudioRecordingAnimView.j) {
                        MainThreadPostUtils.LIZLLL(formatLiveAudioRecordingAnimView.l);
                        MainThreadPostUtils.LIZJ(formatLiveAudioRecordingAnimView.l, formatLiveAudioRecordingAnimView.i);
                        formatLiveAudioRecordingAnimView.j = true;
                        InterfaceC833930Wgm interfaceC833930Wgm = formatLiveAudioRecordingAnimView.f;
                        if (interfaceC833930Wgm != null) {
                            interfaceC833930Wgm.LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 1) {
                    if (!formatLiveAudioRecordingAnimView.j) {
                        return;
                    }
                    formatLiveAudioRecordingAnimView.LIZIZ();
                    return;
                }
                if (numValueOf.intValue() == 2) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(formatLiveAudioRecordingAnimView.c, iArr);
                    int i = iArr[0];
                    int i2 = iArr[1];
                    if (motionEvent.getRawX() >= i && motionEvent.getRawX() <= i + r5.getWidth() && motionEvent.getRawY() >= i2 - formatLiveAudioRecordingAnimView.h && motionEvent.getRawY() <= i2 + r5.getHeight() + formatLiveAudioRecordingAnimView.h) {
                        z = true;
                    }
                    if (formatLiveAudioRecordingAnimView.g == z) {
                        return;
                    }
                    formatLiveAudioRecordingAnimView.g = z;
                    formatLiveAudioRecordingAnimView.LIZ(null, z);
                    return;
                }
                if (numValueOf.intValue() != 3 || !formatLiveAudioRecordingAnimView.j) {
                    return;
                }
                formatLiveAudioRecordingAnimView.LIZIZ();
            }
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi
    public void onSpeechRecognize(String info, boolean z, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (z) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("asr result ");
            sb.append(info);
            sb.append(", errorCode ");
            sb.append(i);
            C1484260ocP.LIZLLL(str, StringBuilderCache.release(sb), false);
            if (!isSlideUpReleaseState()) {
                if (i == 0 && info.length() > 0) {
                    getLogic().sendASRResult(info);
                } else {
                    UIUtils.displayToast((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f119756);
                }
            }
            getLogic().stopASR();
        }
    }
}
