package X;

import Y.AConsumerS111S0100000_24;
import Y.AConsumerS123S0100000_36;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS240S0000000_42;
import Y.AFunctionS474S0100000_42;
import Y.AObjectS203S0200000_42;
import Y.AObjectS5S0001000_42;
import Y.ARunnableS378S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.livesearch.LiveSearchHelper;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;

/* renamed from: X.15ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20608915ds extends C1485390oeE {
    public C20609215dv LIZ;
    public C20610115e4 LIZIZ;

    @Override // X.C1485390oeE, com.bytedance.android.livehostapi.platform.IHostUser, com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    public final IUser getCurUser() {
        return C2251271CxG.LIZIZ(AccountProxyService.userService().getCurUser());
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser, com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    public final String getCurUserId() {
        return AccountProxyService.userService().getCurUserId();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final String getSessionKey() {
        return AccountProxyService.userService().getSessionKey();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final int getUidContactPermissionState() {
        return C19343610fH.LIZIZ.LIZIZ().LIZIZ();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final boolean isLogin() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final String getBindPhoneNumber() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            return curUser.getBindPhone();
        }
        return "";
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final boolean hasLivePermission() {
        if (LiveOuterService.LLLLLLIL().LJJI().LIZIZ() && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void requestLivePermission(InterfaceC2322331Foa interfaceC2322331Foa) {
        LiveOuterService.LLLLLLIL().LJJI().LIZJ(interfaceC2322331Foa);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void unRegisterFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY) {
        C20610115e4 c20610115e4 = this.LIZIZ;
        if (c20610115e4 != null) {
            c20610115e4.getClass();
            EventBusWrapper.unregister(c20610115e4);
            c20610115e4.LIZ = null;
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void registerFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new C20610115e4();
        }
        C20610115e4 c20610115e4 = this.LIZIZ;
        c20610115e4.LIZ = interfaceC1485590oeY;
        EventBusWrapper.register(c20610115e4);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void unRegisterCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0) {
        C20609215dv c20609215dv = this.LIZ;
        if (c20609215dv != null) {
            AccountProxyService.userService().removeUserChangeListener(c20609215dv.LIZIZ);
            AccountProxyService.get().removeLoginOrLogoutListener(c20609215dv.LIZJ);
            c20609215dv.LIZ = null;
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final Observable<List<C1585380rFV>> loadRecommendUserList(int i) {
        RecommendRequestApiImpl recommendRequestApiImplLIZIZ = RelationService.INSTANCE.recommendService().LIZIZ();
        AObjectS5S0001000_42 aObjectS5S0001000_42 = new AObjectS5S0001000_42(i, 0);
        C19326610cX c19326610cX = new C19326610cX();
        aObjectS5S0001000_42.invoke(c19326610cX);
        return recommendRequestApiImplLIZIZ.LIZ(new C19326710cY(c19326610cX), 0).flatMap(new Function() { // from class: X.02da
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                RecommendList recommendList = (RecommendList) obj;
                if (recommendList != null && recommendList.getUserList() != null && !recommendList.getUserList().isEmpty()) {
                    return Observable.fromIterable(recommendList.getUserList()).map(new AFunctionS474S0100000_42(recommendList, 24)).observeOn(AndroidSchedulers.mainThread()).toList().toObservable();
                }
                return Observable.create(new ObservableOnSubscribe() { // from class: X.025Q
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter observableEmitter) {
                        observableEmitter.onNext(new ArrayList());
                        observableEmitter.onComplete();
                    }
                });
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void logRecommendUserShow(C1585380rFV c1585380rFV) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1585380rFV.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("event_type", "impression");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostUser", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostUser", "logRecommendUserShow", "(Lcom/bytedance/android/live/base/model/user/ContactUser;)V", "0");
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void registerCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0) {
        if (this.LIZ == null) {
            this.LIZ = new C20609215dv();
        }
        C20609215dv c20609215dv = this.LIZ;
        c20609215dv.LIZ = interfaceC20609715e0;
        AccountProxyService.get().addLoginOrLogoutListener(c20609215dv.LIZJ);
        AccountProxyService.userService().addUserChangeListener(c20609215dv.LIZIZ);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void followRecommendUser(C1585380rFV c1585380rFV) {
        if (c1585380rFV != null) {
            Object obj = c1585380rFV.LIZ;
            if (obj instanceof IMUser) {
                IMUser iMUser = (IMUser) obj;
                InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
                C19358810hj c19358810hj = new C19358810hj();
                c19358810hj.LIZJ(iMUser.getUid());
                c19358810hj.LIZIZ(iMUser.getSecUid());
                C19358710hi c19358710hi = c19358810hj.LIZ;
                c19358710hi.LIZJ = 1;
                c19358710hi.LIZLLL = 12;
                c19358710hi.LJ = 3000;
                c19358810hj.LIZ.LJIIJJI = iMUser.getFollowerStatus();
                interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1585380rFV.LJIIJJI);
                eventMapBuilderNewBuilder.appendParam("event_type", "follow");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostUser", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostUser", "followRecommendUser", "(Lcom/bytedance/android/live/base/model/user/ContactUser;)V", "0");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) c1585380rFV.LJIIJJI);
                eventMapBuilderNewBuilder2.appendParam("is_follow_card", ProfileManager.VERSION);
                eventMapBuilderNewBuilder2.appendParam("to_user_id", ((IMUser) c1585380rFV.LIZ).getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostUser", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostUser", "followRecommendUser", "(Lcom/bytedance/android/live/base/model/user/ContactUser;)V", "0");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VU9] */
    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void getTransferToken(String str, final C0VUA<String> c0vua) {
        AccountProxyService.loginService().LJJIJIIJIL(str, new C0VID<String>() { // from class: X.0VU9
            @Override // X.C0VID
            public final void onResponse(String str2) {
                c0vua.onResponse(str2);
            }

            @Override // X.C0VID
            public final void onError(int i, String str2) {
                c0vua.onError(i, str2);
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final InterfaceC1485560oeV createIContactActiveViewHolder(Fragment fragment, ImageView imageView) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ;
        if (fragment == null || imageView == null || (activeStatusViewHolderHolderLIZIZ = IMProxy.get().getUserActiveStatusService().LIZIZ(imageView, UserActiveFetchScene.LONG_PRESS_PULL, fragment)) == null) {
            return null;
        }
        return new C1585550rFm(activeStatusViewHolderHolderLIZIZ);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void onFollowStatusChanged(int i, long j) {
        FollowStatus followStatus = new FollowStatus();
        followStatus.setUserId(String.valueOf(j));
        followStatus.setFollowStatus(i);
        EventBusWrapper.post(followStatus);
        C556160Lkp.LIZ.LJJII(followStatus);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void fetchActiveStatusList(Fragment fragment, List<C1585380rFV> list) {
        Observable.fromIterable(list).map(new AFunctionS240S0000000_42(1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toList().subscribe(new AConsumerS111S0100000_24(fragment, 52), new C694602gf());
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser, com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    public final Disposable fetchMentionActiveStatusListBySecUids(Fragment fragment, List<String> list) {
        return Observable.fromIterable(list).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toList().subscribe(new AConsumerS123S0100000_36(fragment, 78), new C694602gf());
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void loadRecentContact(int i, final InterfaceC20610315e6 interfaceC20610315e6) {
        if (IMProxy.get() == null) {
            return;
        }
        if (IMProxy.get().isImReduction()) {
            if (interfaceC20610315e6 != null) {
                interfaceC20610315e6.onLoadError(new Throwable("im is reduction"));
                return;
            }
            return;
        }
        IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.15e7
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable th) {
                InterfaceC20610315e6 interfaceC20610315e62 = interfaceC20610315e6;
                if (interfaceC20610315e62 != null) {
                    interfaceC20610315e62.onLoadError(th);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                if (interfaceC20610315e6 != null) {
                    Single list2 = Observable.fromIterable(list).map(new AFunctionS240S0000000_42(2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toList();
                    InterfaceC20610315e6 interfaceC20610315e62 = interfaceC20610315e6;
                    Objects.requireNonNull(interfaceC20610315e62);
                    AConsumerS129S0100000_42 aConsumerS129S0100000_42 = new AConsumerS129S0100000_42(interfaceC20610315e62, 70);
                    InterfaceC20610315e6 interfaceC20610315e63 = interfaceC20610315e6;
                    Objects.requireNonNull(interfaceC20610315e63);
                    list2.subscribe(aConsumerS129S0100000_42, new AConsumerS129S0100000_42(interfaceC20610315e63, 71));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.15e8] */
    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void loadSharePanelUserList(int i, final InterfaceC20610315e6 interfaceC20610315e6) {
        if (IMProxy.get() != null && IMProxy.get().isImReduction()) {
            if (interfaceC20610315e6 != null) {
                interfaceC20610315e6.onLoadError(new Throwable("im is reduction"));
                return;
            }
            return;
        }
        IMProxy.get().getContactService().LJJLIIIJLJLI(new IImContactService.ILoadCallback() { // from class: X.15e8
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable th) {
                InterfaceC20610315e6 interfaceC20610315e62 = interfaceC20610315e6;
                if (interfaceC20610315e62 != null) {
                    interfaceC20610315e62.onLoadError(th);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                if (interfaceC20610315e6 != null) {
                    Single list2 = Observable.fromIterable(list).map(new AFunctionS240S0000000_42(0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toList();
                    InterfaceC20610315e6 interfaceC20610315e62 = interfaceC20610315e6;
                    Objects.requireNonNull(interfaceC20610315e62);
                    AConsumerS129S0100000_42 aConsumerS129S0100000_42 = new AConsumerS129S0100000_42(interfaceC20610315e62, 68);
                    InterfaceC20610315e6 interfaceC20610315e63 = interfaceC20610315e6;
                    Objects.requireNonNull(interfaceC20610315e63);
                    list2.subscribe(aConsumerS129S0100000_42, new AConsumerS129S0100000_42(interfaceC20610315e63, 69));
                }
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void loadRecentContactWithActiveStatus(final Context context, int i, final InterfaceC20610315e6 interfaceC20610315e6) {
        if (IMProxy.get().isImReduction()) {
            if (interfaceC20610315e6 != null) {
                interfaceC20610315e6.onLoadError(new Throwable("im is reduction"));
                return;
            }
            return;
        }
        IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.15e5
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable th) {
                InterfaceC20610315e6 interfaceC20610315e62 = interfaceC20610315e6;
                if (interfaceC20610315e62 != null) {
                    interfaceC20610315e62.onLoadError(th);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                if (interfaceC20610315e6 != null) {
                    IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
                    Context context2 = context;
                    UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.LONG_PRESS_PULL;
                    IUserActiveViewModel iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(context2, userActiveFetchScene);
                    if (iUserActiveViewModelLIZJ != null) {
                        iUserActiveViewModelLIZJ.r81(list, userActiveFetchScene, 0, new AObjectS203S0200000_42(list, interfaceC20610315e6, 4));
                        return;
                    }
                    Single list2 = Observable.fromIterable(list).map(new AFunctionS240S0000000_42(3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toList();
                    InterfaceC20610315e6 interfaceC20610315e62 = interfaceC20610315e6;
                    Objects.requireNonNull(interfaceC20610315e62);
                    AConsumerS129S0100000_42 aConsumerS129S0100000_42 = new AConsumerS129S0100000_42(interfaceC20610315e62, 72);
                    InterfaceC20610315e6 interfaceC20610315e63 = interfaceC20610315e6;
                    Objects.requireNonNull(interfaceC20610315e63);
                    list2.subscribe(aConsumerS129S0100000_42, new AConsumerS129S0100000_42(interfaceC20610315e63, 73));
                }
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUserForSaas
    public final void unFollowWithConfirm(Activity activity, int i, String str, InterfaceC20609915e2 interfaceC20609915e2) {
        if (activity == null) {
            return;
        }
        boolean z = false;
        C10ZF xPlanService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getXPlanService();
        if (i == 2) {
            z = true;
        }
        xPlanService.LIZJ(activity, z, new ARunnableS378S0100000_42(interfaceC20609915e2, 4));
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void observeAndUpdateActiveStatus(Fragment fragment, ImageView imageView, C1585380rFV c1585380rFV, final InterfaceC1585530rFk interfaceC1585530rFk) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ;
        InterfaceC781030Ude interfaceC781030Ude;
        if (fragment == null || imageView == null || (activeStatusViewHolderHolderLIZIZ = IMProxy.get().getUserActiveStatusService().LIZIZ(imageView, UserActiveFetchScene.LONG_PRESS_PULL, fragment)) == null) {
            return;
        }
        if (interfaceC1585530rFk != null) {
            interfaceC781030Ude = new InterfaceC781030Ude() { // from class: X.0rFl
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair pair) {
                    interfaceC1585530rFk.LIZ(((Boolean) pair.getFirst()).booleanValue());
                }
            };
        } else {
            interfaceC781030Ude = null;
        }
        Object obj = c1585380rFV.LIZ;
        if (obj instanceof IMUser) {
            activeStatusViewHolderHolderLIZIZ.LIZIZ(((IMContact) obj).getSecUid(), 0, interfaceC781030Ude);
        } else if (obj instanceof IMConversation) {
            activeStatusViewHolderHolderLIZIZ.LIZIZ(((IMConversation) obj).getConversationId(), 1, interfaceC781030Ude);
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser, com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    public final void observeAndUpdateActiveStatusBySecUid(Fragment fragment, ImageView imageView, String str, final InterfaceC20609815e1 interfaceC20609815e1) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ;
        InterfaceC781030Ude interfaceC781030Ude;
        if (fragment == null || imageView == null || (activeStatusViewHolderHolderLIZIZ = IMProxy.get().getUserActiveStatusService().LIZIZ(imageView, UserActiveFetchScene.LIVE_MENTION, fragment)) == null) {
            return;
        }
        if (interfaceC20609815e1 != null) {
            interfaceC781030Ude = new InterfaceC781030Ude() { // from class: X.15dy
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair pair) {
                    interfaceC20609815e1.LIZ(((Boolean) pair.getFirst()).booleanValue());
                }
            };
        } else {
            interfaceC781030Ude = null;
        }
        activeStatusViewHolderHolderLIZIZ.LIZIZ(str, 0, interfaceC781030Ude);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final Observable<C407690Frw> searchUserList(long j, String str, int i, int i2, int i3, int i4, String str2) {
        return ((LiveSearchHelper) ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getLiveSearchHelper()).LIZ(j, str, i, i2, i3, i4, str2);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void login(FragmentActivity fragmentActivity, final InterfaceC20609615dz interfaceC20609615dz, String str, String str2, int i, String str3, String str4, String str5) {
        AccountProxyService.showLogin(fragmentActivity, str4, "live_room", null, new AccountProxyService.OnLoginCallback() { // from class: X.15dt
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                interfaceC20609615dz.LIZIZ(C2251271CxG.LIZIZ(AccountProxyService.userService().getCurUser()));
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                interfaceC20609615dz.LIZ(new Throwable("login fail"));
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public final void login(FragmentActivity fragmentActivity, final InterfaceC20609615dz interfaceC20609615dz, String str, String str2, int i, String str3, String str4, String str5, String str6, Bundle bundle) {
        if (TextUtils.isEmpty(str5)) {
            str5 = "live_room";
        }
        AccountProxyService.showLogin(fragmentActivity, str4, str5, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.15du
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                interfaceC20609615dz.LIZIZ(C2251271CxG.LIZIZ(AccountProxyService.userService().getCurUser()));
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                interfaceC20609615dz.LIZ(new Throwable("login fail"));
            }
        });
    }
}
