package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.LruCache;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImChatRoomInvaildAddLogSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732510v4o implements InterfaceC834150Wh8 {
    public static final /* synthetic */ int LJIIJ = 0;
    public View LIZ;
    public View LIZIZ;
    public ContentViewContainer LIZJ;
    public View.OnLongClickListener LIZLLL;
    public RecyclerViewGradualItemLayout LJ;
    public View LJFF;
    public View LJI;
    public DmtTextView LJII;
    public DmtTextView LJIIIIZZ;
    public boolean LJIIIZ = true;

    @Override // X.InterfaceC834150Wh8
    public final void onAnimEnd() {
        LJFF(true);
    }

    @Override // X.InterfaceC834150Wh8
    public final void onAnimStart() {
        LJFF(false);
    }

    public final void LJFF(boolean z) {
        RecyclerViewGradualItemLayout recyclerViewGradualItemLayout;
        View view = this.LJFF;
        if (view != null) {
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                float roundRadius = 0.0f;
                if (z && (recyclerViewGradualItemLayout = this.LJ) != null) {
                    roundRadius = recyclerViewGradualItemLayout.getRoundRadius();
                }
                gradientDrawable.setCornerRadius(roundRadius);
            }
        }
    }

    public final void LIZJ(View view) {
        Context context;
        if (view != null && (context = view.getContext()) != null) {
            DmtTextView dmtTextView = this.LJIIIIZZ;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(2, 14.0f);
            }
            DmtTextView dmtTextView2 = this.LJIIIIZZ;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060187));
            }
            DmtTextView dmtTextView3 = this.LJII;
            if (dmtTextView3 != null) {
                dmtTextView3.setTypeface(Typeface.defaultFromStyle(0));
            }
            DmtTextView dmtTextView4 = this.LJII;
            if (dmtTextView4 != null) {
                dmtTextView4.setTextSize(2, 17.0f);
            }
            DmtTextView dmtTextView5 = this.LJII;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
            }
        }
    }

    public static boolean LIZIZ(Message msg, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() == 102) {
            LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
            return C0MC4.LIZ(msg, baseContent);
        }
        boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(msg);
        if (!((Boolean) ABImChatRoomInvaildAddLogSetting.LIZ.getValue()).booleanValue() || zLJIIIIZZ) {
            return zLJIIIIZZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme in chatRoom invaild conversationId ");
        sb.append(msg.getConversationId());
        sb.append(" state");
        C1732790v5G.LIZ.getClass();
        sb.append(C1732790v5G.LIZIZ(msg));
        sb.append(" aid");
        sb.append(C1729600v07.LJIIIIZZ(msg));
        sb.append("  localState ");
        sb.append(msg.getLocalExt().get("l:aweme_state"));
        IMLog.i(StringBuilderCache.release(sb));
        return zLJIIIIZZ;
    }

    public static void LIZLLL(C1732510v4o c1732510v4o, View itemView, View.OnLongClickListener longClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c1732510v4o.getClass();
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(longClickListener, "longClickListener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RecyclerViewGradualItemLayout) {
            c1732510v4o.LJ = (RecyclerViewGradualItemLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content_layout);
            c1732510v4o.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            c1732510v4o.LIZLLL = longClickListener;
            View view = null;
            Drawable drawableMutate = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.e33);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            c1732510v4o.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k_p_res_0x7f0a4c9e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                Drawable drawable = ContextCompat.getDrawable(itemView.getContext(), R.drawable.im_bg_msg_aweme_invalid);
                if (drawable != null) {
                    drawableMutate = drawable.mutate();
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackground(drawableMutate);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            }
            c1732510v4o.LJFF = view;
            c1732510v4o.LJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k_r_res_0x7f0a4ca0);
            c1732510v4o.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k_q_res_0x7f0a4c9f);
            c1732510v4o.LIZJ(itemView);
        }
    }

    public static void LJ(C1732510v4o c1732510v4o, View itemView, ContentViewContainer contentV) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c1732510v4o.getClass();
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(contentV, "contentV");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RecyclerViewGradualItemLayout) {
            c1732510v4o.LJ = (RecyclerViewGradualItemLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content_layout);
            c1732510v4o.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            c1732510v4o.LIZJ = contentV;
            View view = null;
            Drawable drawableMutate = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.e33);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            c1732510v4o.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k_p_res_0x7f0a4c9e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                Drawable drawable = ContextCompat.getDrawable(itemView.getContext(), R.drawable.im_bg_msg_aweme_invalid);
                if (drawable != null) {
                    drawableMutate = drawable.mutate();
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackground(drawableMutate);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            }
            c1732510v4o.LJFF = view;
            c1732510v4o.LJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k_r_res_0x7f0a4ca0);
            c1732510v4o.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k_q_res_0x7f0a4c9f);
            c1732510v4o.LIZJ(itemView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.view.View r12, com.bytedance.im.core.model.Message r13, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r14, java.util.List r15) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732510v4o.LIZ(android.view.View, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, java.util.List):boolean");
    }
}
