package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.NoticePopUp;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.comment.data.CommentCacheManagerOld;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS104S0210000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SF {
    public static final /* synthetic */ int LJJ = 0;
    public final CommentViewModelV2 LIZ;
    public final String LIZIZ;
    public C15SI LIZJ;
    public C15SI LIZLLL;
    public C15Q7 LJ;
    public CommentCacheManagerOld LJFF;
    public String LJI;
    public NoticePopUp LJII;
    public String LJIIIIZZ;
    public LynxCellData LJIIIZ;
    public LynxCellData LJIIJ;
    public final MutableLiveData<C15SJ> LJIIJJI;
    public final boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public long LJIJJLI;
    public long LJIL;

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
        if (this.LIZ.k) {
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

    public C15SF(CommentViewModelV2 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = "CommentDataManagerV2";
        new MutableLiveData();
        this.LJIIJJI = new MutableLiveData<>();
        new LinkedHashMap();
        this.LJIIL = true;
        this.LJIILIIL = true;
        this.LJIILJJIL = true;
        this.LJIILL = true;
        this.LJIJI = true;
        this.LJIJJ = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom r23) {
        /*
            Method dump skipped, instructions count: 1157
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15SF.LJII(com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom):void");
    }

    public final void LJFF(boolean z, boolean z2, CommentRefreshFrom commentRefreshFrom) {
        List<CommentNodeVO> list;
        List<CommentNodeVO> list2;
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
            this.LIZJ = new C15SI(arrayList, false, LoadState.FAIL, !z2 ? 1 : 0, commentRefreshFrom, false, -1, promotionProductCommentSurveyDTO, 0L, 1606);
            this.LJIILLIIL = true;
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
            this.LIZLLL = new C15SI(arrayList2, false, LoadState.FAIL, !z2 ? 1 : 0, commentRefreshFrom, false, 0, promotionProductCommentSurveyDTO, 0L, 1732);
            this.LJIIZILJ = true;
        }
        LJII(commentRefreshFrom);
    }

    public final void LIZIZ(StatTagItem statTagItem, StatTagItem statTagItem2, CommentRefreshFrom commentRefreshFrom, boolean z) {
        long j;
        List<String> topCommentIds;
        String extraStr;
        CommentParams commentParams;
        this.LJIILLIIL = false;
        Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
        C15SC.LIZ(commentRefreshFrom.getPerfMobKey()).LJFF = System.currentTimeMillis();
        CommentViewModelV2 commentViewModelV2 = this.LIZ;
        CommentParams commentParams2 = commentViewModelV2.u;
        String strLJJJJIZL = commentViewModelV2.LJJJJIZL();
        boolean z2 = this.LJIILIIL;
        if (z2) {
            j = 10;
        } else {
            j = this.LIZ.g;
        }
        long j2 = this.LJIJJLI;
        long tagVersion = 0;
        if (j2 == 0 && z2 && (commentParams = this.LIZ.u) != null) {
            topCommentIds = commentParams.getTopCommentIds();
        } else {
            topCommentIds = null;
        }
        CommentParams commentParams3 = this.LIZ.u;
        if (commentParams3 == null || (extraStr = commentParams3.getExtraStr(null)) == null) {
            extraStr = "";
        }
        CommentViewModelV2 commentViewModelV22 = this.LIZ;
        int i = commentViewModelV22.h;
        if (!commentViewModelV22.j.isStat()) {
            tagVersion = this.LIZ.j.getTagVersion();
        }
        C20564415Sd c20564415SdLIZ = C15SH.LIZ(commentParams2, strLJJJJIZL, j, statTagItem, statTagItem2, j2, topCommentIds, extraStr, false, i, tagVersion);
        CommentCacheManagerOld commentCacheManagerOld = this.LJFF;
        if (commentCacheManagerOld != null) {
            commentCacheManagerOld.LIZLLL(c20564415SdLIZ, false, new ALambdaS104S0210000_42(commentRefreshFrom, this, z, 2));
        }
    }

    public final void LIZJ(StatTagItem statTagItem, StatTagItem statTagItem2, CommentRefreshFrom commentRefreshFrom, boolean z) {
        long j;
        String extraStr;
        long tagVersion;
        this.LJIIZILJ = false;
        Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
        C15SC.LIZ(commentRefreshFrom.getPerfMobKey()).LJII = System.currentTimeMillis();
        if (C0DSK.LIZJ() && this.LJIILJJIL) {
            j = 10;
        } else {
            j = this.LIZ.g;
        }
        CommentViewModelV2 commentViewModelV2 = this.LIZ;
        CommentParams commentParams = commentViewModelV2.u;
        String strLJJJJIZL = commentViewModelV2.LJJJJIZL();
        long j2 = this.LJIL;
        CommentParams commentParams2 = this.LIZ.u;
        if (commentParams2 == null || (extraStr = commentParams2.getExtraStr(null)) == null) {
            extraStr = "";
        }
        CommentViewModelV2 commentViewModelV22 = this.LIZ;
        int i = commentViewModelV22.h;
        if (commentViewModelV22.j.isStat()) {
            tagVersion = 0;
        } else {
            tagVersion = this.LIZ.j.getTagVersion();
        }
        C20564415Sd c20564415SdLIZ = C15SH.LIZ(commentParams, strLJJJJIZL, j, statTagItem, statTagItem2, j2, null, extraStr, true, i, tagVersion);
        CommentCacheManagerOld commentCacheManagerOld = this.LJFF;
        if (commentCacheManagerOld != null) {
            commentCacheManagerOld.LIZLLL(c20564415SdLIZ, false, new ALambdaS104S0210000_42(commentRefreshFrom, this, z, 3));
        }
    }

    public final void LJI(StatTagItem statTagItem, StatTagItem statTagItem2, CommentRefreshFrom commentRefreshFrom, boolean z) {
        ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryToFetchCommentList(),");
        sb.append(statTagItem.getId());
        sb.append(',');
        sb.append(statTagItem2.getId());
        sb.append(',');
        sb.append(z);
        sb.append(',');
        sb.append(commentRefreshFrom.getFrom());
        eCommerceLogUtil.iForCommentScene(str, StringBuilderCache.release(sb));
        if (z) {
            this.LJIJJLI = 0L;
            this.LJIL = 0L;
            this.LJIJI = true;
            this.LJIJJ = true;
        }
        int dataType = this.LIZ.getDataType();
        if (dataType != 0) {
            if (dataType != 1) {
                if (dataType == 2) {
                    if (this.LJIILL) {
                        this.LJIILL = false;
                        LIZIZ(statTagItem, statTagItem2, commentRefreshFrom, z);
                        LIZJ(statTagItem, statTagItem2, commentRefreshFrom, z);
                        return;
                    } else if (this.LJIJI) {
                        LIZIZ(statTagItem, statTagItem2, commentRefreshFrom, z);
                        return;
                    } else {
                        LIZJ(statTagItem, statTagItem2, commentRefreshFrom, z);
                        return;
                    }
                }
                return;
            }
            if (this.LJIJJ) {
                LIZJ(statTagItem, statTagItem2, commentRefreshFrom, z);
                return;
            }
            return;
        }
        if (this.LJIJI) {
            LIZIZ(statTagItem, statTagItem2, commentRefreshFrom, z);
        }
    }
}
