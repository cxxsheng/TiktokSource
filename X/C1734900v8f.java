package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734900v8f extends RecyclerView.ViewHolder {
    public final EmojiChooseParams a;
    public final RemoteImageView b;
    public final DmtTextView c;
    public IEmojiType d;
    public BaseEmoji e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1734900v8f(View itemView, EmojiChooseParams params) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hl3);
        this.b = remoteImageView;
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.f = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070581);
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
            remoteImageView.setDrawingCacheEnabled(true);
        }
    }
}
