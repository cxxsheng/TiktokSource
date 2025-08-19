package Y;

import X.AbstractC210214177x;
import X.AbstractC210237178u;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C170G;
import X.C178Y;
import X.C20901916k2;
import X.C20902216k5;
import X.C20936016pX;
import X.C210211177u;
import X.C210217178a;
import X.C21198317qk;
import X.C270180Abd;
import X.C849740XEz;
import X.InterfaceC20867216eR;
import X.InterfaceC20887716hk;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACListenerS19S0201000_43 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$2(ACListenerS19S0201000_43 aCListenerS19S0201000_43, View view) {
        int iLJIIIIZZ;
        C210211177u c210211177u = (C210211177u) aCListenerS19S0201000_43.l0;
        int i = aCListenerS19S0201000_43.i2;
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = (IRivalsSearchAnchorInfo) aCListenerS19S0201000_43.l1;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            if (C270180Abd.LIZ(interfaceC20887716hkLJIILIIL.LIZJ(), 64)) {
                C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
                if (c20902216k5LJJIIZ != null) {
                    iLJIIIIZZ = c20902216k5LJJIIZ.LJIIIIZZ();
                } else {
                    iLJIIIIZZ = 0;
                }
                if (iLJIIIIZZ >= C170G.LIZIZ) {
                    C21198317qk.LIZ(R.string.__res_0x7f11a6e6, 0);
                    return;
                } else {
                    c210211177u.a.N6(i, iRivalsSearchAnchorInfo);
                    return;
                }
            }
            if (iRivalsSearchAnchorInfo.getLinkStatus() == 1) {
                C21198317qk.LIZ(R.string.__res_0x7f119c6f, 0);
                return;
            }
            if (iRivalsSearchAnchorInfo.getLinkStatus() == 2) {
                C21198317qk.LIZ(R.string.__res_0x7f119c77, 0);
            } else if (c210211177u.h2(iRivalsSearchAnchorInfo.getUserId())) {
                c210211177u.a.Hf(0, iRivalsSearchAnchorInfo);
            } else {
                c210211177u.a.N6(i, iRivalsSearchAnchorInfo);
            }
        }
    }

    public static final void onClick$0(ACListenerS19S0201000_43 aCListenerS19S0201000_43, View view) {
        TextView textView;
        TextView textView2;
        C178Y c178y = (C178Y) aCListenerS19S0201000_43.l0;
        int i = aCListenerS19S0201000_43.i2;
        View view2 = (View) aCListenerS19S0201000_43.l1;
        AbstractC210214177x abstractC210214177x = (AbstractC210214177x) c178y.e;
        if (abstractC210214177x != null && abstractC210214177x.LJI() != i) {
            View childAt = ((ViewGroup) c178y._$_findCachedViewById(R.id.pie)).getChildAt(abstractC210214177x.LJI());
            ViewGroup viewGroup = null;
            if (childAt instanceof TextView) {
                textView = (TextView) childAt;
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setSelected(false);
                textView.setTextColor(((Number) c178y.v.getValue()).intValue());
            }
            view2.setSelected(true);
            View view3 = c178y.r;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
                view3 = null;
            }
            view3.setVisibility(0);
            LinkedList<Object> linkedList = c178y.q;
            if (linkedList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordList");
                linkedList = null;
            }
            linkedList.clear();
            C849740XEz c849740XEz = c178y.p;
            if (c849740XEz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz = null;
            }
            LinkedList<Object> linkedList2 = c178y.q;
            if (linkedList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordList");
                linkedList2 = null;
            }
            c849740XEz.setItems(linkedList2);
            C849740XEz c849740XEz2 = c178y.p;
            if (c849740XEz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz2 = null;
            }
            c849740XEz2.notifyDataSetChanged();
            if ((view instanceof TextView) && (textView2 = (TextView) view) != null) {
                ViewGroup viewGroup2 = c178y.n;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                } else {
                    viewGroup = viewGroup2;
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1_1_res_0x7f0ab7e1)).setText(textView2.getText());
                textView2.setTextColor(((Number) c178y.w.getValue()).intValue());
                CharSequence text = textView2.getText();
                c178y.f4398t = text;
                Function1<? super CharSequence, Unit> function1 = c178y.u;
                if (function1 != null) {
                    function1.invoke(text);
                }
            }
            abstractC210214177x.LJIIJ(i);
            UtilityKotlinExtentionsKt.LJIJI(c178y._$_findCachedViewById(R.id.pid));
            HashMap map = new HashMap();
            map.put("options_click", String.valueOf(i + 1));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_all_pk_records_choice_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public static final void onClick$1(ACListenerS19S0201000_43 aCListenerS19S0201000_43, View view) {
        TextView textView;
        TextView textView2;
        C210217178a c210217178a = (C210217178a) aCListenerS19S0201000_43.l0;
        int i = aCListenerS19S0201000_43.i2;
        View view2 = (View) aCListenerS19S0201000_43.l1;
        AbstractC210237178u abstractC210237178u = (AbstractC210237178u) c210217178a.e;
        if (abstractC210237178u != null && abstractC210237178u.LJI() != i) {
            View childAt = ((ViewGroup) c210217178a._$_findCachedViewById(R.id.pie)).getChildAt(abstractC210237178u.LJI());
            ViewGroup viewGroup = null;
            if (childAt instanceof TextView) {
                textView = (TextView) childAt;
            } else {
                textView = null;
            }
            boolean z = false;
            if (textView != null) {
                textView.setSelected(false);
                textView.setTextColor(((Number) c210217178a.A.getValue()).intValue());
            }
            view2.setSelected(true);
            View view3 = c210217178a.f4400t;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
                view3 = null;
            }
            view3.setVisibility(0);
            LinkedList<Object> linkedList = c210217178a.s;
            if (linkedList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordList");
                linkedList = null;
            }
            linkedList.clear();
            C849740XEz c849740XEz = c210217178a.r;
            if (c849740XEz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz = null;
            }
            LinkedList<Object> linkedList2 = c210217178a.s;
            if (linkedList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordList");
                linkedList2 = null;
            }
            c849740XEz.setItems(linkedList2);
            C849740XEz c849740XEz2 = c210217178a.r;
            if (c849740XEz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz2 = null;
            }
            c849740XEz2.notifyDataSetChanged();
            if ((view instanceof TextView) && (textView2 = (TextView) view) != null) {
                ViewGroup viewGroup2 = c210217178a.p;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                } else {
                    viewGroup = viewGroup2;
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1_1_res_0x7f0ab7e1)).setText(textView2.getText());
                textView2.setTextColor(((Number) c210217178a.B.getValue()).intValue());
                CharSequence text = textView2.getText();
                c210217178a.y = text;
                Function1<? super CharSequence, Unit> function1 = c210217178a.z;
                if (function1 != null) {
                    function1.invoke(text);
                }
            }
            abstractC210237178u.LJIILIIL(i);
            if (i != 0) {
                z = true;
            }
            c210217178a.n = z;
            UtilityKotlinExtentionsKt.LJIJI(c210217178a._$_findCachedViewById(R.id.pid));
            HashMap map = new HashMap();
            map.put("options_click", String.valueOf(i + 1));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_all_pk_records_choice_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public ACListenerS19S0201000_43(C210211177u c210211177u, IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo, int i) {
        this.$t = i;
        this.l0 = c210211177u;
        this.i2 = 5;
        this.l1 = iRivalsSearchAnchorInfo;
    }

    public ACListenerS19S0201000_43(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
