package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342431Gfu extends RecyclerView.ViewHolder {
    public final C2321301Fmv a;
    public final Function0<Unit> b;
    public final LiveGoodsShelvesViewModel c;
    public final C1511380pK9 d;
    public ViewOnAttachStateChangeListenerC2343071Ggw e;
    public boolean f;
    public LiveGoodsShelvesCard g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2342431Gfu(C2321301Fmv view, Function0<Unit> checkShowListener, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(checkShowListener, "checkShowListener");
        this.a = view;
        this.b = checkShowListener;
        this.c = liveGoodsShelvesViewModel;
        ShelfDefaultTabManager.LIZIZ();
        this.h = -1;
        this.d = new C1511380pK9(view.getLynxView(), checkShowListener, liveGoodsShelvesViewModel);
        view.setViewHolder(this);
        view.setAttachStateListener(new View.OnAttachStateChangeListener() { // from class: X.1Gg9
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                LiveLocalLifeGoodsDisplayService.LIZ.addCurrentDisplayedGoods(this.a.g);
                this.a.b.invoke();
            }
        });
    }

    public final void i2(LiveGoodsShelvesCard liveGoodsShelvesCard, int i, FragmentActivity fragmentActivity, int i2, int i3, boolean z, C1GSS c1gss, Boolean bool) {
        this.f = true;
        if (this.e == null) {
            C2321301Fmv c2321301Fmv = this.a;
            ViewOnAttachStateChangeListenerC2343071Ggw viewOnAttachStateChangeListenerC2343071Ggw = null;
            if (c2321301Fmv.c == null) {
                View viewInflate = LayoutInflater.from(c2321301Fmv.getContext()).inflate(R.layout.__res_0x7f0d2d33, (ViewGroup) null);
                c2321301Fmv.c = viewInflate;
                c2321301Fmv.addView(viewInflate, UIUtils.getScreenWidth(c2321301Fmv.getContext()), C2321321Fmx.LIZJ(128));
            }
            View nativeLayout = this.a.getNativeLayout();
            if (nativeLayout != null) {
                viewOnAttachStateChangeListenerC2343071Ggw = new ViewOnAttachStateChangeListenerC2343071Ggw(nativeLayout, false, this.c);
            }
            this.e = viewOnAttachStateChangeListenerC2343071Ggw;
        }
        View nativeLayout2 = this.a.getNativeLayout();
        if (nativeLayout2 != null) {
            nativeLayout2.setVisibility(0);
        }
        this.a.getLynxView().setVisibility(8);
        ViewOnAttachStateChangeListenerC2343071Ggw viewOnAttachStateChangeListenerC2343071Ggw2 = this.e;
        if (viewOnAttachStateChangeListenerC2343071Ggw2 != null) {
            viewOnAttachStateChangeListenerC2343071Ggw2.h2(i, i2, i3, fragmentActivity, liveGoodsShelvesCard, c1gss, bool, z);
        }
    }

    public final void h2(final Map map, final LiveGoodsShelvesCard liveGoodsShelvesCard, final int i, final FragmentActivity fragmentActivity, final int i2, final int i3, final C1GSS c1gss, final Boolean bool) {
        C2321541FnJ c2321541FnJ;
        boolean z;
        String str;
        this.g = liveGoodsShelvesCard;
        this.h = i;
        if (this.f) {
            i2(liveGoodsShelvesCard, i, fragmentActivity, i2, i3, false, c1gss, bool);
            return;
        }
        System.currentTimeMillis();
        View nativeLayout = this.a.getNativeLayout();
        if (nativeLayout != null) {
            nativeLayout.setVisibility(8);
        }
        this.a.getLynxView().setVisibility(0);
        C1511380pK9 c1511380pK9 = this.d;
        if (c1511380pK9 == null) {
            return;
        }
        InterfaceC2321571FnM interfaceC2321571FnM = new InterfaceC2321571FnM() { // from class: X.1Gg7
            public final /* synthetic */ boolean LJII = false;

            @Override // X.InterfaceC2321571FnM
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321571FnM
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.i2(liveGoodsShelvesCard, i, fragmentActivity, i2, i3, this.LJII, c1gss, bool);
            }
        };
        c1511380pK9.e = liveGoodsShelvesCard;
        c1511380pK9.d = fragmentActivity;
        c1511380pK9.g = i2;
        c1511380pK9.c = i3;
        c1511380pK9.f = Boolean.FALSE;
        c1511380pK9.h = c1gss;
        c1511380pK9.i = bool;
        c1511380pK9.j = i;
        if (map == null) {
            return;
        }
        c1511380pK9.q = map;
        Map mapLJ = C02MG.LJ("native_data", map);
        if (mapLJ != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            mapLJ.put("is_top_item", Boolean.valueOf(z));
            mapLJ.put("tab_id", Integer.valueOf(i3));
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = c1511380pK9.b;
            if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.z) == null) {
                str = "";
            }
            mapLJ.put("btm_page_id", str);
        }
        View view = c1511380pK9.itemView;
        if (!(view instanceof C2321541FnJ) || (c2321541FnJ = (C2321541FnJ) view) == null) {
            return;
        }
        c2321541FnJ.setListener(interfaceC2321571FnM);
        List<AbstractC1511000pJX> list = c2321541FnJ.l;
        if (list != null) {
            list.clear();
        }
        List<AbstractC1511050pJc> list2 = c2321541FnJ.k;
        if (list2 != null) {
            list2.clear();
        }
        c2321541FnJ.LIZJ((AbstractC1511000pJX) c1511380pK9.f3398m.getValue());
        c2321541FnJ.LIZJ((AbstractC1511000pJX) c1511380pK9.n.getValue());
        c2321541FnJ.LIZJ((AbstractC1511000pJX) c1511380pK9.o.getValue());
        c2321541FnJ.LIZJ((AbstractC1511000pJX) c1511380pK9.p.getValue());
        String strLJIIJJI = C2342301Gfh.LJIIJJI();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        C2321541FnJ.LIZ(c2321541FnJ, strLJIIJJI, linkedHashMap, 0, 4);
    }
}
