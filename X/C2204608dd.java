package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2204608dd extends AbstractC2341881Gf1<C1043503vq> {
    public C1GS9 LIZIZ;
    public Context LIZJ;

    public C2204608dd(C1GS9 c1gs9) {
        this.LIZIZ = c1gs9;
    }

    @Override // X.AbstractC2341881Gf1
    public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        C1GS9 c1gs9 = this.LIZIZ;
        if (c1gs9 != null && c1gs9.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2341881Gf1
    public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        this.LIZJ = context;
        return new C1043503vq(context);
    }

    @Override // X.AbstractC2341881Gf1
    public final void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment, int i, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        boolean z;
        int size;
        String str;
        int size2;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1GS9 c1gs9 = this.LIZIZ;
        if (c1gs9 != null && Intrinsics.areEqual((Object) c1gs9.LIZIZ, (Object) 2)) {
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
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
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
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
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
        C1043503vq c1043503vq = (C1043503vq) this.LIZ;
        if (c1043503vq != null) {
            c1043503vq.getTitle().setText(str);
        }
    }
}
