package X;

import Y.ACListenerS44S0200000_32;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0rD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583830rD0 extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public InterfaceC1583770rCu b;

    public C1583830rD0(View view) {
        super(view);
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hl2);
    }

    public final void h2(BaseEmoji baseEmoji) {
        if (baseEmoji == null) {
            return;
        }
        if (baseEmoji.getIconId() != 0) {
            this.a.setImageResource(baseEmoji.getIconId());
        } else if (baseEmoji.getDrawable() != null) {
            this.a.setImageDrawable(baseEmoji.getDrawable());
        } else if (!TextUtils.isEmpty(baseEmoji.getLocalFilePath())) {
            HSImageView hSImageView = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(baseEmoji.getLocalFilePath());
            ImageLoader.LJIIJ(hSImageView, StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS44S0200000_32(this, baseEmoji, 14));
        if (baseEmoji.getType() == BaseEmoji.Type.DeleteEmoji) {
            LiveAccessibilityHelper.LIZIZ(this.itemView, C1621630sBy.LJJIII(R.string.__res_0x7f118db0), true);
        } else {
            LiveAccessibilityHelper.LIZ(this.itemView, baseEmoji.getDescription());
        }
    }
}
