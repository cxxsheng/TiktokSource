package X;

import android.view.View;
import android.widget.CheckBox;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.profile.ui.MultiAccountNoticeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816940VuT extends RecyclerView.ViewHolder {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2353m = 0;
    public final Function2<Integer, C806850VeC, Unit> a;
    public final View b;
    public final View c;
    public final AvatarImageWithVerify d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final View g;
    public final DuxTagNew h;
    public final MultiAccountNoticeView i;
    public final View j;
    public final CheckBox k;
    public final String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C816940VuT(View itemView, Function2<? super Integer, ? super C806850VeC, Unit> onClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a = onClickListener;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tg8);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tg5);
        this.d = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w0m);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_l_res_0x7f0ab7a9);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2fx_res_0x7f0ab8f6);
        this.h = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sb);
        this.i = (MultiAccountNoticeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2px_res_0x7f0aba8d);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.keg);
        CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b8a);
        C816960VuV c816960VuV = C816960VuV.LIZIZ;
        Intrinsics.checkNotNull(checkBox);
        c816960VuV.LIZJ(checkBox);
        this.k = checkBox;
        this.l = AccountProxyService.userService().getCurUserId();
    }
}
