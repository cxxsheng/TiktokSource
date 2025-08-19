package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342441Gfv extends RecyclerView.ViewHolder {
    public final C2321261Fmr a;
    public final Function0<Unit> b;
    public final LiveGoodsShelvesViewModel c;
    public final C1511400pKB d;
    public LiveLocalLifeGoodsShelvesViewHolder e;
    public boolean f;
    public LiveGoodsShelvesCard g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2342441Gfv(C2321261Fmr view, Function0<Unit> checkShowListener, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(checkShowListener, "checkShowListener");
        this.a = view;
        this.b = checkShowListener;
        this.c = liveGoodsShelvesViewModel;
        ShelfDefaultTabManager.LIZIZ();
        this.h = -1;
        this.d = new C1511400pKB(view.getLynxView(), checkShowListener, liveGoodsShelvesViewModel);
        view.setViewHolder(this);
        view.setAttachStateListener(new View.OnAttachStateChangeListener() { // from class: X.1GgA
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

    public final void i2(LiveGoodsShelvesCard liveGoodsShelvesCard, int i, FragmentActivity fragmentActivity, int i2, int i3, boolean z, C1GS9 c1gs9, Boolean bool) {
        this.f = true;
        if (this.e == null) {
            C2321261Fmr c2321261Fmr = this.a;
            LiveLocalLifeGoodsShelvesViewHolder liveLocalLifeGoodsShelvesViewHolder = null;
            if (c2321261Fmr.c == null) {
                View viewInflate = LayoutInflater.from(c2321261Fmr.getContext()).inflate(R.layout.__res_0x7f0d292b, (ViewGroup) null);
                c2321261Fmr.c = viewInflate;
                c2321261Fmr.addView(viewInflate, UIUtils.getScreenWidth(c2321261Fmr.getContext()), C1FZO.LIZJ(128));
            }
            View nativeLayout = this.a.getNativeLayout();
            if (nativeLayout != null) {
                liveLocalLifeGoodsShelvesViewHolder = new LiveLocalLifeGoodsShelvesViewHolder(nativeLayout, false, this.c);
            }
            this.e = liveLocalLifeGoodsShelvesViewHolder;
        }
        View nativeLayout2 = this.a.getNativeLayout();
        if (nativeLayout2 != null) {
            nativeLayout2.setVisibility(0);
        }
        this.a.getLynxView().setVisibility(8);
        LiveLocalLifeGoodsShelvesViewHolder liveLocalLifeGoodsShelvesViewHolder2 = this.e;
        if (liveLocalLifeGoodsShelvesViewHolder2 != null) {
            liveLocalLifeGoodsShelvesViewHolder2.h2(i, i2, i3, fragmentActivity, liveGoodsShelvesCard, c1gs9, bool, z);
        }
    }

    public final void h2(final Map map, final LiveGoodsShelvesCard liveGoodsShelvesCard, final int i, final FragmentActivity fragmentActivity, final int i2, final int i3, final C1GS9 c1gs9, final Boolean bool) {
        C2321491FnE c2321491FnE;
        boolean z;
        String str;
        this.g = liveGoodsShelvesCard;
        this.h = i;
        if (this.f) {
            i2(liveGoodsShelvesCard, i, fragmentActivity, i2, i3, false, c1gs9, bool);
            return;
        }
        System.currentTimeMillis();
        View nativeLayout = this.a.getNativeLayout();
        if (nativeLayout != null) {
            nativeLayout.setVisibility(8);
        }
        this.a.getLynxView().setVisibility(0);
        C1511400pKB c1511400pKB = this.d;
        if (c1511400pKB == null) {
            return;
        }
        InterfaceC2321521FnH interfaceC2321521FnH = new InterfaceC2321521FnH() { // from class: X.1Gg8
            public final /* synthetic */ boolean LJII = false;

            @Override // X.InterfaceC2321521FnH
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321521FnH
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.i2(liveGoodsShelvesCard, i, fragmentActivity, i2, i3, this.LJII, c1gs9, bool);
            }
        };
        c1511400pKB.e = liveGoodsShelvesCard;
        c1511400pKB.d = fragmentActivity;
        c1511400pKB.g = i2;
        c1511400pKB.c = i3;
        c1511400pKB.f = Boolean.FALSE;
        c1511400pKB.h = c1gs9;
        c1511400pKB.i = bool;
        c1511400pKB.j = i;
        if (map == null) {
            return;
        }
        c1511400pKB.q = map;
        Map mapLJ = C513001sT.LJ("native_data", map);
        if (mapLJ != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            mapLJ.put("is_top_item", Boolean.valueOf(z));
            mapLJ.put("tab_id", Integer.valueOf(i3));
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = c1511400pKB.b;
            if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.z) == null) {
                str = "";
            }
            mapLJ.put("btm_page_id", str);
        }
        View view = c1511400pKB.itemView;
        if (!(view instanceof C2321491FnE) || (c2321491FnE = (C2321491FnE) view) == null) {
            return;
        }
        c2321491FnE.setListener(interfaceC2321521FnH);
        List<AbstractC1510460pIf> list = c2321491FnE.l;
        if (list != null) {
            list.clear();
        }
        List<AbstractC1510540pIn> list2 = c2321491FnE.k;
        if (list2 != null) {
            list2.clear();
        }
        c2321491FnE.LIZJ((AbstractC1510460pIf) c1511400pKB.f3399m.getValue());
        c2321491FnE.LIZJ((AbstractC1510460pIf) c1511400pKB.n.getValue());
        c2321491FnE.LIZJ((AbstractC1510460pIf) c1511400pKB.o.getValue());
        c2321491FnE.LIZJ((AbstractC1510460pIf) c1511400pKB.p.getValue());
        String strLJIIZILJ = C2342311Gfi.LJIIZILJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        C2321491FnE.LIZ(c2321491FnE, strLJIIZILJ, linkedHashMap, 0, 4);
    }
}
