package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653120Pcp;
import X.C307640Bux;
import X.C652290PbU;
import X.C652600Pbz;
import X.C653100Pcn;
import X.C653110Pco;
import X.C653200Pcx;
import X.C653230Pd0;
import X.C653240Pd1;
import X.C653250Pd2;
import X.C653310Pd8;
import Y.ACListenerS52S0100000_15;
import Y.AObjectS153S0100000_15;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.view.MusicStartButton;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public class SingActionHandler extends AbsMultiSingActionHandler<AbstractC653120Pcp> {
    public MusicStartButton controlButton;
    public final MutableLiveData<C653240Pd1> pageUiState;

    public final MutableLiveData<C653240Pd1> getPageUiState() {
        return this.pageUiState;
    }

    @Override // com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public List<Class<? extends AbstractC653120Pcp>> declareAction() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C653110Pco.class);
        arrayList.add(C653200Pcx.class);
        new C653250Pd2(null, false, null, 7);
        arrayList.add(C653250Pd2.class);
        arrayList.add(C653230Pd0.class);
        arrayList.add(C653100Pcn.class);
        arrayList.add(C653310Pd8.class);
        arrayList.add(C652600Pbz.class);
        arrayList.add(C652290PbU.class);
        return arrayList;
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler
    public void initFuntionView() {
        this.controlButton = (MusicStartButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainer(), R.id.s5q);
        C307640Bux.LIZ(this.pageUiState, getOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.controller.SingActionHandler.initFuntionView.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C653240Pd1) obj).LIZ;
            }
        }, new AObjectS153S0100000_15(this, 59));
        MusicStartButton musicStartButton = this.controlButton;
        if (musicStartButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicStartButton, new ACListenerS52S0100000_15(this, 10));
        }
    }

    public final void onUpdateProgress(float f) {
        MusicStartButton musicStartButton = this.controlButton;
        if (musicStartButton != null) {
            musicStartButton.setProgress(f * 360);
        }
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler, com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public void handle(AbstractC653120Pcp action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof C653110Pco) && !(action instanceof C653250Pd2)) {
            if (action instanceof C653200Pcx) {
                C307640Bux.LIZIZ(this.pageUiState, new ALambdaS899S0100000_15(action, 323));
                return;
            }
            return;
        }
        C307640Bux.LIZIZ(this.pageUiState, AFLambdaS369S0000000_15.get$arr$(101));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingActionHandler(LifecycleOwner owner, ViewGroup container, MutableLiveData<C653240Pd1> pageUiState) {
        super(owner, container);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(pageUiState, "pageUiState");
        this.pageUiState = pageUiState;
    }
}
