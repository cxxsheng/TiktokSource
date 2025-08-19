package X;

import Y.ACListenerS50S0100000_13;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559160Lpf extends AbstractC559280Lpr {
    public final ImImageView LIZIZ;
    public final IMDetailFeedContextImpl LIZJ;

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, new ACListenerS50S0100000_13(this, 176));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C559160Lpf(ImImageView mDiggIv, IMDetailFeedContextImpl imContext) {
        super(imContext);
        Intrinsics.checkNotNullParameter(mDiggIv, "mDiggIv");
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZIZ = mDiggIv;
        this.LIZJ = imContext;
    }
}
