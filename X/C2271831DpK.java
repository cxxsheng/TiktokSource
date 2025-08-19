package X;

import X.C562600LvD;
import X.InterfaceC1296520jjb;
import X.InterfaceC1334500kir;
import X.InterfaceC411160FxX;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VisionSearch;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271831DpK implements InterfaceC772940UDp {
    public static final C2271831DpK LIZ = new C2271831DpK();
    public static boolean LIZIZ;

    public final boolean LIZLLL() {
        if (ABManager.getInstance().getIntValue(true, "relate_search_back_strategy", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            if (fragmentActivity.getSupportFragmentManager().findFragmentByTag("VisionSearchFragment") != null || fragmentActivity.getSupportFragmentManager().findFragmentByTag("RelatedSearchFragment") != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity activity = (FragmentActivity) context;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("RelatedSearchFragment");
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2271821DpJ.LIZIZ = new IAdaptUiApi() { // from class: X.10Gd
            @Override // com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi
            public final void LIZJ() {
            }

            @Override // com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi
            public final void LJ() {
            }

            @Override // com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi
            public final void LJFF() {
            }

            @Override // com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi
            public final IAdaptUiApi.APP LIZ() {
                return IAdaptUiApi.APP.tiktok;
            }

            @Override // com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi
            public final boolean LIZIZ() {
                if (ABManager.getInstance().getIntValue(true, "relate_search_back_strategy", 31744, 0) == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.visionsearch.api.IAdaptUiApi
            public final String LIZLLL(int i) {
                String strLIZ = C1HGI.LIZ(i);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getDisplayCount(...)");
                return strLIZ;
            }
        };
        C2271821DpJ.LIZJ = new InterfaceC2268741DkL() { // from class: X.1DpX
            @Override // X.InterfaceC2268741DkL
            public final <V> V LIZ(Callable<V> callable) {
                Intrinsics.checkNotNullParameter(callable, "callable");
                return (V) Task.call(callable, Task.UI_THREAD_EXECUTOR).getResult();
            }
        };
        C2271821DpJ.LIZLLL = new InterfaceC2271921DpT() { // from class: X.14HK
            @Override // X.InterfaceC2271921DpT
            public final int LIZ() {
                int i = C14HE.LJIIL;
                return C920003bv.LIZ.LIZIZ;
            }

            @Override // X.InterfaceC2271921DpT
            public final String getDeviceId() {
                String deviceId = DeviceRegisterManager.getDeviceId();
                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                return deviceId;
            }
        };
        ISearchService.Companion companion = ISearchService.LIZ;
        InterfaceC1894300zHl imageApi = ISearchService.Companion.LIZ(companion).LLZLI();
        Intrinsics.checkNotNullParameter(imageApi, "imageApi");
        C2271821DpJ.LJ = imageApi;
        C2271821DpJ.LJFF = new InterfaceC2271391Doc() { // from class: X.1Doe
            @Override // X.InterfaceC2271391Doc
            public final void log(int i, String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(i, tag, msg);
            }
        };
        C2271821DpJ.LJI = new InterfaceC2271681Dp5() { // from class: X.01yR
            @Override // X.InterfaceC2271681Dp5
            public final String LIZ(String aweme) {
                String aid;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Aweme aweme2 = (Aweme) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), aweme, Aweme.class);
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    return aid;
                }
                return "";
            }

            @Override // X.InterfaceC2271681Dp5
            public final void onEventV3(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(map, "map");
                try {
                    TrackerAttributionWrapper.LIZJ(eventName, "com.ss.android.ugc.aweme.discover.ui.visionsearch.MobMetricsApiImpl", "com.ss.android.ugc.aweme.discover.ui.visionsearch.MobMetricsApiImpl", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0", map);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.vis6.mob26", "oev3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        C2271821DpJ.LJII = new InterfaceC1408920met() { // from class: X.1CmR
            @Override // X.InterfaceC1408920met
            public final <T> T LIZ(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                return (T) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://webcast.amemv.com").create(clazz);
            }
        };
        C2271821DpJ.LJIIIIZZ = new InterfaceC2271691Dp6() { // from class: X.0kis
            public Disposable LIZ;
            public final Map<String, Aweme> LIZIZ = new LinkedHashMap();

            @Override // X.InterfaceC2271691Dp6
            public final void LIZ() {
                ((LinkedHashMap) this.LIZIZ).clear();
            }

            @Override // X.InterfaceC2271691Dp6
            public final void LIZIZ(final Context context2, final List awemeList, final String currentVideoId, final String searchId, final String entranceType, final String sessionId, final String str, final String feedGroupId, final C2271561Dot dataFetcher, final View anchorView, final C2271701Dp7 onDetailVideoExitlListener) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(currentVideoId, "currentVideoId");
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                Intrinsics.checkNotNullParameter(entranceType, "entranceType");
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(feedGroupId, "feedGroupId");
                Intrinsics.checkNotNullParameter(dataFetcher, "dataFetcher");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(onDetailVideoExitlListener, "onDetailVideoExitlListener");
                try {
                    Disposable disposable = this.LIZ;
                    if (disposable != null) {
                        Intrinsics.checkNotNull(disposable);
                        if (!disposable.isDisposed()) {
                            Disposable disposable2 = this.LIZ;
                            Intrinsics.checkNotNull(disposable2);
                            disposable2.dispose();
                        }
                    }
                    this.LIZ = Observable.create(new ObservableOnSubscribe() { // from class: X.025I
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<List<Aweme>> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            ArrayList arrayList = new ArrayList();
                            List<String> list = awemeList;
                            C1334510kis c1334510kis = this;
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Aweme aweme = (Aweme) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), (String) it.next(), Aweme.class);
                                Intrinsics.checkNotNull(aweme);
                                c1334510kis.getClass();
                                Intrinsics.checkNotNullParameter(aweme, "aweme");
                                Aweme awemeById = AwemeService.LJIJI().getAwemeById(aweme.getAid());
                                if (awemeById != null && !TextUtils.isEmpty(aweme.getAid()) && !aweme.isProhibited() && !aweme.isSelfSee()) {
                                    try {
                                        aweme.update(awemeById);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.rou13", "uaw", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    aweme = awemeById;
                                } else {
                                    AwemeService.LJIJI().LLIIIZ(aweme);
                                }
                                arrayList.add(aweme);
                            }
                            emitter.onNext(arrayList);
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new Function1<List<? extends Aweme>, Unit>() { // from class: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.RouterApiImpl$jumpToDetailActivity$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Aweme> list) {
                            List<? extends Aweme> list2 = list;
                            try {
                                String str2 = currentVideoId;
                                Bundle bundle = new Bundle();
                                ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
                                InterfaceC411160FxX interfaceC411160FxX = dataFetcher;
                                Intrinsics.checkNotNull(list2);
                                C562600LvD.LIZ = iSearchServiceLIZ.LIZLLL(interfaceC411160FxX, list2, true);
                                bundle.putString("id", str2);
                                bundle.putString("video_from", "from_visual_search_result");
                                bundle.putString("refer", "visual_search_result");
                                bundle.putInt("page_type", 18);
                                bundle.putString("search_id", searchId);
                                if (!TextUtils.isEmpty(str)) {
                                    bundle.putString("video_from", str);
                                }
                                bundle.putString("VS_SESSION_ID", sessionId);
                                bundle.putString("VS_ENTRANCE_TYPE", entranceType);
                                bundle.putString("VS_ENTER_FROM", "visual_search_result");
                                bundle.putString("VS_GROUP_ID", feedGroupId);
                                bundle.putString("live_enter_method", "live_cell");
                                Intent intent = new Intent(context2, (Class<?>) DetailActivity.class);
                                intent.putExtras(bundle);
                                Context context3 = context2;
                                View view = anchorView;
                                final InterfaceC1334500kir interfaceC1334500kir = onDetailVideoExitlListener;
                                InterfaceC1296520jjb interfaceC1296520jjb = new InterfaceC1296520jjb() { // from class: X.0kiq
                                    @Override // X.InterfaceC1296520jjb
                                    public final void LIZ(Aweme aweme) {
                                        String aid;
                                        InterfaceC1334500kir interfaceC1334500kir2 = interfaceC1334500kir;
                                        if (aweme == null || (aid = aweme.getAid()) == null) {
                                            aid = "";
                                        }
                                        interfaceC1334500kir2.LIZ(aid);
                                    }
                                };
                                DetailActivity.U4(context3, intent, view);
                                DetailActivity.x1 = interfaceC1296520jjb;
                                VideoPreLoadHelper.LIZ(list2.get(0));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.RouterApiImpl$jumpToDetailActivity$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            return Unit.INSTANCE;
                        }
                    }, 34), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(236), 34));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.rou13", "jutdetac", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        C2271821DpJ.LJIIJ = new InterfaceC2271941DpV() { // from class: X.1DpR
            @Override // X.InterfaceC2271941DpV
            public final void LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                DmtToast.makeNegativeToast(context2, "网络错误，请检查网络后重试").show();
            }
        };
        C2271821DpJ.LJIIIZ = new InterfaceC2219671BnO() { // from class: X.1BnQ
            /* JADX WARN: Type inference failed for: r0v0, types: [X.1BnP] */
            @Override // X.InterfaceC2219671BnO
            public final C2219681BnP LIZ() {
                return new InterfaceC2219661BnN() { // from class: X.1BnP
                    @Override // X.InterfaceC2219661BnN
                    public final void LIZ(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // X.InterfaceC2219661BnN
                    public final void getErrorView(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // X.InterfaceC2219661BnN
                    public final DmtLoadingLayout getLoadingView(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new DmtLoadingLayout(context2);
                    }
                };
            }
        };
        C2271821DpJ.LJFF = new InterfaceC2271391Doc() { // from class: X.1Doe
            @Override // X.InterfaceC2271391Doc
            public final void log(int i, String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(i, tag, msg);
            }
        };
        new Object() { // from class: X.1DpW
        };
        InterfaceC1191280gzr experimentApi = ISearchService.Companion.LIZ(companion).getExperimentApi();
        Intrinsics.checkNotNullParameter(experimentApi, "experimentApi");
        C04H7.LIZ = context.getApplicationContext().getApplicationContext();
        C2271821DpJ.LIZ = true;
    }

    public final boolean LIZJ(C1318760kJT dataCenter, long j, Aweme aweme, String eventType) {
        String title;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null) {
            return false;
        }
        String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String aid = aweme.getAid();
        VisionSearch visionSearch = aweme.getVisionSearch();
        if (visionSearch != null) {
            title = visionSearch.getTitle();
        } else {
            title = null;
        }
        dataCenter.bl1(new C1334550kiw(j, json, aid, eventType, title), "key_vs_start_param");
        LIZIZ = true;
        return true;
    }
}
