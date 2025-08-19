package X;

import Y.ACListenerS18S0200000_4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09C9, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09C9 extends C09CB {
    public final InterfaceC2149408Nl d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2688;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C984420bcD;
    }

    public C09C9(C983890bbM c983890bbM) {
        this.d = c983890bbM;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewAttachedToWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(c2Model, holder);
        InterfaceC2149408Nl interfaceC2149408Nl = this.d;
        if (interfaceC2149408Nl != null) {
            interfaceC2149408Nl.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        C984420bcD c984420bcD;
        C962920b3X c962920b3X;
        AbstractC1467605i3 abstractC1467605i3;
        if ((c2Model instanceof C984420bcD) && (c984420bcD = (C984420bcD) c2Model) != null && (c962920b3X = c984420bcD.a) != null && c2ItemViewHolder != null && (abstractC1467605i3 = (AbstractC1467605i3) c2ItemViewHolder.getView(R.id.e1c)) != null) {
            abstractC1467605i3.LIZIZ(c962920b3X.LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC1467605i3, new ACListenerS18S0200000_4(this, c962920b3X, 355));
        }
    }
}
