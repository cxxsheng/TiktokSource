package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel;
import com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726430uv0 extends RecyclerView.Adapter<MenuBaseViewHolder> implements InterfaceC1726530uvA {
    public final InterfaceC1726440uv1 a;
    public final IMChatMenuViewModel b;
    public final List<C1726380uuv> c;
    public final List<C1726380uuv> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Integer num = ((C1726380uuv) ((ArrayList) this.c).get(i)).LJIIIIZZ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1726530uvA
    public final void LJJIJIIJI(int i, int i2) {
        notifyItemMoved(i, i2);
    }

    public C1726430uv0(C1726490uv6 deleteCallback, IMChatMenuViewModel iMChatMenuViewModel) {
        Intrinsics.checkNotNullParameter(deleteCallback, "deleteCallback");
        this.a = deleteCallback;
        this.b = iMChatMenuViewModel;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MenuBaseViewHolder holder = (MenuBaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((C1726380uuv) ((ArrayList) this.c).get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != AddType.SHOW_MENU.getType() && i != AddType.SHOW_SUB_MENU.getType()) {
            if (i != AddType.MENU.getType() && i != AddType.SUB_MENU.getType()) {
                if (i == AddType.SWAP.getType()) {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a03, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new MenuBaseViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0uuz
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                        }
                    };
                }
                return new MenuBaseViewHolder(parent) { // from class: X.0uux
                    public final ImageView c;
                    public final DmtTextView d;

                    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
                    @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void j2() {
                        /*
                            r3 = this;
                            X.0uuv r0 = r3.b
                            if (r0 == 0) goto L2b
                            java.lang.Integer r2 = r0.LJIIIIZZ
                            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.MENU
                            int r1 = r0.getType()
                            if (r2 == 0) goto L2b
                            int r0 = r2.intValue()
                            if (r0 != r1) goto L2b
                            java.lang.String r2 = "first"
                        L16:
                            X.0LpS r1 = X.C1866710yZG.LIZLLL()
                            X.0y7D r1 = (X.C1849320y7D) r1
                            java.lang.String r0 = "menu_level"
                            r1.LJJIFFI(r0, r2)
                            java.util.Map r1 = r1.builder()
                            java.lang.String r0 = "add_private_chat_menu"
                            X.C1866710yZG.LJFF(r0, r1)
                            return
                        L2b:
                            java.lang.String r2 = "second"
                            goto L16
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1726400uux.j2():void");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
                    public final JsonObject i2() {
                        List<Integer> listLIZIZ;
                        String string;
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("menu_list", "");
                        C1726410uuy value = ((IMChatMenuViewModel) this.a.getValue()).Zk1().getValue();
                        String string2 = null;
                        if (value != null) {
                            listLIZIZ = value.LIZIZ();
                        } else {
                            listLIZIZ = null;
                        }
                        jsonObject.addProperty("ability_list", GsonUtil.LJIIJJI(listLIZIZ));
                        C1726380uuv c1726380uuv = this.b;
                        if (c1726380uuv != null) {
                            string = Integer.valueOf(c1726380uuv.LJIIIZ).toString();
                        } else {
                            string = null;
                        }
                        jsonObject.addProperty("father_position", string);
                        C1726380uuv c1726380uuv2 = this.b;
                        if (c1726380uuv2 != null) {
                            string2 = Integer.valueOf(c1726380uuv2.LJIIJ).toString();
                        }
                        jsonObject.addProperty("son_position", string2);
                        return jsonObject;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parent);
                        Intrinsics.checkNotNullParameter(parent, "view");
                        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._5c_res_0x7f0a053b);
                        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._6v_res_0x7f0a0576);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
                    @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void h2(X.C1726380uuv r4) {
                        /*
                            r3 = this;
                            r3.b = r4
                            if (r4 == 0) goto L61
                            java.lang.Integer r2 = r4.LJIIIIZZ
                            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.MENU
                            int r1 = r0.getType()
                            if (r2 == 0) goto L61
                            int r0 = r2.intValue()
                            if (r0 != r1) goto L61
                            android.widget.ImageView r2 = r3.c
                            android.view.View r0 = r3.itemView
                            android.content.Context r1 = r0.getContext()
                            r0 = 1098907648(0x41800000, float:16.0)
                            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r0 = (int) r0
                            com.bytedance.im.sugar.input.IMViewExtKt.LIZJ(r2, r0)
                            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r3.d
                            android.view.View r0 = r3.itemView
                            android.content.Context r0 = r0.getContext()
                            android.content.res.Resources r1 = r0.getResources()
                            r0 = 2131838569(0x7f114669, float:1.9310365E38)
                            java.lang.CharSequence r0 = r1.getText(r0)
                            r2.setText(r0)
                        L3c:
                            X.0uuv r0 = r3.b
                            if (r0 == 0) goto L8a
                            java.lang.Integer r2 = r0.LJIIIIZZ
                            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.MENU
                            int r1 = r0.getType()
                            if (r2 == 0) goto L8a
                            int r0 = r2.intValue()
                            if (r0 != r1) goto L8a
                            android.view.View r2 = r3.itemView
                            android.content.Context r1 = r2.getContext()
                            r0 = 2131244757(0x7f0836d5, float:1.8105971E38)
                            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                            r2.setBackground(r0)
                            return
                        L61:
                            android.widget.ImageView r2 = r3.c
                            android.view.View r0 = r3.itemView
                            android.content.Context r1 = r0.getContext()
                            r0 = 1111490560(0x42400000, float:48.0)
                            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r0 = (int) r0
                            com.bytedance.im.sugar.input.IMViewExtKt.LIZJ(r2, r0)
                            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r3.d
                            android.view.View r0 = r3.itemView
                            android.content.Context r0 = r0.getContext()
                            android.content.res.Resources r1 = r0.getResources()
                            r0 = 2131838570(0x7f11466a, float:1.9310367E38)
                            java.lang.CharSequence r0 = r1.getText(r0)
                            r2.setText(r0)
                            goto L3c
                        L8a:
                            android.view.View r2 = r3.itemView
                            android.content.Context r1 = r2.getContext()
                            r0 = 2131246613(0x7f083e15, float:1.8109736E38)
                            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                            r2.setBackground(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1726400uux.h2(X.0uuv):void");
                    }
                };
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a01, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new MenuBaseViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0uux
                public final ImageView c;
                public final DmtTextView d;

                @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
                public final void j2() {
                    /*
                        this = this;
                        X.0uuv r0 = r3.b
                        if (r0 == 0) goto L2b
                        java.lang.Integer r2 = r0.LJIIIIZZ
                        com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.MENU
                        int r1 = r0.getType()
                        if (r2 == 0) goto L2b
                        int r0 = r2.intValue()
                        if (r0 != r1) goto L2b
                        java.lang.String r2 = "first"
                    L16:
                        X.0LpS r1 = X.C1866710yZG.LIZLLL()
                        X.0y7D r1 = (X.C1849320y7D) r1
                        java.lang.String r0 = "menu_level"
                        r1.LJJIFFI(r0, r2)
                        java.util.Map r1 = r1.builder()
                        java.lang.String r0 = "add_private_chat_menu"
                        X.C1866710yZG.LJFF(r0, r1)
                        return
                    L2b:
                        java.lang.String r2 = "second"
                        goto L16
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1726400uux.j2():void");
                }

                @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
                public final JsonObject i2() {
                    List<Integer> listLIZIZ;
                    String string;
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("menu_list", "");
                    C1726410uuy value = ((IMChatMenuViewModel) this.a.getValue()).Zk1().getValue();
                    String string2 = null;
                    if (value != null) {
                        listLIZIZ = value.LIZIZ();
                    } else {
                        listLIZIZ = null;
                    }
                    jsonObject.addProperty("ability_list", GsonUtil.LJIIJJI(listLIZIZ));
                    C1726380uuv c1726380uuv = this.b;
                    if (c1726380uuv != null) {
                        string = Integer.valueOf(c1726380uuv.LJIIIZ).toString();
                    } else {
                        string = null;
                    }
                    jsonObject.addProperty("father_position", string);
                    C1726380uuv c1726380uuv2 = this.b;
                    if (c1726380uuv2 != null) {
                        string2 = Integer.valueOf(c1726380uuv2.LJIIJ).toString();
                    }
                    jsonObject.addProperty("son_position", string2);
                    return jsonObject;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
                    this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._5c_res_0x7f0a053b);
                    this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._6v_res_0x7f0a0576);
                }

                @Override // com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder
                public final void h2(C1726380uuv v) {
                    /*
                        this = this;
                        r3.b = r4
                        if (r4 == 0) goto L61
                        java.lang.Integer r2 = r4.LJIIIIZZ
                        com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.MENU
                        int r1 = r0.getType()
                        if (r2 == 0) goto L61
                        int r0 = r2.intValue()
                        if (r0 != r1) goto L61
                        android.widget.ImageView r2 = r3.c
                        android.view.View r0 = r3.itemView
                        android.content.Context r1 = r0.getContext()
                        r0 = 1098907648(0x41800000, float:16.0)
                        float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                        int r0 = (int) r0
                        com.bytedance.im.sugar.input.IMViewExtKt.LIZJ(r2, r0)
                        com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r3.d
                        android.view.View r0 = r3.itemView
                        android.content.Context r0 = r0.getContext()
                        android.content.res.Resources r1 = r0.getResources()
                        r0 = 2131838569(0x7f114669, float:1.9310365E38)
                        java.lang.CharSequence r0 = r1.getText(r0)
                        r2.setText(r0)
                    L3c:
                        X.0uuv r0 = r3.b
                        if (r0 == 0) goto L8a
                        java.lang.Integer r2 = r0.LJIIIIZZ
                        com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.MENU
                        int r1 = r0.getType()
                        if (r2 == 0) goto L8a
                        int r0 = r2.intValue()
                        if (r0 != r1) goto L8a
                        android.view.View r2 = r3.itemView
                        android.content.Context r1 = r2.getContext()
                        r0 = 2131244757(0x7f0836d5, float:1.8105971E38)
                        android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                        r2.setBackground(r0)
                        return
                    L61:
                        android.widget.ImageView r2 = r3.c
                        android.view.View r0 = r3.itemView
                        android.content.Context r1 = r0.getContext()
                        r0 = 1111490560(0x42400000, float:48.0)
                        float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                        int r0 = (int) r0
                        com.bytedance.im.sugar.input.IMViewExtKt.LIZJ(r2, r0)
                        com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r3.d
                        android.view.View r0 = r3.itemView
                        android.content.Context r0 = r0.getContext()
                        android.content.res.Resources r1 = r0.getResources()
                        r0 = 2131838570(0x7f11466a, float:1.9310367E38)
                        java.lang.CharSequence r0 = r1.getText(r0)
                        r2.setText(r0)
                        goto L3c
                    L8a:
                        android.view.View r2 = r3.itemView
                        android.content.Context r1 = r2.getContext()
                        r0 = 2131246613(0x7f083e15, float:1.8109736E38)
                        android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                        r2.setBackground(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1726400uux.h2(X.0uuv):void");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a02, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C1726390uuw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.a);
    }
}
