package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08QE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08QE extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int f = 0;
    public final View a;
    public final C08QF b;
    public final RemoteImageView c;
    public int d;
    public Emoji e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08QE) {
            return CheckNpe.checkEqual(((C08QE) obj).h2(), h2());
        }
        return false;
    }

    public final Object[] h2() {
        return new Object[]{this.a, this.b};
    }

    public final int hashCode() {
        return Objects.hash(h2());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
    public final String toString() {
        return CheckNpe.toStringFormat("EmojiDetailAdapter$EmojiDetailViewHolder:%s,%s", h2());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08QE(View rootView, C08QF listener) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = rootView;
        this.b = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS42S0100000_4(this, 243));
    }
}
