package com.bytedance.android.live.profile.servicewidget;

import X.C06EH;
import X.C0AI0;
import X.C0BZY;
import X.C0P9Y;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C8156030l;
import X.C941030aUE;
import X.InterfaceC956550atG;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profile.NewProfileDialogLauncher;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.reportdialog.LiveRepoDialog;
import com.bytedance.android.live.profile.repository.NewProfileApi;
import com.bytedance.android.live.profile.seeselftransition.NewProfileSeeSelfTransitionDialogLauncher;
import com.bytedance.android.live.profile.seeselftransition.NewProfileTransitionDialogManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE;
import com.bytedance.android.livesdk.chatroom.event.SetProfileModeEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class ProfileServiceWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public Disposable b;
    public NewProfileDialogLauncher c;
    public List<NewProfileDialogLauncher> d;
    public NewProfileSeeSelfTransitionDialogLauncher e;
    public boolean f;
    public final CompositeDisposable a = new CompositeDisposable();
    public List<? extends ILinkPlayerInfoBridge> g = new ArrayList();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(61:212|(1:380)(1:216)|217|(58:372|(2:376|(2:225|(1:227)(1:379))(0))|228|(1:230)(1:371)|(1:(1:(1:364)(1:365))(1:(1:367)(1:(1:369)(1:370))))(1:(1:234)(1:(1:360)(1:361)))|235|(3:237|(1:239)|240)|241|(3:(1:244)(1:(1:356))|245|(3:251|(1:255)|256))(1:(1:358))|257|(1:259)(1:354)|260|(1:262)|263|(5:265|(1:267)(1:353)|268|(1:270)|271)|272|(1:274)|275|(1:277)|278|(1:280)|281|(1:283)|284|(1:288)|289|(1:291)(1:352)|292|(1:294)|295|(1:297)(3:343|(1:351)(1:349)|350)|298|(1:342)(1:302)|303|(3:305|(1:307)(1:340)|308)(1:341)|309|(1:311)|312|(1:314)(1:339)|315|(3:321|(1:323)|324)|325|(1:327)(1:(1:337)(1:338))|328|(1:330)|331|(6:335|495|422|(1:424)(1:426)|425|429)|430|(6:434|497|435|(1:437)(1:439)|438|442)|443|493|444|(1:454)(1:448)|449|(1:451)(1:453)|452|457|(2:459|460)(2:461|(4:463|(1:465)|466|(4:468|(1:470)(1:475)|471|(2:473|474)(1:512))(1:511))(2:476|477)))(1:221)|222|(1:224)(0)|225|(0)(0)|228|(0)(0)|(1:(0)(0))(0)|235|(0)|241|(0)(0)|257|(0)(0)|260|(0)|263|(0)|272|(0)|275|(0)|278|(0)|281|(0)|284|(2:286|288)|289|(0)(0)|292|(0)|295|(0)(0)|298|(2:300|342)(0)|303|(0)(0)|309|(0)|312|(0)(0)|315|(5:317|319|321|(0)|324)|325|(0)(0)|328|(0)|331|(7:333|335|495|422|(0)(0)|425|429)|430|(7:432|434|497|435|(0)(0)|438|442)|443|493|444|(5:446|454|449|(0)(0)|452)(0)|457|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x079e, code lost:
    
        if (r29 == null) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x090c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x090d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.l.pr.ser15.pro67", "oe", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0444 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0761 A[PHI: r17
      0x0761: PHI (r17v1 boolean) = (r17v0 boolean), (r17v0 boolean), (r17v7 boolean) binds: [B:373:0x075b, B:374:0x075d, B:223:0x046c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0766 A[PHI: r14 r17
      0x0766: PHI (r14v12 boolean) = (r14v11 boolean), (r14v30 boolean) binds: [B:377:0x0762, B:226:0x047b] A[DONT_GENERATE, DONT_INLINE]
      0x0766: PHI (r17v2 boolean) = (r17v1 boolean), (r17v6 boolean) binds: [B:377:0x0762, B:226:0x047b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0786 A[PHI: r2
      0x0786: PHI (r2v1 com.bytedance.android.livesdkapi.depend.model.live.IRoom) = 
      (r2v0 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
      (r2v6 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
      (r2v6 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
     binds: [B:158:0x0286, B:160:0x028e, B:162:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x078b A[PHI: r2 r10
      0x078b: PHI (r2v2 com.bytedance.android.livesdkapi.depend.model.live.IRoom) = 
      (r2v1 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
      (r2v4 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
      (r2v4 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
     binds: [B:387:0x0787, B:165:0x029f, B:167:0x02a5] A[DONT_GENERATE, DONT_INLINE]
      0x078b: PHI (r10v2 boolean) = (r10v1 boolean), (r10v33 boolean), (r10v33 boolean) binds: [B:387:0x0787, B:165:0x029f, B:167:0x02a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0809 A[Catch: Exception -> 0x0826, TryCatch #1 {Exception -> 0x0826, blocks: (B:422:0x0803, B:424:0x0809, B:425:0x080d), top: B:495:0x0803 }] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0877 A[Catch: Exception -> 0x0894, TryCatch #2 {Exception -> 0x0894, blocks: (B:435:0x0871, B:437:0x0877, B:438:0x087b), top: B:497:0x0871 }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x08eb A[Catch: Exception -> 0x090c, TryCatch #0 {Exception -> 0x090c, blocks: (B:444:0x08ce, B:446:0x08da, B:449:0x08e2, B:451:0x08eb, B:452:0x0901), top: B:493:0x08ce }] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0907  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0929  */
    /* JADX WARN: Type inference failed for: r21v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(final com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.servicewidget.ProfileServiceWidget.onEvent(com.bytedance.android.livesdk.chatroom.event.UserProfileEvent):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.f = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.f = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a.clear();
        NewProfileDialogLauncher newProfileDialogLauncher = this.c;
        if (newProfileDialogLauncher != null) {
            newProfileDialogLauncher.LIZ();
        }
        this.c = null;
        List<NewProfileDialogLauncher> list = this.d;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((NewProfileDialogLauncher) it.next()).LIZ();
            }
        }
        List<NewProfileDialogLauncher> list2 = this.d;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        NewProfileSeeSelfTransitionDialogLauncher newProfileSeeSelfTransitionDialogLauncher = this.e;
        if (newProfileSeeSelfTransitionDialogLauncher != null) {
            ALogger.i("TransitionDialogLauncher", "dismiss");
            NewProfileDialogLauncher newProfileDialogLauncher2 = newProfileSeeSelfTransitionDialogLauncher.LIZ;
            if (newProfileDialogLauncher2 != null) {
                newProfileDialogLauncher2.LIZ();
            }
            NewProfileDialogLauncher newProfileDialogLauncher3 = newProfileSeeSelfTransitionDialogLauncher.LIZIZ;
            if (newProfileDialogLauncher3 != null) {
                newProfileDialogLauncher3.LIZ();
            }
            NewProfileTransitionDialogManager newProfileTransitionDialogManager = newProfileSeeSelfTransitionDialogLauncher.LIZJ;
            if (newProfileTransitionDialogManager != null) {
                newProfileTransitionDialogManager.destroy();
            }
            newProfileSeeSelfTransitionDialogLauncher.LIZ = null;
            newProfileSeeSelfTransitionDialogLauncher.LIZIZ = null;
            newProfileSeeSelfTransitionDialogLauncher.LIZJ = null;
        }
        this.e = null;
    }

    /* renamed from: com.bytedance.android.live.profile.servicewidget.ProfileServiceWidget$onLoad$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<SetProfileModeEvent, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ProfileServiceWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/SetProfileModeEvent;)V", 0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(SetProfileModeEvent setProfileModeEvent) {
            ((ProfileServiceWidget) this.receiver).onEvent(setProfileModeEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SetProfileModeEvent setProfileModeEvent) {
            invoke2(setProfileModeEvent);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.live.profile.servicewidget.ProfileServiceWidget$onLoad$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<UserProfileEvent, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ProfileServiceWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/UserProfileEvent;)V", 0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(UserProfileEvent userProfileEvent) throws JSONException {
            ((ProfileServiceWidget) this.receiver).onEvent(userProfileEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UserProfileEvent userProfileEvent) throws JSONException {
            invoke2(userProfileEvent);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.live.profile.servicewidget.ProfileServiceWidget$onLoad$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<C8156030l, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, ProfileServiceWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/live/profile/api/model/TransitionDialogOpenEvent;)V", 0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C8156030l c8156030l) {
            ((ProfileServiceWidget) this.receiver).onEvent(c8156030l);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C8156030l c8156030l) {
            invoke2(c8156030l);
            return Unit.INSTANCE;
        }
    }

    public static boolean Lg(UserProfileEvent userProfileEvent) {
        if (userProfileEvent != null && userProfileEvent.isSkipPrivacyCheck() && new SettingKey<Boolean>() { // from class: X.07zt
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean th(IRoom iRoom) {
        if (iRoom != null && iRoom.getId() > 0 && iRoom.getOwner() != null) {
            return true;
        }
        return false;
    }

    public final void onEvent(C8156030l c8156030l) {
        NewProfileSeeSelfTransitionDialogLauncher newProfileSeeSelfTransitionDialogLauncher = this.e;
        if (newProfileSeeSelfTransitionDialogLauncher != null) {
            ALogger.i("TransitionDialogLauncher", "openTransitionDialog");
            NewProfileTransitionDialogManager newProfileTransitionDialogManager = newProfileSeeSelfTransitionDialogLauncher.LIZJ;
            if (newProfileTransitionDialogManager != null) {
                newProfileTransitionDialogManager.LJII();
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        ArrayList arrayList;
        UserProfileEvent userProfileEvent;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1093702240) {
                if (iHashCode == 1722450802 && key.equals("cmd_show_user_profile") && (userProfileEvent = (UserProfileEvent) kVData.getData()) != null) {
                    userProfileEvent.interactLogLabel = (String) this.dataCenter.get("Log_interact_lable");
                    onEvent(userProfileEvent);
                    return;
                }
                return;
            }
            if (!key.equals("data_online_changed_list")) {
                return;
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter == null || (arrayList = (ArrayList) dataCenter.get("data_online_changed_list", (String) new ArrayList())) == null) {
                arrayList = new ArrayList();
            }
            this.g = arrayList;
        }
    }

    public final void onEvent(com.bytedance.kmp.live.profile.UserProfileEvent userProfileEvent) throws JSONException {
        if (userProfileEvent == null) {
            return;
        }
        UserProfileEvent userProfileEvent2 = new UserProfileEvent(userProfileEvent.LIZIZ);
        userProfileEvent2.setClickUserPosition(userProfileEvent.LIZJ);
        Map<String, String> map = userProfileEvent.LIZLLL;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            HashMap<String, String> map2 = new HashMap<>();
            map2.putAll(linkedHashMap);
            userProfileEvent2.extraFollowParams = map2;
        }
        onEvent(userProfileEvent2);
    }

    public final void onEvent(SetProfileModeEvent setProfileModeEvent) {
        String userId;
        long j;
        long j2;
        long j3;
        Single<C941030aUE<C0AI0>> singleObserveOn;
        Disposable disposableSubscribe = null;
        if (!DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            return;
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        if (setProfileModeEvent != null) {
            userId = setProfileModeEvent.getUserId();
        } else {
            userId = null;
        }
        String userId2 = String.valueOf(userId);
        long jLongValue = 0;
        if (setProfileModeEvent != null) {
            j = setProfileModeEvent.LIZIZ;
            j2 = setProfileModeEvent.LIZJ;
            j3 = setProfileModeEvent.LIZLLL;
        } else {
            j = 0;
            j2 = 0;
            j3 = 0;
        }
        Intrinsics.checkNotNullParameter(userId2, "userId");
        NewProfileApi newProfileApi = (NewProfileApi) LiveClient.get().getService(NewProfileApi.class);
        if (newProfileApi != null) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userId2);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            }
            Single<C941030aUE<C0AI0>> singlePostSetting = newProfileApi.postSetting(jLongValue, 1L, j, j2, j3);
            if (singlePostSetting != null && (singleObserveOn = singlePostSetting.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = singleObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, setProfileModeEvent, 26), 24), new AConsumerS109S0100000_22((Function1) AFLambdaS354S0000000_2.get$arr$(33), 24));
            }
        }
        this.b = disposableSubscribe;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        String str;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        DataCenter dataCenter;
        IRoom iRoom;
        Observable<T> observableFilter;
        Observable map;
        Disposable disposableSubscribe;
        this.f = false;
        this.g = new ArrayList();
        uh(SetProfileModeEvent.class, new AnonymousClass1(this));
        uh(UserProfileEvent.class, new AnonymousClass2(this));
        if (C06EH.LIZ.getValue().booleanValue() && (dataCenter = this.dataCenter) != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null) {
            Map<String, PublishSubject<Object>> map2 = C0P9Y.LIZ;
            PublishSubject publishSubjectLIZ = C0P9Y.LIZ(String.valueOf(iRoom.getId()));
            if (publishSubjectLIZ != null && (observableFilter = publishSubjectLIZ.filter(new Predicate() { // from class: X.0avD
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it instanceof com.bytedance.kmp.live.profile.UserProfileEvent;
                }
            })) != 0 && (map = observableFilter.map(new Function() { // from class: X.02MM
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Function
                public final T apply(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it;
                }
            })) != null) {
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                Observable observableObserveOn = map.observeOn(schedulerMainThread);
                if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 100), 24))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.a);
                }
            }
        }
        uh(C8156030l.class, new AnonymousClass3(this));
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_online_changed_list", this);
            dataCenter2.observe("cmd_show_user_profile", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            str = (String) dataCenter3.get("data_white_cert_schema", (String) null);
        } else {
            str = null;
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.lambda$put$1("data_white_cert_schema", null);
        }
        if (str != null && str.length() != 0 && isScreenPortrait() && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)) != null) {
            iBaseLiveActionHandler.handle(this.context, str);
        }
    }

    public static boolean Ig(IRoom iRoom, UserProfileEvent userProfileEvent) {
        if (userProfileEvent.isForceSecret() && LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE.INSTANCE.getValue().booleanValue() && iRoom != null && iRoom.getRoomAuthStatus() != null && !iRoom.getRoomAuthStatus().isEnableUserCard()) {
            return true;
        }
        return false;
    }

    public final <T> void uh(Class<T> cls, Function1<? super T, Unit> function1) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) function1, 24)), this.a);
    }

    public final boolean Jg(ProfileMonitor profileMonitor, IRoom iRoom, UserProfileEvent userProfileEvent, String str, boolean z) {
        IBaseUser iBaseUser;
        if (userProfileEvent == null) {
            return z;
        }
        InterfaceC956550atG iInteractService = C0BZY.LIZJ().getIInteractService();
        if (userProfileEvent.isAnonymous) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else if (userProfileEvent.user == null && UserIdCompat.Companion.isValidUid(userProfileEvent.getUserIdStr()) && (Intrinsics.areEqual("top_single_room_rank", userProfileEvent.mSource) || Intrinsics.areEqual("single_room_rank", userProfileEvent.mSource) || userProfileEvent.mSource == null)) {
            if (iInteractService == null || !iInteractService.isAnonymousUser(str)) {
                return z;
            }
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else if (ServiceManager.getService(IMiddlewareUserService.class) != null && ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user() != null && Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), str) && ((iInteractService != null && iInteractService.isAnonymousUser(str)) || ((iBaseUser = userProfileEvent.user) != null && iBaseUser.isAnonymous()))) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            IBaseUser iBaseUser2 = userProfileEvent.user;
            if (iBaseUser2 != null && iBaseUser2.isAnonymous()) {
                if (userProfileEvent.forceShowToast) {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
                } else {
                    profileMonitor.LIZLLL = true;
                    LiveRepoDialog.showCommentReportDialog(profileMonitor, C1295704vQ.LIZIZ(this.context), isScreenPortrait(), iRoom, userProfileEvent, C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
                }
            } else {
                IBaseUser iBaseUser3 = userProfileEvent.user;
                if (iBaseUser3 == null || iBaseUser3.isAnonymous() || iInteractService == null || !iInteractService.isAnonymousUser(str)) {
                    return z;
                }
                if (userProfileEvent.forceShowToast) {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a317));
                } else {
                    profileMonitor.LIZLLL = true;
                    LiveRepoDialog.showCommentReportDialog(profileMonitor, C1295704vQ.LIZIZ(this.context), isScreenPortrait(), iRoom, userProfileEvent, C1621630sBy.LJJIII(R.string.__res_0x7f11a317));
                }
            }
        }
        return true;
    }

    public static boolean Kg(IRoom iRoom, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE.INSTANCE.getValue().booleanValue() && iRoom != null && iRoom.getRoomAuthStatus() != null && !iRoom.getRoomAuthStatus().isEnableUserCard() && !z && !z2 && !z3 && !z4 && !z5) {
            return true;
        }
        return false;
    }
}
