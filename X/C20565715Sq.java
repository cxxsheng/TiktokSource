package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentTabTypeEnum;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.viewholder.CommentSliceCardVH;
import com.bytedance.android.shopping.anchorv3.commentv2.view.CommentFilterCardView;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15Sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20565715Sq extends CommentSliceCardVH<CommentFilterCardView> {
    public static boolean o;
    public final InterfaceC20558415Pv g;
    public final View h;
    public final C15TM i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Integer, Unit> f4173m;
    public List<? extends Object> n;

    public final void l2() {
        int iRoundToInt;
        int i;
        String businessType;
        String str;
        if (this.l <= 0) {
            return;
        }
        CommentParams commentParamsLJI = this.a.LJI();
        if (commentParamsLJI != null && commentParamsLJI.isTagRevisionPlusStyle3()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt((this.l - j2(2)) / j2(38));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt((this.l - j2(4)) / j2(40));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.j) {
            i = 3;
        } else {
            i = iRoundToInt;
        }
        linkedHashMap.put("fold_lines", Integer.valueOf(i));
        linkedHashMap.put("expand_lines", Integer.valueOf(iRoundToInt));
        CommentParams commentParamsLJI2 = this.a.LJI();
        if (commentParamsLJI2 == null || (businessType = commentParamsLJI2.getBusinessType()) == null) {
            businessType = "";
        }
        linkedHashMap.put("business_type", businessType);
        if (this.j) {
            if (!this.i.LIZ) {
                str = "expand";
            } else {
                str = "close";
            }
        } else {
            str = "none";
        }
        linkedHashMap.put("component_type", str);
        this.a.LJJIJL(linkedHashMap);
        Map map = (Map) this.f.getValue();
        if (map != null) {
            map.putAll(linkedHashMap);
        }
    }

    public final void m2(int i) {
        int maxFoldLines;
        String str;
        CommentParams commentParamsLJI = this.a.LJI();
        if (commentParamsLJI != null) {
            maxFoldLines = commentParamsLJI.getMaxFoldLines();
        } else {
            maxFoldLines = 3;
        }
        if (i <= maxFoldLines * 3) {
            int iCeil = (int) Math.ceil(i / 3.0f);
            InterfaceC20565515So interfaceC20565515So = this.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fold_lines", Integer.valueOf(iCeil));
            linkedHashMap.put("expand_lines", Integer.valueOf(iCeil));
            linkedHashMap.put("component_type", "none");
            interfaceC20565515So.LJJIJL(linkedHashMap);
            return;
        }
        int iCeil2 = (int) Math.ceil(i / 3.0f);
        InterfaceC20565515So interfaceC20565515So2 = this.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("fold_lines", Integer.valueOf(maxFoldLines));
        linkedHashMap2.put("expand_lines", Integer.valueOf(iCeil2));
        if (!this.i.LIZ) {
            str = "expand";
        } else {
            str = "close";
        }
        linkedHashMap2.put("component_type", str);
        interfaceC20565515So2.LJJIJL(linkedHashMap2);
    }

    public final void o2(List<? extends Object> list) {
        StatTagItem enterClickTagItem;
        CommentParams commentParamsLJI;
        int maxFoldLines;
        Long l;
        Integer num;
        if (o) {
            return;
        }
        o = true;
        CommentParams commentParamsLJI2 = this.a.LJI();
        if (commentParamsLJI2 != null && (enterClickTagItem = commentParamsLJI2.getEnterClickTagItem()) != null && !enterClickTagItem.isStat() && (commentParamsLJI = this.a.LJI()) != null && (maxFoldLines = commentParamsLJI.getMaxFoldLines()) > 0) {
            for (Object obj : list) {
                if (obj instanceof HashMap) {
                    Map map = (Map) obj;
                    Object obj2 = map.get("id");
                    if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
                        long jLongValue = l.longValue();
                        Object obj3 = map.get("tag_type");
                        if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null && num.intValue() == CommentTabTypeEnum.TAG.getType() && jLongValue == enterClickTagItem.getId() && Math.ceil((list.indexOf(obj) + 1) / 3.0f) > maxFoldLines) {
                            this.i.LIZ = false;
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014e A[PHI: r9
      0x014e: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String), (r9v3 java.lang.String) binds: [B:86:0x014b, B:71:0x0102, B:73:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(X.C15SL r11, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20565715Sq.k2(X.15SL, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20565715Sq(InterfaceC20565515So viewModel, C15PV c15pv, View itemView, InterfaceC20558415Pv interfaceC20558415Pv) {
        super(viewModel, c15pv, itemView);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = interfaceC20558415Pv;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zbu);
        this.i = new C15TM();
    }
}
