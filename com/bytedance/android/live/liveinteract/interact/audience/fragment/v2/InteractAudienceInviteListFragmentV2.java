package com.bytedance.android.live.liveinteract.interact.audience.fragment.v2;

import X.C0BST;
import X.C0BSZ;
import X.C0BV4;
import X.C0BV6;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C293340BUz;
import X.C294890BaO;
import X.C294900BaP;
import X.C309430Bxq;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.liveinteract.linkpanel.presenter.BaseTalkInviteListPresenter;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractAudienceInviteListFragmentV2 extends BaseTalkInviteListFragmentV2 {
    public static final /* synthetic */ int u = 0;
    public DataCenter s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5882t = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(126));

    @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkInviteListFragmentV2, X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceInviteListFragmentV2";
    }

    @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkInviteListFragmentV2, X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractAudienceInviteListFragmentV2";
    }

    @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkInviteListFragmentV2
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> FV() {
        return (ILinkUserInfoCenter) this.f5882t.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZ = null;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        boolean z;
        super.onResume();
        if (!this.f5881m && !C309430Bxq.LJJJJLI()) {
            return;
        }
        boolean z2 = C0BST.LIZ;
        C0BV4 c0bv4 = (C0BV4) this.e;
        if (!this.f5881m && !C309430Bxq.LJJJJLI()) {
            z = false;
        } else {
            z = true;
        }
        c0bv4.LIZLLL(z);
    }

    @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkInviteListFragmentV2, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final IRoom iRoom = this.l;
        BaseTalkInviteListPresenter baseTalkInviteListPresenter = new BaseTalkInviteListPresenter(iRoom, this) { // from class: X.0BV0
            public final IRoom LIZLLL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iRoom, this);
                Intrinsics.checkNotNullParameter(this, "view");
                this.LIZLLL = iRoom;
            }
        };
        this.e = baseTalkInviteListPresenter;
        baseTalkInviteListPresenter.LIZ = this;
    }

    @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkInviteListFragmentV2, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        InterfaceC1162204Zt<C294900BaP> interfaceC1162204ZtZk1;
        Observable<C294900BaP> observableOnValueChanged;
        Observable<C294900BaP> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (C0Q6W.LJLILLLLZI() && C293340BUz.LIZ(this.s)) {
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a98f));
            }
        } else if (C294890BaO.LJIIIIZZ() && this.f5881m && (textView = this.h) != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118efc));
        }
        C0BV6.e.getClass();
        C0BV6 c0bv6LIZ = C0BSZ.LIZ();
        if (c0bv6LIZ != null && (interfaceC1162204ZtZk1 = c0bv6LIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LIZLLL(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 142), 76));
        }
    }
}
