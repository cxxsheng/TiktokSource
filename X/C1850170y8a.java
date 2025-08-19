package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePrivacyHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850170y8a extends TopListActiveStatusViewHolder {
    public static final int L = DuxUnitExtensionKt.dp2px(38);

    public final void I2() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        AppCompatTextView appCompatTextView2 = this.k;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setIncludeFontPadding(false);
            appCompatTextView2.setLines(1);
            ViewGroup.LayoutParams layoutParams = appCompatTextView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = L;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView2, layoutParams);
            }
            appCompatTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f1145cd));
            appCompatTextView2.setBackground(ContextCompat.getDrawable(appCompatTextView2.getContext(), R.drawable.im_bg_session_list_stealth_text));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void F2(Integer num) {
        if (UserActiveStatusManager.LJIJJ()) {
            super.F2(num);
        } else {
            I2();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void D2(Integer num) {
        super.D2(num);
        if (UserActiveStatusManager.LJIJJ()) {
            AppCompatTextView appCompatTextView = this.k;
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.g;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.im_ic_user_active_dark);
            }
        } else {
            I2();
        }
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null) {
            j2(recommendFriendsInfo, getAdapterPosition());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void z2(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (UserActiveStatusManager.LJIJJ()) {
            super.z2(v);
            return;
        }
        if (PlatformAbility.LIZIZ.getSettings().LJIIIZ()) {
            C1847980y53 c1847980y53 = UserActivePrivacyHintDialogFragment.Companion;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c1847980y53.getClass();
            C1847980y53.LJ(supportFragmentManager, "avatar", null);
            return;
        }
        C1726060uuP.LIZIZ("aweme://privacy/setting", "top_recommend_online_user");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850170y8a(View rootView, C0B7U callback) {
        super(rootView, callback);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
