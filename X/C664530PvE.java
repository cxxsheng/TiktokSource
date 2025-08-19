package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664530PvE extends AbstractC663910PuE<C664550PvG> {
    public final C664580PvJ e;
    public final C664680PvT f;
    public C664550PvG g;
    public RequestSongMicSeatView h;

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
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) throws Throwable {
        PositionNameTv positionNameTv;
        View viewLJIIJJI;
        SeatPosTagLabelTextView seatPosTagLabelTextView;
        View viewLJIIJJI2;
        View viewLJIIJJI3;
        Intrinsics.checkNotNullParameter(context, "context");
        RequestSongMicSeatView requestSongMicSeatView = null;
        boolean z = true;
        this.h = new RequestSongMicSeatView(context, null, true, 6);
        View viewLJIIJJI4 = this.e.LJIIJJI(R.id._1bo_res_0x7f0ab204);
        if (viewLJIIJJI4 instanceof PositionNameTv) {
            positionNameTv = (PositionNameTv) viewLJIIJJI4;
        } else {
            positionNameTv = null;
        }
        C664580PvJ c664580PvJ = this.e;
        if (c664580PvJ != null) {
            viewLJIIJJI = c664580PvJ.LJIIJJI(R.id._1dq_res_0x7f0ab256);
        } else {
            viewLJIIJJI = null;
        }
        if (viewLJIIJJI instanceof SeatPosTagLabelTextView) {
            seatPosTagLabelTextView = (SeatPosTagLabelTextView) viewLJIIJJI;
        } else {
            seatPosTagLabelTextView = null;
        }
        if (positionNameTv == null || seatPosTagLabelTextView == null) {
            C664680PvT c664680PvT = this.f;
            if (c664680PvT != null) {
                viewLJIIJJI2 = c664680PvT.LJIIJJI(R.id._1bo_res_0x7f0ab204);
            } else {
                viewLJIIJJI2 = null;
            }
            if (viewLJIIJJI2 instanceof PositionNameTv) {
                positionNameTv = (PositionNameTv) viewLJIIJJI2;
            } else {
                positionNameTv = null;
            }
            C664680PvT c664680PvT2 = this.f;
            if (c664680PvT2 != null) {
                viewLJIIJJI3 = c664680PvT2.LJIIJJI(R.id._1dq_res_0x7f0ab256);
            } else {
                viewLJIIJJI3 = null;
            }
            if (viewLJIIJJI3 instanceof SeatPosTagLabelTextView) {
                seatPosTagLabelTextView = (SeatPosTagLabelTextView) viewLJIIJJI3;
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
        RequestSongMicSeatView.LJ(requestSongMicSeatView2, context, micSeatSceneLJIIZILJ, positionNameTv, seatPosTagLabelTextView, false, false, false, z, false, LJIILJJIL(), 368);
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
        int i2;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String idString;
        String anchorId;
        C0CIO c0cio;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.g = itemData;
        InteractiveSongContext.x.getClass();
        if (!C0CID.LJFF()) {
            return;
        }
        C664550PvG c664550PvG = this.g;
        boolean z = false;
        if (c664550PvG != null) {
            i2 = c664550PvG.LIZLLL;
        } else {
            i2 = 0;
        }
        RequestSongMicSeatView requestSongMicSeatView = null;
        if (i2 > 0) {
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
            C664550PvG c664550PvG2 = this.g;
            if (c664550PvG2 != null && (c0cio = c664550PvG2.LJIIL) != null) {
                RequestSongMicSeatView requestSongMicSeatView2 = this.h;
                if (requestSongMicSeatView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
                } else {
                    requestSongMicSeatView = requestSongMicSeatView2;
                }
                int i3 = c0cio.LIZIZ;
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = itemData.LJIIJ.LIZ;
                C664610PvM c664610PvM = itemData.LJIILIIL;
                if (c664610PvM != null && c664610PvM.LIZ) {
                    z = true;
                }
                requestSongMicSeatView.LJIILJJIL(i3, iLinkPlayerInfoBridge2, zAreEqual, z);
                return;
            }
            return;
        }
        RequestSongMicSeatView requestSongMicSeatView3 = this.h;
        if (requestSongMicSeatView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
            requestSongMicSeatView3 = null;
        }
        requestSongMicSeatView3.LJIIJ();
        C664550PvG c664550PvG3 = this.g;
        if (c664550PvG3 == null || (c0ci6 = c664550PvG3.LJIIJ) == null || (iLinkPlayerInfoBridge = c0ci6.LIZ) == null) {
            return;
        }
        RequestSongMicSeatView requestSongMicSeatView4 = this.h;
        if (requestSongMicSeatView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRequestSongMicSeatView");
        } else {
            requestSongMicSeatView = requestSongMicSeatView4;
        }
        requestSongMicSeatView.LIZLLL(i, iLinkPlayerInfoBridge);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    @Override // X.InterfaceC663840Pu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.Object r9, int r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664530PvE.LJIIIZ(java.lang.Object, int, android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664530PvE(MicSeatScene scene, C664580PvJ statusLayer, C664700PvV basicLayer, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(statusLayer, "statusLayer");
        Intrinsics.checkNotNullParameter(basicLayer, "basicLayer");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.e = statusLayer;
        this.f = basicLayer;
    }
}
