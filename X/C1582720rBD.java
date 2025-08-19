package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IVideoShareMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.awemeplay.view.LiveVideoCommentSelectAwemePanelView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType;
import com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentPreviewFragment;
import com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582720rBD implements InterfaceC1582650rB6<AbstractC1581920r9v, Object> {
    public final DataCenter LIZ;
    public final Fragment LIZIZ;
    public final InputSectionType LIZJ;
    public AbstractC1582200rAN LIZLLL;
    public LiveVideoCommentSelectAwemePanelView LJ;
    public InterfaceC311700C3p LJFF;
    public final C1584800rEZ LJI;

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
        InterfaceC311700C3p interfaceC311700C3p = this.LJFF;
        if (interfaceC311700C3p != null) {
            ((LiveVideoCommentSelectAwemePanelView) interfaceC311700C3p).f5834t = false;
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        InterfaceC311700C3p interfaceC311700C3p = this.LJFF;
        if (interfaceC311700C3p != null) {
            LiveVideoCommentSelectAwemePanelView liveVideoCommentSelectAwemePanelView = (LiveVideoCommentSelectAwemePanelView) interfaceC311700C3p;
            liveVideoCommentSelectAwemePanelView.f5834t = true;
            Integer num = liveVideoCommentSelectAwemePanelView.u;
            if (num != null) {
                liveVideoCommentSelectAwemePanelView.E1(num.intValue());
            }
        }
        LiveVideoCommentSelectAwemePanelView liveVideoCommentSelectAwemePanelView2 = this.LJ;
        if (liveVideoCommentSelectAwemePanelView2 != null) {
            AbstractC1582200rAN abstractC1582200rAN = this.LIZLLL;
            int iLJJJIL = 0;
            if (abstractC1582200rAN != null && abstractC1582200rAN.LJJJIL() == 0) {
                iLJJJIL = InputPanelSectionContainer.f6609m;
            } else {
                AbstractC1582200rAN abstractC1582200rAN2 = this.LIZLLL;
                if (abstractC1582200rAN2 != null) {
                    iLJJJIL = abstractC1582200rAN2.LJJJIL();
                }
            }
            LayoutParamExtensionsKt.LJIIJ(liveVideoCommentSelectAwemePanelView2, iLJJJIL);
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        InterfaceC311700C3p videoCommentPanel;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        LiveVideoCommentSelectAwemePanelView liveVideoCommentSelectAwemePanelView = null;
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZLLL = panelBridge;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            videoCommentPanel = iInteractService.getVideoCommentPanel(fragmentActivityLJJIJIIJIL, this.LIZIZ, Boolean.TRUE);
        } else {
            videoCommentPanel = null;
        }
        this.LJFF = videoCommentPanel;
        if (videoCommentPanel != null) {
            ((LiveVideoCommentSelectAwemePanelView) videoCommentPanel).setCallback(this.LJI);
        }
        InterfaceC311700C3p interfaceC311700C3p = this.LJFF;
        if (interfaceC311700C3p != null) {
            liveVideoCommentSelectAwemePanelView = (LiveVideoCommentSelectAwemePanelView) interfaceC311700C3p;
        }
        this.LJ = liveVideoCommentSelectAwemePanelView;
        return liveVideoCommentSelectAwemePanelView;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rEZ] */
    public C1582720rBD(DataCenter dataCenter, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = dataCenter;
        this.LIZIZ = fragment;
        this.LIZJ = InputSectionType.VIDEO;
        this.LJI = new C0C4M() { // from class: X.0rEZ
            @Override // X.C0C4M
            public final void LIZ() {
                AbstractC1582200rAN abstractC1582200rAN = this.LIZ.LIZLLL;
                if (abstractC1582200rAN != null) {
                    abstractC1582200rAN.LJJIII();
                }
            }

            @Override // X.C0C4M
            public final void closeDialog() {
                AbstractC1582200rAN abstractC1582200rAN = this.LIZ.LIZLLL;
                if (abstractC1582200rAN != null) {
                    abstractC1582200rAN.LJJIII();
                }
            }

            @Override // X.C0C4M
            public final void LIZIZ() {
                AbstractC1582200rAN abstractC1582200rAN = this.LIZ.LIZLLL;
                if (abstractC1582200rAN != null) {
                    abstractC1582200rAN.LJJZZIII();
                }
                AbstractC1582200rAN abstractC1582200rAN2 = this.LIZ.LIZLLL;
                if (abstractC1582200rAN2 != null) {
                    abstractC1582200rAN2.LJJIII();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0C4M
            public final void LJ() {
                C1582720rBD c1582720rBD = this.LIZ;
                c1582720rBD.getClass();
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 2) {
                    AbstractC1582200rAN abstractC1582200rAN = c1582720rBD.LIZLLL;
                    if (abstractC1582200rAN != null) {
                        InputDialogFragmentSwitchType inputDialogFragmentSwitchType = InputDialogFragmentSwitchType.FADE;
                        C1584820rEb c1584820rEb = VideoCommentSearchFragment.Companion;
                        C1584800rEZ callback = c1582720rBD.LJI;
                        c1584820rEb.getClass();
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        VideoCommentSearchFragment videoCommentSearchFragment = new VideoCommentSearchFragment();
                        videoCommentSearchFragment.bridges = null;
                        videoCommentSearchFragment.inputBridge = abstractC1582200rAN;
                        videoCommentSearchFragment.callback = callback;
                        abstractC1582200rAN.LJJLIIIIJ(inputDialogFragmentSwitchType, videoCommentSearchFragment);
                        return;
                    }
                    return;
                }
                C1584800rEZ c1584800rEZ = c1582720rBD.LJI;
                if (c1584800rEZ == null) {
                    return;
                }
                c1584800rEZ.closeDialog();
            }

            @Override // X.C0C4M
            public final void LIZJ(IVideoShareMessage message) {
                long messageId;
                String realNickName;
                String idString;
                Intrinsics.checkNotNullParameter(message, "message");
                C1576750r1a.LIZIZ(message, this.LIZ.LIZ);
                AbstractC1582200rAN abstractC1582200rAN = this.LIZ.LIZLLL;
                if (abstractC1582200rAN != null) {
                    abstractC1582200rAN.LJJIII();
                }
                if (message.isPin()) {
                    long itemId = message.getItemId();
                    ICommonMessageData baseMessage = message.getBaseMessage();
                    if (baseMessage != null) {
                        messageId = baseMessage.getMessageId();
                    } else {
                        messageId = 0;
                    }
                    IBaseUser userInfo = message.getUserInfo();
                    if (userInfo == null || (realNickName = userInfo.getRealNickName()) == null) {
                        realNickName = "";
                    }
                    IBaseUser userInfo2 = message.getUserInfo();
                    if (userInfo2 == null || (idString = userInfo2.getIdString()) == null) {
                        idString = "";
                    }
                    C1585820rGD c1585820rGD = new C1585820rGD(itemId, messageId, realNickName, idString);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pin video ");
                    sb.append(c1585820rGD.LIZJ);
                    C267290ASu.LIZ(StringBuilderCache.release(sb));
                    C269600Aah.LIZ(new C1585760rG7(c1585820rGD));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0C4M
            public final void LIZLLL(C0C4V videoInfo) {
                Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
                C1582720rBD c1582720rBD = this.LIZ;
                c1582720rBD.getClass();
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 2) {
                    AbstractC1582200rAN abstractC1582200rAN = c1582720rBD.LIZLLL;
                    if (abstractC1582200rAN != null) {
                        InputDialogFragmentSwitchType inputDialogFragmentSwitchType = InputDialogFragmentSwitchType.SLIDE_RIGHT;
                        C1584810rEa c1584810rEa = VideoCommentPreviewFragment.Companion;
                        C1584800rEZ callback = c1582720rBD.LJI;
                        c1584810rEa.getClass();
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        VideoCommentPreviewFragment videoCommentPreviewFragment = new VideoCommentPreviewFragment();
                        videoCommentPreviewFragment.bridges = null;
                        videoCommentPreviewFragment.inputBridge = abstractC1582200rAN;
                        videoCommentPreviewFragment.videoInfo = videoInfo;
                        videoCommentPreviewFragment.callback = callback;
                        videoCommentPreviewFragment.newInputDialog = true;
                        abstractC1582200rAN.LJJLIIIIJ(inputDialogFragmentSwitchType, videoCommentPreviewFragment);
                        return;
                    }
                    return;
                }
                C1584800rEZ c1584800rEZ = c1582720rBD.LJI;
                if (c1584800rEZ == null) {
                    return;
                }
                c1584800rEZ.closeDialog();
            }
        };
    }
}
