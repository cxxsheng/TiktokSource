package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653120Pcp;
import X.C653100Pcn;
import X.C653240Pd1;
import X.C653250Pd2;
import X.InterfaceC653610Pdc;
import Y.ACListenerS52S0100000_15;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SkipPreludeActionHandler extends AbsMultiSingActionHandler<AbstractC653120Pcp> {
    public final long SKIP_PRELUDE_SHOW_TIME;
    public final InterfaceC653610Pdc lyricService;
    public boolean needShow;
    public final MutableLiveData<C653240Pd1> pageUIState;
    public final ViewGroup rootView;
    public TextView skipPreludeButton;

    public final MutableLiveData<C653240Pd1> getPageUIState() {
        return this.pageUIState;
    }

    public final ViewGroup getRootView() {
        return this.rootView;
    }

    private final void checkNeedShow() {
        boolean z;
        Long lLIZLLL;
        InterfaceC653610Pdc interfaceC653610Pdc = this.lyricService;
        if (interfaceC653610Pdc != null && (lLIZLLL = interfaceC653610Pdc.LIZLLL()) != null && lLIZLLL.longValue() >= PageSessionHandleDelay.DEFAULT) {
            z = true;
        } else {
            z = false;
        }
        this.needShow = z;
    }

    @Override // com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public List<Class<? extends AbstractC653120Pcp>> declareAction() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C653100Pcn.class);
        new C653250Pd2(null, false, null, 7);
        arrayList.add(C653250Pd2.class);
        return arrayList;
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler
    public void initFuntionView() {
        TextView textView;
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qmo);
        } else {
            textView = null;
        }
        this.skipPreludeButton = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS52S0100000_15(this, 11));
        }
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler, com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public void handle(AbstractC653120Pcp action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C653100Pcn) {
            checkNeedShow();
        } else {
            if (!(action instanceof C653250Pd2)) {
                return;
            }
            checkNeedShow();
        }
    }

    public final void onPlayProgressChanged(long j) {
        TextView textView;
        if (j >= this.SKIP_PRELUDE_SHOW_TIME) {
            TextView textView2 = this.skipPreludeButton;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (!this.needShow || j <= 0 || (textView = this.skipPreludeButton) == null) {
            return;
        }
        textView.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkipPreludeActionHandler(LifecycleOwner owner, ViewGroup container, InterfaceC653610Pdc interfaceC653610Pdc, ViewGroup viewGroup, MutableLiveData<C653240Pd1> pageUIState) {
        super(owner, container);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(pageUIState, "pageUIState");
        this.lyricService = interfaceC653610Pdc;
        this.rootView = viewGroup;
        this.pageUIState = pageUIState;
        this.SKIP_PRELUDE_SHOW_TIME = 5000L;
    }
}
