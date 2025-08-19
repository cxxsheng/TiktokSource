package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PSTextMessageViewHolder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.messagemodel.PublicScreenAIAutoReplyViewHolder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588740rKv extends C1588900rLB {
    public final PublicScreenContext k;
    public final InterfaceC1385405Np l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<PublicScreenConfig$ViewBinderType, InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa>> f3468m;
    public final InterfaceC1588860rL7<AbstractC1586930rI0> n;

    public final InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> LLLLLIL(int i) {
        PublicScreenConfig$ViewBinderType.Companion.getClass();
        for (PublicScreenConfig$ViewBinderType publicScreenConfig$ViewBinderType : PublicScreenConfig$ViewBinderType.VALUES) {
            if (publicScreenConfig$ViewBinderType.getViewType() == i) {
                return (InterfaceC1588820rL3) ((LinkedHashMap) this.f3468m).get(publicScreenConfig$ViewBinderType);
            }
        }
        return null;
    }

    @Override // X.C1588900rLB, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!(this.b.get(i) instanceof C1588430rKQ)) {
            return super.getItemViewType(i);
        }
        AbstractC1587520rIx<?> abstractC1587520rIx = this.b.get(i);
        Intrinsics.checkNotNull(abstractC1587520rIx, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.textmessage.model.PublicScreenCompatTextMessage");
        return ((C1588430rKQ) abstractC1587520rIx).LJJIJIIJI.LIZIZ().LIZJ().getViewType();
    }

    @Override // X.C1588900rLB, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1588740rKv(PublicScreenContext publicScreenContext, InterfaceC1385405Np messageView) {
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL7LLJJIII;
        super(messageView);
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(messageView, "messageView");
        this.k = publicScreenContext;
        this.l = messageView;
        this.f3468m = ((C1588710rKs) ((InterfaceC1702506eq) publicScreenContext.k.LIZ(publicScreenContext, PublicScreenContext.x[9])).getValue()).a;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI = publicScreenContext.LLJI();
        if (interfaceC1588880rL9LLJI != null) {
            interfaceC1588860rL7LLJJIII = interfaceC1588880rL9LLJI.LLJJIII();
        } else {
            interfaceC1588860rL7LLJJIII = null;
        }
        this.n = interfaceC1588860rL7LLJJIII;
    }

    @Override // X.C1588900rLB
    /* renamed from: LLLLL */
    public final AbstractC1588890rLA onCreateViewHolder(int i, ViewGroup parent) {
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL7;
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL72;
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            C1589610rMK c1589610rMK = C1589610rMK.LIZ;
            c1589610rMK.LJIIL();
            InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> interfaceC1588820rL3LLLLLIL = LLLLLIL(i);
            if (interfaceC1588820rL3LLLLLIL != null) {
                LayoutInflater mLayoutInflater = this.a;
                Intrinsics.checkNotNullExpressionValue(mLayoutInflater, "mLayoutInflater");
                AbstractC1589150rLa abstractC1589150rLaLIZ = interfaceC1588820rL3LLLLLIL.LIZ(mLayoutInflater, parent, this.l);
                if ((abstractC1589150rLaLIZ instanceof PSTextMessageViewHolder) && (interfaceC1588860rL72 = this.n) != null) {
                    ((PSTextMessageViewHolder) abstractC1589150rLaLIZ).k2(interfaceC1588860rL72);
                }
                if ((abstractC1589150rLaLIZ instanceof PublicScreenAIAutoReplyViewHolder) && (interfaceC1588860rL7 = this.n) != null) {
                    ((PublicScreenAIAutoReplyViewHolder) abstractC1589150rLaLIZ).j2(interfaceC1588860rL7);
                }
                c1589610rMK.LJFF();
                return abstractC1589150rLaLIZ;
            }
            AbstractC1588890rLA abstractC1588890rLAOnCreateViewHolder = super.onCreateViewHolder(i, parent);
            Intrinsics.checkNotNullExpressionValue(abstractC1588890rLAOnCreateViewHolder, "onCreateViewHolder(...)");
            c1589610rMK.LJFF();
            return abstractC1588890rLAOnCreateViewHolder;
        } catch (Throwable th) {
            C1589610rMK.LIZ.LJFF();
            throw th;
        }
    }

    @Override // X.C1588900rLB
    public final void LLLLIL(AbstractC1588890rLA holder, AbstractC1587520rIx<?> abstractC1587520rIx, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Iterator<T> it = this.k.al1().getValue().iterator();
        while (it.hasNext()) {
            ((InterfaceC1588520rKZ) it.next()).LJFF(abstractC1587520rIx);
        }
        if ((holder instanceof AbstractC1589150rLa) && (abstractC1587520rIx instanceof C1588430rKQ)) {
            AbstractC1589150rLa abstractC1589150rLa = (AbstractC1589150rLa) holder;
            if (LLLLLIL(abstractC1589150rLa.getItemViewType()) != null) {
                InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> interfaceC1588820rL3LLLLLIL = LLLLLIL(abstractC1589150rLa.getItemViewType());
                if (interfaceC1588820rL3LLLLLIL != null) {
                    interfaceC1588820rL3LLLLLIL.LIZLLL(abstractC1589150rLa, ((C1588430rKQ) abstractC1587520rIx).LJJIJIIJI, i, this.e.LJIIL);
                    abstractC1589150rLa.a = abstractC1587520rIx;
                    return;
                }
                return;
            }
        }
        super.LLLLIL(holder, abstractC1587520rIx, i);
    }
}
