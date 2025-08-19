package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.closefriends.BaseCloseFriendsViewHolder;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19383010ld extends BaseCloseFriendsViewHolder {
    public final C19383310lg e;
    public final boolean f;
    public final View g;
    public final View h;
    public final AvatarImageWithVerify i;
    public final DmtTextView j;
    public final DuxCheckBox k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final RelationUserNameBlock f3949m;
    public InterfaceC1082820eAv n;
    public final ImageView o;
    public FriendList p;

    /* JADX WARN: Removed duplicated region for block: B:103:0x0202  */
    @Override // com.ss.android.ugc.aweme.closefriends.BaseCloseFriendsViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(java.lang.Object r18, X.C19383910lm r19) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19383010ld.h2(java.lang.Object, X.10lm):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19383010ld(InterfaceC19383210lf interfaceC19383210lf, LifecycleOwner lifecycleOwner, ViewGroup parent, C19383310lg displayConfig, boolean z) {
        super(interfaceC19383210lf, lifecycleOwner, parent, R.layout.__res_0x7f0d12e6);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(displayConfig, "displayConfig");
        this.e = displayConfig;
        this.f = z;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.divider);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = avatarImageWithVerify;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.j = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dig);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DuxCheckBox duxCheckBox = (DuxCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.k = duxCheckBox;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_hint);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4l4_res_0x7f0ac68f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0873b0);
        duxCheckBox.setAlwaysLight(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ivz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, MomentService.INSTANCE.LJJJJLL().LIZ(38));
        }
        avatarImageWithVerify.LJ();
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = lifecycleOwner;
        c19439810un.LIZ = false;
        this.f3949m = new RelationUserNameBlock(dmtTextView, null, new C19439710um(c19439810un));
    }
}
