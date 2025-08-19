package X;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670050Q9w implements InterfaceC311710C3q {
    public IKtvComponentFeedView LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public IRoom LIZLLL;
    public C0Q80 LJ;
    public InterfaceC904320ZSx LJFF;
    public ParseSeiData LJI;

    public final void LIZLLL() {
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZ;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJJII(LIZJ());
        }
    }

    public final FrameLayout.LayoutParams LIZJ() {
        FrameLayout.LayoutParams ktvComponentLayoutParams;
        InterfaceC904320ZSx interfaceC904320ZSx = this.LJFF;
        if (interfaceC904320ZSx != null) {
            InterfaceC669510Q7u interfaceC669510Q7u = ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).s;
            if (interfaceC669510Q7u == null || (ktvComponentLayoutParams = interfaceC669510Q7u.getKtvComponentLayoutParams()) == null) {
                return new FrameLayout.LayoutParams(-1, -2);
            }
            return ktvComponentLayoutParams;
        }
        return new FrameLayout.LayoutParams(-1, -2);
    }

    public final void LIZIZ() {
        View view;
        IRoom iRoom;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        ParseSeiData parseSeiData;
        View view2;
        View view3;
        C0Q80 c0q80 = this.LJ;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (c0q80.getRoom().getLinkMicScene() == 9 || (iRoom = this.LIZLLL) == null || (linkerDetail = iRoom.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(21L) || ((parseSeiData = this.LJI) != null && parseSeiData.LIZIZ == 9)) {
            Object obj = this.LIZ;
            if ((obj instanceof View) && (view = (View) obj) != null) {
                view.setAlpha(0.0f);
                return;
            }
            return;
        }
        Object obj2 = this.LIZ;
        if ((obj2 instanceof View) && (view3 = (View) obj2) != null) {
            view3.setAlpha(1.0f);
        }
        Object obj3 = this.LIZ;
        if (!(obj3 instanceof View) || (view2 = (View) obj3) == null) {
            return;
        }
        view2.bringToFront();
    }

    public final void LJFF(VideoStateSeiData videoSei) {
        Intrinsics.checkNotNullParameter(videoSei, "videoSei");
        if (this.LIZIZ) {
            C0Q80 c0q80 = this.LJ;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onKtvVideoStateChange.MvKtv.hide KtvComponent.");
            sb.append(this.LIZ);
            c0q80.a8(iHashCode, "MultiLinkKtvComponentFeedViewManager", StringBuilderCache.release(sb), false);
            return;
        }
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZ;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.onKtvVideoStateChange(videoSei);
        }
        LIZIZ();
    }

    public final void LJI(String sei) {
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (this.LIZIZ) {
            C0Q80 c0q80 = this.LJ;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSeiUpdateRaw.MvKtv.hide KtvComponent.");
            sb.append(this.LIZ);
            c0q80.a8(iHashCode, "MultiLinkKtvComponentFeedViewManager", StringBuilderCache.release(sb), false);
            return;
        }
        if (!this.LIZJ && (iRoom = this.LIZLLL) != null) {
            LIZ(iRoom, "sei");
        }
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZ;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJIILJJIL(sei);
        }
        LIZIZ();
    }

    public final void LJII(ParseSeiData seiAppData) {
        View view;
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        C0Q80 c0q80 = this.LJ;
        C0Q80 c0q802 = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSceneByVer seiVersion ");
        sb.append(seiAppData.LIZ);
        c0q80.a8(iHashCode, "MultiLinkKtvComponentFeedViewManager", StringBuilderCache.release(sb), false);
        if (seiAppData.LIZ == 3 && seiAppData.LIZIZ == 9) {
            Object obj = this.LIZ;
            if ((obj instanceof View) && (view = (View) obj) != null) {
                view.setAlpha(0.0f);
            }
            this.LIZIZ = true;
            C0Q80 c0q803 = this.LJ;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q802 = c0q803;
            }
            int iHashCode2 = hashCode();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateSceneByVer.MvKtv.hide KtvComponent.");
            sb2.append(this.LIZ);
            c0q802.a8(iHashCode2, "MultiLinkKtvComponentFeedViewManager", StringBuilderCache.release(sb2), false);
        } else {
            this.LIZIZ = false;
        }
        this.LJI = seiAppData;
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZ;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJJII(LIZJ());
        }
        LIZIZ();
    }

    public final void LJ(IRoom room) {
        boolean z;
        List<Long> playModes;
        Intrinsics.checkNotNullParameter(room, "room");
        C0Q80 c0q80 = null;
        boolean zBooleanValue = ((Boolean) C0Q6W.M1.getValue(null, C0Q6W.LIZ[374])).booleanValue();
        String anchorAbValue = room.getAnchorAbValue("merge_ktv_optimize_enable");
        if (!zBooleanValue && !Intrinsics.areEqual(anchorAbValue, ProfileManager.VERSION) && !Intrinsics.areEqual(anchorAbValue, "2")) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            C0Q80 c0q802 = this.LJ;
            if (c0q802 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q80 = c0q802;
            }
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBind.NoExp.");
            sb.append(this.LIZ);
            c0q80.a8(iHashCode, "MultiLinkKtvComponentFeedViewManager", StringBuilderCache.release(sb), false);
            return;
        }
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZ;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.reset();
        }
        this.LIZLLL = room;
        ILinkerDetail linkerDetail = room.getLinkerDetail();
        if (linkerDetail != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(21L)) {
            LIZ(room, "opt");
            C0Q80 c0q803 = this.LJ;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q80 = c0q803;
            }
            FrameLayout containerView = c0q80.getContainerView();
            if (containerView != null) {
                containerView.setVisibility(0);
            }
        }
    }

    public final void LIZ(IRoom iRoom, String str) {
        Integer numValueOf;
        IKtvComponentFeedView ktvComponentFeedView;
        C0Q80 c0q80 = this.LJ;
        C0Q80 c0q802 = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (c0q80.LJJLIIIJLJLI() == 5) {
            return;
        }
        C0Q80 c0q803 = this.LJ;
        if (c0q803 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q803 = null;
        }
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindKtvComponentFeedView, source: ");
        sb.append(str);
        sb.append(" seiVersion ");
        ParseSeiData parseSeiData = this.LJI;
        if (parseSeiData != null) {
            numValueOf = Integer.valueOf(parseSeiData.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        c0q803.a8(iHashCode, "MultiLinkKtvComponentFeedViewManager", StringBuilderCache.release(sb), false);
        this.LIZJ = true;
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            C0Q80 c0q804 = this.LJ;
            if (c0q804 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q804 = null;
            }
            ktvComponentFeedView = iKtvService.getKtvComponentFeedView(c0q804.getContext(), false);
        } else {
            ktvComponentFeedView = null;
        }
        this.LIZ = ktvComponentFeedView;
        if (ktvComponentFeedView != null) {
            ktvComponentFeedView.updateRoom(iRoom);
        }
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZ;
        if (iKtvComponentFeedView != null) {
            C0Q80 c0q805 = this.LJ;
            if (c0q805 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q802 = c0q805;
            }
            iKtvComponentFeedView.LJJLJ(c0q802.getContainerView(), LIZJ());
        }
    }
}
