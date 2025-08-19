package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653280Pd5;
import X.C1621630sBy;
import X.C307640Bux;
import X.C652510Pbq;
import X.C652600Pbz;
import X.C653190Pcw;
import X.C653240Pd1;
import X.C653560PdX;
import X.C653580PdZ;
import X.InterfaceC1162704Zy;
import X.InterfaceC268810AYq;
import X.InterfaceC653090Pcm;
import Y.ACListenerS52S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.soloktv.model.PracticeSongModel;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.view.MusicControlItem;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorder;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class FinishActionHandler extends AbsSingActionHandler<C652600Pbz> {
    public final Context activityContext;
    public final CompositeDisposable compositeDisposable;
    public MusicControlItem controlButton;
    public final MusicPanel currentMusic;
    public InterfaceC268810AYq model;
    public final InterfaceC653090Pcm pageTranslator;
    public final MutableLiveData<C653240Pd1> pageUIState;

    public final Context getActivityContext() {
        return this.activityContext;
    }

    public final InterfaceC653090Pcm getPageTranslator() {
        return this.pageTranslator;
    }

    public final MutableLiveData<C653240Pd1> getPageUIState() {
        return this.pageUIState;
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsSingActionHandler, X.InterfaceC653150Pcs
    public void onClear() {
        super.onClear();
        this.compositeDisposable.dispose();
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsSingActionHandler
    public void initFuntionView() throws Resources.NotFoundException {
        MusicControlItem musicControlItem = (MusicControlItem) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainer(), R.id.qmk);
        this.controlButton = musicControlItem;
        if (musicControlItem != null) {
            Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f086dda);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            musicControlItem.LIZ(drawable, "完成");
        }
        MusicControlItem musicControlItem2 = this.controlButton;
        if (musicControlItem2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicControlItem2, new ACListenerS52S0100000_15(this, 9));
        }
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsSingActionHandler
    public void handle(C652600Pbz action) {
        AbstractC653280Pd5 abstractC653280Pd5;
        Float fValueOf;
        long jLJIILIIL;
        float fFloatValue;
        KtvMusic music;
        Intrinsics.checkNotNullParameter(action, "action");
        C653560PdX.LIZ.getClass();
        if (C653560PdX.LJIIIIZZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f114fb5));
            return;
        }
        C653240Pd1 value = this.pageUIState.getValue();
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if (!(abstractC653280Pd5 instanceof C653190Pcw) && action.LIZ) {
            C307640Bux.LIZIZ(this.pageUIState, AFLambdaS369S0000000_15.get$arr$(99));
        }
        Context context = this.activityContext;
        if ((context instanceof FragmentActivity) && context != null) {
            C653580PdZ.G.getClass();
            SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
            if (soloKtvRecordManager != null) {
                soloKtvRecordManager.LJJIIZ = true;
                IAudioRecorder iAudioRecorder = soloKtvRecordManager.LJJIII;
                if (iAudioRecorder != null) {
                    iAudioRecorder.pauseBGM();
                }
            }
            SoloKtvRecordManager soloKtvRecordManager2 = C652510Pbq.LIZ().n;
            if (soloKtvRecordManager2 != null) {
                soloKtvRecordManager2.LJIILL();
            }
            PracticeSongModel practiceSongModel = C652510Pbq.LIZ().i;
            if ((practiceSongModel instanceof PracticeSongModel) && practiceSongModel != null) {
                fValueOf = Float.valueOf(practiceSongModel.LIZJ);
            } else {
                fValueOf = null;
            }
            InterfaceC268810AYq interfaceC268810AYq = this.model;
            if (interfaceC268810AYq != null) {
                MusicPanel musicPanel = this.currentMusic;
                if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                    jLJIILIIL = music.LJIILIIL();
                } else {
                    jLJIILIIL = 0;
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                interfaceC268810AYq.LIZIZ(jLJIILIIL, null, fFloatValue);
            }
            if (C653560PdX.LJIIIZ()) {
                InterfaceC653090Pcm interfaceC653090Pcm = this.pageTranslator;
                if (interfaceC653090Pcm != null) {
                    interfaceC653090Pcm.LLZLLIL(3);
                    return;
                }
                return;
            }
            InterfaceC653090Pcm interfaceC653090Pcm2 = this.pageTranslator;
            if (interfaceC653090Pcm2 == null) {
                return;
            }
            interfaceC653090Pcm2.LLZLLIL(1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinishActionHandler(Context context, LifecycleOwner owner, ViewGroup container, MutableLiveData<C653240Pd1> pageUIState, InterfaceC653090Pcm interfaceC653090Pcm) {
        MusicPanel value;
        super(owner, container);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(pageUIState, "pageUIState");
        this.activityContext = context;
        this.pageUIState = pageUIState;
        this.pageTranslator = interfaceC653090Pcm;
        C653580PdZ.G.getClass();
        this.model = C652510Pbq.LIZ().i;
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        this.currentMusic = value;
        this.compositeDisposable = new CompositeDisposable();
    }
}
