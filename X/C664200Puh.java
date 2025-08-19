package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkDynamicFloatEmptyMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkDynamicFloatEmptyMicSeatBasicLayerOld;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Puh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664200Puh extends C0XF0<C666050Pxg, C664190Pug> {
    public final InterfaceC664060PuT b;

    public C664200Puh(C664350Puw linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.b = linkSeatAbilityProvider;
    }

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C666050Pxg c666050Pxg) {
        LJII((C664190Pug) viewHolder, c666050Pxg);
    }

    public static void LJII(C664190Pug holder, C666050Pxg item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.a.LIZIZ(item.LIZ, item);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        InterfaceC663840Pu7 multiLinkDynamicFloatEmptyMicSeatBasicLayer;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        MicSeatScene scene = MicSeatScene.VIDEO_LINK_EQUAL;
        int iLJIJJ = this.b.getLinkWindowLayoutConfig().LJIJJ();
        InterfaceC664060PuT linkSeatAbilityProvider = this.b;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        if (C0Q6W.LJJLIIIJLJLI() != 0 && C0Q6W.LJJLIIIJLJLI() != 2) {
            multiLinkDynamicFloatEmptyMicSeatBasicLayer = new MultiLinkDynamicFloatEmptyMicSeatBasicLayerOld(scene, linkSeatAbilityProvider);
        } else {
            multiLinkDynamicFloatEmptyMicSeatBasicLayer = new MultiLinkDynamicFloatEmptyMicSeatBasicLayer(scene, iLJIJJ, linkSeatAbilityProvider);
        }
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(multiLinkDynamicFloatEmptyMicSeatBasicLayer);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return new C664190Pug(c663830Pu6);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Bundle bundle;
        C664190Pug holder = (C664190Pug) viewHolder;
        C666050Pxg item = (C666050Pxg) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LJII(holder, item);
            return;
        }
        for (Object obj2 : payloads) {
            if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                if (bundle.size() != 0 && !bundle.containsKey("payload_key_update_for_show_from")) {
                    holder.getClass();
                    holder.a.LJIIIZ(item, item.LIZ, bundle);
                } else {
                    LJII(holder, item);
                }
            }
        }
    }
}
