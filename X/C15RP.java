package X;

import android.view.View;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.commentv3.data.CommentDataCenter;
import com.bytedance.android.shopping.commentv3.data.DataType;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.commentv3.data.MultiPicMode;
import com.bytedance.android.shopping.commentv3.data.TabTypeEnum;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RP {
    public CommentParams LIZ;
    public C20562315Ri LIZIZ;
    public Map<String, String> LJ;
    public boolean LJII;
    public final C20560315Qo LIZJ = new C20560315Qo();
    public final Map<String, String> LIZLLL = new LinkedHashMap();
    public final CommentDataCenter LJFF = new CommentDataCenter(this);
    public boolean LJI = true;

    public final int LIZ() {
        CommentParams commentParams = this.LIZ;
        if (commentParams != null) {
            return commentParams.getDataType();
        }
        return 0;
    }

    public C15RP() {
        String str = C359160Dvr.LIZ;
        this.LJII = System.currentTimeMillis() > ECSPService.INSTANCE.getLong(C359160Dvr.LIZIZ, 0L);
    }

    public final boolean LIZIZ() {
        CommentDataCenter commentDataCenter = this.LJFF;
        int iLIZ = commentDataCenter.LIZ.LIZ();
        if (iLIZ == DataType.PRODUCT.getType()) {
            return commentDataCenter.LJ;
        }
        if (iLIZ == DataType.SIMILAR.getType()) {
            return commentDataCenter.LJFF;
        }
        if (iLIZ == DataType.MIX.getType()) {
            if (!commentDataCenter.LJ) {
                if (commentDataCenter.LIZLLL() && commentDataCenter.LJFF) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (C621002Np.LIZIZ(this.LIZJ.LIZLLL.LIZ, "multi_pic_mode", MultiPicMode.LIST.getMode()) == MultiPicMode.PIC.getMode() && this.LIZJ.LIZIZ.LIZ()) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        CommentDataCenter commentDataCenter = this.LJFF;
        commentDataCenter.getClass();
        FetchFrom fetchFrom = FetchFrom.LOAD_MORE;
        FetchFrom.monitorInteractionStart$default(fetchFrom, false, 1, null);
        commentDataCenter.LIZ(false, commentDataCenter.LIZ.LIZJ.LIZIZ.LIZLLL(), commentDataCenter.LIZ.LIZJ.LIZIZ.LIZIZ(), fetchFrom);
    }

    public final void LJ(FetchFrom from) {
        Map mapLIZ;
        StatTagItem enterClickTagItem;
        long passedTagVersion;
        TabTypeEnum tabTypeEnum;
        Intrinsics.checkNotNullParameter(from, "from");
        int i = 14;
        View view = null;
        if (from == FetchFrom.INIT) {
            C192174100b.LIZ();
            CommentParams commentParams = this.LIZ;
            if (commentParams != null && (enterClickTagItem = commentParams.getEnterClickTagItem()) != null && (!enterClickTagItem.isStat() || ECSettingKeys.getECOM_TOP_COMMENT_ID_CONTROL())) {
                CommentParams commentParams2 = this.LIZ;
                if (commentParams2 != null) {
                    passedTagVersion = commentParams2.getPassedTagVersion();
                } else {
                    passedTagVersion = 0;
                }
                long id = enterClickTagItem.getId();
                String name = enterClickTagItem.getTagName();
                long sentiment = enterClickTagItem.getSentiment();
                if (enterClickTagItem.isStat()) {
                    tabTypeEnum = TabTypeEnum.TAB;
                } else {
                    tabTypeEnum = TabTypeEnum.TAG;
                }
                int type = tabTypeEnum.getType();
                Intrinsics.checkNotNullParameter(name, "name");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", String.valueOf(id));
                linkedHashMap.put("name", name);
                linkedHashMap.put("sentiment", Long.valueOf(sentiment));
                linkedHashMap.put("tag_type", Integer.valueOf(type));
                linkedHashMap.put("tag_version", Long.valueOf(passedTagVersion));
                mapLIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected_tab", linkedHashMap));
            } else {
                mapLIZ = C192174100b.LIZ();
            }
            SlcCommonAction slcCommonActionLIZ = C15RR.LIZ(mapLIZ);
            C20562315Ri c20562315Ri = this.LIZIZ;
            if (c20562315Ri != null) {
                c20562315Ri.LIZ(new C20562215Rh(slcCommonActionLIZ, view, i));
            }
        } else if (from == FetchFrom.SKU_SWITCH) {
            SlcCommonAction slcCommonActionLIZ2 = C15RR.LIZ(C192174100b.LIZ());
            C20562315Ri c20562315Ri2 = this.LIZIZ;
            if (c20562315Ri2 != null) {
                c20562315Ri2.LIZ(new C20562215Rh(slcCommonActionLIZ2, view, i));
            }
        }
        CommentDataCenter commentDataCenter = this.LJFF;
        commentDataCenter.getClass();
        commentDataCenter.LIZLLL = 0L;
        commentDataCenter.LIZIZ = 0L;
        commentDataCenter.LIZJ = 0L;
        commentDataCenter.LJ = true;
        commentDataCenter.LJFF = true;
        commentDataCenter.LJIIL.postValue(null);
        commentDataCenter.LIZ(true, commentDataCenter.LIZ.LIZJ.LIZIZ.LIZLLL(), commentDataCenter.LIZ.LIZJ.LIZIZ.LIZIZ(), from);
    }
}
