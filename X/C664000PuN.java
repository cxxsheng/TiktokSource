package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C664000PuN extends C0XF0<C664550PvG, C664040PuR> {
    public final InterfaceC663710Ptu b;
    public final InterfaceC664370Puy c;
    public final SeatAnimEngineWrapper d;
    public final InterfaceC664060PuT e;

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C664550PvG c664550PvG) {
        LJII((C664040PuR) viewHolder, c664550PvG);
    }

    public static void LJII(C664040PuR holder, C664550PvG item) {
        int i;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.a.LIZIZ(item.LIZ, item);
        C663830Pu6<C664550PvG> c663830Pu6 = holder.a;
        if (item.LJIIIZ) {
            i = 0;
        } else {
            i = 4;
        }
        c663830Pu6.LJJ(i);
    }

    @Override // X.C0XF0
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public C664040PuR LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        C663830Pu6 c663830Pu6;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.b.getLinkWindowLayoutConfig();
        if (linkWindowLayoutConfig.LJIIJ() == 5) {
            int iLJIJJ = linkWindowLayoutConfig.LJIJJ();
            if (iLJIJJ != 21) {
                if (iLJIJJ != 22) {
                    switch (iLJIJJ) {
                        case 28:
                            c663830Pu6 = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK_HAMLET_AVATAR, this.c, this.d, this.e);
                            break;
                        case 29:
                            c663830Pu6 = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK_HEAD_RADIO, this.c, this.d, this.e);
                            break;
                        case 30:
                            c663830Pu6 = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK_STAGE_ENLARGE, this.c, this.d, this.e);
                            break;
                        default:
                            c663830Pu6 = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK, this.c, this.d, this.e);
                            break;
                    }
                } else {
                    c663830Pu6 = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK_LARGE, this.c, this.d, this.e);
                }
            } else {
                c663830Pu6 = C663990PuM.LIZ(parent, MicSeatScene.AUDIO_LINK, this.c, this.d, this.e);
            }
        } else {
            MicSeatScene scene = MicSeatScene.VIDEO_LINK_EQUAL;
            InterfaceC664370Puy layerGetter = this.c;
            SeatAnimEngineWrapper seatAnimEngineWrapper = this.d;
            InterfaceC664060PuT linkSeatAbilityProvider = this.e;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(layerGetter, "layerGetter");
            Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
            C663160Pt1 c663160Pt1 = new C663160Pt1(layerGetter, 12, seatAnimEngineWrapper, scene, linkSeatAbilityProvider);
            c663830Pu6 = new C663830Pu6(parent);
            c663830Pu6.LJ(c663160Pt1);
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c663830Pu6.LIZ(context);
        }
        return new C664040PuR(c663830Pu6);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Bundle bundle;
        int i;
        C664040PuR holder = (C664040PuR) viewHolder;
        C664550PvG item = (C664550PvG) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LJII(holder, item);
            return;
        }
        for (Object obj2 : payloads) {
            if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class")) {
                    holder.getClass();
                    holder.a.LJIIIZ(item, item.LIZ, bundle);
                    if (bundle.containsKey("payload_key_is_visible")) {
                        C663830Pu6<C664550PvG> c663830Pu6 = holder.a;
                        if (item.LJIIIZ) {
                            i = 0;
                        } else {
                            i = 4;
                        }
                        c663830Pu6.LJJ(i);
                    } else if (bundle.containsKey("payload_key_update_for_show_from")) {
                        holder.a.LIZIZ(item.LIZ, item);
                    }
                } else {
                    LJII(holder, item);
                }
            }
        }
    }

    public C664000PuN(InterfaceC663710Ptu layoutConfigCallback, InterfaceC664370Puy layerGetter, SeatAnimEngineWrapper seatAnimEngineWrapper, C664350Puw linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(layoutConfigCallback, "layoutConfigCallback");
        Intrinsics.checkNotNullParameter(layerGetter, "layerGetter");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.b = layoutConfigCallback;
        this.c = layerGetter;
        this.d = seatAnimEngineWrapper;
        this.e = linkSeatAbilityProvider;
    }
}
