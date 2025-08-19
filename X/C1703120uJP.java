package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703120uJP extends AbstractC1703110uJO {
    public final Function1<IMMember, Unit> d;
    public final Function1<IMMember, Unit> e;
    public final DuxTextView f;
    public IMMember g;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1703120uJP(ViewGroup parent, Function1<? super IMMember, Unit> onUnSilentMember, Function1<? super IMMember, Unit> onEnterPersonalDetail) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onUnSilentMember, "onUnSilentMember");
        Intrinsics.checkNotNullParameter(onEnterPersonalDetail, "onEnterPersonalDetail");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1917, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.d = onUnSilentMember;
        this.e = onEnterPersonalDetail;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3r2_res_0x7f0ac134);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2711));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS40S0100000_2(this, 2710));
    }

    @Override // X.AbstractC1703110uJO
    public final void h2(IMMember silentMember, long j, boolean z) {
        int i;
        String string;
        Intrinsics.checkNotNullParameter(silentMember, "silentMember");
        this.g = silentMember;
        View view = this.c;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        this.a.getHierarchy().setPlaceholderImage(R.drawable.im_header_loading);
        this.a.getHierarchy().setFailureImage(R.drawable.im_ic_img_signin_defaultavatar);
        C555440Ljf c555440Ljf = new C555440Ljf(this.a);
        c555440Ljf.LIZ("cause_SilentMemberViewHolder");
        c555440Ljf.LIZ.setUrlModel(silentMember.getDisplayAvatar());
        c555440Ljf.LIZ.LJJIIZ = ResourcesCompat.getDrawable(this.itemView.getResources(), R.drawable.im_ic_img_signin_defaultavatar, null);
        Drawable drawable = ResourcesCompat.getDrawable(this.itemView.getResources(), R.drawable.im_header_loading, null);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        this.b.setText(C579200Mgt.LJI(silentMember, "member.name.silent", silentMember.getConversationId()));
        Pair<Long, Long> hourMinuteFromSecond = TimeUtils.getHourMinuteFromSecond(j);
        Long first = hourMinuteFromSecond.getFirst();
        Long second = hourMinuteFromSecond.getSecond();
        DuxTextView duxTextView = this.f;
        if (first.longValue() > 0 && second != null && second.longValue() == 0) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ad3, first);
        } else if (first.longValue() == 0 && second.longValue() > 0) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ad5, second);
        } else if (first.longValue() > 0 && second.longValue() > 0) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ad4, first, second);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ad5, 0);
        }
        duxTextView.setText(string);
        synchronized (C840910Ws2.LIZJ()) {
        }
    }
}
