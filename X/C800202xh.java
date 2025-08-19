package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C800202xh {
    public static ICommentSpanDelegate LIZ(int i) {
        Object next;
        HashMap<Integer, ICommentSpanDelegate> map = BaseContentComponent.LJIIL;
        Integer numValueOf = Integer.valueOf(i);
        ICommentSpanDelegate iCommentSpanDelegate = map.get(numValueOf);
        if (iCommentSpanDelegate == null) {
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_comment_services_ICommentSpanDelegate = MonsterSingleTon.com_ss_android_ugc_aweme_comment_services_ICommentSpanDelegate(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_comment_services_ICommentSpanDelegate, "getServices(...)");
            Iterator it = setCom_ss_android_ugc_aweme_comment_services_ICommentSpanDelegate.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ICommentSpanDelegate) next).type() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            iCommentSpanDelegate = (ICommentSpanDelegate) next;
            map.put(numValueOf, iCommentSpanDelegate);
        }
        return iCommentSpanDelegate;
    }
}
