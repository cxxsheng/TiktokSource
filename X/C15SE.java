package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.comment.data.CommentCacheManagerOld;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentStatIdEnum;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS104S0210000_42;
import kotlin.jvm.internal.ALambdaS618S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15SE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SE {
    public final CommentViewModel LIZ;
    public final CommentCacheManagerOld LIZIZ;
    public C15SI LIZJ;
    public C15SI LIZLLL;
    public C15Q7 LJ;
    public String LJFF;
    public final MutableLiveData<C15SJ> LJI;
    public StatTagItem LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;

    public final boolean LIZ() {
        return this.LIZ.LJIIL();
    }

    public final boolean LIZLLL() {
        C15SI c15si = this.LIZJ;
        if (c15si != null && c15si.LIZIZ) {
            return true;
        }
        C15SI c15si2 = this.LIZLLL;
        if (c15si2 == null || !c15si2.LIZIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        if (this.LIZ.y) {
            C15SI c15si = this.LIZJ;
            if (c15si == null || c15si.LJFF == null) {
                C15SI c15si2 = this.LIZLLL;
                if (c15si2 != null && c15si2.LJFF != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15SE.LJIIIIZZ():void");
    }

    public C15SE(CommentViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new CommentCacheManagerOld();
        new MutableLiveData();
        new MutableLiveData();
        this.LJI = new MutableLiveData<>();
        new LinkedHashMap();
        this.LJII = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
        this.LJIIJ = true;
        this.LJIILJJIL = true;
        this.LJIILL = true;
    }

    public final void LJII(StatTagItem curCheckedTagItem, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
        if (this.LJII.getId() == curCheckedTagItem.getId() && Intrinsics.areEqual(this.LJII.getName(), curCheckedTagItem.getName()) && !z) {
            z2 = false;
        } else {
            z2 = true;
            this.LJIILLIIL = 0L;
            this.LJIIZILJ = 0L;
            this.LJIILJJIL = true;
            this.LJIILL = true;
        }
        int dataType = this.LIZ.getDataType();
        if (dataType != 0) {
            if (dataType != 1) {
                if (dataType == 2) {
                    if (this.LJIIJ) {
                        this.LJIIJ = false;
                        LIZIZ(curCheckedTagItem, z2);
                        LIZJ(curCheckedTagItem, z2);
                        return;
                    } else if (this.LJIILJJIL) {
                        LIZIZ(curCheckedTagItem, z2);
                        return;
                    } else {
                        LIZJ(curCheckedTagItem, z2);
                        return;
                    }
                }
                return;
            }
            if (this.LJIILL) {
                LIZJ(curCheckedTagItem, z2);
                return;
            }
            return;
        }
        if (this.LJIILJJIL) {
            LIZIZ(curCheckedTagItem, z2);
        }
    }

    public final void LIZJ(StatTagItem curCheckedTagItem, boolean z) throws JSONException {
        long id;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        Long longOrNull;
        Long longOrNull2;
        String shopId;
        Long longOrNull3;
        Long longOrNull4;
        Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
        long id2 = -1;
        if (curCheckedTagItem.isStat()) {
            id = curCheckedTagItem.getId();
        } else {
            id = -1;
        }
        if (!curCheckedTagItem.isStat()) {
            id2 = curCheckedTagItem.getId();
        }
        this.LJII = curCheckedTagItem;
        String productId = this.LIZ.getProductId();
        if (productId != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(productId)) != null) {
            jLongValue = longOrNull4.longValue();
        } else {
            jLongValue = 0;
        }
        long j = this.LJIIZILJ;
        CommentViewModel commentViewModel = this.LIZ;
        long j2 = commentViewModel.v;
        CommentParams commentParams = commentViewModel.b;
        if (commentParams != null && (shopId = commentParams.getShopId()) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(shopId)) != null) {
            jLongValue2 = longOrNull3.longValue();
        } else {
            jLongValue2 = 0;
        }
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZJ)) != null) {
            jLongValue3 = longOrNull2.longValue();
        } else {
            jLongValue3 = 0;
        }
        String strLIZJ2 = this.LIZ.LIZJ();
        if (strLIZJ2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZJ2)) != null) {
            longOrNull.longValue();
        }
        String strLJJJJIZL = this.LIZ.LJJJJIZL();
        C0DMN.LIZ.getClass();
        boolean zLIZIZ = C0DMN.LIZIZ();
        C15SO c15so = new C15SO();
        c15so.LIZIZ();
        c15so.LIZ(Boolean.FALSE);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c15so);
        CommentViewModel commentViewModel2 = this.LIZ;
        boolean z2 = commentViewModel2.d;
        int i = commentViewModel2.s;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_type", this.LIZ.getDataType());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        this.LIZIZ.LIZLLL(new C20564415Sd(jLongValue, jLongValue3, jLongValue2, strLJJJJIZL, zLIZIZ, j, j2, id, id2, i, null, z2, 0, 1, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, listMutableListOf, 0L, 559104), false, new ALambdaS104S0210000_42(this, z, curCheckedTagItem, 1));
    }

    public final void LJI(StatTagItem curCheckedTagItem, boolean z) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        Long longOrNull;
        String shopId;
        Long longOrNull2;
        Long longOrNull3;
        Long longOrNull4;
        Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
        CommentCacheManagerOld commentCacheManagerOld = this.LIZIZ;
        String productId = this.LIZ.getProductId();
        if (productId != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(productId)) != null) {
            jLongValue = longOrNull4.longValue();
        } else {
            jLongValue = 0;
        }
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZJ)) != null) {
            jLongValue2 = longOrNull3.longValue();
        } else {
            jLongValue2 = 0;
        }
        CommentParams commentParams = this.LIZ.b;
        if (commentParams != null && (shopId = commentParams.getShopId()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(shopId)) != null) {
            jLongValue3 = longOrNull2.longValue();
        } else {
            jLongValue3 = 0;
        }
        String strLIZJ2 = this.LIZ.LIZJ();
        if (strLIZJ2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZJ2)) != null) {
            jLongValue4 = longOrNull.longValue();
        } else {
            jLongValue4 = 0;
        }
        String strLJJJJIZL = this.LIZ.LJJJJIZL();
        C0DMN.LIZ.getClass();
        commentCacheManagerOld.LJ(new C20564915Si(jLongValue, jLongValue2, jLongValue3, jLongValue4, strLJJJJIZL, CommentStatIdEnum.ALL.getStatId(), C0DMN.LIZIZ(), ""), false, new ALambdaS618S0200000_42(curCheckedTagItem, this, 0));
        LJII(curCheckedTagItem, z);
    }

    public final void LIZIZ(StatTagItem curCheckedTagItem, boolean z) {
        long id;
        long jLongValue;
        long j;
        long jLongValue2;
        long jLongValue3;
        List<String> topCommentIds;
        int showOrderStat;
        CommentParams commentParams;
        Long longOrNull;
        Long longOrNull2;
        String shopId;
        Long longOrNull3;
        Long longOrNull4;
        Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
        long id2 = -1;
        if (curCheckedTagItem.isStat()) {
            id = curCheckedTagItem.getId();
        } else {
            id = -1;
        }
        if (!curCheckedTagItem.isStat()) {
            id2 = curCheckedTagItem.getId();
        }
        this.LJII = curCheckedTagItem;
        String productId = this.LIZ.getProductId();
        if (productId != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(productId)) != null) {
            jLongValue = longOrNull4.longValue();
        } else {
            jLongValue = 0;
        }
        long j2 = this.LJIILLIIL;
        if (!this.LJIIJJI) {
            j = 10;
        } else {
            j = this.LIZ.v;
        }
        CommentParams commentParams2 = this.LIZ.b;
        if (commentParams2 != null && (shopId = commentParams2.getShopId()) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(shopId)) != null) {
            jLongValue2 = longOrNull3.longValue();
        } else {
            jLongValue2 = 0;
        }
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZJ)) != null) {
            jLongValue3 = longOrNull2.longValue();
        } else {
            jLongValue3 = 0;
        }
        String strLIZJ2 = this.LIZ.LIZJ();
        if (strLIZJ2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZJ2)) != null) {
            longOrNull.longValue();
        }
        String strLJJJJIZL = this.LIZ.LJJJJIZL();
        C0DMN.LIZ.getClass();
        boolean zLIZIZ = C0DMN.LIZIZ();
        C15SO c15so = new C15SO();
        c15so.LIZIZ();
        c15so.LIZ(Boolean.FALSE);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c15so);
        if (this.LJIILLIIL == 0 && this.LJIIIZ && (commentParams = this.LIZ.b) != null) {
            topCommentIds = commentParams.getTopCommentIds();
        } else {
            topCommentIds = null;
        }
        CommentParams commentParams3 = this.LIZ.b;
        if (commentParams3 != null) {
            showOrderStat = commentParams3.getShowOrderStat();
        } else {
            showOrderStat = 0;
        }
        CommentViewModel commentViewModel = this.LIZ;
        this.LIZIZ.LIZLLL(new C20564415Sd(jLongValue, jLongValue3, jLongValue2, strLJJJJIZL, zLIZIZ, j2, j, id, id2, commentViewModel.s, topCommentIds, commentViewModel.d, showOrderStat, 0, null, listMutableListOf, 0L, 722944), false, new ALambdaS104S0210000_42(this, z, curCheckedTagItem, 0));
    }

    public final void LJFF(boolean z, boolean z2, StatTagItem curCheckedTagItem) {
        List<CommentNodeVO> list;
        List<CommentNodeVO> list2;
        Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO = null;
        if (!z) {
            ArrayList arrayList = new ArrayList();
            C15SI c15si = this.LIZJ;
            if (c15si != null && (list2 = c15si.LIZ) != null) {
                arrayList.addAll(list2);
            }
            C15SI c15si2 = this.LIZJ;
            if (c15si2 != null) {
                promotionProductCommentSurveyDTO = c15si2.LJFF;
            }
            this.LIZJ = new C15SI(arrayList, false, LoadState.FAIL, !z2 ? 1 : 0, null, curCheckedTagItem.isStat(), -1, promotionProductCommentSurveyDTO, 0L, 1574);
        } else {
            ArrayList arrayList2 = new ArrayList();
            C15SI c15si3 = this.LIZLLL;
            if (c15si3 != null && (list = c15si3.LIZ) != null) {
                arrayList2.addAll(list);
            }
            C15SI c15si4 = this.LIZLLL;
            if (c15si4 != null) {
                promotionProductCommentSurveyDTO = c15si4.LJFF;
            }
            this.LIZLLL = new C15SI(arrayList2, false, LoadState.FAIL, !z2 ? 1 : 0, null, curCheckedTagItem.isStat(), 0, promotionProductCommentSurveyDTO, 0L, 1700);
        }
        LJIIIIZZ();
    }
}
