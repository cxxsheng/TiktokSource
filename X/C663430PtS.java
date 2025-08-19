package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.ui.SelfDisciplineTimerView;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663430PtS extends AbstractC662910Psc<C664550PvG> {
    public final C664680PvT d;
    public C664550PvG e;
    public HSImageView f;
    public LinkMicQuickInteractView g;
    public SelfDisciplineTimerView h;
    public AnchorPauseTipsView i;
    public ViewGroup j;

    @Override // X.AbstractC662910Psc
    public final int LJ() {
        return R.layout.__res_0x7f0d3e07;
    }

    @Override // X.AbstractC662910Psc
    public final String LJII() {
        return "MultiLinkMicSelfDisciplineLayer";
    }

    public final HSImageView LJIIIIZZ() {
        HSImageView hSImageView = this.f;
        if (hSImageView != null) {
            return hSImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("likeEffect");
        return null;
    }

    public final ViewGroup LJIIJJI() {
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selfDisciplineContainer");
        return null;
    }

    public final boolean LJIIL() {
        String idString;
        IRoom value;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        C664550PvG c664550PvG = this.e;
        String ownerUserIdString = null;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        return Intrinsics.areEqual(idString, ownerUserIdString);
    }

    @Override // X.InterfaceC663840Pu7
    public final void onDetach() {
        SelfDisciplineTimerView selfDisciplineTimerView = null;
        this.e = null;
        UtilityKotlinExtentionsKt.LJIJI(LJIIJJI());
        SelfDisciplineTimerView selfDisciplineTimerView2 = this.h;
        if (selfDisciplineTimerView2 != null) {
            selfDisciplineTimerView = selfDisciplineTimerView2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("timerView");
        }
        selfDisciplineTimerView.LIZJ();
        LJIIIIZZ().setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView] */
    public final void LJIILIIL() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String idString;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        C0CI6 c0ci63;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge3;
        IBaseUser user;
        SelfDisciplineContext.i.getClass();
        SelfDisciplineTimerView selfDisciplineTimerView = null;
        if (C311330C2e.LJI()) {
            LinkMicQuickInteractView linkMicQuickInteractView = this.g;
            if (linkMicQuickInteractView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkInteract");
                linkMicQuickInteractView = null;
            }
            linkMicQuickInteractView.setVisibility(8);
            if (this.c == 0 && !LJIIL()) {
                AnchorPauseTipsView anchorPauseTipsView = this.i;
                if (anchorPauseTipsView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leaveView");
                    anchorPauseTipsView = null;
                }
                if (anchorPauseTipsView.getVisibility() != 0) {
                    C664550PvG c664550PvG = this.e;
                    if (c664550PvG != null && (c0ci63 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge3 = c0ci63.LIZ) != null && (user = iLinkPlayerInfoBridge3.getUser()) != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (!Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI()) || !C311330C2e.LJII()) {
                        UtilityKotlinExtentionsKt.LJIL(LJIIJJI());
                        SelfDisciplineTimerView selfDisciplineTimerView2 = this.h;
                        if (selfDisciplineTimerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("timerView");
                            selfDisciplineTimerView2 = null;
                        }
                        selfDisciplineTimerView2.setVisibility(0);
                        C664550PvG c664550PvG2 = this.e;
                        if (c664550PvG2 != null && (c0ci62 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null) {
                            SelfDisciplineTimerView selfDisciplineTimerView3 = this.h;
                            if (selfDisciplineTimerView3 != null) {
                                selfDisciplineTimerView = selfDisciplineTimerView3;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("timerView");
                            }
                            selfDisciplineTimerView.LIZIZ(iLinkPlayerInfoBridge2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (LJIIJJI().getVisibility() != 0) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(LJIIJJI());
        SelfDisciplineTimerView selfDisciplineTimerView4 = this.h;
        if (selfDisciplineTimerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timerView");
            selfDisciplineTimerView4 = null;
        }
        selfDisciplineTimerView4.LIZJ();
        C664550PvG c664550PvG3 = this.e;
        if (c664550PvG3 == null || (c0ci6 = c664550PvG3.LJIIJ) == null || (iLinkPlayerInfoBridge = c0ci6.LIZ) == null || !iLinkPlayerInfoBridge.isOpenSendGift()) {
            return;
        }
        ?? r0 = this.g;
        if (r0 != 0) {
            selfDisciplineTimerView = r0;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("linkInteract");
        }
        selfDisciplineTimerView.setVisibility(0);
    }

    @Override // X.AbstractC662910Psc, X.InterfaceC663840Pu7
    public final void LIZ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        View viewLJIIJJI = this.d.LJIIJJI(R.id._0_7_res_0x7f0ab177);
        Intrinsics.checkNotNull(viewLJIIJJI, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView");
        LinkMicQuickInteractView linkMicQuickInteractView = (LinkMicQuickInteractView) viewLJIIJJI;
        Intrinsics.checkNotNullParameter(linkMicQuickInteractView, "<set-?>");
        this.g = linkMicQuickInteractView;
        View viewLJIIJJI2 = this.d.LJIIJJI(R.id._0_m_res_0x7f0ab1b2);
        Intrinsics.checkNotNull(viewLJIIJJI2, "null cannot be cast to non-null type com.bytedance.android.livesdk.common.AnchorPauseTipsView");
        AnchorPauseTipsView anchorPauseTipsView = (AnchorPauseTipsView) viewLJIIJJI2;
        Intrinsics.checkNotNullParameter(anchorPauseTipsView, "<set-?>");
        this.i = anchorPauseTipsView;
        View viewLJIIJJI3 = this.d.LJIIJJI(R.id._1ds_res_0x7f0ab258);
        Intrinsics.checkNotNull(viewLJIIJJI3, "null cannot be cast to non-null type com.bytedance.android.live.core.widget.HSImageView");
        HSImageView hSImageView = (HSImageView) viewLJIIJJI3;
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.f = hSImageView;
        View viewLJIIJJI4 = this.d.LJIIJJI(R.id._1dt_res_0x7f0ab259);
        Intrinsics.checkNotNull(viewLJIIJJI4, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.ui.SelfDisciplineTimerView");
        SelfDisciplineTimerView selfDisciplineTimerView = (SelfDisciplineTimerView) viewLJIIJJI4;
        Intrinsics.checkNotNullParameter(selfDisciplineTimerView, "<set-?>");
        this.h = selfDisciplineTimerView;
        View viewLJIIJJI5 = this.d.LJIIJJI(R.id.xq4);
        Intrinsics.checkNotNull(viewLJIIJJI5, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewLJIIJJI5;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.j = viewGroup;
        LJIIIIZZ().setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C663430PtS(C664700PvV basicLayer, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.d = basicLayer;
    }

    @Override // X.InterfaceC663840Pu7
    public final void LIZIZ(Object obj, int i) {
        C664550PvG itemData = (C664550PvG) obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.e = itemData;
        LJIILIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    @Override // X.InterfaceC663840Pu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.Object r9, int r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C663430PtS.LJIIIZ(java.lang.Object, int, android.os.Bundle):void");
    }
}
