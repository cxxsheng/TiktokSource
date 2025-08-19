package Y;

import X.C0GDR;
import X.C0HQ8;
import X.C1279710jIU;
import X.C1368340lbR;
import X.C1383860m0T;
import X.C1776250wDM;
import X.C1G59;
import X.C2080007yd;
import X.C2268221DjV;
import X.C413780G4f;
import X.InterfaceC1404360mXX;
import X.InterfaceC758920Tj5;
import Y.AConsumerS116S0100000_29;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.friends.api.SummonFriendApi;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.detail.operators.ExtDetailChatOperatorImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishState;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ACallableS416S0100000_29 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$4(ACallableS416S0100000_29 aCallableS416S0100000_29) {
        return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(((DownloadInfo) aCallableS416S0100000_29.l0).getTargetFilePath());
    }

    public static final Object call$2(ACallableS416S0100000_29 aCallableS416S0100000_29) {
        ((ExtDetailChatOperatorImpl) aCallableS416S0100000_29.l0).isEmptyRequestLoading = false;
        ((ExtDetailChatOperatorImpl) aCallableS416S0100000_29.l0).onBatchDetailSuccess(new ArrayList(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS416S0100000_29 aCallableS416S0100000_29) {
        final C1368340lbR c1368340lbR = (C1368340lbR) aCallableS416S0100000_29.l0;
        c1368340lbR.getClass();
        final BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        C0GDR c0gdr = c1368340lbR.LIZ.get();
        Intrinsics.checkNotNullExpressionValue(c0gdr, "get(...)");
        String str = c1368340lbR.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        C413780G4f.LJ(new IFetchEffectChannelListener() { // from class: X.0lbO
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                Exception runtimeException;
                Exception exception;
                if (exceptionResult != null && (exception = exceptionResult.getException()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                }
                BehaviorSubject<C1368300lbN> behaviorSubject = behaviorSubjectCreate;
                if (exceptionResult == null || (runtimeException = exceptionResult.getException()) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed on fetch remote filters, msg : ");
                    sb.append(exceptionResult);
                    sb.append("?.msg, code : ");
                    sb.append(exceptionResult);
                    sb.append("?.errorCode");
                    runtimeException = new RuntimeException(StringBuilderCache.release(sb));
                }
                behaviorSubject.onError(runtimeException);
                CukaieManifest.LJFF().d("viki filter, EffectPlatformFilterDataFetcher.requestEffectPlatform -> onFail");
                behaviorSubjectCreate.onComplete();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                final EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("viki filter, EffectPlatformFilterDataFetcher.requestEffectPlatform -> onSuccesseffectAsyncOpen=");
                sb.append(C413780G4f.LIZ);
                sb.append(", PerformanceABGroup.enableEffectCallbackOpt=");
                C2314321Fbf c2314321Fbf = C2314321Fbf.LIZIZ;
                sb.append(c2314321Fbf.LIZLLL());
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
                if (!C413780G4f.LIZ && !c2314321Fbf.LIZLLL()) {
                    c1368340lbR.getClass();
                    C1368300lbN c1368300lbNLJI = C1368340lbR.LJI(effectChannelResponse2);
                    InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                    StringBuilder sb2 = new StringBuilder("viki filter, EffectPlatformFilterDataFetcher.requestEffectPlatform -> onSuccess-> filterTable=");
                    List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list = c1368300lbNLJI.LIZ.LIZIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((EffectCategoryResponse) ((Pair) it.next()).getFirst()).getName());
                    }
                    sb2.append(arrayList);
                    sb2.append(", filter.size=");
                    sb2.append(c1368300lbNLJI.LIZ.LIZ.size());
                    interfaceC699930RQuLJFF2.d(sb2.toString());
                    behaviorSubjectCreate.onNext(c1368300lbNLJI);
                    behaviorSubjectCreate.onComplete();
                    return;
                }
                final C1368340lbR c1368340lbR2 = c1368340lbR;
                Single.create(new SingleOnSubscribe() { // from class: X.0lbP
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<C1368300lbN> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        C1368340lbR c1368340lbR3 = c1368340lbR2;
                        EffectChannelResponse effectChannelResponse3 = effectChannelResponse2;
                        c1368340lbR3.getClass();
                        emitter.onSuccess(C1368340lbR.LJI(effectChannelResponse3));
                    }
                }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29((BehaviorSubject) behaviorSubjectCreate, (BehaviorSubject<C1368300lbN>) 350), 65));
            }
        }, c0gdr, str);
        ObservableSource observableSourceHide = behaviorSubjectCreate.hide();
        Intrinsics.checkNotNullExpressionValue(observableSourceHide, "hide(...)");
        return observableSourceHide;
    }

    public static final Object call$0(ACallableS416S0100000_29 aCallableS416S0100000_29) {
        boolean z;
        IExternalService orNull;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        if (((IMomentPublishModel) aCallableS416S0100000_29.l0).getState() != MomentPublishState.RUNNING) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion != null && (orNull = companion.getOrNull()) != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != null) {
                momentComponentService.LIZ();
                MomentPublishManager.LIZ.deletePendingTask((IMomentPublishModel) aCallableS416S0100000_29.l0);
            }
            String filePath = ((IMomentPublishModel) aCallableS416S0100000_29.l0).getFilePath();
            if (filePath == null) {
                filePath = "";
            }
            C0HQ8.LJII(filePath);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    public static final Object call$3(ACallableS416S0100000_29 aCallableS416S0100000_29) {
        Object next;
        String imprId;
        ArrayList arrayList = new ArrayList();
        try {
            ((C1279710jIU) C2268221DjV.LIZ().getSummonFriendService()).getClass();
            RecentFriendModel recentFriendModelLIZ = SummonFriendApi.LIZ();
            List<User> users = recentFriendModelLIZ.getUsers();
            if (users != null && (!users.isEmpty())) {
                AtFriendsViewModel atFriendsViewModel = (AtFriendsViewModel) aCallableS416S0100000_29.l0;
                for (User user : users) {
                    if (!TextUtils.isEmpty(user.getUid())) {
                        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                        AtFriendLogPbManager atFriendLogPbManagerLIZ = C1383860m0T.LIZ();
                        String uid = user.getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        LogPbBean logPb = recentFriendModelLIZ.getLogPb();
                        if (logPb == null || (imprId = logPb.getImprId()) == null) {
                            imprId = "";
                        }
                        atFriendLogPbManagerLIZ.LIZJ(uid, "", imprId);
                    }
                    if (arrayList.size() < 10) {
                        Iterator it = atFriendsViewModel.LIZJ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((User) next).getUid(), user.getUid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        User user2 = (User) next;
                        if (user2 != null) {
                            user = user2;
                        }
                        Intrinsics.checkNotNull(user);
                        arrayList.add(user);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.AtFriendsViewModel$loadAllFriends$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1776250wDM.LIZIZ, e.getMessage());
        }
        if (arrayList.size() < 10) {
            C2268221DjV.LIZ().getSummonFriendService().getClass();
            List listLIZ = C1279710jIU.LIZ(IMProxy.get().getContactService().LJJIIJZLJL("AVServiceProxyImpl-getRecentIMUsers"));
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) listLIZ).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                User user3 = (User) next2;
                if (user3.getFollowStatus() == 2 || user3.getFollowStatus() == 1) {
                    arrayList2.add(next2);
                }
            }
            AtFriendsViewModel atFriendsViewModel2 = (AtFriendsViewModel) aCallableS416S0100000_29.l0;
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                User user4 = (User) it3.next();
                if (arrayList.size() < 10) {
                    Intrinsics.checkNotNull(user4);
                    atFriendsViewModel2.getClass();
                    if (!arrayList.isEmpty()) {
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            if (Intrinsics.areEqual(((User) it4.next()).getUid(), user4.getUid())) {
                                break;
                            }
                        }
                    }
                    if (!Intrinsics.areEqual(user4.getUid(), C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
                        arrayList.add(user4);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        List<User> listLIZJ = ((AtFriendsViewModel) aCallableS416S0100000_29.l0).LIZJ();
        AtFriendsViewModel atFriendsViewModel3 = (AtFriendsViewModel) aCallableS416S0100000_29.l0;
        for (User user5 : listLIZJ) {
            InterfaceC758920Tj5 summonFriendService = C2268221DjV.LIZ().getSummonFriendService();
            int followStatus = user5.getFollowStatus();
            summonFriendService.getClass();
            if (followStatus == 2 && atFriendsViewModel3.LIZJ().size() >= 10) {
                Intrinsics.checkNotNull(user5);
                arrayList3.add(user5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(arrayList);
        arrayList6.addAll(arrayList3);
        arrayList6.addAll(((AtFriendsViewModel) aCallableS416S0100000_29.l0).LIZJ());
        ArrayList arrayListLIZIZ = arrayList6;
        if (((AtFriendsViewModel) aCallableS416S0100000_29.l0).LIZ) {
            arrayListLIZIZ = AtFriendsViewModel.LIZIZ(arrayList6);
        }
        return new C2080007yd(arrayList, arrayList3, ((AtFriendsViewModel) aCallableS416S0100000_29.l0).LIZJ(), arrayList4, arrayList5, arrayListLIZIZ);
    }

    public ACallableS416S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
