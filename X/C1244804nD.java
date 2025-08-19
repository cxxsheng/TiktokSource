package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1244804nD extends RecyclerView.ViewHolder {
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> a;
    public final HSImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1244804nD(ViewGroup parent, Function3<? super Integer, ? super Integer, ? super View, Unit> function3) {
        HSImageView hSImageView;
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d414c, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = function3;
        View view = this.itemView;
        if (view instanceof HSImageView) {
            hSImageView = (HSImageView) view;
        } else {
            hSImageView = null;
        }
        this.b = hSImageView;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS40S0100000_2(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        }
    }
}
