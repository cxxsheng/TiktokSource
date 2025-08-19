package Y;

import X.C1313900kBd;
import X.C1321550kNy;
import X.C1321580kO1;
import X.C1339610kr6;
import X.C1339620kr7;
import X.C1341450ku4;
import X.C21629419e5;
import X.C2244441CmF;
import X.InterfaceC1334070kiA;
import X.InterfaceC537170KvI;
import android.os.Build;
import androidx.core.util.Pair;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.a;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.l;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.search.model.SearchPropsResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class AContinuationS676S0100000_28 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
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
            case 11:
                return then$11(this, task);
            default:
                return null;
        }
    }

    public AContinuationS676S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$7(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS676S0100000_28.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll(0, (Collection) task.getResult());
            return null;
        }
        return null;
    }

    public static final Object then$8(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS676S0100000_28.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll(0, (Collection) task.getResult());
            return null;
        }
        return null;
    }

    public static final Object then$11(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        C1313900kBd c1313900kBd = (C1313900kBd) aContinuationS676S0100000_28.l0;
        c1313900kBd.getClass();
        List list = (List) task.getResult();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1313900kBd.j.put(((IMUser) it.next()).getUid(), Boolean.FALSE);
        }
        C2244441CmF c2244441CmF = c1313900kBd.d;
        ((ArrayList) c2244441CmF.y).clear();
        ((ArrayList) c2244441CmF.y).addAll(list);
        c2244441CmF.notifyDataSetChanged();
        return list;
    }

    public static final Object then$4(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        C1341450ku4 c1341450ku4 = (C1341450ku4) aContinuationS676S0100000_28.l0;
        c1341450ku4.getClass();
        if (!task.isFaulted() && !task.isCancelled()) {
            c1341450ku4.a.onSuccess();
            return null;
        }
        c1341450ku4.a.onFailed(task.getError());
        return null;
    }

    public static final Object then$9(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        l lVar = (l) aContinuationS676S0100000_28.l0;
        lVar.getClass();
        List list = (List) task.getResult();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lVar.j.put(((IMUser) it.next()).getUid(), Boolean.FALSE);
        }
        a aVar = lVar.d;
        ((ArrayList) aVar.y).clear();
        ((ArrayList) aVar.y).addAll(list);
        aVar.notifyDataSetChanged();
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS676S0100000_28 r4, bolts.Task r5) {
        /*
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity r1 = (com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity) r1
            r4 = 1
            r3 = 0
            if (r5 == 0) goto L53
            r1.getClass()
            boolean r0 = r5.isCancelled()
            if (r0 != 0) goto L53
            boolean r0 = r5.isFaulted()
            if (r0 != 0) goto L53
            java.lang.Object r0 = r5.getResult()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r5.getResult()
            com.ss.android.ugc.aweme.commercialize.coupon.api.ConfirmerPermission r0 = (com.ss.android.ugc.aweme.commercialize.coupon.api.ConfirmerPermission) r0
            java.lang.Boolean r0 = r0.getWithConfirmerPermission()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r5.getResult()
            com.ss.android.ugc.aweme.commercialize.coupon.api.ConfirmerPermission r0 = (com.ss.android.ugc.aweme.commercialize.coupon.api.ConfirmerPermission) r0
            java.lang.Boolean r0 = r0.getWithConfirmerPermission()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L53
            r0 = 1
        L3a:
            r1.k = r0
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r1.b
            boolean r0 = r0.showOnRefresh(r4)
            if (r0 == 0) goto L51
            X.0kON r2 = r1.e
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r3] = r0
            r2.sendRequest(r1)
        L51:
            r0 = 0
            return r0
        L53:
            r0 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS676S0100000_28.then$0(Y.AContinuationS676S0100000_28, bolts.Task):java.lang.Object");
    }

    public static final Object then$1(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task1) throws JSONException {
        String message;
        Integer numValueOf;
        MDMusic mDMusicLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(task1, "task1");
        if (!task1.isFaulted() && !task1.isCancelled()) {
            MusicDetail musicDetail = (MusicDetail) task1.getResult();
            if (musicDetail != null && (mDMusicLJJLIIIJLJLI = musicDetail.LJJLIIIJLJLI()) != null) {
                numValueOf = Integer.valueOf(mDMusicLJJLIIIJLJLI.getCollectStatus());
            } else {
                numValueOf = null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 0);
            jSONObject.put("collect_stat", numValueOf);
            ((InterfaceC537170KvI) aContinuationS676S0100000_28.l0).onSuccess(jSONObject);
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("status", ApiServerException.getErrorCode(task1.getError()));
        Exception error = task1.getError();
        if (error != null) {
            message = error.getMessage();
        } else {
            message = null;
        }
        jSONObject2.put("msg", message);
        ((InterfaceC537170KvI) aContinuationS676S0100000_28.l0).onSuccess(jSONObject2);
        return null;
    }

    public static final Object then$10(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task1) throws JSONException {
        String message;
        Integer numValueOf;
        MDMusic mDMusicLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(task1, "task1");
        if (!task1.isFaulted() && !task1.isCancelled()) {
            MusicDetail musicDetail = (MusicDetail) task1.getResult();
            if (musicDetail != null && (mDMusicLJJLIIIJLJLI = musicDetail.LJJLIIIJLJLI()) != null) {
                numValueOf = Integer.valueOf(mDMusicLJJLIIIJLJLI.getCollectStatus());
            } else {
                numValueOf = null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 0);
            jSONObject.put("collect_stat", numValueOf);
            BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aContinuationS676S0100000_28.l0;
            if (iReturn != null) {
                iReturn.onSuccess(jSONObject);
            }
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", ApiServerException.getErrorCode(task1.getError()));
            Exception error = task1.getError();
            if (error != null) {
                message = error.getMessage();
            } else {
                message = null;
            }
            jSONObject2.put("msg", message);
            BaseCommonJavaMethod.IReturn iReturn2 = (BaseCommonJavaMethod.IReturn) aContinuationS676S0100000_28.l0;
            if (iReturn2 != null) {
                iReturn2.onSuccess(jSONObject2);
                return null;
            }
        }
        return null;
    }

    public static final Object then$2(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        C1321580kO1 c1321580kO1 = (C1321580kO1) aContinuationS676S0100000_28.l0;
        c1321580kO1.getClass();
        if (task.isFaulted()) {
            c1321580kO1.b.setValue(new C1321550kNy<>(false, null));
        } else if (task.isCompleted() && !task.isCancelled()) {
            SearchPropsResponse searchPropsResponse = (SearchPropsResponse) task.getResult();
            if (searchPropsResponse.status_code == 0) {
                c1321580kO1.b.setValue(new C1321550kNy<>(true, searchPropsResponse.LJJLJLI()));
                return null;
            }
            c1321580kO1.b.setValue(new C1321550kNy<>(false, null));
            return null;
        }
        return null;
    }

    public static final Object then$3(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        C1321580kO1 c1321580kO1 = (C1321580kO1) aContinuationS676S0100000_28.l0;
        c1321580kO1.getClass();
        if (task.isFaulted()) {
            c1321580kO1.a.setValue(new C1321550kNy<>(false, null));
        } else if (task.isCompleted() && !task.isCancelled()) {
            SearchPropsResponse searchPropsResponse = (SearchPropsResponse) task.getResult();
            if (searchPropsResponse.status_code == 0) {
                c1321580kO1.a.setValue(new C1321550kNy<>(true, searchPropsResponse.LJJLJLI()));
                return null;
            }
            c1321580kO1.a.setValue(new C1321550kNy<>(false, null));
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$5(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        if (task.isCompleted()) {
            Pair pair = (Pair) task.getResult();
            if (pair != null) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                String str = (String) pair.first;
                S s = pair.second;
                Intrinsics.checkNotNull(s);
                iAwemeServiceLJIJI.LIZJ(((Number) s).intValue(), str);
                EventBusWrapper.post(new C21629419e5(13, pair.first));
                InterfaceC1334070kiA interfaceC1334070kiA = (InterfaceC1334070kiA) aContinuationS676S0100000_28.l0;
                if (interfaceC1334070kiA != null) {
                    interfaceC1334070kiA.onSuccess();
                    return null;
                }
                return null;
            }
            InterfaceC1334070kiA interfaceC1334070kiA2 = (InterfaceC1334070kiA) aContinuationS676S0100000_28.l0;
            if (interfaceC1334070kiA2 == null) {
                return null;
            }
            interfaceC1334070kiA2.onFail();
            return null;
        }
        InterfaceC1334070kiA interfaceC1334070kiA3 = (InterfaceC1334070kiA) aContinuationS676S0100000_28.l0;
        if (interfaceC1334070kiA3 == null) {
            return null;
        }
        interfaceC1334070kiA3.onFail();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask$run$1$1] */
    public static final Object then$6(AContinuationS676S0100000_28 aContinuationS676S0100000_28, Task task) {
        FamiliarStoryTask familiarStoryTask = (FamiliarStoryTask) aContinuationS676S0100000_28.l0;
        ?? r3 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask$run$1$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        familiarStoryTask.getClass();
        if (AccountProxyService.userService().isLogin()) {
            String str = C1339610kr6.LIZIZ;
            C1339610kr6 c1339610kr6LIZ = C1339620kr7.LIZ();
            c1339610kr6LIZ.getClass();
            if (System.currentTimeMillis() - c1339610kr6LIZ.LIZ.getLong("quick_shoot_settings_last_request_date", 0L) > TimeUnit.HOURS.toMillis(8L) && (Build.VERSION.SDK_INT != 23 || SettingsManager.getInstance().getBooleanValue("familiar_story_request_switch", false))) {
                familiarStoryTask.a = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJIIJ(r3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS386S0000000_28.get$arr$(64), 52), new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(394), 52));
            }
        }
        return Unit.INSTANCE;
    }
}
