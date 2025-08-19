package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664500PvB extends AbstractC663910PuE<C664550PvG> {
    public final C664490PvA e;
    public final C664680PvT f;
    public C664550PvG g;
    public RequestSongMicSeatView h;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return 0;
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C664550PvG c664550PvG = this.g;
        if (c664550PvG != null) {
            return c664550PvG.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        RequestSongMicSeatView requestSongMicSeatView = this.h;
        if (requestSongMicSeatView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
            requestSongMicSeatView = null;
        }
        requestSongMicSeatView.LJFF();
        this.f.onDetach();
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) throws Throwable {
        View viewLJIIJJI;
        PositionNameTv positionNameTv;
        View viewLJIIJJI2;
        SeatPosTagLabelTextView seatPosTagLabelTextView;
        View viewLJIIJJI3;
        View viewLJIIJJI4;
        Intrinsics.checkNotNullParameter(context, "context");
        RequestSongMicSeatView requestSongMicSeatView = null;
        boolean z = true;
        this.h = new RequestSongMicSeatView(context, null, true, 6);
        C664490PvA c664490PvA = this.e;
        if (c664490PvA != null) {
            viewLJIIJJI = c664490PvA.LJIIJJI(R.id._1bo_res_0x7f0ab204);
        } else {
            viewLJIIJJI = null;
        }
        if (viewLJIIJJI instanceof PositionNameTv) {
            positionNameTv = (PositionNameTv) viewLJIIJJI;
        } else {
            positionNameTv = null;
        }
        C664490PvA c664490PvA2 = this.e;
        if (c664490PvA2 != null) {
            viewLJIIJJI2 = c664490PvA2.LJIIJJI(R.id._1dq_res_0x7f0ab256);
        } else {
            viewLJIIJJI2 = null;
        }
        if (viewLJIIJJI2 instanceof SeatPosTagLabelTextView) {
            seatPosTagLabelTextView = (SeatPosTagLabelTextView) viewLJIIJJI2;
        } else {
            seatPosTagLabelTextView = null;
        }
        if (positionNameTv == null || seatPosTagLabelTextView == null) {
            C664680PvT c664680PvT = this.f;
            if (c664680PvT != null) {
                viewLJIIJJI3 = c664680PvT.LJIIJJI(R.id._1bo_res_0x7f0ab204);
            } else {
                viewLJIIJJI3 = null;
            }
            if (viewLJIIJJI3 instanceof PositionNameTv) {
                positionNameTv = (PositionNameTv) viewLJIIJJI3;
            } else {
                positionNameTv = null;
            }
            C664680PvT c664680PvT2 = this.f;
            if (c664680PvT2 != null) {
                viewLJIIJJI4 = c664680PvT2.LJIIJJI(R.id._1dq_res_0x7f0ab256);
            } else {
                viewLJIIJJI4 = null;
            }
            if (viewLJIIJJI4 instanceof SeatPosTagLabelTextView) {
                seatPosTagLabelTextView = (SeatPosTagLabelTextView) viewLJIIJJI4;
            } else {
                seatPosTagLabelTextView = null;
            }
        }
        RequestSongMicSeatView requestSongMicSeatView2 = this.h;
        if (requestSongMicSeatView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
            requestSongMicSeatView2 = null;
        }
        MicSeatScene micSeatSceneLJIIZILJ = LJIIZILJ();
        if (LJIIL() <= 0) {
            z = false;
        }
        RequestSongMicSeatView.LJ(requestSongMicSeatView2, context, micSeatSceneLJIIZILJ, positionNameTv, seatPosTagLabelTextView, false, false, false, z, this.f instanceof MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer, LJIILJJIL(), 112);
        RequestSongMicSeatView requestSongMicSeatView3 = this.h;
        if (requestSongMicSeatView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
        } else {
            requestSongMicSeatView = requestSongMicSeatView3;
        }
        LJIJ(requestSongMicSeatView);
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(int i, C664550PvG itemData) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String idString;
        String anchorId;
        C0CIO c0cio;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.g = itemData;
        boolean z = false;
        RequestSongMicSeatView requestSongMicSeatView = null;
        if (itemData.LIZLLL > 0) {
            IBaseUser user = itemData.LJIIJ.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            IRoom iRoom = itemData.LJII;
            if (iRoom != null) {
                anchorId = iRoom.getAnchorId();
            } else {
                anchorId = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(idString, anchorId);
            C664550PvG c664550PvG = this.g;
            if (c664550PvG != null && (c0cio = c664550PvG.LJIIL) != null) {
                RequestSongMicSeatView requestSongMicSeatView2 = this.h;
                if (requestSongMicSeatView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
                } else {
                    requestSongMicSeatView = requestSongMicSeatView2;
                }
                int i2 = c0cio.LIZIZ;
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = itemData.LJIIJ.LIZ;
                C664610PvM c664610PvM = itemData.LJIILIIL;
                if (c664610PvM != null && c664610PvM.LIZ) {
                    z = true;
                }
                requestSongMicSeatView.LJIILJJIL(i2, iLinkPlayerInfoBridge2, zAreEqual, z);
                return;
            }
            return;
        }
        C0CI6 c0ci6 = itemData.LJIIJ;
        if (c0ci6 != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
            RequestSongMicSeatView requestSongMicSeatView3 = this.h;
            if (requestSongMicSeatView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
                requestSongMicSeatView3 = null;
            }
            requestSongMicSeatView3.LIZLLL(i, iLinkPlayerInfoBridge);
        }
        RequestSongMicSeatView requestSongMicSeatView4 = this.h;
        if (requestSongMicSeatView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
        } else {
            requestSongMicSeatView = requestSongMicSeatView4;
        }
        requestSongMicSeatView.LJIIJ();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    @Override // X.InterfaceC663840Pu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.Object r9, int r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664500PvB.LJIIIZ(java.lang.Object, int, android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664500PvB(MicSeatScene scene, C664540PvF c664540PvF, C664690PvU basicLayer, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.e = c664540PvF;
        this.f = basicLayer;
    }
}
