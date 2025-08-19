package X;

import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareIconFlipExp;
import com.ss.android.ugc.aweme.im.share.api.postscriptpanel.SharePanelType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089840eMF extends QPresenter {
    public final Function1<Boolean, Unit> a;
    public InterfaceC1090110eMg b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        InterfaceC1090110eMg interfaceC1090110eMg = this.b;
        if (interfaceC1090110eMg != null) {
            interfaceC1090110eMg.onDestroy();
        }
    }

    public C1089840eMF(Function1 function1) {
        this.a = function1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String string;
        boolean z;
        Bundle extras;
        View viewFindViewById;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        final SharePanelModel sharePanelModel = (SharePanelModel) qModel;
        if (!(((LinkedHashMap) sharePanelModel.j).get(this) instanceof C1081530e8q)) {
            return;
        }
        Dialog dialog = sharePanelModel.e;
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3874));
        }
        Dialog dialog2 = sharePanelModel.e;
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04pY
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    InterfaceC1090110eMg interfaceC1090110eMg;
                    if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4 || (interfaceC1090110eMg = this.a.b) == null) {
                        return false;
                    }
                    return interfaceC1090110eMg.onBackPressed();
                }
            });
        }
        SharePackage sharePackage = sharePanelModel.LJIIJ().LJFF;
        DialogFragment dialogFragment = null;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("inject_contacts");
        } else {
            string = null;
        }
        C1846420y2X c1846420y2X = new C1846420y2X();
        c1846420y2X.LIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ggv);
        SharePanelType scene = SharePanelType.SHARE_FEED_PANEL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        c1846420y2X.LJIIZILJ = scene;
        AbstractC1069060doj abstractC1069060doj = sharePanelModel.l;
        if (abstractC1069060doj != null) {
            dialogFragment = abstractC1069060doj.LIZLLL;
        }
        c1846420y2X.LIZIZ = dialogFragment;
        c1846420y2X.LIZJ = sharePanelModel.LJIIJ().LJFF;
        c1846420y2X.LJI = sharePanelModel.c;
        c1846420y2X.LJIILLIIL = C20647415k5.LIZIZ.LIZ();
        if (IMShareIconFlipExp.LIZ().LIZ() && string != null) {
            z = true;
        } else {
            z = false;
        }
        c1846420y2X.LJIJ = z;
        c1846420y2X.LJIIIZ = new AbstractC1844090xym() { // from class: X.0eMN
            @Override // X.AbstractC1844090xym
            public final void LIZLLL() {
                Dialog dialog3 = sharePanelModel.e;
                if (dialog3 != null) {
                    dialog3.dismiss();
                }
            }

            @Override // X.AbstractC1844090xym
            public final void LJ(boolean z2) {
                Function1<Boolean, Unit> function1 = this.LIZ.a;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z2));
                }
            }

            @Override // X.AbstractC1844090xym
            public final void LIZJ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
                Dialog dialog3 = sharePanelModel.e;
                if (dialog3 != null) {
                    dialog3.dismiss();
                }
            }
        };
        c1846420y2X.LJIIJ = sharePanelModel.LJIIJ().LJIIIZ;
        c1846420y2X.LJIILJJIL = new InterfaceC1840010xsC() { // from class: X.0dqh
            @Override // X.InterfaceC1840010xsC
            public final void onDialogDismiss() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void onDialogShow() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void LIZJ(Bundle data) {
                Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2;
                Intrinsics.checkNotNullParameter(data, "data");
                if (sharePanelModel.LJIIJ().LJIILL && (function2 = sharePanelModel.LJIIJ().LJIILJJIL) != null) {
                    function2.invoke(LongPressPanelClickEvent.CLICK_IM_SHARE, data);
                }
            }
        };
        c1846420y2X.LJIIJJI = sharePanelModel.LJIIJ().LJIILL;
        c1846420y2X.LJIIL = sharePanelModel.p;
        this.b = IMProxy.get().getShareService().LJII(c1846420y2X.LIZ());
    }
}
