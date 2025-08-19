package Y;

import X.C1730050v0q;
import X.C1849440y7P;
import X.C20433714qi;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusReporter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveStatusUpdateResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.service.ImContactService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AContinuationS316S0200000_36 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task<Boolean> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        VoipSchema voipSchema = (VoipSchema) aContinuationS316S0200000_36.l0;
        Context context = (Context) aContinuationS316S0200000_36.l1;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        return voipSchema.determineVoipResult(context, (C1849440y7P) result);
    }

    public static final Object then$2(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        VoipSchema voipSchema = (VoipSchema) aContinuationS316S0200000_36.l0;
        Context context = (Context) aContinuationS316S0200000_36.l1;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        return voipSchema.determineVoipResult(context, (C1849440y7P) result);
    }

    public static final Object then$0(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        if (((Boolean) task.getResult()).booleanValue()) {
            IMLog iMLog = IMLog.LIZ;
            return Boolean.valueOf(((FollowTopBarLogic) aContinuationS316S0200000_36.l0).requestToHide());
        }
        ((FollowTopBarLogic) aContinuationS316S0200000_36.l0).showFollowBar((IMUser) aContinuationS316S0200000_36.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        IMUser iMUser = (IMUser) task.getResult();
        if (iMUser != null) {
            iMUser.setRemarkName(((IMUser) aContinuationS316S0200000_36.l0).getRemarkName());
        } else {
            iMUser = (IMUser) aContinuationS316S0200000_36.l0;
        }
        ((ImContactService) aContinuationS316S0200000_36.l1).LJJIJ(iMUser);
        return null;
    }

    public static final Object then$5(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        IMUser iMUser = (IMUser) task.getResult();
        if (iMUser != null) {
            iMUser.setFollowStatus(((IMUser) aContinuationS316S0200000_36.l0).getFollowStatus());
            iMUser.setBlock(((IMUser) aContinuationS316S0200000_36.l0).isBlock());
        } else {
            iMUser = (IMUser) aContinuationS316S0200000_36.l0;
        }
        ((ImContactService) aContinuationS316S0200000_36.l1).LJJIJ(iMUser);
        return null;
    }

    public static final Object then$6(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        IMUser iMUser = (IMUser) task.getResult();
        if (iMUser != null) {
            iMUser.setFollowStatus(((IMUser) aContinuationS316S0200000_36.l0).getFollowStatus());
            iMUser.setBlock(((IMUser) aContinuationS316S0200000_36.l0).isBlock());
        } else {
            iMUser = (IMUser) aContinuationS316S0200000_36.l0;
        }
        ((ImContactService) aContinuationS316S0200000_36.l1).LJJIJ(iMUser);
        return null;
    }

    public static final Object then$7(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        IMUser iMUser = (IMUser) task.getResult();
        if (iMUser != null) {
            iMUser.setFollowStatus(((IMUser) aContinuationS316S0200000_36.l0).getFollowStatus());
            iMUser.setBlock(((IMUser) aContinuationS316S0200000_36.l0).isBlock());
        } else {
            iMUser = (IMUser) aContinuationS316S0200000_36.l0;
        }
        ((ImContactService) aContinuationS316S0200000_36.l1).LJJIJ(iMUser);
        return null;
    }

    public static final Object then$8(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        IMUser iMUser = (IMUser) task.getResult();
        if (iMUser != null) {
            iMUser.setFollowStatus(((IMUser) aContinuationS316S0200000_36.l0).getFollowStatus());
            iMUser.setBlock(((IMUser) aContinuationS316S0200000_36.l0).isBlock());
        } else {
            iMUser = (IMUser) aContinuationS316S0200000_36.l0;
        }
        ((ImContactService) aContinuationS316S0200000_36.l1).LJJIJ(iMUser);
        return null;
    }

    public static final Object then$9(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        IMUser iMUser = (IMUser) task.getResult();
        if (iMUser != null) {
            iMUser.setRemarkName(((IMUser) aContinuationS316S0200000_36.l0).getRemarkName());
        } else {
            iMUser = (IMUser) aContinuationS316S0200000_36.l0;
        }
        ((ImContactService) aContinuationS316S0200000_36.l1).LJJIJ(iMUser);
        return null;
    }

    public static final Object then$3(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) throws Throwable {
        long jLongValue;
        final UserActiveStatusReporter userActiveStatusReporter = (UserActiveStatusReporter) aContinuationS316S0200000_36.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        final UserActiveReportScene userActiveReportScene = (UserActiveReportScene) aContinuationS316S0200000_36.l1;
        userActiveStatusReporter.getClass();
        Single singleObserveOn = Single.fromObservable((Observable) result).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        singleObserveOn.subscribe(new SingleObserver<ActiveStatusUpdateResponse>() { // from class: X.0yFL
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(ActiveStatusUpdateResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                userActiveStatusReporter.getClass();
                userActiveStatusReporter.LJ(false);
                C1854370yFM.LIZ(jCurrentTimeMillis, "active_update", userActiveReportScene.getValue(), 1);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CrashlyticsWrapper.logException(e);
                userActiveStatusReporter.getClass();
                userActiveStatusReporter.LJ(false);
                C1854370yFM.LIZ(jCurrentTimeMillis, "active_update", userActiveReportScene.getValue(), 0);
            }
        });
        UserActiveStatusReporter userActiveStatusReporter2 = (UserActiveStatusReporter) aContinuationS316S0200000_36.l0;
        UserActiveReportScene userActiveReportScene2 = (UserActiveReportScene) aContinuationS316S0200000_36.l1;
        userActiveStatusReporter2.getClass();
        if (userActiveReportScene2 == UserActiveReportScene.HEARTBEAT || userActiveReportScene2 == UserActiveReportScene.FRONT) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            UserActiveStatusManager.LJIIL = jCurrentTimeMillis2 + jLongValue;
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS316S0200000_36 aContinuationS316S0200000_36, Task task) {
        RelationFetchManager.h = 0;
        if (task.getResult() != null) {
            RelationFetchManager relationFetchManager = RelationFetchManager.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchRelationAsync [");
            sb.append((RelationFetchScene) aContinuationS316S0200000_36.l0);
            sb.append("]: result=");
            sb.append(task.getResult());
            relationFetchManager.LJIIJJI(StringBuilderCache.release(sb));
            Function1 function1 = (Function1) aContinuationS316S0200000_36.l1;
            if (function1 != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNull(result);
                function1.invoke(result);
            }
        } else if (task.getError() != null) {
            RelationFetchManager relationFetchManager2 = RelationFetchManager.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchRelationAsync [");
            sb2.append((RelationFetchScene) aContinuationS316S0200000_36.l0);
            sb2.append("]: error=");
            sb2.append(task.getError().getMessage());
            relationFetchManager2.LJIIJJI(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public AContinuationS316S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
