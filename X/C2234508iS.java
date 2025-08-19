package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2234508iS extends AbstractC2341871Gf0<C1043603vr> {
    public C1GSS LIZIZ;
    public Context LIZJ;

    public C2234508iS(C1GSS c1gss) {
        this.LIZIZ = c1gss;
    }

    @Override // X.AbstractC2341871Gf0
    public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        C1GSS c1gss = this.LIZIZ;
        if (c1gss != null && c1gss.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2341871Gf0
    public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        this.LIZJ = context;
        return new C1043603vr(context);
    }

    @Override // X.AbstractC2341871Gf0
    public final void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment, int i, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        boolean z;
        int size;
        String str;
        int size2;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1GSS c1gss = this.LIZIZ;
        if (c1gss != null && Intrinsics.areEqual((Object) c1gss.LIZIZ, (Object) 2)) {
            z = true;
        } else {
            z = false;
        }
        Context context = null;
        if (z) {
            Context context2 = this.LIZJ;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            }
            String string = context.getString(R.string.__res_0x7f11525d);
            Intrinsics.checkNotNullExpressionValue(string, "mContext.getString(R.str…ife_coupon_product_count)");
            Object[] objArr = new Object[1];
            List<LiveGoodsShelvesCard> card_list = liveGoodsShelvesResponse.getCard_list();
            if (card_list != null) {
                size2 = card_list.size();
            } else {
                size2 = 0;
            }
            objArr[0] = Integer.valueOf(size2);
            str = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            Context context3 = this.LIZJ;
            if (context3 != null) {
                context = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            }
            String string2 = context.getString(R.string.__res_0x7f115263);
            Intrinsics.checkNotNullExpressionValue(string2, "mContext.getString(R.str…ife_member_product_count)");
            Object[] objArr2 = new Object[1];
            List<LiveGoodsShelvesCard> card_list2 = liveGoodsShelvesResponse.getCard_list();
            if (card_list2 != null) {
                size = card_list2.size();
            } else {
                size = 0;
            }
            objArr2[0] = Integer.valueOf(size);
            str = String.format(string2, Arrays.copyOf(objArr2, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        C1043603vr c1043603vr = (C1043603vr) this.LIZ;
        if (c1043603vr != null) {
            c1043603vr.getTitle().setText(str);
        }
    }
}
