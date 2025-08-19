package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.matesimplelist.ui.holder.MateSimpleListItemView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19375110kM extends EzLayoutViewHolder<C375070EgQ> {
    public boolean b;
    public MateSimpleListItemView c;

    public C19375110kM() {
        super(R.layout.__res_0x7f0d1341);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onCreate() {
        super.onCreate();
        if (this.b) {
            return;
        }
        this.b = true;
        LifecycleOwner parent = getParent();
        if (parent != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C19375010kL c19375010kL = new C19375010kL(parent, new C19368510jI(context, parent));
            MateSimpleListItemView mateSimpleListItemView = this.c;
            if (mateSimpleListItemView != null) {
                mateSimpleListItemView.LIZ(c19375010kL);
            }
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        this.c = (MateSimpleListItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qly);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        C375070EgQ item = (C375070EgQ) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        MateSimpleListItemView mateSimpleListItemView = this.c;
        if (mateSimpleListItemView != null) {
            mateSimpleListItemView.d = item;
            User user = item.LIZ;
            if (user != null) {
                InterfaceC19374710kI<InterfaceC19373110k2, C19373010k1, InterfaceC19372810jz> interfaceC19374710kI = mateSimpleListItemView.a;
                if (interfaceC19374710kI != null) {
                    interfaceC19374710kI.LIZIZ(new C1918960zvX(user));
                }
                User user2 = item.LIZ;
                RelationUserNameBlock relationUserNameBlock = mateSimpleListItemView.c;
                if (relationUserNameBlock != null) {
                    relationUserNameBlock.LIZ(user2);
                }
            }
        }
    }
}
