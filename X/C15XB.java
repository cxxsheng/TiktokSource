package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaStyle;
import com.ss.android.ugc.aweme.poi.player.ui.PoiInnerLynxView;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15XB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XB extends RecyclerView.Adapter<C15XK> {
    public final C15XE a;
    public final C15XN b;
    public final List<C15XK> c;
    public String d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C15X9> listLIZLLL;
        C15XF c15xfLIZLLL = this.a.LIZLLL();
        if (c15xfLIZLLL != null && (listLIZLLL = c15xfLIZLLL.LIZLLL()) != null) {
            return listLIZLLL.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<C15X9> listLIZLLL;
        C15X9 c15x9;
        C20577015Wz c20577015WzLIZLLL;
        C15XF c15xfLIZLLL = this.a.LIZLLL();
        if (c15xfLIZLLL == null || (listLIZLLL = c15xfLIZLLL.LIZLLL()) == null || (c15x9 = listLIZLLL.get(i)) == null || (c20577015WzLIZLLL = c15x9.LIZLLL()) == null || c20577015WzLIZLLL.LJ() != PoiMediaStyle.POI_MEDIA_VR_MODEL.getStyle()) {
            return 1;
        }
        return 2;
    }

    public C15XB(C15XE openMediaData, C15XN c15xn) {
        Intrinsics.checkNotNullParameter(openMediaData, "openMediaData");
        this.a = openMediaData;
        this.b = c15xn;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<C15X9> listLIZLLL;
        C15X9 c15x9;
        C15XK holder = (C15XK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C15XF c15xfLIZLLL = this.a.LIZLLL();
        if (c15xfLIZLLL != null && (listLIZLLL = c15xfLIZLLL.LIZLLL()) != null && (c15x9 = listLIZLLL.get(i)) != null) {
            holder.h2(this.a.LJ(), c15x9, i, this.a.LIZLLL().LIZ(), this.a.LJII(), this.a.LIZ());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        C15XK c15xc;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2990, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                c15xc = new C15XC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            } else {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2912, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                final C15XN c15xn = this.b;
                c15xc = new C15XK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, c15xn) { // from class: X.15XD
                    public final View b;
                    public final RelativeLayout c;
                    public final PoiInnerLynxView d;

                    @Override // X.C15XK
                    public final void i2() {
                        PoiInnerLynxView poiInnerLynxView = this.d;
                        poiInnerLynxView.getClass();
                        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                        Cube.LJIIL(poiInnerLynxView.a);
                    }

                    @Override // X.C15XK
                    public final void onCreate() {
                        View viewCreateView;
                        C15XH c15xh = this.a;
                        if (c15xh != null && (viewCreateView = c15xh.createView(this.c)) != null) {
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                            layoutParams.addRule(12);
                            this.c.addView(viewCreateView, layoutParams);
                        }
                        this.b.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS919S0100000_35(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"), 0}, 155)));
                        this.d.LIZJ();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, c15xn);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.tyq);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.tx7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.tx9);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.d = (PoiInnerLynxView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    }

                    @Override // X.C15XK
                    public final void h2(int i2, C15X9 playItem, int i3, String str, JsonObject jsonObject, JsonObject jsonObject2) {
                        Intrinsics.checkNotNullParameter(playItem, "playItem");
                        PoiInnerLynxView poiInnerLynxView = this.d;
                        poiInnerLynxView.b = jsonObject;
                        poiInnerLynxView.c = jsonObject2;
                        poiInnerLynxView.LIZ(playItem.LIZ());
                        C15XH c15xh = this.a;
                        if (c15xh != null) {
                            c15xh.LJFF();
                            c15xh.LIZLLL(jsonObject);
                            c15xh.LJII(jsonObject2);
                            c15xh.LIZIZ(playItem);
                        }
                    }
                };
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2990, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            c15xc = new C15XC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.b);
        }
        ((ArrayList) this.c).add(c15xc);
        c15xc.onCreate();
        return c15xc;
    }
}
