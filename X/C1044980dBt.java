package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.log.ReportType;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044980dBt {
    public final Function0<Boolean> LIZ;
    public final Context LIZIZ;
    public final C1043750d9u LIZJ;

    public final void LIZIZ() {
        C1046610dEW c1046610dEW = new C1046610dEW("CommentViewDelegate showLoadError ", null);
        if (this.LIZ.invoke().booleanValue()) {
            c1046610dEW.LIZ.put("adapterNull", "true");
            C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.ERROR);
        } else {
            C1064340dh7.LIZIZ.LIZ("commentlog_panel_show_list", c1046610dEW);
        }
    }

    public final void LIZJ(List list) {
        String cid;
        if (list == null) {
            return;
        }
        C1046610dEW c1046610dEW = new C1046610dEW("CommentViewDelegate onRefreshResult ", null);
        if (this.LIZ.invoke().booleanValue()) {
            C1053000dOp.LJFF("CommentViewDelegate: onRefreshResult() return because of adapter is null");
            c1046610dEW.LIZ.put("adapterNull", "true");
            C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.ERROR);
            return;
        }
        if (!list.isEmpty()) {
            String awemeId = ((Comment) list.get(0)).getAwemeId();
            c1046610dEW.LJ = awemeId;
            c1046610dEW.LIZ.put("listSize", String.valueOf(list.size()));
            Map<String, String> map = c1046610dEW.LIZ;
            Comment comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (comment == null || (cid = comment.getCid()) == null) {
                cid = "";
            }
            map.put("firstCid", cid);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentViewDelegate: onRefreshResult() => aid = ");
            sb.append(awemeId);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            LIZ(list, true);
        } else {
            c1046610dEW.LIZ.put("listNullOrEmpty", "true");
            C1053000dOp.LJI("CommentViewDelegate: onRefreshResult() => empty");
        }
        C1064340dh7.LIZIZ.LIZ("commentlog_panel_show_list", c1046610dEW);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<? extends com.ss.android.ugc.aweme.comment.model.Comment> r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1044980dBt.LIZ(java.util.List, boolean):void");
    }

    public C1044980dBt(Function0<Boolean> isAdapterNull, Context mContext, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(isAdapterNull, "isAdapterNull");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = isAdapterNull;
        this.LIZIZ = mContext;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ((FragmentActivity) mContext);
        }
        this.LIZJ = c1043750d9uLIZIZ;
    }
}
