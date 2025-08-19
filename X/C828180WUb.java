package X;

import X.C828180WUb;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0301000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828180WUb extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final int b;
    public final double c;
    public final Integer d;
    public final String e;
    public final Function1<Integer, Unit> f;
    public View g;
    public final ArrayList<C828200WUd> h;
    public volatile int i;
    public final LinkedList<C828200WUd> j;
    public final ArrayList<Integer> k;
    public volatile int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2368m;
    public final Lazy n;
    public Function1<? super LinkedList<C828200WUd>, Unit> o;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    public final int LLLLIL() {
        return ((Number) this.n.getValue()).intValue();
    }

    public final Function1<LinkedList<C828200WUd>, Unit> LLLLJI() {
        Function1 function1 = this.o;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mOnSelectedImageChangeListener");
        return null;
    }

    public final void LLLLLILLIL(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            if (layoutParams.width != LLLLIL()) {
                layoutParams.width = LLLLIL();
            }
            if (layoutParams.height != ((int) (LLLLIL() * this.c))) {
                layoutParams.height = (int) (LLLLIL() * this.c);
            }
        }
    }

    public static void LLLLLIL(C828180WUb c828180WUb, C828200WUd c828200WUd) {
        c828180WUb.getClass();
        if (c828200WUd.c) {
            c828180WUb.i--;
            c828200WUd.c = false;
            c828180WUb.j.remove(c828200WUd);
            int i = c828200WUd.d;
            Iterator<C828200WUd> it = c828180WUb.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C828200WUd next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C828200WUd c828200WUd2 = next;
                int i2 = c828200WUd2.d;
                if (i2 > i) {
                    c828200WUd2.d = i2 - 1;
                }
            }
            Iterator<Integer> it2 = c828180WUb.k.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Integer next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                c828180WUb.notifyItemChanged(next2.intValue());
            }
            int i3 = c828200WUd.e;
            if (i3 == -1) {
                c828180WUb.l--;
            } else {
                c828180WUb.k.remove(Integer.valueOf(i3));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1414, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = this.g;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view = null;
        }
        C828190WUc c828190WUc = new C828190WUc(view);
        View view3 = this.g;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view3 = null;
        }
        c828190WUc.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qo2);
        View view4 = this.g;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view4 = null;
        }
        c828190WUc.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2gr_res_0x7f0ab918);
        View view5 = this.g;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
        } else {
            view2 = view5;
        }
        c828190WUc.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tj__res_0x7f0a80b7);
        return c828190WUc;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C828190WUc c828190WUc = (C828190WUc) holder;
        LLLLLILLIL(c828190WUc.a);
        LLLLLILLIL(c828190WUc.c);
        C828200WUd c828200WUd = this.h.get(i);
        Intrinsics.checkNotNullExpressionValue(c828200WUd, "get(...)");
        C828200WUd c828200WUd2 = c828200WUd;
        if (this.l > 0) {
            Iterator<C828200WUd> it = this.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C828200WUd next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C828200WUd c828200WUd3 = next;
                if (c828200WUd3.e == -1 && c828200WUd2.a == c828200WUd3.a) {
                    c828200WUd2.c = c828200WUd3.c;
                    c828200WUd2.d = c828200WUd3.d;
                    c828200WUd2.e = i;
                    LinkedList<C828200WUd> linkedList = this.j;
                    linkedList.set(linkedList.indexOf(c828200WUd3), c828200WUd2);
                    this.k.add(Integer.valueOf(i));
                    this.l--;
                    LLLLJI().invoke(this.j);
                    break;
                }
            }
        }
        if (c828200WUd2.c) {
            c828190WUc.h2(c828200WUd2.d);
        } else {
            c828190WUc.i2();
        }
        String str = c828200WUd2.f;
        if (!TextUtils.equals(c828190WUc.d, str)) {
            c828190WUc.d = str;
            C1615720s2R.LIZJ(c828190WUc.a, str, LLLLIL() / 2, LLLLIL() / 2, 0);
        }
        if (this.f2368m) {
            LLLLJI().invoke(this.j);
            this.f2368m = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c828190WUc.itemView, new ACListenerS16S0200000_2(this, c828190WUc, 38));
        TextView textView = c828190WUc.b;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS1S0301000_2(i, this, c828200WUd2, c828190WUc, 0));
        }
    }

    public final boolean LLLLL(C828200WUd c828200WUd, C828190WUc c828190WUc, int i) {
        if (!c828200WUd.c && this.i >= this.b) {
            String strLJIIJJI = this.e;
            if (strLJIIJJI.length() == 0) {
                strLJIIJJI = C826900WPd.LJIIJJI(R.string.__res_0x7f1198ef, Integer.valueOf(this.b));
            }
            ToastUtil.LIZIZ(strLJIIJJI, 0);
            return false;
        }
        if (!c828200WUd.c) {
            this.i++;
            c828200WUd.c = true;
            c828200WUd.d = this.i;
            c828200WUd.e = i;
            this.j.add(c828200WUd);
            this.k.add(Integer.valueOf(i));
            c828190WUc.h2(this.i);
        }
        return true;
    }

    public C828180WUb(Context mContext, int i, ArrayList arrayList, Integer num, String limitText, Function1 function1) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(limitText, "limitText");
        this.a = mContext;
        this.b = i;
        this.c = 1.0d;
        this.d = num;
        this.e = limitText;
        this.f = function1;
        this.h = new ArrayList<>();
        this.j = new LinkedList<>();
        this.k = new ArrayList<>();
        if (arrayList != null) {
            this.l = arrayList.size();
            if (this.l > 0) {
                this.f2368m = true;
            }
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C828200WUd c828200WUd = (C828200WUd) next;
                C828200WUd c828200WUd2 = new C828200WUd(c828200WUd.a);
                c828200WUd2.f = c828200WUd.f;
                c828200WUd2.g = c828200WUd.g;
                c828200WUd2.i = c828200WUd.i;
                c828200WUd2.j = c828200WUd.j;
                c828200WUd2.c = c828200WUd.c;
                c828200WUd2.d = c828200WUd.d;
                c828200WUd2.e = -1;
                this.j.add(c828200WUd2);
                this.i++;
            }
        }
        final int i2 = 4;
        final int i3 = 2;
        final int i4 = 0;
        this.n = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.bytedance.android.gamecp.business.imagechoose.ImageChooseAdapter$mItemSize$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int screenWidth;
                C828180WUb c828180WUb = this.this$0;
                Integer num2 = c828180WUb.d;
                if (num2 != null) {
                    screenWidth = num2.intValue();
                } else {
                    screenWidth = UIUtils.getScreenWidth(c828180WUb.a);
                }
                return Integer.valueOf(((screenWidth - ((i2 - 1) * UtilityKotlinExtentionsKt.LIZJ(i3))) - (UtilityKotlinExtentionsKt.LIZJ(i4) * 2)) / i2);
            }
        });
    }
}
