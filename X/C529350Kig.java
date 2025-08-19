package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MLGameReportResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529350Kig {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Integer num, IMGameShareInviteContent content) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!TextUtils.isEmpty(str) && num != null) {
            ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
            Integer gameId = content.getGameId();
            if (gameId != null) {
                iIntValue = gameId.intValue();
            } else {
                iIntValue = 0;
            }
            chatRoomApi.reportGameStatus(iIntValue, content.getRoomId(), str, num.intValue()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<MLGameReportResponse>() { // from class: X.0Kif
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    IMLog iMLog = IMLog.LIZ;
                }

                @Override // io.reactivex.Observer
                public final void onNext(MLGameReportResponse p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("report game status error =");
                    sb.append(e.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }
            });
        }
    }
}
