package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.LiveTypeForMultiLink;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663960PuJ extends C0XF0<C663620Ptl, C663970PuK> {
    public final LiveTypeForMultiLink b;
    public final InterfaceC664060PuT c;

    public C663960PuJ(LiveTypeForMultiLink liveTypeForMultiLink, C664350Puw linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(liveTypeForMultiLink, "liveTypeForMultiLink");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.b = liveTypeForMultiLink;
        this.c = linkSeatAbilityProvider;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C663620Ptl c663620Ptl) {
        C663970PuK holder = (C663970PuK) viewHolder;
        C663620Ptl item = c663620Ptl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.a.LIZIZ(item.LIZ, item);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        C663830Pu6 c663830Pu6LIZLLL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.c.getLinkWindowLayoutConfig();
        if (this.b == LiveTypeForMultiLink.Video) {
            c663830Pu6LIZLLL = C663990PuM.LJII(parent, MicSeatScene.VIDEO_LINK_EQUAL, this.c);
        } else {
            int iLJIJJ = linkWindowLayoutConfig.LJIJJ();
            if (iLJIJJ != 21) {
                if (iLJIJJ != 22) {
                    if (iLJIJJ != 30) {
                        if (C311630C3i.LJ(linkWindowLayoutConfig.LJIJJ())) {
                            c663830Pu6LIZLLL = C663990PuM.LJII(parent, MicSeatScene.VIDEO_LINK_EQUAL, this.c);
                        } else {
                            c663830Pu6LIZLLL = C663990PuM.LIZLLL(parent, MicSeatScene.AUDIO_LINK, linkWindowLayoutConfig, this.c);
                        }
                    } else {
                        c663830Pu6LIZLLL = C663990PuM.LIZLLL(parent, MicSeatScene.AUDIO_LINK_STAGE_ENLARGE, linkWindowLayoutConfig, this.c);
                    }
                } else {
                    c663830Pu6LIZLLL = C663990PuM.LIZLLL(parent, MicSeatScene.AUDIO_LINK_LARGE, linkWindowLayoutConfig, this.c);
                }
            } else {
                c663830Pu6LIZLLL = C663990PuM.LIZLLL(parent, MicSeatScene.AUDIO_LINK, linkWindowLayoutConfig, this.c);
            }
        }
        return new C663970PuK(c663830Pu6LIZLLL);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        C663970PuK holder = (C663970PuK) viewHolder;
        AbstractC664820Pvh item = (AbstractC664820Pvh) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        holder.getClass();
        holder.a.LIZIZ(item.LIZ, item);
    }
}
