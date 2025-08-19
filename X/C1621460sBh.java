package X;

import X.InterfaceC1621410sBc;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621460sBh<T extends InterfaceC1621410sBc> extends RecyclerView.Adapter<AbstractC1621470sBi<T>> {
    public final List<? extends T> a;
    public final boolean b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC1621470sBi holder = (AbstractC1621470sBi) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.i2();
    }

    public C1621460sBh(List<? extends T> models, boolean z) {
        Intrinsics.checkNotNullParameter(models, "models");
        this.a = models;
        this.b = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1621470sBi holder = (AbstractC1621470sBi) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        AbstractC1621470sBi<SettingNormalModel> abstractC1621470sBi;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            abstractC1621470sBi = new AbstractC1621470sBi<SettingNormalModel>(parent) { // from class: X.0sBg
                public final ViewGroup a;

                @Override // X.AbstractC1621470sBi
                public final void i2() {
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d60, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pb1);
                    this.a = (ViewGroup) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById : null);
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
                @Override // X.AbstractC1621470sBi
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void h2(X.InterfaceC1621410sBc r9) {
                    /*
                        r8 = this;
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel r9 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel) r9
                        java.lang.String r0 = "model"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        android.view.View r0 = r8.itemView
                        com.bytedance.android.live.core.arch.mvvm.PropertyOwner<com.bytedance.android.live.core.utils.functional.Optional<android.view.View>> r1 = r9.LJII
                        com.bytedance.android.live.core.utils.functional.Optional r0 = com.bytedance.android.live.core.utils.KotlinUtilsKt.LIZ(r0)
                        r1.LIZJ(r0)
                        java.lang.String r2 = r9.LIZLLL
                        android.view.View r1 = r8.itemView
                        r0 = 2131409578(0x7f0abaaa, float:1.8440268E38)
                        android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                        boolean r0 = r1 instanceof android.widget.TextView
                        r6 = 0
                        if (r0 != 0) goto L23
                        r1 = r6
                    L23:
                        android.widget.TextView r1 = (android.widget.TextView) r1
                        if (r1 == 0) goto L33
                        r1.setText(r2)
                        boolean r0 = android.text.TextUtils.isEmpty(r2)
                        if (r0 == 0) goto La7
                        com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r1)
                    L33:
                        android.view.ViewGroup r5 = r8.a
                        if (r5 == 0) goto Lab
                        kotlin.sequences.Sequence r1 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJII(r5)
                        java.lang.Class<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView> r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView.class
                        kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filterIsInstance(r1, r0)
                        java.util.List r0 = kotlin.sequences.SequencesKt.toMutableList(r0)
                        java.util.ArrayDeque r4 = new java.util.ArrayDeque
                        r4.<init>(r0)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r5)
                        java.util.List<X.0sBL> r0 = r9.LJ
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        java.util.Iterator r7 = r0.iterator()
                    L55:
                        boolean r0 = r7.hasNext()
                        if (r0 == 0) goto Lab
                        java.lang.Object r3 = r7.next()
                        X.0sBL r3 = (X.InterfaceC1621240sBL) r3
                        X.0sBj r0 = r3.LIZ()
                        if (r0 == 0) goto L70
                        android.view.View r2 = r0.LIZ(r5)
                        r0.LIZIZ(r2, r3)
                        if (r2 != 0) goto L94
                    L70:
                        java.lang.Object r2 = r4.poll()
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView r2 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView) r2
                        if (r2 != 0) goto L89
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView r2 = new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView
                        android.view.View r0 = r8.itemView
                        android.content.Context r1 = r0.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r0 = 0
                        r2.<init>(r1, r6, r0)
                    L89:
                        boolean r0 = r3 instanceof X.C1621210sBI
                        if (r0 == 0) goto L94
                        X.0sBI r3 = (X.C1621210sBI) r3
                        if (r3 == 0) goto L94
                        r2.D1(r3)
                    L94:
                        android.view.ViewParent r1 = r2.getParent()
                        boolean r0 = r1 instanceof android.view.ViewGroup
                        if (r0 == 0) goto La3
                        android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                        if (r1 == 0) goto La3
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r2)
                    La3:
                        r5.addView(r2)
                        goto L55
                    La7:
                        com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r1)
                        goto L33
                    Lab:
                        android.view.View r0 = r8.itemView
                        com.bytedance.android.live.core.arch.mvvm.PropertyOwner<com.bytedance.android.live.core.utils.functional.Optional<android.view.View>> r1 = r9.LJIIIZ
                        com.bytedance.android.live.core.utils.functional.Optional r0 = com.bytedance.android.live.core.utils.KotlinUtilsKt.LIZ(r0)
                        r1.LIZJ(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1621450sBg.h2(X.0sBc):void");
                }
            };
        } else {
            abstractC1621470sBi = new AbstractC1621470sBi<SettingNormalModel>(parent) { // from class: X.0sBg
                public final ViewGroup a;

                @Override // X.AbstractC1621470sBi
                public final void i2() {
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d60, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pb1);
                    this.a = (ViewGroup) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById : null);
                }

                @Override // X.AbstractC1621470sBi
                public final void h2(InterfaceC1621410sBc v) {
                    /*
                        this = this;
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel r9 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model.SettingNormalModel) r9
                        java.lang.String r0 = "model"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        android.view.View r0 = r8.itemView
                        com.bytedance.android.live.core.arch.mvvm.PropertyOwner<com.bytedance.android.live.core.utils.functional.Optional<android.view.View>> r1 = r9.LJII
                        com.bytedance.android.live.core.utils.functional.Optional r0 = com.bytedance.android.live.core.utils.KotlinUtilsKt.LIZ(r0)
                        r1.LIZJ(r0)
                        java.lang.String r2 = r9.LIZLLL
                        android.view.View r1 = r8.itemView
                        r0 = 2131409578(0x7f0abaaa, float:1.8440268E38)
                        android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                        boolean r0 = r1 instanceof android.widget.TextView
                        r6 = 0
                        if (r0 != 0) goto L23
                        r1 = r6
                    L23:
                        android.widget.TextView r1 = (android.widget.TextView) r1
                        if (r1 == 0) goto L33
                        r1.setText(r2)
                        boolean r0 = android.text.TextUtils.isEmpty(r2)
                        if (r0 == 0) goto La7
                        com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r1)
                    L33:
                        android.view.ViewGroup r5 = r8.a
                        if (r5 == 0) goto Lab
                        kotlin.sequences.Sequence r1 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJII(r5)
                        java.lang.Class<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView> r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView.class
                        kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filterIsInstance(r1, r0)
                        java.util.List r0 = kotlin.sequences.SequencesKt.toMutableList(r0)
                        java.util.ArrayDeque r4 = new java.util.ArrayDeque
                        r4.<init>(r0)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r5)
                        java.util.List<X.0sBL> r0 = r9.LJ
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        java.util.Iterator r7 = r0.iterator()
                    L55:
                        boolean r0 = r7.hasNext()
                        if (r0 == 0) goto Lab
                        java.lang.Object r3 = r7.next()
                        X.0sBL r3 = (X.InterfaceC1621240sBL) r3
                        X.0sBj r0 = r3.LIZ()
                        if (r0 == 0) goto L70
                        android.view.View r2 = r0.LIZ(r5)
                        r0.LIZIZ(r2, r3)
                        if (r2 != 0) goto L94
                    L70:
                        java.lang.Object r2 = r4.poll()
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView r2 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView) r2
                        if (r2 != 0) goto L89
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView r2 = new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui.OptionNormalView
                        android.view.View r0 = r8.itemView
                        android.content.Context r1 = r0.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r0 = 0
                        r2.<init>(r1, r6, r0)
                    L89:
                        boolean r0 = r3 instanceof X.C1621210sBI
                        if (r0 == 0) goto L94
                        X.0sBI r3 = (X.C1621210sBI) r3
                        if (r3 == 0) goto L94
                        r2.D1(r3)
                    L94:
                        android.view.ViewParent r1 = r2.getParent()
                        boolean r0 = r1 instanceof android.view.ViewGroup
                        if (r0 == 0) goto La3
                        android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                        if (r1 == 0) goto La3
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r2)
                    La3:
                        r5.addView(r2)
                        goto L55
                    La7:
                        com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r1)
                        goto L33
                    Lab:
                        android.view.View r0 = r8.itemView
                        com.bytedance.android.live.core.arch.mvvm.PropertyOwner<com.bytedance.android.live.core.utils.functional.Optional<android.view.View>> r1 = r9.LJIIIZ
                        com.bytedance.android.live.core.utils.functional.Optional r0 = com.bytedance.android.live.core.utils.KotlinUtilsKt.LIZ(r0)
                        r1.LIZJ(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1621450sBg.h2(X.0sBc):void");
                }
            };
        }
        View view = abstractC1621470sBi.itemView;
        if (this.b) {
            view.setBackgroundResource(R.drawable.__res_0x7f086449);
            Intrinsics.checkNotNull(view);
            LayoutParamExtensionsKt.LJIIL(view, (int) UtilityKotlinExtentionsKt.LJIIIZ(16.0f));
            LayoutParamExtensionsKt.LJIILIIL(view, UtilityKotlinExtentionsKt.LJIIJ(16));
            return abstractC1621470sBi;
        }
        view.setBackgroundColor(0);
        return abstractC1621470sBi;
    }
}
