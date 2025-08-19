package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982560bZD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(NearbyFeedItemList dataList, GuessLikeInnerFeedParam feedParam, C976560bPX c976560bPX) {
        boolean z;
        Aweme awemeLLIIIZ;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        String requestId = dataList.getRequestId();
        if (requestId != null && requestId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Extra extra = dataList.getExtra();
            if (extra != null) {
                requestId = extra.LIZIZ();
            } else {
                requestId = null;
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(requestId)) {
            C1972707hK.LIZ.LJII(dataList.getLogPb(), requestId);
            List<Aweme> items = dataList.getItems();
            if (items != null && items.size() != 0) {
                int size = items.size();
                for (int i = 0; i < size; i++) {
                    Aweme aweme = items.get(i);
                    if (aweme != null) {
                        aweme.setRequestId(requestId);
                        aweme.lifeGuessLikeSessionId = feedParam.getSessionId();
                        if ((!aweme.isLive() || aweme.isAd()) && (awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme)) != null) {
                            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(awemeLLIIIZ.getAid());
                            sb.append(7);
                            iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
                            items.set(i, awemeLLIIIZ);
                        }
                    }
                }
            }
        } else {
            List<Aweme> items2 = dataList.getItems();
            if (items2 != null) {
                for (Aweme aweme2 : items2) {
                    if (aweme2 != null) {
                        aweme2.lifeGuessLikeSessionId = feedParam.getSessionId();
                    }
                }
            }
        }
        if (c976560bPX != null) {
            c976560bPX.LJFF("request_id", requestId);
        }
    }

    public static void LIZ(C976560bPX event, boolean z, boolean z2, Throwable th) {
        C993780brJ c993780brJLIZJ;
        String message;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (z) {
            if (z2) {
                event.LJFF("result", ProfileManager.VERSION);
            } else {
                event.LJFF("result", "2");
            }
        } else {
            String str2 = null;
            if (th != null) {
                c993780brJLIZJ = C997770bxk.LIZJ(th);
                message = th.getMessage();
            } else {
                c993780brJLIZJ = null;
                message = null;
            }
            event.LJFF("error_msg", message);
            if (c993780brJLIZJ != null) {
                str = c993780brJLIZJ.LIZ;
            } else {
                str = null;
            }
            event.LJFF("error_message_simple", str);
            if (c993780brJLIZJ != null) {
                str2 = c993780brJLIZJ.LIZIZ;
            }
            event.LJFF("error_code", str2);
            event.LJFF("result", "0");
        }
        event.LJ();
    }
}
