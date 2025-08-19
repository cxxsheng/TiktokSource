package X;

import Y.ACListenerS0S1300000_2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ke9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331580ke9 extends C1331510ke2 implements InterfaceC498110JYo {
    public final View y;

    public C1331580ke9(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(view, str, interfaceC1477705jg);
        this.y = view;
    }

    @Override // X.InterfaceC498110JYo
    public final void LLLZL(String userName, Aweme aweme, int i) {
        View view;
        TextView textView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(userName, "userName");
        r2(i, aweme, true);
        if (!C1020003s3.LIZIZ(userName) && (view = this.y) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qqp)) != null) {
            textView.setVisibility(0);
            textView.setText(userName);
        }
    }

    @Override // X.InterfaceC498110JYo
    public final void LLLLLLLLL(Context context, String aid, User fromUser, Function0<Unit> mobEvent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(mobEvent, "mobEvent");
        View view = this.y;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS0S1300000_2(context, aid, fromUser, mobEvent, 11));
        }
    }
}
