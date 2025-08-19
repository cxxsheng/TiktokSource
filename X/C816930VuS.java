package X;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.MultiAccountNoticeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816930VuS extends RecyclerView.ViewHolder {
    public final Function2<Integer, C806850VeC, Unit> a;
    public final AvatarImageWithVerify b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final View e;
    public final DuxTagNew f;
    public final MultiAccountNoticeView g;
    public final View h;
    public final CheckBox i;
    public final ImageView j;
    public final User k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C806850VeC f2352m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C816930VuS(View itemView, Function2<? super Integer, ? super C806850VeC, Unit> onClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a = onClickListener;
        this.b = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w0m);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_l_res_0x7f0ab7a9);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2fx_res_0x7f0ab8f6);
        this.f = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sb);
        this.g = (MultiAccountNoticeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2px_res_0x7f0aba8d);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.keg);
        CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b8a);
        C0VEN c0ven = C0VEN.LIZIZ;
        Context context = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer num = c0ven.LJIIIIZZ(context).LJ;
        if (num != null) {
            checkBox.setButtonDrawable(num.intValue());
        }
        this.i = checkBox;
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fu__res_0x7f0a2a0b);
        this.k = AccountProxyService.userService().getCurUser();
    }
}
