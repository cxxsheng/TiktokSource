package X;

import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionInfoGetter;
import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionPopupInfo;

/* renamed from: X.0djq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066030djq {
    public static final FeedBlockInteractionPopupInfo LIZ(Exception exc) {
        Throwable cause;
        ApiServerException apiServerException;
        FeedBlockInteractionInfoGetter feedBlockInteractionInfoGetter;
        Object rawResponse;
        FeedBlockInteractionInfoGetter feedBlockInteractionInfoGetter2;
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException2 = (ApiServerException) exc;
            if (apiServerException2 != null) {
                rawResponse = apiServerException2.getRawResponse();
            } else {
                rawResponse = null;
            }
            if (!(rawResponse instanceof FeedBlockInteractionInfoGetter) || (feedBlockInteractionInfoGetter2 = (FeedBlockInteractionInfoGetter) rawResponse) == null) {
                return null;
            }
            return feedBlockInteractionInfoGetter2.getPopupInfo();
        }
        if (exc != null) {
            cause = exc.getCause();
        } else {
            cause = null;
        }
        if (!(cause instanceof ApiServerException) || (apiServerException = (ApiServerException) cause) == null) {
            return null;
        }
        Object rawResponse2 = apiServerException.getRawResponse();
        if (!(rawResponse2 instanceof FeedBlockInteractionInfoGetter) || (feedBlockInteractionInfoGetter = (FeedBlockInteractionInfoGetter) rawResponse2) == null) {
            return null;
        }
        return feedBlockInteractionInfoGetter.getPopupInfo();
    }
}
