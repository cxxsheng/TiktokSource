package X;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664210Pui extends C0XF0<C664300Pur, C664180Puf> {
    public final InterfaceC664060PuT b;

    public C664210Pui(C664350Puw linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.b = linkSeatAbilityProvider;
    }

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C664300Pur c664300Pur) {
        LJII((C664180Puf) viewHolder, c664300Pur);
    }

    public static void LJII(C664180Puf holder, C664300Pur itemData) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        holder.getClass();
        holder.a.LIZIZ(itemData.LIZ, itemData);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bd  */
    @Override // X.C0XF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder LIZLLL(android.view.LayoutInflater r8, android.view.ViewGroup r9) {
        /*
            r7 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0PuT r0 = r7.b
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r2 = r0.getLinkWindowLayoutConfig()
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r5 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.VIDEO_LINK
            X.0PuT r4 = r7.b
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "layoutConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "linkSeatAbilityProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r2.LJIJJ()
            r6 = 7
            if (r0 == r6) goto Lbd
            int r1 = r2.LJIJJ()
            r0 = 25
            if (r1 == r0) goto Lbd
            X.0CHe r0 = X.C0C3A.LIZ
            int r0 = r2.LJIILIIL()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r2.LJIJJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C0C3A.LJII(r1, r0)
            if (r0 != 0) goto Lbd
            int r0 = r2.LJIILIIL()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r2.LJIJJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C0C3A.LJFF(r1, r0)
            if (r0 != 0) goto Lbd
            X.0Pva r3 = new X.0Pva
            r3.<init>(r5, r2, r4)
        L65:
            int r0 = r2.LJIJJ()
            if (r0 == r6) goto Lb7
            X.0CHe r0 = X.C0C3A.LIZ
            int r0 = r2.LJIILIIL()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r2.LJIJJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C0C3A.LJII(r1, r0)
            if (r0 != 0) goto Lb7
            X.0PvD r0 = new X.0PvD
            r0.<init>(r5, r3, r4)
        L88:
            X.0Pu6 r2 = new X.0Pu6
            r2.<init>(r9)
            r2.LJ(r3)
            r2.LJ(r0)
            X.0Pum r0 = new X.0Pum
            r0.<init>(r3, r5, r4)
            r2.LJ(r0)
            boolean r0 = X.C0BST.LIZ
            X.0PtS r0 = new X.0PtS
            r0.<init>(r3, r4)
            r2.LJ(r0)
            android.content.Context r1 = r9.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.LIZ(r1)
            X.0Puf r0 = new X.0Puf
            r0.<init>(r2)
            return r0
        Lb7:
            X.0PvC r0 = new X.0PvC
            r0.<init>(r5, r3, r4)
            goto L88
        Lbd:
            X.0PvY r3 = new X.0PvY
            r3.<init>(r5, r2, r4)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664210Pui.LIZLLL(android.view.LayoutInflater, android.view.ViewGroup):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Bundle bundle;
        C664180Puf holder = (C664180Puf) viewHolder;
        C664300Pur item = (C664300Pur) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LJII(holder, item);
            return;
        }
        for (Object obj2 : payloads) {
            if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class") && !bundle.containsKey("payload_key_update_for_show_from")) {
                    holder.getClass();
                    holder.a.LJIIIZ(item, item.LIZ, bundle);
                } else {
                    LJII(holder, item);
                }
            }
        }
    }
}
