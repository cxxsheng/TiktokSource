package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Puj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664220Puj extends C0XF0<AbstractC664820Pvh, C664230Puk> {
    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, AbstractC664820Pvh abstractC664820Pvh) {
        LJII((C664230Puk) viewHolder, abstractC664820Pvh);
    }

    public static void LJII(C664230Puk holder, AbstractC664820Pvh item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.a.LIZIZ(item.LIZ, item);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final MicSeatScene scene = MicSeatScene.VIDEO_LINK_EQUAL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        AbstractC663290PtE<AbstractC664820Pvh> abstractC663290PtE = new AbstractC663290PtE<AbstractC664820Pvh>(scene) { // from class: X.0Pul
            @Override // X.AbstractC663290PtE
            public final int LJIILIIL() {
                return R.layout.__res_0x7f0d3df8;
            }

            @Override // X.AbstractC663290PtE
            public final String LJIILL() {
                return "MultiLinkDummyLayer";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(scene, null);
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.InterfaceC663840Pu7
            public final void LIZIZ(Object itemData, int i) {
                Intrinsics.checkNotNullParameter(itemData, "itemData");
            }

            @Override // X.InterfaceC663840Pu7
            public final void LJIIIZ(Object itemData, int i, Bundle payload) {
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                Intrinsics.checkNotNullParameter(payload, "payload");
            }
        };
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(abstractC663290PtE);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return new C664230Puk(c663830Pu6);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Bundle bundle;
        C664230Puk holder = (C664230Puk) viewHolder;
        AbstractC664820Pvh item = (AbstractC664820Pvh) obj;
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
                } else {
                    LJII(holder, item);
                }
            }
        }
    }
}
