package X;

import Y.ACListenerS71S0100000_34;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel;
import com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.MenuBarAuditStatus;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726390uuw extends MenuBaseViewHolder {
    public final InterfaceC1726440uv1 c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final ImageView f;
    public final DmtTextView g;
    public final ImageView h;
    public final View i;
    public final ViewGroup j;

    @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
    public final JsonObject i2() {
        List<Integer> listLIZIZ;
        Integer numValueOf;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("menu_list", GsonUtil.LJIIJJI(this.b));
        C1726410uuy value = ((IMChatMenuViewModel) this.a.getValue()).Zk1().getValue();
        Integer numValueOf2 = null;
        if (value != null) {
            listLIZIZ = value.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        jsonObject.addProperty("ability_list", GsonUtil.LJIIJJI(listLIZIZ));
        C1726380uuv c1726380uuv = this.b;
        if (c1726380uuv != null) {
            numValueOf = Integer.valueOf(c1726380uuv.LJIIIZ);
        } else {
            numValueOf = null;
        }
        jsonObject.addProperty("father_position", String.valueOf(numValueOf));
        C1726380uuv c1726380uuv2 = this.b;
        if (c1726380uuv2 != null) {
            numValueOf2 = Integer.valueOf(c1726380uuv2.LJIIJ);
        }
        jsonObject.addProperty("son_position", String.valueOf(numValueOf2));
        return jsonObject;
    }

    @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
    public final void h2(C1726380uuv c1726380uuv) {
        List<C1726380uuv> listLJ;
        ImageView imageView;
        int i;
        if (c1726380uuv == null) {
            return;
        }
        this.b = c1726380uuv;
        C1726370uuu c1726370uuuLIZ = c1726380uuv.LIZ();
        Integer numLIZ = null;
        if (c1726370uuuLIZ != null) {
            numLIZ = c1726370uuuLIZ.LIZ();
        }
        int status = MenuBarAuditStatus.AUDITING.getStatus();
        if (numLIZ != null && numLIZ.intValue() == status) {
            this.g.setVisibility(0);
            this.g.setText(this.itemView.getResources().getString(R.string.__res_0x7f114385));
            this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
            this.g.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_key_word_reply_list_review_state_bg));
        } else {
            int status2 = MenuBarAuditStatus.EXPIRED.getStatus();
            if (numLIZ != null && numLIZ.intValue() == status2) {
                this.g.setVisibility(0);
                this.g.setText(this.itemView.getResources().getString(R.string.__res_0x7f11444d));
                this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
                this.g.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_key_word_reply_list_review_fail_bg));
            } else {
                int status3 = MenuBarAuditStatus.FAILED.getStatus();
                if (numLIZ != null && numLIZ.intValue() == status3) {
                    this.g.setVisibility(0);
                    this.g.setText(this.itemView.getResources().getString(R.string.__res_0x7f114382));
                    this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
                    this.g.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_key_word_reply_list_review_fail_bg));
                } else {
                    this.g.setVisibility(8);
                }
            }
        }
        DmtTextView dmtTextView = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("功能：");
        sb.append(c1726380uuv.LJFF());
        dmtTextView.setText(StringBuilderCache.release(sb));
        this.d.setFontType("medium");
        Integer num = c1726380uuv.LJIIIIZZ;
        AddType addType = AddType.SHOW_MENU;
        int type = addType.getType();
        if (num != null && num.intValue() == type) {
            DmtTextView dmtTextView2 = this.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("菜单：");
            sb2.append(c1726380uuv.LJI());
            dmtTextView2.setText(StringBuilderCache.release(sb2));
            IMViewExtKt.LIZJ(this.f, (int) UIUtils.dip2Px(this.itemView.getContext(), 16.0f));
        } else {
            DmtTextView dmtTextView3 = this.d;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("子菜单：");
            sb3.append(c1726380uuv.LJI());
            dmtTextView3.setText(StringBuilderCache.release(sb3));
            IMViewExtKt.LIZJ(this.f, (int) UIUtils.dip2Px(this.itemView.getContext(), 48.0f));
        }
        if (c1726380uuv.LJIIL == 1) {
            this.f.setImageAlpha(NitaOptAB.OPEN_ALL);
        } else {
            this.f.setImageAlpha(255);
        }
        if (c1726380uuv.LJIIL != 1 && c1726380uuv.LJIILIIL != 1) {
            this.h.setVisibility(0);
            if (C1865790yXm.LJIILJJIL()) {
                imageView = this.h;
                i = R.drawable.__res_0x7f082882;
            } else {
                imageView = this.h;
                i = R.drawable.__res_0x7f082883;
            }
            imageView.setImageResource(i);
        } else {
            this.h.setVisibility(8);
        }
        C1726380uuv c1726380uuv2 = this.b;
        if (c1726380uuv2 != null) {
            Integer num2 = c1726380uuv2.LJIIIIZZ;
            int type2 = addType.getType();
            if (num2 != null && num2.intValue() == type2) {
                C1726380uuv c1726380uuv3 = this.b;
                if (c1726380uuv3 != null && (listLJ = c1726380uuv3.LJ()) != null && !listLJ.isEmpty()) {
                    this.i.setVisibility(0);
                    IMViewExtKt.LIZJ(this.i, 0);
                    this.j.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_menu_place_holder_top));
                    return;
                } else {
                    this.i.setVisibility(8);
                    this.j.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_bg_operation_place_holder));
                    return;
                }
            }
        }
        C1726380uuv c1726380uuv4 = this.b;
        if (c1726380uuv4 != null && c1726380uuv4.LJIIJ == 4) {
            this.i.setVisibility(8);
            this.j.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_menu_place_holder_bottom));
        } else {
            this.i.setVisibility(0);
            IMViewExtKt.LIZJ(this.i, (int) UIUtils.dip2Px(this.itemView.getContext(), 48.0f));
            this.j.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.color.__res_0x7f06001d));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1726390uuw(View view, InterfaceC1726440uv1 deleteCallback) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(deleteCallback, "deleteCallback");
        this.c = deleteCallback;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fu__res_0x7f0a2a0b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a_d_res_0x7f0a0c4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.giv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lwc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS71S0100000_34(this, 32));
    }
}
