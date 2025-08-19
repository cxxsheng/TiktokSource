package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.FansGroupMileStoneLiveSchemaConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.LiveApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.milestone.CheckDetailResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y23, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846120y23 {
    public final void LIZ(final FansGroupMileStoneContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.getMileStoneType() != 1 && content.getMileStoneType() != 4 && content.getMileStoneType() != 5) {
            if (content.getMileStoneType() == 3) {
                C1865790yXm.LJIILL();
            }
        } else {
            LiveApi.LIZ.getClass();
            Single.fromObservable(LiveApi.Companion.LIZIZ.getValue().getLiveActivityStatus(1)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<CheckDetailResponse>() { // from class: X.0y24
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the error is  ");
                    sb.append(error);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    C1865790yXm.LJIILL();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(CheckDetailResponse checkDetailResponse) {
                    C1846150y26 c1846150y26LIZ;
                    Integer numLIZ;
                    CheckDetailResponse response = checkDetailResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    C1846120y23 c1846120y23 = this.a;
                    FansGroupMileStoneContent fansGroupMileStoneContent = content;
                    if (response.LJJLIIIJLJLI() != null) {
                        C1846140y25 c1846140y25LJJLIIIJLJLI = response.LJJLIIIJLJLI();
                        if (c1846140y25LJJLIIIJLJLI != null && (c1846150y26LIZ = c1846140y25LJJLIIIJLJLI.LIZ()) != null && (numLIZ = c1846150y26LIZ.LIZ()) != null && numLIZ.intValue() == 3) {
                            C1865790yXm.LJIILL();
                            return;
                        }
                        c1846120y23.getClass();
                        String str = (String) ((Map) FansGroupMileStoneLiveSchemaConfig.LIZIZ.getValue()).get(String.valueOf(fansGroupMileStoneContent.getMileStoneType()));
                        if (TextUtils.isEmpty(str)) {
                            C1865790yXm.LJIILL();
                        } else {
                            C1726060uuP.LIZIZ(str, "fansGroupMileStone");
                        }
                    }
                }
            });
        }
    }
}
