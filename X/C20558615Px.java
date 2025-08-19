package X;

import android.content.Context;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag.CommentTagUI;
import com.bytedance.android.shopping.widget.flow.TagFlowLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20558615Px implements InterfaceC616160NzP {
    public final /* synthetic */ List<StatTagItem> LIZ;
    public final /* synthetic */ CommentTagUI LIZIZ;
    public final /* synthetic */ StatTagItem LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ TagFlowLayout LJ;

    public C20558615Px(List<StatTagItem> list, CommentTagUI commentTagUI, StatTagItem statTagItem, boolean z, TagFlowLayout tagFlowLayout) {
        this.LIZ = list;
        this.LIZIZ = commentTagUI;
        this.LIZJ = statTagItem;
        this.LIZLLL = z;
        this.LJ = tagFlowLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC616160NzP
    public final void LIZ(int i) {
        StatTagItem statTagItem;
        List list;
        String strLJJJJIZL;
        Map map;
        C15Q7 c15q7LJIL;
        Map<String, String> map2;
        AbstractC616150NzO adapter;
        CommentViewModelV2 commentViewModelV2LJI;
        C15Q7 c15q7LJIL2;
        StatTagItem statTagItem2;
        CommentViewModelV2 commentViewModelV2LJI2;
        StatTagItem statTagItem3 = this.LIZ.get(i);
        CommentTagUI commentTagUI = this.LIZIZ;
        StatTagItem statTagItem4 = this.LIZJ;
        commentTagUI.getClass();
        boolean z = false;
        if (statTagItem3.getId() == statTagItem4.getId() && Intrinsics.areEqual(statTagItem3.getName(), statTagItem4.getName())) {
            statTagItem = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
            statTagItem.setStat(false);
        } else {
            statTagItem = statTagItem3;
        }
        BaseCommentLogic baseCommentLogic = this.LIZIZ.b;
        List list2 = null;
        if (baseCommentLogic != null && (commentViewModelV2LJI = baseCommentLogic.LJI()) != null && (c15q7LJIL2 = commentViewModelV2LJI.LJIL()) != null) {
            c15q7LJIL2.LIZIZ = statTagItem;
            CommentViewModelV2 commentViewModelV2LJI3 = baseCommentLogic.LJI();
            if (commentViewModelV2LJI3 != null) {
                commentViewModelV2LJI3.LJJJJL(c15q7LJIL2);
            }
            CommentViewModelV2 commentViewModelV2LJI4 = baseCommentLogic.LJI();
            if (commentViewModelV2LJI4 != null && commentViewModelV2LJI4.f7013m && (commentViewModelV2LJI2 = baseCommentLogic.LJI()) != null) {
                commentViewModelV2LJI2.f7013m = false;
            }
            CommentViewModelV2 commentViewModelV2LJI5 = baseCommentLogic.LJI();
            if (commentViewModelV2LJI5 != null) {
                CommentViewModelV2 commentViewModelV2LJI6 = baseCommentLogic.LJI();
                if (commentViewModelV2LJI6 == null || (statTagItem2 = commentViewModelV2LJI6.i) == null) {
                    statTagItem2 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                }
                CommentRefreshFrom commentRefreshFrom = CommentRefreshFrom.TAG_CHANGED;
                CommentRefreshFrom.monitorInteractionStart$default(commentRefreshFrom, statTagItem, false, 2, null);
                commentViewModelV2LJI5.LJJIIZI(statTagItem2, statTagItem, false, commentRefreshFrom, null);
            }
        }
        TagFlowLayout tagFlowLayout = this.LIZIZ.k;
        if (tagFlowLayout != null && (adapter = tagFlowLayout.getAdapter()) != null) {
            list = adapter.LIZ;
        } else {
            list = null;
        }
        if (list instanceof List) {
            list2 = list;
        }
        if (this.LIZLLL) {
            ExtensionsKt.gone(this.LJ);
        }
        this.LIZIZ.LJJLIIIJ(list2, statTagItem);
        CommentViewModelV2 commentViewModelV2 = this.LIZIZ.f;
        if (commentViewModelV2 != null && (map2 = commentViewModelV2.q) != null && (!map2.isEmpty())) {
            z = true;
        }
        CommentTagUI commentTagUI2 = this.LIZIZ;
        Context context = commentTagUI2.e;
        CommentViewModelV2 commentViewModelV22 = commentTagUI2.f;
        if (commentViewModelV22 == null || (strLJJJJIZL = commentViewModelV22.LJJJJIZL()) == null) {
            strLJJJJIZL = "";
        }
        CommentViewModelV2 commentViewModelV23 = this.LIZIZ.f;
        if (commentViewModelV23 == null || (c15q7LJIL = commentViewModelV23.LJIL()) == null || (map = c15q7LJIL.LJII) == null) {
            map = new HashMap();
        }
        C20557615Pn.LIZ(statTagItem3, i, context, z, ProfileManager.VERSION, strLJJJJIZL, map);
    }
}
