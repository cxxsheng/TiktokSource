package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664010PuO extends C664000PuN {
    public final InterfaceC663710Ptu f;
    public final InterfaceC664370Puy g;
    public final SeatAnimEngineWrapper h;

    @Override // X.C664000PuN, X.C0XF0
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return LIZLLL(layoutInflater, viewGroup);
    }

    @Override // X.C664000PuN
    /* renamed from: LJIIIIZZ */
    public final C664040PuR LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        C663830Pu6 c663830Pu6LIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.f.getLinkWindowLayoutConfig();
        if (linkWindowLayoutConfig.LJIJJ() != 27 && linkWindowLayoutConfig.LJIJJ() != 26) {
            if (linkWindowLayoutConfig.LJIJJ() == 28) {
                MicSeatScene scene = MicSeatScene.AUDIO_LINK_HAMLET_AVATAR_C_POSITION;
                InterfaceC664370Puy layerGetter = this.g;
                SeatAnimEngineWrapper seatAnimEngineWrapper = this.h;
                InterfaceC664060PuT linkSeatAbilityProvider = this.e;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(layerGetter, "layerGetter");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
                C663230Pt8 c663230Pt8 = new C663230Pt8(layerGetter, seatAnimEngineWrapper, scene, linkSeatAbilityProvider);
                c663830Pu6LIZ = new C663830Pu6(parent);
                c663830Pu6LIZ.LJ(c663230Pt8);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c663830Pu6LIZ.LIZ(context);
            } else if (linkWindowLayoutConfig.LJIIJ() == 5) {
                c663830Pu6LIZ = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK_C_POSITION, this.g, this.h, this.e);
            } else {
                final MicSeatScene scene2 = MicSeatScene.VIDEO_LINK_EQUAL;
                final InterfaceC664370Puy layerGetter2 = this.g;
                final SeatAnimEngineWrapper seatAnimEngineWrapper2 = this.h;
                final InterfaceC664060PuT linkSeatAbilityProvider2 = this.e;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                Intrinsics.checkNotNullParameter(layerGetter2, "layerGetter");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                C663160Pt1 c663160Pt1 = new C663160Pt1(layerGetter2, seatAnimEngineWrapper2, scene2, linkSeatAbilityProvider2) { // from class: X.0Psa
                    @Override // X.C663160Pt1
                    public final boolean LJJI() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(layerGetter2, 12, seatAnimEngineWrapper2, scene2, linkSeatAbilityProvider2);
                        Intrinsics.checkNotNullParameter(layerGetter2, "layerGetter");
                        Intrinsics.checkNotNullParameter(scene2, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                    }
                };
                c663830Pu6LIZ = new C663830Pu6(parent);
                c663830Pu6LIZ.LJ(c663160Pt1);
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c663830Pu6LIZ.LIZ(context2);
            }
        } else {
            c663830Pu6LIZ = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK_C_POSITION_V2, this.g, this.h, this.e);
        }
        return new C664040PuR(c663830Pu6LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664010PuO(InterfaceC663710Ptu layoutConfigCallback, InterfaceC664370Puy layerGetter, SeatAnimEngineWrapper seatAnimEngineWrapper, C664350Puw linkSeatAbilityProvider) {
        super(layoutConfigCallback, layerGetter, seatAnimEngineWrapper, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(layoutConfigCallback, "layoutConfigCallback");
        Intrinsics.checkNotNullParameter(layerGetter, "layerGetter");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.f = layoutConfigCallback;
        this.g = layerGetter;
        this.h = seatAnimEngineWrapper;
    }
}
