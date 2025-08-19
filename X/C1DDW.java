package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDW, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DDW extends RecyclerView.ViewHolder {
    public final C5664022p a;
    public final Function1<EffectGame, Unit> b;
    public final Function1<EffectGame, Unit> c;
    public final int d;
    public final int e;
    public RemoteImageView f;
    public DuxTextView g;
    public DuxTextView h;
    public GroupedAvatars i;
    public View j;
    public View k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final C1DDX f4688m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1DDW(C5664022p c5664022p, View itemView, Function1<? super EffectGame, Unit> onItemClick, Function1<? super EffectGame, Unit> onItemShow) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onItemShow, "onItemShow");
        this.a = c5664022p;
        this.b = onItemClick;
        this.c = onItemShow;
        AhaUtil.Companion.getClass();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.d = (C553640Lgl.LIZIZ(context) - C1865690yXc.LIZ(6.0f)) / 2;
        this.e = C1865690yXc.LIZ(284.0f);
        this.f4688m = ImSocialEffectSetting.LIZ();
        View view = this.itemView;
        this.f = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lc_);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lc__res_0x7f0a4d53);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lc__res_0x7f0a4d55);
        this.i = (GroupedAvatars) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lc__res_0x7f0a4d56);
        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lc8);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lc7);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lc9);
    }
}
