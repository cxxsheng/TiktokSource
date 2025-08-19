package X;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302890BnI {
    public static String LIZ() {
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
            enterFromMerge = liveOntologyRecord.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        if (TextUtils.isEmpty(enterFromMerge)) {
            return "live_outside";
        }
        return "live_detail";
    }

    public static String LIZJ() {
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String previousPage;
        String previousPage2;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || !(filter instanceof IMiddlewarePageFilter) || (previousPage = (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter).getPreviousPage()) == null || previousPage.length() == 0 || (previousPage2 = iMiddlewarePageFilter.getPreviousPage()) == null) {
            return "";
        }
        return previousPage2;
    }

    @JvmStatic
    public static LinkMatchType LIZIZ(Boolean bool, Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    return LinkMatchType.TRY_AGAIN;
                }
                if (Intrinsics.areEqual("song_guide", ChatMatchWidget.q) && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 9) {
                    return LinkMatchType.SING_MATCH;
                }
                return LinkMatchType.MATCH;
            }
            if (num.intValue() == 1) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    return LinkMatchType.TRY_AGAIN;
                }
                return LinkMatchType.SHAKE_MATCH;
            }
        }
        return LinkMatchType.NONE;
    }
}
