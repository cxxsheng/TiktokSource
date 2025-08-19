package X;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.SpamMsgTextConfig;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mdq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577310Mdq extends ExViewStub {
    public ImageView a;
    public TextView b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1677;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C577310Mdq(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    public final void LIZLLL(View.OnClickListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        ImageView imageView = this.a;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, l);
        }
        TextView textView = this.b;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, l);
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.m_g);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._2pp_res_0x7f0aba85);
    }

    public final void LIZJ(Message msg, C1702080uHj c1702080uHj) {
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c1702080uHj != null && c1702080uHj.LJJLIIIIJ) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(c1702080uHj.LJII);
                return;
            }
            return;
        }
        String str = msg.getExt().get("a:spam_msg");
        if (!SpamMsgTextConfig.LIZ().isEmpty()) {
            C2065207wF c2065207wF = (C2065207wF) SpamMsgTextConfig.LIZ().get(str);
            String strLIZ3 = null;
            if (c2065207wF != null) {
                strLIZ = c2065207wF.LIZ();
            } else {
                strLIZ = null;
            }
            if (C1748690vUu.LIZ(strLIZ)) {
                TextView textView2 = this.b;
                if (textView2 != null) {
                    if (c2065207wF != null) {
                        strLIZ2 = c2065207wF.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    textView2.setText(strLIZ2);
                }
                if (c1702080uHj != null) {
                    if (c2065207wF != null) {
                        strLIZ3 = c2065207wF.LIZ();
                    }
                    c1702080uHj.LJII = strLIZ3;
                }
            }
        }
    }
}
