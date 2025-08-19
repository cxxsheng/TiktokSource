package X;

import Y.ACListenerS25S0200000_12;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732800v5H extends ExViewStub {
    public static WeakHashMap<SessionInfo, Set<String>> h;
    public SimpleDraweeView a;
    public TextView b;
    public TextView c;
    public SessionInfo d;
    public Message e;
    public ShareAwemeContent f;
    public Set<String> g;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d19d0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1732800v5H(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        parentView.setBackgroundResource(R.drawable.im_selector_bg_msg_share_video_bottom_tag_opt);
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.zyg);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.zzq);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.title);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.c1c);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f114a90);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(parentView, new ACListenerS25S0200000_12(this, parentView, 36));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.im.core.model.Message r7, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r8, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r9) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732800v5H.LIZJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }
}
