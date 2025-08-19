package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS21S0200000_8;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395770FWy extends C0FX0 {
    public final String d;
    public final Function0<Unit> e;
    public final DuxTextView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395770FWy(View itemView, String conversationId, Function0 removeCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(removeCallback, "removeCallback");
        this.d = conversationId;
        this.e = removeCallback;
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vze);
    }

    @Override // X.C0FX0
    public final void h2(IMMember iMMember, boolean z, boolean z2) {
        UrlModel displayAvatar;
        if (z2) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.a);
        c555440Ljf.LIZ("cause_SilentMemberViewHolder");
        String strLJI = null;
        if (iMMember != null) {
            displayAvatar = iMMember.getDisplayAvatar();
        } else {
            displayAvatar = null;
        }
        c555440Ljf.LIZ.setUrlModel(displayAvatar);
        c555440Ljf.LIZ.LJJIIZ = ResourcesCompat.getDrawable(this.itemView.getContext().getResources(), R.drawable.im_ic_img_signin_defaultavatar, null);
        Drawable drawable = ResourcesCompat.getDrawable(this.itemView.getContext().getResources(), R.drawable.im_header_loading, null);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS18S0200000_4(this, iMMember, 199));
        synchronized (C840910Ws2.LIZJ()) {
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS21S0200000_8(this, iMMember, 29));
        DuxTextView duxTextView = this.b;
        if (iMMember != null) {
            strLJI = C579200Mgt.LJI(iMMember, "member.name.default", this.d);
        }
        duxTextView.setText(strLJI);
    }
}
