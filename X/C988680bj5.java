package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;
import org.json.JSONObject;

/* renamed from: X.0bj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988680bj5 implements InterfaceC1000770c2a {
    public final /* synthetic */ NearbyC2Diamond LIZ;
    public final /* synthetic */ C984020bbZ LIZIZ;

    @Override // X.InterfaceC1000770c2a
    public final void onClick() {
        final String str;
        SharkContainerView sharkContainerView;
        C984020bbZ c984020bbZ = this.LIZIZ;
        C994410bsK c994410bsK = c984020bbZ.LIZJ;
        if (c994410bsK != null && (str = c994410bsK.LJIIIZ) != null && (sharkContainerView = this.LIZ.T) != null) {
            sharkContainerView.LJFF(c984020bbZ.LIZ, new InterfaceC978770bT6(str) { // from class: X.01eX
                public final JSONObject LIZ;

                @Override // X.InterfaceC978770bT6
                public final String getName() {
                    return "onClickPopView";
                }

                @Override // X.InterfaceC978770bT6
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject;
                    try {
                        jSONObject = new JSONObject(str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.c2.NearbyC2Diamond$getDiamondBubbleObserver$bubbleShowListener$1$onClick$1$1", "<i", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    @Override // X.InterfaceC1000770c2a
    public final void onDismiss() {
        C979490bUG.LIZ(new C978570bSm("bubble", "order_bubble", false), this.LIZ.a.getPageType());
    }

    @Override // X.InterfaceC1000770c2a
    public final void onFail() {
        C979490bUG.LIZ(new C978570bSm("bubble", "order_bubble", false), this.LIZ.a.getPageType());
    }

    @Override // X.InterfaceC1000770c2a
    public final void onShow() {
        MutableLiveData<C984020bbZ> mutableLiveData;
        NearbyDiamondVM nearbyDiamondVM = this.LIZ.N;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.o) != null) {
            mutableLiveData.setValue(this.LIZIZ);
        }
        C979490bUG.LIZ(new C978570bSm("bubble", "order_bubble", true), this.LIZ.a.getPageType());
    }

    public C988680bj5(NearbyC2Diamond nearbyC2Diamond, C984020bbZ c984020bbZ) {
        this.LIZ = nearbyC2Diamond;
        this.LIZIZ = c984020bbZ;
    }
}
