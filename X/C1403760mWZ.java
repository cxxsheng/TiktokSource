package X;

import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentLandingParams;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.digg.MomentDiggData;
import com.ss.android.ugc.aweme.closefriends.digg.MomentDiggLottieViewModel;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.moment3.container.MomentActivity;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageAggregationSwitchComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageAnimComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageDialogComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageFloorComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageLegacyComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageWidgetGuideComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPublishDataComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPullWidgetComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentScrollContentComponent;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0mWZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403760mWZ implements InterfaceC1403770mWa, InterfaceC1403940mWr {
    public final List<InterfaceC1403770mWa> a;

    @Override // X.InterfaceC1403770mWa
    public final void onDestroy() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onDestroy();
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onDestroyView() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onDestroyView();
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onDetach() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onDetach();
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onPause() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onPause();
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onResume() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onResume();
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onStart() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onStart();
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onStop() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onStart();
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onConfigurationChanged(Configuration configuration) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onConfigurationChanged(configuration);
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onCreate(bundle);
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onSaveInstanceState(Bundle bundle) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onSaveInstanceState(bundle);
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onViewStateRestored(Bundle bundle) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onViewStateRestored(bundle);
        }
    }

    @Override // X.InterfaceC1403940mWr
    public final <T extends InterfaceC1403350mVu> T LJLLLL(Class<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<T> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (clazz.isAssignableFrom(next.getClass())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1403350mVu)) {
            return null;
        }
        return (T) next;
    }

    public C1403760mWZ(final C1405340mZ7 mExtHelper) {
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        List<InterfaceC1403770mWa> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.a = listSynchronizedList;
        listSynchronizedList.add(new C1403810mWe(mExtHelper));
        listSynchronizedList.add(new MomentPageFloorComponent(mExtHelper));
        listSynchronizedList.add(new MomentScrollContentComponent(mExtHelper));
        listSynchronizedList.add(new C1403440mW3(mExtHelper));
        listSynchronizedList.add(new MomentPageAnimComponent(mExtHelper));
        listSynchronizedList.add(new C1403570mWG(mExtHelper));
        listSynchronizedList.add(new C1404060mX3(mExtHelper));
        listSynchronizedList.add(new MomentPageDialogComponent(mExtHelper));
        listSynchronizedList.add(new AbstractC1403370mVw(mExtHelper) { // from class: X.0mWD
            public TextView e;

            @Override // X.AbstractC1403370mVw
            public final void LLI(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onDestroy() {
                super.onDestroy();
                LLIFFJFJJ();
            }

            public final void LLIFFJFJJ() {
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNull(activityStack);
                ArrayList arrayList = new ArrayList();
                for (Activity activity : activityStack) {
                    if (activity instanceof MomentActivity) {
                        arrayList.add(activity);
                    }
                }
                if (arrayList.isEmpty()) {
                    DoubleCameraController.LIZIZ();
                }
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onCreate(Bundle bundle) {
                LLIFFJFJJ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mExtHelper);
                Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onViewCreated(View view, Bundle bundle) {
                TextView textView;
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xjh);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m63);
                TextView textView2 = this.e;
                if (textView2 != null) {
                    textView2.setText(C1404970mYW.LIZ(String.valueOf(textView2.getText())));
                }
                if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2gy_res_0x7f0ab91f)) != null) {
                    BrandService brandService = BrandService.INSTANCE;
                    String stringValue = SettingsManager.getInstance().getStringValue("moment_fusion_camera_go_detail_text", "查看{social_brand}");
                    brandService.getClass();
                    textView.setText(brandService.getString(brandService.getString(stringValue, BrandService.LIZIZ)));
                    ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS502S0200000_29(view, this, 24));
                }
            }
        });
        listSynchronizedList.add(new MomentPageLegacyComponent(mExtHelper));
        listSynchronizedList.add(new C1403790mWc(mExtHelper));
        listSynchronizedList.add(new C1403000mVL(mExtHelper));
        listSynchronizedList.add(new C1403830mWg(mExtHelper));
        listSynchronizedList.add(new MomentPageWidgetGuideComponent(mExtHelper));
        listSynchronizedList.add(new C1403260mVl(mExtHelper));
        listSynchronizedList.add(new MomentPullWidgetComponent(mExtHelper));
        listSynchronizedList.add(new MomentPageAggregationSwitchComponent(mExtHelper));
        listSynchronizedList.add(new AbstractC1403370mVw(mExtHelper) { // from class: X.0mWk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mExtHelper);
                Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
            }

            @Override // X.AbstractC1403370mVw
            public final void LLI(LifecycleOwner lifecycleOwner) {
                Observable<IMomentPublishModel> observableObservePublishFakeSuccess;
                Observable<IMomentPublishModel> observableObserveOn;
                Disposable disposableSubscribe;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                IMomentPublishManager iMomentPublishManagerLJI = LJIIIIZZ().LIZJ().LJI();
                if (iMomentPublishManagerLJI != null && (observableObservePublishFakeSuccess = ((MomentPublishManager) iMomentPublishManagerLJI).observePublishFakeSuccess()) != null && (observableObserveOn = observableObservePublishFakeSuccess.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 239), 42), new AConsumerS116S0100000_29((Function1) AFLambdaS365S0000000_12.get$arr$(196), 42))) != null) {
                    this.d.add(disposableSubscribe);
                }
                LIZ().LJIJJ().observe(lifecycleOwner, new C508280Jpn(new ALambdaS913S0100000_29(this, ReportExperiment.MASK_REPORT)));
            }
        });
        listSynchronizedList.add(new AbstractC1403370mVw(mExtHelper) { // from class: X.0mTg
            public C1401820mTR e;

            @Override // X.AbstractC1403370mVw
            public final void LLI(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mExtHelper);
                Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onCreate(Bundle bundle) {
                C1401820mTR c1401820mTR;
                String insertedAwemeId;
                C1401820mTR c1401820mTR2;
                AppCompatActivity appCompatActivityActivity = activity();
                if (appCompatActivityActivity != null && (c1401820mTR = (C1401820mTR) ViewModelProviders.of(appCompatActivityActivity).get(C1401820mTR.class)) != null) {
                    this.e = c1401820mTR;
                    if (LJIIJ().getShouldOpenVisitorPanel() && (insertedAwemeId = LJIIJ().getInsertedAwemeId()) != null && (c1401820mTR2 = this.e) != null) {
                        c1401820mTR2.a.setValue(new C979603lX<>(new C1401800mTP(insertedAwemeId, LJIIJ().getInsertUidForVisitorPanel())));
                    }
                }
            }
        });
        listSynchronizedList.add(new AbstractC1403370mVw(mExtHelper) { // from class: X.0mTf
            public MomentDiggLottieViewModel e;

            @Override // X.AbstractC1403370mVw
            public final void LLI(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onDestroy() {
                long jLongValue;
                super.onDestroy();
                MomentDiggLottieViewModel momentDiggLottieViewModel = this.e;
                if (momentDiggLottieViewModel != null) {
                    final ArrayList arrayList = new ArrayList();
                    Map<String, Long> map = momentDiggLottieViewModel.c;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                        if (System.currentTimeMillis() - (((Number) entry.getValue()).longValue() * 1000) < 2592000000L) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        if (momentDiggLottieViewModel.d.containsKey(entry2.getKey())) {
                            String str = (String) entry2.getKey();
                            long jLongValue2 = ((Number) entry2.getValue()).longValue();
                            Long l = (Long) ((LinkedHashMap) momentDiggLottieViewModel.d).get(entry2.getKey());
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            arrayList.add(new MomentDiggData(str, jLongValue2, jLongValue));
                        }
                    }
                    final C1401940mTd c1401940mTd = momentDiggLottieViewModel.b;
                    final String curUserId = AccountProxyService.get().userService().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    c1401940mTd.getClass();
                    Task.call(new Callable() { // from class: X.0mTk
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C1401940mTd c1401940mTd2 = c1401940mTd;
                            String str2 = curUserId;
                            List<MomentDiggData> list = arrayList;
                            c1401940mTd2.getClass();
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("momentDiggTimeCache");
                                sb.append(str2);
                                C2177331A3c.LJ(StringBuilderCache.release(sb), list);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.dig1.mom10", "wrtfi", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                            return Unit.INSTANCE;
                        }
                    }, Task.BACKGROUND_EXECUTOR);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mExtHelper);
                Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onCreate(Bundle bundle) {
                MomentDiggLottieViewModel momentDiggLottieViewModel;
                String insertedAwemeId;
                MomentDiggLottieViewModel momentDiggLottieViewModelLIZ = C1401830mTS.LIZ(activity());
                if (momentDiggLottieViewModelLIZ == null) {
                    return;
                }
                this.e = momentDiggLottieViewModelLIZ;
                momentDiggLottieViewModelLIZ.Zk1();
                if (LJIIJ().getShouldOpenVisitorPanel() && (momentDiggLottieViewModel = this.e) != null && (insertedAwemeId = LJIIJ().getInsertedAwemeId()) != null) {
                    momentDiggLottieViewModel.a.add(insertedAwemeId);
                }
            }
        });
        listSynchronizedList.add(new C1403850mWi(mExtHelper));
        listSynchronizedList.add(new AbstractC1403370mVw(mExtHelper) { // from class: X.0mWl
            public final AObjectS166S0100000_29 e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mExtHelper);
                Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
                this.e = new AObjectS166S0100000_29(this, 82);
            }

            @Override // X.AbstractC1403370mVw
            public final void LLI(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                LIZ().LJIJJ().observe(lifecycleOwner, this.e);
            }
        });
        listSynchronizedList.add(new C1403820mWf(mExtHelper));
        listSynchronizedList.add(new MomentPublishDataComponent(mExtHelper));
        listSynchronizedList.add(new AbstractC1403370mVw(mExtHelper) { // from class: X.0mTl
            @Override // X.AbstractC1403370mVw
            public final void LLI(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onDestroy() {
                super.onDestroy();
                EventBusWrapper.unregister(this);
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onCreate(Bundle bundle) {
                EventBusWrapper.register(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mExtHelper);
                Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onAwemeNotExist(C1402030mTm event) {
                Intrinsics.checkNotNullParameter(event, "event");
                String str = event.LIZ;
                if (str == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAwemeNotExist aid = ");
                sb.append(str);
                ALog.i("MomentColorRingComponent", StringBuilderCache.release(sb));
                C1853500yDx.LIZIZ.LJII(str);
            }
        });
        listSynchronizedList.add(new AbstractC1403370mVw(mExtHelper) { // from class: X.0mWA
            public String e;

            @Override // X.AbstractC1403370mVw
            public final void LLI(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mExtHelper);
                Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
            }

            @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onCreate(Bundle bundle) {
                FragmentActivity fragmentActivity;
                IExternalService iExternalService;
                ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
                INowCameraComponentService nowComponentService;
                NowCameraStageViewModel nowCameraStageViewModelLJIIIIZZ;
                MomentTabState momentTabState;
                if (!(!Intrinsics.areEqual(Boolean.valueOf(LJIIJ().getLandingToNotesTab()), Boolean.TRUE))) {
                    this.e = "notes";
                }
                Activity activity = getActivity();
                if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) != null && (nowCameraStageViewModelLJIIIIZZ = nowComponentService.LJIIIIZZ(fragmentActivity)) != null) {
                    String str = this.e;
                    if (str == null) {
                        str = "new_moment";
                    }
                    if (!Intrinsics.areEqual(str, "new_moment") && Intrinsics.areEqual(str, "notes")) {
                        momentTabState = MomentTabState.NOTES_MOMENT;
                    } else {
                        momentTabState = MomentTabState.NEW_MOMENT;
                    }
                    nowCameraStageViewModelLJIIIIZZ.n = new MomentLandingParams(momentTabState, false, null, 4, null);
                }
            }
        });
    }

    @Override // X.InterfaceC1403770mWa
    public final void onAttach(Activity activity, Fragment fragment) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onAttach(activity, fragment);
        }
    }

    @Override // X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1403770mWa) it.next()).onViewCreated(view, bundle);
        }
    }
}
