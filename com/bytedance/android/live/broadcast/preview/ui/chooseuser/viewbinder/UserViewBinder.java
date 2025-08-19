package com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder;

import X.C0XF0;
import X.C1441220nUz;
import X.C1621630sBy;
import X.C635680Opn;
import Y.ACListenerS3S1300000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class UserViewBinder extends C0XF0<C1441220nUz, UserViewHolder> {
    public Function2<? super C1441220nUz, ? super Boolean, Boolean> b = AFLambdaS443S0000000_30.get$arr$(5);
    public Function1<? super C1441220nUz, Boolean> c = AFLambdaS388S0000000_30.get$arr$(53);
    public Function1<? super C1441220nUz, Boolean> d = AFLambdaS388S0000000_30.get$arr$(52);

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3eda, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new UserViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1441220nUz c1441220nUz) {
        final String nickName;
        final UserViewHolder holder = (UserViewHolder) viewHolder;
        C1441220nUz item = c1441220nUz;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Object value = holder.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setBackgroundColor(-1);
        holder.h2().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08719b));
        if (C635680Opn.LIZ().booleanValue()) {
            if (item.LIZ() != null) {
                Object value2 = holder.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ImageUtil.LJIIL((ImageView) value2, item.LIZ());
            }
            Object value3 = holder.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((TextView) value3).setText(item.LIZJ());
            holder.h2().setEnabled(this.d.invoke(item).booleanValue());
        } else {
            Object value4 = holder.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ImageUtil.LJIIL((ImageView) value4, item.LIZ.getAvatarMedium());
            Object value5 = holder.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((TextView) value5).setText(item.LIZ.getNickName());
        }
        holder.h2().setSelected(this.c.invoke(item).booleanValue());
        if (item.LIZIZ) {
            Object value6 = holder.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            ((View) value6).setBackgroundColor(-460552);
            holder.h2().setSelected(true);
            holder.h2().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d15));
        }
        if (C635680Opn.LIZ().booleanValue()) {
            nickName = item.LIZIZ();
        } else {
            User user = item.LIZ;
            if (user == null || (nickName = user.getNickName()) == null) {
                nickName = "";
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS3S1300000_6(item, holder, this, nickName, 0));
        Object value7 = holder.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        UtilityKotlinExtentionsKt.LJIJI((View) value7);
        LiveAccessibilityHelper.LIZLLL(holder.itemView, new AccessibilityDelegateCompat() { // from class: X.0nUy
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(nickName);
                if (holder.h2().isSelected()) {
                    str = "已选中";
                } else {
                    str = "未选中";
                }
                sb.append(str);
                info.setContentDescription(StringBuilderCache.release(sb));
            }
        });
    }
}
