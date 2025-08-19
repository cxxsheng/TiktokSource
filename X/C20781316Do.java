package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20781316Do extends BaseAdapter<Aweme> {
    public final String A;
    public final String B;
    public final Function0<Unit> C;
    public final List<Integer> D = new ArrayList();
    public Function1<? super Integer, Unit> E;
    public String F;
    public final String x;
    public final Integer y;
    public final Integer z;

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d5 A[PHI: r11
      0x01d5: PHI (r11v31 com.ss.android.ugc.aweme.poi.model.PoiSpuStruct) = (r11v25 com.ss.android.ugc.aweme.poi.model.PoiSpuStruct), (r11v32 com.ss.android.ugc.aweme.poi.model.PoiSpuStruct) binds: [B:148:0x031e, B:102:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0a61  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0ad9  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0aea  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0af7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bf  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20781316Do.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        int i2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Integer num6 = this.y;
        if (num6 != null && num6.intValue() == 0 && (num5 = this.z) != null && num5.intValue() == 0) {
            i2 = R.layout.__res_0x7f0d29a4;
        } else {
            Integer num7 = this.y;
            if (num7 != null && num7.intValue() == 0 && (num4 = this.z) != null && num4.intValue() == 1) {
                i2 = R.layout.__res_0x7f0d29a5;
            } else {
                Integer num8 = this.y;
                if (num8 != null && num8.intValue() == 1 && (num3 = this.z) != null && num3.intValue() == 0) {
                    i2 = R.layout.__res_0x7f0d29a6;
                } else {
                    Integer num9 = this.y;
                    if (num9 != null && num9.intValue() == 1 && (num2 = this.z) != null && num2.intValue() == 1) {
                        i2 = R.layout.__res_0x7f0d29a7;
                    } else {
                        Integer num10 = this.y;
                        if (num10 != null && num10.intValue() == 2 && (num = this.z) != null && num.intValue() == 0) {
                            i2 = R.layout.__res_0x7f0d29a8;
                        } else {
                            i2 = R.layout.__res_0x7f0d29a9;
                        }
                    }
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Integer num11 = this.y;
        if (num11 != null) {
            if (num11.intValue() == 0) {
                return new C20781516Dq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.F, this.x, this.A, this.B, this.D, this.z, this.E);
            }
            if (num11.intValue() == 1) {
                return new C20781416Dp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.F, this.x, this.A, this.B, this.D, this.E, this.C);
            }
        }
        return new C20781216Dn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.F, this.x, this.A, this.B, this.D, this.E, this.C);
    }

    public C20781316Do(String str, Integer num, Integer num2, String str2, String str3, Function0<Unit> function0) {
        this.x = str;
        this.y = num;
        this.z = num2;
        this.A = str2;
        this.B = str3;
        this.C = function0;
    }
}
