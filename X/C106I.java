package X;

import Y.ACListenerS30S0200000_17;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.106I, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C106I {
    public final C106W LIZ;

    public abstract void LIZIZ(C849740XEz c849740XEz, C106W c106w, String str);

    public final C849740XEz LIZ() {
        C849740XEz c849740XEz = new C849740XEz();
        LIZIZ(c849740XEz, this.LIZ, "recently_Add");
        return c849740XEz;
    }

    public final C849740XEz LIZJ() {
        C849740XEz c849740XEz = new C849740XEz();
        LIZIZ(c849740XEz, this.LIZ, "search_result");
        return c849740XEz;
    }

    public final C849740XEz LIZLLL() {
        C849740XEz c849740XEz = new C849740XEz();
        ((C0XEP) c849740XEz.b).LIZIZ(C106G.class);
        C0XED c0xed = new C0XED(c849740XEz, C106G.class);
        final C106W c106w = this.LIZ;
        final C106W c106w2 = this.LIZ;
        final C106W c106w3 = this.LIZ;
        final C106W c106w4 = this.LIZ;
        final C106W c106w5 = this.LIZ;
        C0XF0[] c0xf0Arr = {new C106T<C106G, RecyclerView.ViewHolder>(c106w) { // from class: X.1068
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, Object module) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(module, "module");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View view = new View(parent.getContext());
                return new RecyclerView.ViewHolder(view) { // from class: X.1069
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view);
                        Intrinsics.checkNotNullParameter(view, "itemView");
                    }
                };
            }
        }, new C106T<C106G, RecyclerView.ViewHolder>(c106w2) { // from class: X.1067
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, Object module) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(module, "module");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1db2, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.08Nn
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new Runnable() { // from class: X.08Nm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup viewGroup;
                                int height;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                int height2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getHeight();
                                ViewParent parent2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
                                if (parent2 instanceof RecyclerView) {
                                    viewGroup = (ViewGroup) parent2;
                                } else {
                                    viewGroup = null;
                                }
                                int adapterPosition = getAdapterPosition();
                                int i = 0;
                                for (int i2 = 0; i2 < adapterPosition; i2++) {
                                    if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2)) != null) {
                                        height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    i += height;
                                }
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().height = height2 - i;
                                View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
                            }
                        });
                    }
                };
            }
        }, new C106T<C106G, C106A>(c106w3) { // from class: X.106B
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1db1, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C106A(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                C106A holder = (C106A) viewHolder;
                C106G module = (C106G) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(module, "module");
                if (TextUtils.isEmpty(module.LIZJ())) {
                    holder.a.setVisibility(8);
                } else {
                    holder.a.setVisibility(0);
                    holder.a.setText(module.LIZJ());
                }
            }
        }, new C106T<C106G, C106F>(c106w4) { // from class: X.106E
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1dae, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C106F(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                String strLIZJ;
                C106F holder = (C106F) viewHolder;
                C106G module = (C106G) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(module, "module");
                holder.getClass();
                TextView textView = holder.b;
                if (TextUtils.isEmpty(module.LIZJ())) {
                    strLIZJ = textView.getContext().getString(R.string.__res_0x7f111701);
                } else {
                    strLIZJ = module.LIZJ();
                }
                textView.setText(strLIZJ);
                TextView textView2 = holder.a;
                C106E c106e = holder.c;
                ArrayList<AnchorCell> arrayListLIZ = module.LIZ();
                int i = 0;
                if (arrayListLIZ == null || arrayListLIZ.size() <= 3) {
                    i = 4;
                }
                textView2.setVisibility(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS30S0200000_17(c106e, module, 28));
            }
        }, new C106K(this.LIZ), new C106T<C106G, C106D>(c106w5) { // from class: X.106C
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1db3, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C106D(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                String strLIZJ;
                C106D p0 = (C106D) viewHolder;
                C106G p1 = (C106G) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                p0.getClass();
                TextView textView = p0.a;
                if (TextUtils.isEmpty(p1.LIZJ())) {
                    strLIZJ = textView.getContext().getString(R.string.__res_0x7f111702);
                } else {
                    strLIZJ = p1.LIZJ();
                }
                textView.setText(strLIZJ);
            }
        }, new C106L(this.LIZ)};
        C0XF2 c0xf2 = new C0XF2() { // from class: X.106H
            @Override // X.C0XF2
            public final int LIZ(Object obj) {
                ArrayList<AnchorCell> arrayListLIZ;
                ArrayList<AnchorCell> arrayListLIZ2;
                ArrayList<AnchorCell> arrayListLIZ3;
                C106G module = (C106G) obj;
                Intrinsics.checkNotNullParameter(module, "module");
                Integer numLIZLLL = module.LIZLLL();
                if (numLIZLLL != null && numLIZLLL.intValue() == 1) {
                    ArrayList<AnchorCell> arrayListLIZ4 = module.LIZ();
                    if (arrayListLIZ4 != null && !arrayListLIZ4.isEmpty()) {
                        return 2;
                    }
                    return 1;
                }
                Integer numLIZLLL2 = module.LIZLLL();
                if (numLIZLLL2 != null && numLIZLLL2.intValue() == 2 && (arrayListLIZ3 = module.LIZ()) != null && !arrayListLIZ3.isEmpty()) {
                    return 6;
                }
                Integer numLIZLLL3 = module.LIZLLL();
                if (numLIZLLL3 != null && numLIZLLL3.intValue() == 3 && (arrayListLIZ2 = module.LIZ()) != null && !arrayListLIZ2.isEmpty()) {
                    return 4;
                }
                Integer numLIZLLL4 = module.LIZLLL();
                if (numLIZLLL4 != null && numLIZLLL4.intValue() == 4 && (arrayListLIZ = module.LIZ()) != null && !arrayListLIZ.isEmpty()) {
                    return 5;
                }
                return 0;
            }
        };
        for (C0XF0 c0xf0 : c0xf0Arr) {
            C849740XEz c849740XEz2 = c0xed.LIZ;
            GenericDeclaration genericDeclaration = c0xed.LIZIZ;
            C0XEP c0xep = (C0XEP) c849740XEz2.b;
            ((ArrayList) c0xep.LIZ).add(genericDeclaration);
            ((ArrayList) c0xep.LIZIZ).add(c0xf0);
            ((ArrayList) c0xep.LIZJ).add(c0xf2);
        }
        LIZIZ(c849740XEz, this.LIZ, "enter_page");
        return c849740XEz;
    }

    public C106I(C106W c106w) {
        this.LIZ = c106w;
    }
}
