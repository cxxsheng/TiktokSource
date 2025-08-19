package X;

import Y.ACListenerS21S0200000_8;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396270FYw extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public IMMember b;

    public final void h2(IMMember item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.itemView.setVisibility(0);
        UrlModel displayAvatar = item.getDisplayAvatar();
        if (displayAvatar == null) {
            CrashlyticsWrapper.log("avatarThumb is null");
            this.itemView.setVisibility(8);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv)).setVisibility(0);
            ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv), displayAvatar, "HasReadUserItemViewHolder");
        }
        String strLJI = C579200Mgt.LJI(item, "member.name.interact", this.a);
        if (strLJI == null) {
            strLJI = "";
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name)).setText(strLJI);
        ACListenerS21S0200000_8 aCListenerS21S0200000_8 = new ACListenerS21S0200000_8(item, this, 18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv), aCListenerS21S0200000_8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, aCListenerS21S0200000_8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C396270FYw(View view, String str) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = str;
    }
}
