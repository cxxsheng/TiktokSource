package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21619519cU extends C21620219cb {
    public final CoCreateActionPresenter a;

    @Override // X.C21620219cb
    public final void h2(C21618719cM data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d1f);
            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060291));
            if (this.a.LIZ()) {
                Drawable drawableLIZ = C831790WdK.LIZ(this.itemView.getContext(), R.drawable.__res_0x7f081376, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060291));
                drawableLIZ.setBounds(0, 0, drawableLIZ.getMinimumWidth(), drawableLIZ.getMinimumHeight());
                appCompatTextView.setCompoundDrawables(null, null, drawableLIZ, null);
            } else {
                appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d1g).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060080));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21619519cU(LayoutInflater inflater, ViewGroup parent, CoCreateActionPresenter presenter) {
        String nickname;
        super(R.layout.__res_0x7f0d081a, inflater, parent);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d1f);
        if (presenter.LIZ()) {
            duxTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f081376, 0);
            duxTextView.setText(R.string.__res_0x7f111a0b);
            Intrinsics.checkNotNull(duxTextView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 505));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        User author = presenter.LIZIZ.getAuthor();
        sb.append((author == null || (nickname = author.getNickname()) == null) ? "" : nickname);
        sb.append(" 邀请你成为共创者");
        duxTextView.setText(StringBuilderCache.release(sb));
        duxTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, null);
    }
}
