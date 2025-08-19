package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0Fc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397870Fc6 extends AbstractC396590Fa2<IMContact> {
    public final boolean A;
    public final boolean B;
    public final ViewGroup r;
    public final EnterRelationParams s;

    /* renamed from: t, reason: collision with root package name */
    public final String f1557t;
    public final View u;
    public final ImageView v;
    public final DmtTextView w;
    public final ConstraintLayout x;
    public final Lazy y;
    public boolean z;

    public final CallingInviteFriendViewModelV2 p2() {
        return (CallingInviteFriendViewModelV2) this.y.getValue();
    }

    public final String o2(IMContact iMContact) {
        IMUser iMUser;
        if (iMContact instanceof IMMember) {
            return ((IMMember) iMContact).getInitialLetter();
        }
        if (!(iMContact instanceof IMUser) || (iMUser = (IMUser) iMContact) == null) {
            return null;
        }
        return iMUser.getInitialLetter();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C397870Fc6(ViewGroup parent, EnterRelationParams enterRelationParams) throws Throwable {
        int i;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (enterRelationParams != null && enterRelationParams.d == 36) {
            i = R.layout.__res_0x7f0d1a14;
        } else {
            i = R.layout.__res_0x7f0d1a13;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = parent;
        this.s = enterRelationParams;
        this.f1557t = "xrtc_CallingInviteFriendViewHolder";
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vj3);
        this.v = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
        this.w = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cvd);
        this.x = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dqo);
        Object context = parent.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CallingInviteFriendViewModelV2.class);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(lifecycleOwner, orCreateKotlinClass, orCreateKotlinClass, 15));
        this.z = true;
        if (enterRelationParams != null && (bundle = enterRelationParams.H0) != null) {
            this.A = bundle.getBoolean("flower");
            this.B = bundle.getBoolean("showInviteOutside");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04a8  */
    /* JADX WARN: Type inference failed for: r0v195, types: [T, kotlin.Unit] */
    @Override // X.AbstractC396590Fa2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r16, java.lang.Object r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C397870Fc6.h2(int, java.lang.Object, java.lang.Object):void");
    }
}
