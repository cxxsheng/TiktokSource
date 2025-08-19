package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHalfScreenSkuFragment;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15V6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15V6 {
    public static void LIZ(FragmentManager fragmentManager, List skuInfoList, Map preSelectSkuInfo, Function1 function1, Function1 function12, String str, CommentParams commentParams, C20562315Ri c20562315Ri) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(skuInfoList, "skuInfoList");
        Intrinsics.checkNotNullParameter(preSelectSkuInfo, "preSelectSkuInfo");
        CommentHalfScreenSkuFragment commentHalfScreenSkuFragment = new CommentHalfScreenSkuFragment();
        commentHalfScreenSkuFragment.setSkuInfoList(skuInfoList);
        commentHalfScreenSkuFragment.setCommentTitleChangeCB(function1);
        commentHalfScreenSkuFragment.setConfirmSkuCB(function12);
        commentHalfScreenSkuFragment.setPreSelectSkuInfo(preSelectSkuInfo);
        commentHalfScreenSkuFragment.setProductTitle(str);
        commentHalfScreenSkuFragment.setCommentParams(commentParams);
        commentHalfScreenSkuFragment.setActionContext(c20562315Ri);
        commentHalfScreenSkuFragment.show(fragmentManager, "comment_sku_fragment");
    }
}
