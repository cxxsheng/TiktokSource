package com.bytedance.android.format.live.preview.logic;

import com.bytedance.android.format.live.rips.FormatLiveRoomRootLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLivePreviewRootLogic extends FormatLiveRoomRootLogic {
    @Override // com.bytedance.android.format.live.rips.FormatLiveRoomRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        attach(AFLambdaS408S0000000_49.get$arr$(9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePreviewRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
