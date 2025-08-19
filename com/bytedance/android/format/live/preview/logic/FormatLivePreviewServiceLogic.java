package com.bytedance.android.format.live.preview.logic;

import X.C183P;
import X.C183Q;
import X.C2277931DzA;
import X.C2277961DzD;
import X.InterfaceC1728110uxi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLivePreviewServiceLogic extends FormatLiveServiceLogic {
    @Override // com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic, com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        int i = C2277961DzD.P1;
        ViewModel viewModel = null;
        Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C183Q.LIZ("FormatLivePreviewRoomContext", C183P.LIZIZ(fragment, null).LIZ(C2277961DzD.class));
        ViewModel viewModelLJFF = C183P.LJFF("FormatLivePreviewRoomContext");
        if (viewModelLJFF instanceof C2277961DzD) {
            viewModel = viewModelLJFF;
        }
        C2277931DzA c2277931DzA = (C2277931DzA) viewModel;
        this.c = c2277931DzA;
        LJIIZILJ(c2277931DzA);
        LJIILLIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePreviewServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
