package X;

import Y.ACListenerS30S0200000_17;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724540SNl extends RecyclerView.Adapter<C724560SNn> {
    public final Context a;
    public final InterfaceC718300Rzl b;
    public final ArrayList<C724500SNh> c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because the return value of "jadx.core.dex.instructions.args.RegisterArg.getSVar()" is null
        	at jadx.core.dex.instructions.args.RegisterArg.sameCodeVar(RegisterArg.java:193)
        	at jadx.core.dex.visitors.PrepareForCodeGen.modifyArith(PrepareForCodeGen.java:242)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:88)
        */
    public final void setList(java.util.ArrayList<X.C724500SNh> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "funcItemList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.ArrayList<X.0SNh> r0 = r4.c
            r0.clear()
            java.util.ArrayList<X.0SNh> r0 = r4.c
            r0.addAll(r5)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = X.C0SO6.LIZ
            com.ss.ugc.android.editor.core.settings.SettingsKey r1 = com.ss.ugc.android.editor.core.settings.SettingsKey.DOUYIN_EDIT_MODE
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = X.C0SO6.LIZ(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L45
            int r1 = r5.size()
            r0 = 6
            r2 = 1090519040(0x41000000, float:8.0)
            if (r1 <= r0) goto L53
            android.content.Context r0 = r4.a
            int r1 = X.C0SW2.LIZIZ(r0)
            r0 = 1136852992(0x43c30000, float:390.0)
            int r0 = X.C0SW2.LIZ(r0)
            if (r1 <= r0) goto L49
            int r0 = X.C0SW2.LIZ(r2)
            int r1 = r1 - r0
            float r0 = (float) r1
            double r2 = (double) r0
            r0 = 4619004367821864960(0x401a000000000000, double:6.5)
        L41:
            double r2 = r2 / r0
            int r1 = (int) r2
        L43:
            r4.d = r1
        L45:
            r4.notifyDataSetChanged()
            return
        L49:
            int r0 = X.C0SW2.LIZ(r2)
            int r1 = r1 - r0
            float r0 = (float) r1
            double r2 = (double) r0
            r0 = 4617878467915022336(0x4016000000000000, double:5.5)
            goto L41
        L53:
            int r0 = r5.size()
            if (r0 <= 0) goto L6a
            android.content.Context r0 = r4.a
            int r1 = X.C0SW2.LIZIZ(r0)
            int r0 = X.C0SW2.LIZ(r2)
            int r1 = r1 - r0
            int r0 = r5.size()
            int r1 = r1 / r0
            goto L43
        L6a:
            int r1 = r4.d
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C724540SNl.setList(java.util.ArrayList):void");
    }

    public C724540SNl(Context context, C724490SNg functionItemClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(functionItemClick, "functionItemClick");
        this.a = context;
        this.b = functionItemClick;
        this.c = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f55, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C724560SNn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C724560SNn holder = (C724560SNn) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C724500SNh c724500SNh = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(c724500SNh, "get(...)");
        C724500SNh functionItem = c724500SNh;
        holder.getClass();
        Intrinsics.checkNotNullParameter(functionItem, "functionItem");
        String str = functionItem.LIZIZ;
        if (str != null) {
            holder.b.setText(str);
            C724570SNo c724570SNo = holder.a;
            int i2 = c724570SNo.LJII;
            if (i2 != 0) {
                holder.b.setTextSize(i2);
            }
            if (c724570SNo.LJIIIIZZ > 0) {
                holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), holder.a.LJIIIIZZ));
            }
            if (c724570SNo.LJIIIZ > 0 && (holder.b.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.LayoutParams layoutParams = holder.b.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C0SW2.LIZ(c724570SNo.LJIIIZ);
            }
            holder.b.setVisibility(0);
        } else {
            holder.b.setVisibility(8);
        }
        Integer num = functionItem.LIZJ;
        if (num != null) {
            ImageView imageView = holder.c;
            Intrinsics.checkNotNull(num);
            imageView.setImageResource(num.intValue());
            holder.c.setVisibility(0);
            C724570SNo c724570SNo2 = holder.a;
            int i3 = c724570SNo2.LJFF;
            int i4 = 20;
            if (i3 == 0) {
                i3 = 20;
            }
            int i5 = c724570SNo2.LJI;
            if (i5 != 0) {
                i4 = i5;
            }
            ViewGroup.LayoutParams layoutParams2 = holder.c.getLayoutParams();
            layoutParams2.width = C0SW2.LIZ(i3);
            layoutParams2.height = C0SW2.LIZ(i4);
        } else {
            holder.c.setVisibility(8);
        }
        if (!functionItem.LJFF) {
            holder.b.setAlpha(0.4f);
            holder.b.setEnabled(false);
            holder.c.setAlpha(0.4f);
            holder.c.setEnabled(false);
        } else {
            holder.b.setAlpha(1.0f);
            holder.b.setEnabled(true);
            holder.c.setAlpha(1.0f);
            holder.c.setEnabled(true);
        }
        if (this.d != 0) {
            holder.itemView.getLayoutParams().width = this.d;
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue()) {
            final String str2 = functionItem.LJ;
            if (str2 == null) {
                str2 = functionItem.LIZIZ;
            }
            final Context context = this.a;
            final boolean z = functionItem.LJFF;
            ViewCompat.setAccessibilityDelegate(holder.itemView, new AccessibilityDelegateCompat(context, str2, z) { // from class: X.0SNs
                public final Context a;
                public final boolean b;
                public final String c;

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    String str3 = this.c;
                    if (str3 != null) {
                        info.setContentDescription(str3);
                    }
                    if (!this.b) {
                        Context context2 = this.a;
                        if (context2 == null || (string = context2.getString(R.string.__res_0x7f1124a5)) == null) {
                            string = "";
                        }
                        info.setHintText(string);
                    }
                }

                {
                    this.a = context;
                    this.b = z;
                    this.c = str2;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS30S0200000_17(functionItem, this, i, 29));
    }
}
