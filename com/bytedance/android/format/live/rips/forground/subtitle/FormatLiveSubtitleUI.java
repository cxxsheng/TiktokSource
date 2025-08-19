package com.bytedance.android.format.live.rips.forground.subtitle;

import X.C1164404aF;
import X.C1E0T;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.ui.OutlineTextView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes46.dex */
public final class FormatLiveSubtitleUI extends RipsUI<FormatLiveSubtitleLogic, C1E0T> {
    public OutlineTextView tvSubtitle;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1247;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1E0T initialState() {
        return new C1E0T("", false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLiveSubtitleLogic provideLogic() {
        return new FormatLiveSubtitleLogic(getInjectionAware());
    }

    public final void setTvSubtitleVisibility(boolean z) {
        int i;
        OutlineTextView outlineTextView = this.tvSubtitle;
        if (outlineTextView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            outlineTextView.setVisibility(i);
        }
    }

    public final void updateSubtitle(String str) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS223S1100000_49(this, str, 4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveSubtitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.tvSubtitle = (OutlineTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.tv_subtitle);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1E0T) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1164404aF(new ALambdaS933S0100000_49(this, 29)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1E0T) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1164404aF(new ALambdaS933S0100000_49(this, 30)));
    }
}
