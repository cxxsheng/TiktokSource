package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C03, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C03 extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public final TextView b;
    public ITalkRoomDynamicEmojiFlex c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0C03(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hl2);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hl7);
    }
}
