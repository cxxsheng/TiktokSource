package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewPriority;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070150dqU {
    public static final Map<SharePanelBottomOfTitleViewTag, View> LIZ = new LinkedHashMap();

    public static View LIZ(SharePanelBottomOfTitleViewTag tag, SharePackage sharePackage, Context context, Dialog dialog, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (z) {
            Map<SharePanelBottomOfTitleViewTag, View> map = LIZ;
            if (map.containsKey(tag)) {
                return (View) ((LinkedHashMap) map).get(tag);
            }
        }
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_share_bottomoftitle_ISharePanelBottomOfTitleViewService = MonsterSingleTon.com_ss_android_ugc_aweme_share_bottomoftitle_ISharePanelBottomOfTitleViewService(false);
        View viewLIZ = null;
        if (setCom_ss_android_ugc_aweme_share_bottomoftitle_ISharePanelBottomOfTitleViewService != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_share_bottomoftitle_ISharePanelBottomOfTitleViewService) {
                if (((ISharePanelBottomOfTitleViewService) obj).getTag() == tag) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    SharePanelBottomOfTitleViewPriority priority = ((ISharePanelBottomOfTitleViewService) next).getPriority();
                    do {
                        Object next2 = it.next();
                        SharePanelBottomOfTitleViewPriority priority2 = ((ISharePanelBottomOfTitleViewService) next2).getPriority();
                        if (priority.compareTo(priority2) < 0) {
                            next = next2;
                            priority = priority2;
                        }
                    } while (it.hasNext());
                }
            }
            ISharePanelBottomOfTitleViewService iSharePanelBottomOfTitleViewService = (ISharePanelBottomOfTitleViewService) next;
            if (iSharePanelBottomOfTitleViewService != null) {
                viewLIZ = iSharePanelBottomOfTitleViewService.LIZ(sharePackage, context, dialog);
            }
        }
        if (z) {
            LIZ.put(tag, viewLIZ);
        }
        return viewLIZ;
    }
}
