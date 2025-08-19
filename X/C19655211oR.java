package X;

import Y.ASListenerS27S0100000_39;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19655211oR extends BaseGameDetailTabWidget<C19655311oS> {
    public GameDetailLynxCard i;
    public NestedChildRecyclerView j;
    public boolean k;
    public long l;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13fe;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        GameDetailLynxCard gameDetailLynxCard = this.i;
        if (gameDetailLynxCard != null) {
            gameDetailLynxCard.LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String xh() {
        String str;
        C19655311oS c19655311oS = (C19655311oS) props();
        if (c19655311oS == null || (str = c19655311oS.LIZ) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String zh() {
        String str;
        C19655311oS c19655311oS = (C19655311oS) props();
        if (c19655311oS == null || (str = c19655311oS.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        GameDetailLynxCard gameDetailLynxCard;
        NestedChildRecyclerView nestedChildRecyclerView = this.j;
        if ((nestedChildRecyclerView == null || !nestedChildRecyclerView.isAttachedToWindow()) && (gameDetailLynxCard = this.i) != null) {
            this.j = Ch(gameDetailLynxCard);
        }
        return this.j;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        GameDetailLynxCard gameDetailLynxCard;
        super.onMount();
        View view = this.contentView;
        if (view != null) {
            gameDetailLynxCard = (GameDetailLynxCard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qax);
        } else {
            gameDetailLynxCard = null;
        }
        this.i = gameDetailLynxCard;
        if (gameDetailLynxCard != null) {
            gameDetailLynxCard.setCardLifeCycle(new InterfaceC19653811oD() { // from class: X.11oQ
                @Override // X.InterfaceC19653811oD
                public final void onLoadSuccess() {
                }

                @Override // X.InterfaceC19653811oD
                public final void onLoadFail() {
                    BaseGameDetailTabWidget.Bh(this.LIZ, Integer.valueOf(C826900WPd.LIZJ(R.color.__res_0x7f060cd9)), 1);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.viewpager.PagerItemWidget
    public final void uh() {
        String str;
        String str2;
        String str3;
        String str4;
        String string;
        String str5;
        String str6;
        String str7;
        String str8;
        Map<String, String> map;
        String str9;
        String str10;
        C19655311oS c19655311oS = (C19655311oS) props();
        if (c19655311oS != null && (str10 = c19655311oS.LIZ) != null) {
            sendIntent(new C19620011il(str10));
        }
        if (this.k) {
            C19655311oS c19655311oS2 = (C19655311oS) props();
            String str11 = "";
            if (c19655311oS2 == null || (str = c19655311oS2.LIZJ) == null) {
                str = "";
            }
            C19655311oS c19655311oS3 = (C19655311oS) props();
            if (c19655311oS3 == null || (str2 = c19655311oS3.LJFF) == null) {
                str2 = "";
            }
            C19655311oS c19655311oS4 = (C19655311oS) props();
            if (c19655311oS4 == null || (str3 = c19655311oS4.LJI) == null) {
                str3 = "";
            }
            C19655311oS c19655311oS5 = (C19655311oS) props();
            if (c19655311oS5 == null || (str4 = c19655311oS5.LJII) == null) {
                str4 = "";
            }
            C19655311oS c19655311oS6 = (C19655311oS) props();
            if (c19655311oS6 == null || (string = Integer.valueOf(c19655311oS6.LJIIJ).toString()) == null) {
                string = "";
            }
            C19655311oS c19655311oS7 = (C19655311oS) props();
            if (c19655311oS7 == null || (str5 = c19655311oS7.LJIIIIZZ) == null) {
                str5 = "";
            }
            C19655311oS c19655311oS8 = (C19655311oS) props();
            if (c19655311oS8 == null || (str6 = c19655311oS8.LJIIIZ) == null) {
                str6 = "";
            }
            C19655311oS c19655311oS9 = (C19655311oS) props();
            if (c19655311oS9 == null || (str7 = c19655311oS9.LJIIJJI) == null) {
                str7 = "";
            }
            C19655311oS c19655311oS10 = (C19655311oS) props();
            if (c19655311oS10 != null && (str9 = c19655311oS10.LJIIL) != null) {
                str11 = str9;
            }
            String string2 = Uri.parse(C19600511fc.LIZ(str, str2, str3, str4, string, str5, str6, str7, str11)).buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            GameDetailLynxCard gameDetailLynxCard = this.i;
            if (gameDetailLynxCard != null) {
                Pair[] pairArr = new Pair[4];
                C19655311oS c19655311oS11 = (C19655311oS) props();
                String str12 = null;
                if (c19655311oS11 != null) {
                    str8 = c19655311oS11.LIZLLL;
                } else {
                    str8 = null;
                }
                pairArr[0] = TuplesKt.to("cardInfo", str8);
                C19655311oS c19655311oS12 = (C19655311oS) props();
                if (c19655311oS12 != null) {
                    map = c19655311oS12.LJIILIIL;
                } else {
                    map = null;
                }
                pairArr[1] = TuplesKt.to("index", map);
                C19655311oS c19655311oS13 = (C19655311oS) props();
                if (c19655311oS13 != null) {
                    str12 = c19655311oS13.LJ;
                }
                pairArr[2] = TuplesKt.to("gameDetailCommonParams", str12);
                C19622411j9.LIZ.getClass();
                pairArr[3] = TuplesKt.to("detailPageInitialData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19622411j9.LIZ(this)));
                GameDetailLynxCard.LIZJ(gameDetailLynxCard, string2, MapsKt__MapsKt.mapOf(pairArr));
            }
            this.k = false;
        }
        GameDetailLynxCard gameDetailLynxCard2 = this.i;
        Intrinsics.checkNotNull(gameDetailLynxCard2, "null cannot be cast to non-null type android.view.ViewGroup");
        NestedChildRecyclerView nestedChildRecyclerViewCh = Ch(gameDetailLynxCard2);
        if (nestedChildRecyclerViewCh != null) {
            nestedChildRecyclerViewCh.addOnScrollListener(new ASListenerS27S0100000_39(this, 7));
        }
    }

    public C19655211oR(Function1<? super PureWidget<C19655311oS>, Unit> function1) {
        super(function1);
        this.k = true;
    }

    public final NestedChildRecyclerView Ch(ViewGroup viewGroup) {
        NestedChildRecyclerView nestedChildRecyclerViewCh;
        if (viewGroup instanceof NestedChildRecyclerView) {
            NestedChildRecyclerView nestedChildRecyclerView = (NestedChildRecyclerView) viewGroup;
            if (nestedChildRecyclerView.isAttachedToWindow()) {
                return nestedChildRecyclerView;
            }
        }
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return null;
        }
        int i = 0;
        do {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof NestedChildRecyclerView) {
                NestedChildRecyclerView nestedChildRecyclerView2 = (NestedChildRecyclerView) childAt;
                if (nestedChildRecyclerView2.isAttachedToWindow()) {
                    return nestedChildRecyclerView2;
                }
            }
            if ((childAt instanceof ViewGroup) && (nestedChildRecyclerViewCh = Ch((ViewGroup) childAt)) != null) {
                return nestedChildRecyclerViewCh;
            }
            i++;
        } while (i < childCount);
        return null;
    }
}
