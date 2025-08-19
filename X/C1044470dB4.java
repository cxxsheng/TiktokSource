package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dB4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044470dB4 {
    @JvmStatic
    public static final void LIZ(CommentIntentionStruct commentIntentionStruct, int i) {
        String bizType;
        IRetrofit iRetrofit = CommentApi.LIZ;
        String intentionUuid = null;
        if (commentIntentionStruct != null) {
            bizType = commentIntentionStruct.getBizType();
            intentionUuid = commentIntentionStruct.getIntentionUuid();
        } else {
            bizType = null;
        }
        ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).fetchCommentIntentionComponentLeave(bizType, intentionUuid, Integer.valueOf(i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.02Lf
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseResponse res) {
                Intrinsics.checkNotNullParameter(res, "res");
            }
        });
    }
}
