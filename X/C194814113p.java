package X;

import X.C112O;
import X.C19343010fB;
import X.C194814113p;
import X.C556160Lkp;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.digg.model.LikeUsersResponse;
import com.ss.android.ugc.aweme.interaction.digg.utils.LikeUsersApi;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.PrivacyServiceImpl;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.113p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194814113p {
    public final InterfaceC194812113n LIZ;
    public final VideoCommentPageParam LIZIZ;
    public Disposable LIZJ;
    public LikeUsersResponse LIZLLL;
    public boolean LJ;
    public final int LJFF;

    public C194814113p(C194815113q listener, VideoCommentPageParam videoCommentPageParam) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = videoCommentPageParam;
        this.LJFF = 50;
        new MutableLiveData();
    }

    public final void LIZ(int i, long j, long j2, Integer num, final String itemId, String insertIds) {
        final boolean z;
        int iIntValue;
        int iLJJLJ;
        int iLJJLJLI;
        int iLJJLIIIJLJLI;
        String eventType;
        int fromLocal;
        if (j <= 0 && j2 <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.LJFF;
        }
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        LikeUsersResponse likeUsersResponse = this.LIZLLL;
        if (likeUsersResponse != null) {
            iLJJLJ = likeUsersResponse.LJJLJ();
        } else {
            iLJJLJ = 0;
        }
        LikeUsersResponse likeUsersResponse2 = this.LIZLLL;
        if (likeUsersResponse2 != null) {
            iLJJLJLI = likeUsersResponse2.LJJLJLI();
        } else {
            iLJJLJLI = 0;
        }
        LikeUsersResponse likeUsersResponse3 = this.LIZLLL;
        if (likeUsersResponse3 != null) {
            iLJJLIIIJLJLI = likeUsersResponse3.LJJLIIIJLJLI();
        } else {
            iLJJLIIIJLJLI = 0;
        }
        VideoCommentPageParam videoCommentPageParam = this.LIZIZ;
        if (videoCommentPageParam != null) {
            eventType = videoCommentPageParam.getEventType();
        } else {
            eventType = null;
        }
        int iLIZ = C16EP.LIZ(eventType);
        VideoCommentPageParam videoCommentPageParam2 = this.LIZIZ;
        if (videoCommentPageParam2 != null) {
            fromLocal = videoCommentPageParam2.getFromLocal();
        } else {
            fromLocal = 0;
        }
        LikeUsersApi likeUsersApi = C411960Fyp.LIZ;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(insertIds, "insertIds");
        Observable<LikeUsersResponse> observableSubscribeOn = C411960Fyp.LIZ.getFavoriteList(itemId, i, j, j2, iIntValue, insertIds, iLIZIZ, iLJJLJ, iLJJLJLI, iLJJLIIIJLJLI, iLIZ, fromLocal, true).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        this.LIZJ = observableSubscribeOn.map(new AFunctionS470S0100000_38(new ALambdaS892S0100000_8(this, 300), 24)).map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(272), 24)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<LikeUsersResponse, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.digg.LikeUsersModel$fetchFavoriteList$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LikeUsersResponse likeUsersResponse4) {
                String str;
                LikeUsersResponse likeUsersResponse5 = likeUsersResponse4;
                C194814113p c194814113p = this.this$0;
                String str2 = itemId;
                boolean z2 = z;
                c194814113p.getClass();
                if (likeUsersResponse5 != null) {
                    if (!C112O.LIZJ.getDisableDiggCheck()) {
                        IPrivacyService iPrivacyServiceLJJII = PrivacyServiceImpl.LJJII();
                        List<User> listLJJZZIII = likeUsersResponse5.LJJZZIII();
                        BaseResponse.ServerTimeExtra serverTimeExtra = likeUsersResponse5.extra;
                        if (serverTimeExtra != null) {
                            str = serverTimeExtra.logid;
                        } else {
                            str = null;
                        }
                        iPrivacyServiceLJJII.LIZLLL(str2, str, listLJJZZIII);
                    }
                    c194814113p.LJ = false;
                    c194814113p.LIZLLL = likeUsersResponse5;
                    c194814113p.LIZ.LIZ(likeUsersResponse5, z2);
                    List<User> listLJJZZIII2 = likeUsersResponse5.LJJZZIII();
                    if (listLJJZZIII2 != null) {
                        C556160Lkp.LIZ.LJJJJJ();
                        BasicUserService basicUserService = BasicUserService.LIZ;
                        C19343010fB c19343010fB = SyncConfig.Companion;
                        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(273);
                        c19343010fB.getClass();
                        basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), listLJJZZIII2);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 101), new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(this, z, 8), 101));
    }
}
