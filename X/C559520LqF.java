package X;

import Y.ACListenerS14S0300000_13;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559520LqF implements InterfaceC559400Lq3 {
    public final View LIZ;
    public final IMDetailFeedContextImpl LIZIZ;

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        IMDetailFeedContextImpl iMDetailFeedContextImpl = this.LIZIZ;
        Message messageLJIIL = iMDetailFeedContextImpl.LJIIL();
        BaseContent baseContent = null;
        Object obj = null;
        if (messageLJIIL != null) {
            Object contentObj = messageLJIIL.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJIIL, true);
            }
            if (contentObj instanceof BaseContent) {
                obj = contentObj;
            }
            baseContent = (BaseContent) obj;
        }
        Pair<String, Integer> pairLIZJ = C0MZW.LIZJ(baseContent);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x76);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kzl);
        if (textView != null) {
            textView.setText(pairLIZJ.getFirst());
        }
        C1362860lSb.LIZJ(view);
        view.setBackgroundResource(R.drawable.im_bg_ffffff_49dp);
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060ea7));
        }
        if (imageView != null) {
            imageView.setImageResource(pairLIZJ.getSecond().intValue());
        }
        if (messageLJIIL != null) {
            C562450Luy.LIZJ(messageLJIIL, this.LIZIZ.LJFF(), baseContent);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS14S0300000_13(messageLJIIL, iMDetailFeedContextImpl, this, 10));
    }

    public C559520LqF(View view, IMDetailFeedContextImpl imContext) {
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZ = view;
        this.LIZIZ = imContext;
    }
}
