package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberVideoChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0FZ6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FZ6 extends BaseSelectListAdapter<IMContact> {
    public final int F;
    public final Lazy G;
    public String H;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> I;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.I;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FZ6(int i, LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = i;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupMemberVideoChatViewModel.class);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 9));
        this.H = "";
        this.I = new ALambdaS996S0100000_8(this, 14);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new AbstractC396590Fa2<IMContact>(parent) { // from class: X.0FZe
            public final ViewGroup r;
            public final View s;

            /* renamed from: t, reason: collision with root package name */
            public final DmtTextView f1549t;
            public final ImageView u;
            public final Lazy v;
            public boolean w;

            public final GroupMemberVideoChatViewModel o2() {
                return (GroupMemberVideoChatViewModel) this.v.getValue();
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a12, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                this.r = parent;
                this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
                this.f1549t = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vj3);
                this.u = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
                Object context = parent.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupMemberVideoChatViewModel.class);
                this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8((LifecycleOwner) context, orCreateKotlinClass, orCreateKotlinClass, 12));
                this.w = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:81:0x0231  */
            @Override // X.AbstractC396590Fa2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void h2(int r22, java.lang.Object r23, java.lang.Object r24) throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 895
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C396350FZe.h2(int, java.lang.Object, java.lang.Object):void");
            }
        };
    }
}
