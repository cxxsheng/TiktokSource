package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271711Dp8 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final Function3<View, AbstractC2271651Dp2, Integer, Unit> b;
    public final List<AbstractC2271651Dp2> c;
    public C2219701BnR d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= this.c.size()) {
            return -4;
        }
        return -5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C2271641Dp1 c2271641Dp1;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C2271721Dp9) && (c2271641Dp1 = ((C2271721Dp9) holder).g) != null && !c2271641Dp1.LIZ) {
            c2271641Dp1.LIZ = true;
            String resultId = String.valueOf(c2271641Dp1.LIZIZ.getId());
            int i = c2271641Dp1.LIZJ;
            String searchId = c2271641Dp1.LJFF;
            String sessionId = c2271641Dp1.LJI;
            Intrinsics.checkNotNullParameter(resultId, "resultId");
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF = C2271821DpJ.LJFF();
            C19904312nW c19904312nW = new C19904312nW();
            c19904312nW.LIZJ("result_type", "live_ing");
            c19904312nW.LIZJ("result_id", resultId);
            c19904312nW.LIZ(i, "index");
            c19904312nW.LIZJ("search_id", searchId);
            c19904312nW.LIZJ("vs_session_id", sessionId);
            C2271821DpJ.LIZ().LJFF();
            c19904312nW.LIZJ("vs_entrance_type", "trending_line");
            Map<String, String> map = c19904312nW.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            interfaceC2271681Dp5LJFF.onEventV3("visual_search_result_show", map);
            String searchId2 = c2271641Dp1.LJFF;
            String sessionId2 = c2271641Dp1.LJI;
            Intrinsics.checkNotNullParameter(searchId2, "searchId");
            Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
            InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF2 = C2271821DpJ.LJFF();
            C19904312nW c19904312nW2 = new C19904312nW();
            c19904312nW2.LIZJ("search_id", searchId2);
            c19904312nW2.LIZJ("vs_session_id", sessionId2);
            c19904312nW2.LIZJ("enter_from_merge", "visual_search_result");
            c19904312nW2.LIZJ("enter_method", "live_cell");
            Map<String, String> map2 = c19904312nW2.LIZ;
            Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
            interfaceC2271681Dp5LJFF2.onEventV3("livesdk_live_show", map2);
        }
    }

    public C2271711Dp8(Context context, Function3 itemClickListener) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = context;
        this.b = itemClickListener;
        this.c = arrayList;
        this.e = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup container, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        if (i != -5) {
            if (i == -4) {
                C2219701BnR c2219701BnR = new C2219701BnR(this, new C2219641BnL(this.a));
                this.d = c2219701BnR;
                return c2219701BnR;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrong type:");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "<this>");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1eaa, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2271721Dp9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0129  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2271711Dp8.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
