package com.bytedance.android.live.soloktv.karaokestation.view;

import X.AbstractC1419370mvk;
import X.AbstractC655170Pg8;
import X.AnonymousClass0680;
import X.C05F3;
import X.C0B7F;
import X.C0C07;
import X.C0FT7;
import X.C1621630sBy;
import X.C270860Acj;
import X.C271350AdW;
import X.C289910BHu;
import X.C297190Be6;
import X.C442650HHg;
import X.C618920O9f;
import X.C649420PSn;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653560PdX;
import X.C653580PdZ;
import X.C655420PgX;
import X.C655500Pgf;
import X.C655510Pgg;
import X.C655530Pgi;
import X.C655580Pgn;
import X.C655610Pgq;
import X.C655890PhI;
import X.C656200Phn;
import X.C660290PoO;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC270890Acm;
import X.InterfaceC271390Ada;
import X.InterfaceC297200Be7;
import X.InterfaceC654820PfZ;
import X.InterfaceC655140Pg5;
import X.InterfaceC655600Pgp;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.jsbridge.base.AbsAddSongMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsLynxReportResponseMethod;
import com.bytedance.android.live.browser.jsbridge.base.AddSongParamModel;
import com.bytedance.android.live.browser.jsbridge.base.AddSongResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LynxReportResponseParamModel;
import com.bytedance.android.live.browser.jsbridge.base.LynxReportResponseResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.view.ScrollControlViewPager;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.SecondLevelTabView;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.ordersong.view.KtvTextSwitcher;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.ktv.common.view.CommomKtvButton;
import com.bytedance.android.live.ktv.common.view.LiveOnlineAvatarView;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.karaokestation.model.AddSongSourceType;
import com.bytedance.android.live.soloktv.model.RecommendItem;
import com.bytedance.android.live.soloktv.util.SoloKtvSettingHelper;
import com.bytedance.android.live.soloktv.view.HomeGuideDialog;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SoloUiKtvConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS418S0000000_5;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS591S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SoloKtvHomeFragment extends Fragment implements InterfaceC654820PfZ, SceneInterface {
    public static final /* synthetic */ int S = 0;
    public View A;
    public ConstraintLayout B;
    public View C;
    public KtvTextSwitcher D;
    public final SoloUiKtvConfig E;
    public FrameLayout F;
    public C655610Pgq G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public AppBarLayout f6187J;
    public FrameLayout K;
    public FrameLayout L;
    public SecondLevelTabView M;
    public ScrollControlViewPager N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f6188O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final String c;
    public final InterfaceC271390Ada d;
    public final ArrayList<Long> e;
    public int f;
    public final Lazy g;
    public final Lazy h;
    public C0FT7 j;
    public boolean k;
    public C655510Pgg l;

    /* renamed from: m, reason: collision with root package name */
    public C655500Pgf f6189m;
    public C297190Be6<RecommendItem> n;
    public View o;
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f6190t;
    public ImageView u;
    public TextView v;
    public TextView w;
    public ImageView x;
    public View y;
    public View z;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/karaokestation/view/SoloKtvHomeFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SoloKtvHomeFragment";
    }

    @Override // X.InterfaceC654820PfZ
    public final void onFirstLevelTabSelectStateChange(boolean z) {
    }

    @Override // X.InterfaceC654820PfZ
    public final void resetData() {
    }

    @Override // X.InterfaceC654820PfZ
    public final void setCartAnimView(View view, View view2, View view3) {
    }

    @Override // X.InterfaceC654820PfZ
    public final FirstLevelTab getFirstLevelTab() {
        return FirstLevelTab.OrderSongTab;
    }

    public SoloKtvHomeFragment() {
        this(null, null);
    }

    @Override // X.InterfaceC654820PfZ
    public final String getFirstLevelTabFragmentName() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af93);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public final List<InterfaceC655140Pg5> vV() {
        return (List) this.f6188O.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((CompositeDisposable) this.h.getValue()).clear();
        C0FT7 c0ft7 = this.j;
        if (c0ft7 != null) {
            c0ft7.remove();
        }
        FrameLayout frameLayout = this.K;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        C655510Pgg c655510Pgg = this.l;
        if (c655510Pgg != null) {
            c655510Pgg.release();
        }
        this.l = null;
        C655500Pgf c655500Pgf = this.f6189m;
        if (c655500Pgf != null) {
            c655500Pgf.release();
        }
        this.f6189m = null;
    }

    public final void openSearchWidget() {
        String str;
        C270860Acj c270860AcjTj;
        InterfaceC271390Ada interfaceC271390Ada = this.d;
        if (interfaceC271390Ada == null || (c270860AcjTj = interfaceC271390Ada.Tj(FirstLevelTab.OrderSongTab.getValue())) == null || (str = c270860AcjTj.LIZ) == null) {
            str = "";
        }
        InterfaceC655600Pgp interfaceC655600Pgp = (InterfaceC655600Pgp) this.H.getValue();
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.CR(new C271350AdW(str, 3));
        }
        C655610Pgq c655610Pgq = this.G;
        if (c655610Pgq != null) {
            c655610Pgq.LIZ();
        }
        ConstraintLayout constraintLayout = this.B;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        FrameLayout frameLayout = this.F;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    public final void uV() {
        boolean z;
        boolean z2;
        Context context = getContext();
        if (context != null) {
            C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
            if (C656200Phn.LIZ().LIZJ && !this.k) {
                this.k = true;
                ToastUtil.systemToast(C442650HHg.LIZ(), R.string.__res_0x7f11afae);
            } else {
                PluginProperty<Integer> pluginProperty = C0C07.LIZIZ;
                Integer numLIZ = pluginProperty.LIZ();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(new Date());
                int i = calendar.get(3);
                InterfaceC270890Acm interfaceC270890Acm = (InterfaceC270890Acm) this.I.getValue();
                if (interfaceC270890Acm != null && interfaceC270890Acm.getSungSongCount() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                int iIntValue = ((Number) C668970Q5s.LJLJJI.getValue(null, C668970Q5s.LIZ[81])).intValue();
                if (iIntValue > 0 && iIntValue != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((numLIZ == null || i != numLIZ.intValue()) && !isDetached() && z && z2) {
                    IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                    if (iMiddleWareHostContext == null || !iMiddleWareHostContext.isOscarRun(context)) {
                        C653560PdX c653560PdX = C653560PdX.LIZ;
                        ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 226);
                        c653560PdX.getClass();
                        HomeGuideDialog homeGuideDialog = new HomeGuideDialog();
                        homeGuideDialog.setCancelable(true);
                        homeGuideDialog.setComfirmFunc(aLambdaS846S0100000_15);
                        homeGuideDialog.show(context);
                    }
                    C289910BHu.LJ(pluginProperty, Integer.valueOf(i));
                } else {
                    requireActivity().finish();
                }
                C618920O9f.LIZ = null;
                C660290PoO c660290PoO2 = SaveProgressFloatWindowManager.LJIIJ;
                C656200Phn.LIZ().LIZJ("leave", null, false);
            }
        } else {
            C618920O9f.LIZ = null;
            C660290PoO c660290PoO22 = SaveProgressFloatWindowManager.LJIIJ;
            C656200Phn.LIZ().LIZJ("leave", null, false);
        }
        C653580PdZ.G.getClass();
        C652710PcA.LJJIL(null, C652510Pbq.LIZ().f);
    }

    public final void initSearchContainer(View view) {
        FrameLayout frameLayout;
        Context context;
        C655610Pgq c655610Pgq = null;
        if (view != null && (context = view.getContext()) != null) {
            C655610Pgq c655610Pgq2 = new C655610Pgq((SoloKtvSearchOuterCallback) this.R.getValue(), context, true, 12);
            c655610Pgq2.setGoFeedbackAction(new ALambdaS899S0100000_15(context, 332));
            UtilityKotlinExtentionsKt.LJIJI(c655610Pgq2);
            c655610Pgq2.setBackground(null);
            c655610Pgq = c655610Pgq2;
        }
        this.G = c655610Pgq;
        FrameLayout frameLayout2 = this.F;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
        C655610Pgq c655610Pgq3 = this.G;
        if (c655610Pgq3 != null && (frameLayout = this.F) != null) {
            frameLayout.addView(c655610Pgq3);
        }
        FrameLayout frameLayout3 = this.F;
        if (frameLayout3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        long j;
        long j2;
        Observable<Unit> observableRegisterExternalMethodFactory;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().fl1("first");
        SoloKtvOrderSongDataContext.e.getClass();
        InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
        if (interfaceC270890AcmLIZ != null) {
            interfaceC270890AcmLIZ.syncPersonalKaraokeTabList();
        }
        C655530Pgi c655530Pgi = C652510Pbq.LIZ().h;
        if (c655530Pgi != null) {
            j = c655530Pgi.LIZJ;
        } else {
            j = 0;
        }
        C655530Pgi c655530Pgi2 = C652510Pbq.LIZ().h;
        if (c655530Pgi2 != null) {
            j2 = c655530Pgi2.LIZIZ;
        } else {
            j2 = 0;
        }
        InterfaceC271390Ada interfaceC271390Ada = this.d;
        if (interfaceC271390Ada != null) {
            interfaceC271390Ada.Vt(0L, FirstLevelTab.OrderSongTab.getValue(), "", 6, j2, j, false, null, AFLambdaS354S0000000_2.get$arr$(34));
        }
        C655530Pgi c655530Pgi3 = C652510Pbq.LIZ().h;
        if (c655530Pgi3 != null) {
            long j3 = c655530Pgi3.LIZ;
            if (j3 != 0) {
                InterfaceC270890Acm interfaceC270890AcmLIZ2 = SoloKtvOrderSongDataContext.Companion.LIZ();
                if (interfaceC270890AcmLIZ2 != null) {
                    interfaceC270890AcmLIZ2.anchorGetSongInfo(j3);
                }
                C655530Pgi c655530Pgi4 = C652510Pbq.LIZ().h;
                C655530Pgi c655530PgiLIZ = null;
                if (c655530Pgi4 != null) {
                    c655530PgiLIZ = C655530Pgi.LIZ(c655530Pgi4, 0, null, 126);
                }
                C652510Pbq.LIZ().h = c655530PgiLIZ;
            }
        }
        InterfaceC270890Acm interfaceC270890AcmLIZ3 = SoloKtvOrderSongDataContext.Companion.LIZ();
        if (interfaceC270890AcmLIZ3 != null) {
            interfaceC270890AcmLIZ3.gf1();
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBaseBrowserService.class);
        if (iBaseBrowserService != null && (observableRegisterExternalMethodFactory = iBaseBrowserService.registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0PRZ
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("lynxReportResponse", new BaseStatefulMethod.Provider() { // from class: X.0PRa
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbsLynxReportResponseMethod<LynxReportResponseParamModel, LynxReportResponseResultModel>() { // from class: X.0PeE
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                LynxReportResponseParamModel params = (LynxReportResponseParamModel) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                if (Intrinsics.areEqual(params.getRequestName(), "personal_karaoke_banner_list")) {
                                    Integer responseResult = params.getResponseResult();
                                    boolean z = true;
                                    if (responseResult != null && responseResult.intValue() == 1) {
                                        z = false;
                                    }
                                    C653580PdZ.G.getClass();
                                    C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
                                    InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c653580PdZLIZ.B.LIZ(c653580PdZLIZ, C653580PdZ.H[8]);
                                    if (interfaceC1162304Zu != null) {
                                        interfaceC1162304Zu.setValue(Boolean.valueOf(z));
                                    }
                                }
                                LynxReportResponseResultModel lynxReportResponseResultModel = new LynxReportResponseResultModel();
                                lynxReportResponseResultModel.setCode(LynxReportResponseResultModel.Code.Success);
                                lynxReportResponseResultModel.setMsg("请求成功");
                                finishWithResult(lynxReportResponseResultModel);
                            }
                        };
                    }
                });
                linkedHashMap.put("addSong", new BaseStatefulMethod.Provider() { // from class: X.0Acg
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbsAddSongMethod<AddSongParamModel, AddSongResultModel>() { // from class: X.0Ace
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                AddSongParamModel params = (AddSongParamModel) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Integer requestMode = params.getRequestMode();
                                if (requestMode != null && requestMode.intValue() == 6) {
                                    try {
                                        KtvMusic ktvMusic = (KtvMusic) GsonHelper.get().fromJson(params.getSong(), KtvMusic.class);
                                        if (ktvMusic != null) {
                                            String fromRequestType = params.getFromRequestType();
                                            if (fromRequestType == null) {
                                                fromRequestType = "推荐";
                                            }
                                            MusicPanel musicPanel = new MusicPanel(ktvMusic, 0, fromRequestType, false, null, null, null, 536870902);
                                            SoloKtvOrderSongDataContext.e.getClass();
                                            InterfaceC270890Acm interfaceC270890AcmLIZ4 = SoloKtvOrderSongDataContext.Companion.LIZ();
                                            if (interfaceC270890AcmLIZ4 != null) {
                                                Context context2 = context.getContext();
                                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                interfaceC270890AcmLIZ4.TQ(context2, musicPanel, null, AddSongSourceType.RANK_LIST);
                                            }
                                            AddSongResultModel addSongResultModel = new AddSongResultModel();
                                            addSongResultModel.setCode(AddSongResultModel.Code.Success);
                                            addSongResultModel.setMsg("请求成功");
                                            finishWithResult(addSongResultModel);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.sol.js.sol16", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        };
                    }
                });
                return linkedHashMap;
            }
        })) != null && (disposableSubscribe = observableRegisterExternalMethodFactory.subscribe()) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.h.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateSecondLevelTabList(List<C270860Acj> list) {
        List<C270860Acj> listZi1;
        List<C270860Acj> listZi12;
        List<C270860Acj> listZi13;
        List<C270860Acj> listZi14;
        InterfaceC655140Pg5 soloKtvSecondLevelTabFragment;
        if (!vV().isEmpty()) {
            return;
        }
        List<InterfaceC655140Pg5> listVV = vV();
        listVV.clear();
        InterfaceC271390Ada interfaceC271390Ada = this.d;
        if (interfaceC271390Ada != null && (listZi14 = interfaceC271390Ada.Zi1(FirstLevelTab.OrderSongTab.getValue())) != null) {
            for (C270860Acj c270860Acj : listZi14) {
                if (c270860Acj.LIZ()) {
                    C655580Pgn c655580Pgn = SoloOrderSubListFragment.Companion;
                    InterfaceC271390Ada interfaceC271390Ada2 = this.d;
                    c655580Pgn.getClass();
                    soloKtvSecondLevelTabFragment = new SoloOrderSubListFragment(c270860Acj, interfaceC271390Ada2);
                } else {
                    C655420PgX c655420PgX = SoloKtvSecondLevelTabFragment.Companion;
                    InterfaceC271390Ada interfaceC271390Ada3 = this.d;
                    c655420PgX.getClass();
                    soloKtvSecondLevelTabFragment = new SoloKtvSecondLevelTabFragment(c270860Acj, interfaceC271390Ada3);
                }
                listVV.add(soloKtvSecondLevelTabFragment);
            }
        }
        C655890PhI c655890PhI = (C655890PhI) this.P.getValue();
        if (c655890PhI != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(vV());
            c655890PhI.LJJ(arrayList);
        }
        InterfaceC271390Ada interfaceC271390Ada4 = this.d;
        C270860Acj c270860Acj2 = null;
        if (interfaceC271390Ada4 != null && (listZi1 = interfaceC271390Ada4.Zi1(FirstLevelTab.OrderSongTab.getValue())) != null && !listZi1.isEmpty()) {
            String str = this.c;
            if (str != null && str.length() != 0) {
                InterfaceC271390Ada interfaceC271390Ada5 = this.d;
                if (interfaceC271390Ada5 != null && (listZi13 = interfaceC271390Ada5.Zi1(FirstLevelTab.OrderSongTab.getValue())) != null) {
                    Iterator<T> it = listZi13.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C270860Acj) next).LIZ, this.c)) {
                            c270860Acj2 = next;
                            break;
                        }
                    }
                    c270860Acj2 = c270860Acj2;
                }
            } else {
                InterfaceC271390Ada interfaceC271390Ada6 = this.d;
                if (interfaceC271390Ada6 != null && (listZi12 = interfaceC271390Ada6.Zi1(FirstLevelTab.OrderSongTab.getValue())) != null) {
                    Iterator<T> it2 = listZi12.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((C270860Acj) next2).LJII) {
                            c270860Acj2 = next2;
                            break;
                        }
                    }
                    c270860Acj2 = c270860Acj2;
                }
            }
        }
        wV(true, SecondLevelTabViewSelectedType.Default, c270860Acj2);
        SecondLevelTabView secondLevelTabView = this.M;
        if (secondLevelTabView != null) {
            secondLevelTabView.setDataAndNotify(list);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [X.0Pgf, com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate] */
    public final void xV(int i) {
        InterfaceC270890Acm interfaceC270890Acm;
        TextView textView;
        TextView textView2;
        String currentUserIdStr;
        String str;
        String str2;
        String str3;
        String str4;
        C655530Pgi c655530Pgi;
        C655530Pgi c655530Pgi2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (this.f == i) {
            return;
        }
        this.f = i;
        if (i == FirstLevelTab.OrderSongTab.getValue()) {
            textView = this.v;
            textView2 = this.w;
            ViewGroup viewGroup = this.p;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view = this.z;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.A;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.q;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.r;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
        } else {
            FirstLevelTab firstLevelTab = FirstLevelTab.RealTimeChorusTab;
            C655530Pgi c655530PgiLIZ = null;
            if (i != firstLevelTab.getValue()) {
                return;
            }
            ViewGroup viewGroup4 = this.p;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            View view3 = this.z;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.A;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            if (KtvSettingHelper.LJIILLIIL()) {
                ViewGroup viewGroup5 = this.r;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(0);
                }
                ViewGroup viewGroup6 = this.q;
                if (viewGroup6 != null) {
                    viewGroup6.setVisibility(8);
                }
                if (this.f6189m == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                        currentUserIdStr = "";
                    }
                    linkedHashMap.put("user_id", currentUserIdStr);
                    C653580PdZ.G.getClass();
                    C655530Pgi c655530Pgi3 = C652510Pbq.LIZ().h;
                    if (c655530Pgi3 == null || (str = c655530Pgi3.LIZLLL) == null) {
                        str = "";
                    }
                    linkedHashMap.put("live_type", str);
                    C655530Pgi c655530Pgi4 = C652510Pbq.LIZ().h;
                    if (c655530Pgi4 == null || (str2 = c655530Pgi4.LJ) == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("function_type", str2);
                    String str5 = C652510Pbq.LIZ().l;
                    if (str5 == null) {
                        str5 = "";
                    }
                    linkedHashMap.put("enter_from", str5);
                    C655530Pgi c655530Pgi5 = C652510Pbq.LIZ().h;
                    if (c655530Pgi5 == null || c655530Pgi5.LJFF != firstLevelTab.getValue() || (c655530Pgi2 = C652510Pbq.LIZ().h) == null || (str3 = c655530Pgi2.LJI) == null) {
                        str3 = "";
                    }
                    linkedHashMap.put("current_selected_tab", str3);
                    linkedHashMap.put("enable_font_scale", ProfileManager.VERSION);
                    linkedHashMap.put("font_scale", String.valueOf(C649420PSn.LIZ()));
                    C655530Pgi c655530Pgi6 = C652510Pbq.LIZ().h;
                    if (c655530Pgi6 == null || (str4 = c655530Pgi6.LJI) == null) {
                        str4 = "";
                    }
                    if (!TextUtils.isEmpty(str4) && (c655530Pgi = C652510Pbq.LIZ().h) != null && c655530Pgi.LJFF == firstLevelTab.getValue()) {
                        C655530Pgi c655530Pgi7 = C652510Pbq.LIZ().h;
                        if (c655530Pgi7 != null) {
                            c655530PgiLIZ = C655530Pgi.LIZ(c655530Pgi7, 0, "", 63);
                        }
                        C652510Pbq.LIZ().h = c655530PgiLIZ;
                    }
                    final String strLIZ = AnonymousClass0680.LIZ((String) SoloKtvSettingHelper.LIZIZ.getValue(), linkedHashMap);
                    final Context context = getContext();
                    if (context != null) {
                        final WeakReference weakReference = new WeakReference(this.r);
                        final Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(strLIZ);
                        final int iLJJI = C1621630sBy.LJJI();
                        ?? r5 = new AnnieHybridComponentDelegate(iLJJI, context, uriCreateLynxSchemeByUrl, strLIZ, weakReference) { // from class: X.0Pgf
                            public final WeakReference<ViewGroup> LIZJ;
                            public final String LIZLLL;

                            @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
                            public final void LIZ(HybridCard hybridCard, String str6) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("initBannerView, onLoadFailed failed, infoLynxUrl: ");
                                sb.append(this.LIZLLL);
                                sb.append(", errMsg: ");
                                sb.append(str6);
                                ALogger.e("BannerWidget", StringBuilderCache.release(sb));
                                ViewGroup viewGroup7 = this.LIZJ.get();
                                if (viewGroup7 != null) {
                                    viewGroup7.setVisibility(8);
                                }
                            }

                            @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
                            public final void LIZIZ(HybridCard hybridCard, View view5, int i2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("initRTChorusLaunchPage onViewCreated success, infoLynxUrl: ");
                                sb.append(this.LIZLLL);
                                ALogger.i("BannerWidget", StringBuilderCache.release(sb));
                                ViewGroup viewGroup7 = this.LIZJ.get();
                                if (viewGroup7 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup7);
                                }
                                ViewGroup viewGroup8 = this.LIZJ.get();
                                if (viewGroup8 != null) {
                                    viewGroup8.addView(hybridCard);
                                }
                                ViewGroup viewGroup9 = this.LIZJ.get();
                                if (viewGroup9 != null) {
                                    viewGroup9.setVisibility(0);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(weakReference, "container");
                                Intrinsics.checkNotNullParameter(strLIZ, "finalLynxUrl");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(uriCreateLynxSchemeByUrl, "originUri");
                                this.LIZJ = weakReference;
                                this.LIZLLL = strLIZ;
                            }
                        };
                        this.f6189m = r5;
                        r5.loadUrl(strLIZ);
                    }
                }
            } else {
                ViewGroup viewGroup7 = this.r;
                if (viewGroup7 != null) {
                    viewGroup7.setVisibility(8);
                }
                ViewGroup viewGroup8 = this.q;
                if (viewGroup8 != null) {
                    viewGroup8.setVisibility(0);
                }
                HashMap map = new HashMap();
                C652710PcA.LJJI(true, map);
                MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_livepage_show", map, IRoom.class);
                if (this.f6190t != null && (interfaceC270890Acm = (InterfaceC270890Acm) this.I.getValue()) != null) {
                    interfaceC270890Acm.ch0(new ALambdaS890S0100000_6(this, 539));
                }
            }
            textView = this.w;
            textView2 = this.v;
        }
        if (textView != null) {
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView.setTypeface(Typeface.DEFAULT, 1);
        }
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#76787E"));
            textView2.setTypeface(Typeface.DEFAULT, 0);
        }
    }

    @Override // X.InterfaceC654820PfZ
    public final void onSecondLevelTabViewSelected(C270860Acj c270860Acj, SecondLevelTabViewSelectedType secondLevelTabViewSelectedType) {
        Intrinsics.checkNotNullParameter(secondLevelTabViewSelectedType, "secondLevelTabViewSelectedType");
    }

    public SoloKtvHomeFragment(String str, InterfaceC271390Ada interfaceC271390Ada) {
        this.c = str;
        this.d = interfaceC271390Ada;
        this.e = new ArrayList<>();
        this.f = FirstLevelTab.Unknown.getValue();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(103));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(105));
        this.E = C668970Q5s.LJJJZ();
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(104));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(107));
        this.f6188O = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(106));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 224));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 225));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 228));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0Pgg, com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0FT7, androidx.activity.OnBackPressedCallback] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String str;
        String str2;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        List<C270860Acj> listZi1;
        List<C270860Acj> listZi12;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().E = System.currentTimeMillis();
        SecondLevelTabView secondLevelTabView = this.M;
        if (secondLevelTabView != null) {
            secondLevelTabView.setTabSelectedAction(new ALambdaS899S0100000_15(this, 331));
            secondLevelTabView.setCreateCustomViewTabAction(AFLambdaS369S0000000_15.get$arr$(103));
            secondLevelTabView.setSecondLevelTabItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05gp
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view2, parent, state);
                    outRect.left = 0;
                    outRect.right = C652210PbM.LIZ(8.0f);
                    outRect.top = 0;
                    outRect.bottom = 0;
                }
            });
            secondLevelTabView.LJIJJLI();
        }
        ScrollControlViewPager scrollControlViewPager = this.N;
        if (scrollControlViewPager != null) {
            scrollControlViewPager.a = true;
            scrollControlViewPager.addOnPageChangeListener((AbstractC655170Pg8) this.Q.getValue());
            scrollControlViewPager.setOffscreenPageLimit(3);
            scrollControlViewPager.setAdapter((PagerAdapter) this.P.getValue());
        }
        InterfaceC271390Ada interfaceC271390Ada = this.d;
        if (interfaceC271390Ada != null && (listZi12 = interfaceC271390Ada.Zi1(FirstLevelTab.OrderSongTab.getValue())) != null) {
            updateSecondLevelTabList(listZi12);
        }
        InterfaceC271390Ada interfaceC271390Ada2 = this.d;
        if (interfaceC271390Ada2 != null && (listZi1 = interfaceC271390Ada2.Zi1(FirstLevelTab.OrderSongTab.getValue())) != null) {
            for (C270860Acj c270860Acj : listZi1) {
                int size = vV().size();
                int i = c270860Acj.LJIIJJI;
                if (i >= 0 && i < size) {
                    InterfaceC655140Pg5 interfaceC655140Pg5 = vV().get(c270860Acj.LJIIJJI);
                    if (interfaceC655140Pg5.isFragmentReady()) {
                        interfaceC655140Pg5.setDataAndNotify(c270860Acj, interfaceC655140Pg5.getFillAdapterDataAction(null));
                    } else {
                        interfaceC655140Pg5.setFragmentReadyAction(new ALambdaS540S0200000_15(interfaceC655140Pg5, c270860Acj, 32));
                    }
                }
            }
        }
        InterfaceC271390Ada interfaceC271390Ada3 = this.d;
        if (interfaceC271390Ada3 != null) {
            interfaceC271390Ada3.Br(this, new AObjectS153S0100000_15(this, 78));
        }
        InterfaceC271390Ada interfaceC271390Ada4 = this.d;
        if (interfaceC271390Ada4 != null) {
            interfaceC271390Ada4.sj0(this, new AObjectS153S0100000_15(this, 79));
        }
        InterfaceC271390Ada interfaceC271390Ada5 = this.d;
        if (interfaceC271390Ada5 != null) {
            interfaceC271390Ada5.hp(this, new AObjectS153S0100000_15(this, 80));
        }
        InterfaceC655600Pgp interfaceC655600Pgp = (InterfaceC655600Pgp) this.H.getValue();
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.Sr(this, new AObjectS153S0100000_15(this, 81));
        }
        InterfaceC655600Pgp interfaceC655600Pgp2 = (InterfaceC655600Pgp) this.H.getValue();
        if (interfaceC655600Pgp2 != null) {
            interfaceC655600Pgp2.eQ0();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C653580PdZ.G.getClass();
        C655530Pgi c655530Pgi = C652510Pbq.LIZ().h;
        String str3 = "";
        if (c655530Pgi == null || (str = c655530Pgi.LIZLLL) == null) {
            str = "";
        }
        linkedHashMap.put("live_type", str);
        C655530Pgi c655530Pgi2 = C652510Pbq.LIZ().h;
        if (c655530Pgi2 == null || (str2 = c655530Pgi2.LJ) == null) {
            str2 = "";
        }
        linkedHashMap.put("function_type", str2);
        String str4 = C652510Pbq.LIZ().l;
        if (str4 != null) {
            str3 = str4;
        }
        linkedHashMap.put("enter_from", str3);
        final String strLIZ = AnonymousClass0680.LIZ((String) this.g.getValue(), linkedHashMap);
        final Context context = getContext();
        if (context != null) {
            final WeakReference weakReference = new WeakReference(this.K);
            final Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(strLIZ);
            final int iLJJI = C1621630sBy.LJJI();
            ?? r1 = new AnnieHybridComponentDelegate(iLJJI, context, uriCreateLynxSchemeByUrl, strLIZ, weakReference) { // from class: X.0Pgg
                public final WeakReference<ViewGroup> LIZJ;
                public final String LIZLLL;

                @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
                public final void LIZ(HybridCard hybridCard, String str5) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initBannerView, onLoadFailed failed, infoLynxUrl: ");
                    sb.append(this.LIZLLL);
                    sb.append(", errMsg: ");
                    sb.append(str5);
                    ALogger.e("BannerWidget", StringBuilderCache.release(sb));
                    ViewGroup viewGroup = this.LIZJ.get();
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }

                @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
                public final void LIZIZ(HybridCard hybridCard, View view2, int i2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initBannerView onViewCreated success, infoLynxUrl: ");
                    sb.append(this.LIZLLL);
                    ALogger.i("BannerWidget", StringBuilderCache.release(sb));
                    ViewGroup viewGroup = this.LIZJ.get();
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    ViewGroup viewGroup2 = this.LIZJ.get();
                    if (viewGroup2 != null) {
                        viewGroup2.addView(hybridCard);
                    }
                    ViewGroup viewGroup3 = this.LIZJ.get();
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(0);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "bannerContainer");
                    Intrinsics.checkNotNullParameter(strLIZ, "finalLynxUrl");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(uriCreateLynxSchemeByUrl, "originUri");
                    this.LIZJ = weakReference;
                    this.LIZLLL = strLIZ;
                }
            };
            this.l = r1;
            r1.loadUrl(strLIZ);
        }
        SoloKtvOrderSongDataContext.e.getClass();
        InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
        if (interfaceC270890AcmLIZ != null) {
            interfaceC270890AcmLIZ.L00(this, new AObjectS145S0100000_5(this, 1));
        }
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        InterfaceC1162204Zt interfaceC1162204Zt = (InterfaceC1162204Zt) c653580PdZLIZ.B.LIZ(c653580PdZLIZ, C653580PdZ.H[8]);
        if (interfaceC1162204Zt != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 538), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.h.getValue());
        }
        final FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        final ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 223);
        ?? r12 = new OnBackPressedCallback() { // from class: X.0FT7
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                if (!aLambdaS846S0100000_15.invoke().booleanValue()) {
                    setEnabled(false);
                    fragmentActivityRequireActivity.getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
                try {
                    C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ka.v.SoloKtvHomeFragment$backPressedCallback$1", "com_bytedance_android_live_soloktv_karaokestation_view_SoloKtvHomeFragment$backPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
            }
        };
        fragmentActivityRequireActivity.getOnBackPressedDispatcher().addCallback(this, r12);
        this.j = r12;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV(boolean r6, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType r7, X.C270860Acj r8) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvHomeFragment.wV(boolean, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType, X.0Acj):void");
    }

    /* JADX WARN: Type inference failed for: r0v117, types: [X.0Be5] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ImageView imageView;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5;
        RecyclerView recyclerView;
        TextView textView;
        ImageView imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ConstraintLayout constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        KtvTextSwitcher ktvTextSwitcher;
        FrameLayout frameLayout;
        AppBarLayout appBarLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        SecondLevelTabView secondLevelTabView;
        ScrollControlViewPager scrollControlViewPager;
        int value;
        ViewGroup viewGroupLJIILLIIL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3572, viewGroup, false);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        }
        C655530Pgi c655530PgiLIZ = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.onf);
        } else {
            imageView = null;
        }
        this.u = imageView;
        if (imageView != null) {
            KtvUtilsKt.LIZ(C1621630sBy.LIZJ(24.0f), imageView);
        }
        ImageView imageView3 = this.u;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 333)));
        }
        ALambdaS591S0200000_15 aLambdaS591S0200000_15 = new ALambdaS591S0200000_15(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iso);
        } else {
            viewGroup2 = null;
        }
        this.p = viewGroup2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xj0);
        } else {
            viewGroup3 = null;
        }
        this.q = viewGroup3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xj2);
        } else {
            viewGroup4 = null;
        }
        this.r = viewGroup4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.error_view);
        } else {
            viewGroup5 = null;
        }
        this.s = viewGroup5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n2s)) != null) {
            C297190Be6<RecommendItem> c297190Be6 = new C297190Be6<>(recyclerView, new InterfaceC297200Be7<RecommendItem>() { // from class: X.0Be5
                /* JADX WARN: Type inference failed for: r3v0, types: [X.0Be1] */
                @Override // X.InterfaceC297200Be7
                public final C297140Be1 LIZ(ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3574, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    return new AbstractC297150Be2<RecommendItem>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.LIZ.e) { // from class: X.0Be1
                        public static final String f = C1621630sBy.LJJIII(R.string.__res_0x7f11afa1);
                        public static final int g = 15;
                        public final ArrayList<Long> a;
                        public final TextView b;
                        public final LiveOnlineAvatarView c;
                        public final TextView d;
                        public final TextView e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            DraweeController controller;
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                            Intrinsics.checkNotNullParameter(roomIdList, "roomIdList");
                            this.a = roomIdList;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.alt);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                            this.c = (LiveOnlineAvatarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.sjb);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                            this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.amx);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                            this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.yc5);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                            this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                            DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.pbg);
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                            if (draweeView != null) {
                                controller = draweeView.getController();
                            } else {
                                controller = null;
                            }
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                            pipelineDraweeControllerBuilder.setUri(Uri.parse(C1927107Zy.LIZ((String) C668970Q5s.LLIIL.getValue(null, C668970Q5s.LIZ[115]))));
                            pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
                            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0PzI
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                    AnimatedDrawable2 animatedDrawable2;
                                    super.onFinalImageSet(str, obj, animatable);
                                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                        animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend()));
                                    }
                                }
                            });
                            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                            if (draweeView != null) {
                                draweeView.setController(abstractDraweeControllerBuild);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
                        /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
                        /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
                        @Override // X.AbstractC297150Be2
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LLFFF(final int r16, com.bytedance.android.live.soloktv.model.RecommendItem r17) {
                            /*
                                Method dump skipped, instructions count: 362
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C297140Be1.LLFFF(int, java.lang.Object):void");
                        }
                    };
                }
            });
            c297190Be6.LIZ.c = AFLambdaS418S0000000_5.get$arr$(0);
            this.n = c297190Be6;
        } else {
            recyclerView = null;
        }
        this.f6190t = recyclerView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0on_res_0x7f0aadb3)) != null) {
            aLambdaS591S0200000_15.invoke(Integer.valueOf(FirstLevelTab.OrderSongTab.getValue()), textView);
        } else {
            textView = null;
        }
        this.v = textView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.share_button);
        } else {
            imageView2 = null;
        }
        this.x = imageView2;
        if (imageView2 != null) {
            KtvUtilsKt.LIZ(C1621630sBy.LIZJ(24.0f), imageView2);
        }
        ImageView imageView4 = this.x;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 334)));
        }
        ImageView imageView5 = this.x;
        if (imageView5 != null) {
            imageView5.setVisibility(0);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.evc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n26);
        } else {
            constraintLayout = null;
        }
        this.B = constraintLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n27);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            ktvTextSwitcher = (KtvTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0d7_res_0x7f0aac0b);
        } else {
            ktvTextSwitcher = null;
        }
        this.D = ktvTextSwitcher;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x2z);
        } else {
            frameLayout = null;
        }
        this.F = frameLayout;
        View view = this.C;
        if (view != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIIIIZZ, view);
        }
        KtvTextSwitcher ktvTextSwitcher2 = this.D;
        if (ktvTextSwitcher2 != null) {
            ktvTextSwitcher2.setItems(new ArrayList());
        }
        KtvTextSwitcher ktvTextSwitcher3 = this.D;
        if (ktvTextSwitcher3 != null) {
            ktvTextSwitcher3.LIZ(KtvOrderSongThemeManager.LIZ(8));
        }
        KtvTextSwitcher ktvTextSwitcher4 = this.D;
        if (ktvTextSwitcher4 != null) {
            ktvTextSwitcher4.setTextSwitchClickListener(new C0B7F() { // from class: X.0Pgl
                @Override // X.C0B7F
                public final void LIZIZ(String defaultText) {
                    Intrinsics.checkNotNullParameter(defaultText, "defaultText");
                    C655610Pgq c655610Pgq = this.LIZ.G;
                    if (c655610Pgq != null) {
                        UtilityKotlinExtentionsKt.LJIL(c655610Pgq);
                    }
                    this.LIZ.openSearchWidget();
                }

                @Override // X.C0B7F
                public final void LIZ(String specialText) {
                    Intrinsics.checkNotNullParameter(specialText, "specialText");
                    InterfaceC655600Pgp interfaceC655600Pgp = (InterfaceC655600Pgp) this.LIZ.H.getValue();
                    if (interfaceC655600Pgp != null) {
                        interfaceC655600Pgp.NK(specialText);
                    }
                    C655610Pgq c655610Pgq = this.LIZ.G;
                    if (c655610Pgq != null) {
                        UtilityKotlinExtentionsKt.LJIL(c655610Pgq);
                    }
                    this.LIZ.openSearchWidget();
                }
            });
        }
        ConstraintLayout constraintLayout2 = this.B;
        if (constraintLayout2 != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJII, constraintLayout2);
        }
        initSearchContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ods);
            appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0vi_res_0x7f0aaed9);
        } else {
            appBarLayout = null;
        }
        this.f6187J = appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.setBackground(null);
        }
        AppBarLayout appBarLayout2 = this.f6187J;
        if (appBarLayout2 != null) {
            appBarLayout2.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0Pgm
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout3, int i) {
                    int totalScrollRange;
                    int iAbs = Math.abs(i);
                    if (appBarLayout3 != null) {
                        totalScrollRange = appBarLayout3.getTotalScrollRange();
                    } else {
                        totalScrollRange = 0;
                    }
                    if (iAbs >= totalScrollRange) {
                        View view2 = this.a.y;
                        if (view2 != null) {
                            view2.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    View view3 = this.a.y;
                    if (view3 == null) {
                        return;
                    }
                    view3.setVisibility(8);
                }
            });
        }
        AppBarLayout appBarLayout3 = this.f6187J;
        if (appBarLayout3 != null) {
            TimonTransmit.android_view_View_post(appBarLayout3, new Runnable() { // from class: X.0Ph6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    AppBarLayout.BaseBehavior baseBehavior;
                    CoordinatorLayout.LayoutParams layoutParams2;
                    AppBarLayout appBarLayout4 = this.a.f6187J;
                    CoordinatorLayout.Behavior behavior = null;
                    if (appBarLayout4 != null) {
                        layoutParams = appBarLayout4.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                        behavior = layoutParams2.getBehavior();
                    }
                    if ((behavior instanceof AppBarLayout.Behavior) && (baseBehavior = (AppBarLayout.BaseBehavior) behavior) != null) {
                        baseBehavior.setDragCallback(new AppBarLayout.Behavior.DragCallback() { // from class: X.0Ph7
                            @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                            public final boolean canDrag(AppBarLayout p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                return true;
                            }
                        });
                    }
                }
            });
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ark);
        } else {
            frameLayout2 = null;
        }
        this.K = frameLayout2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            CommomKtvButton commomKtvButton = (CommomKtvButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.coz);
            if (commomKtvButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commomKtvButton, new ACListenerS43S0100000_6(commomKtvButton, 223));
                commomKtvButton.setCorner(C1621630sBy.LIZJ(8.0f));
            }
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.function_container);
        } else {
            frameLayout3 = null;
        }
        this.L = frameLayout3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0p__res_0x7f0aadf2)) != null) {
            aLambdaS591S0200000_15.invoke(Integer.valueOf(FirstLevelTab.RealTimeChorusTab.getValue()), textView2);
        } else {
            textView2 = null;
        }
        this.w = textView2;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0op_res_0x7f0aadb5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0p__res_0x7f0aadf4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FrameLayout frameLayout4 = this.L;
        if (frameLayout4 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(frameLayout4)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, this.L);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            secondLevelTabView = (SecondLevelTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u3y);
        } else {
            secondLevelTabView = null;
        }
        this.M = secondLevelTabView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            scrollControlViewPager = (ScrollControlViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e3l);
        } else {
            scrollControlViewPager = null;
        }
        this.N = scrollControlViewPager;
        if (KtvSettingHelper.LJIILLIIL()) {
            C653580PdZ.G.getClass();
            C655530Pgi c655530Pgi = C652510Pbq.LIZ().h;
            if (c655530Pgi != null) {
                value = c655530Pgi.LJFF;
            } else {
                value = FirstLevelTab.OrderSongTab.getValue();
            }
            FirstLevelTab firstLevelTab = FirstLevelTab.OrderSongTab;
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(firstLevelTab.getValue()), Integer.valueOf(FirstLevelTab.RealTimeChorusTab.getValue())}).contains(Integer.valueOf(value))) {
                xV(value);
            } else {
                xV(firstLevelTab.getValue());
            }
            C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
            C655530Pgi c655530Pgi2 = C652510Pbq.LIZ().h;
            if (c655530Pgi2 != null) {
                c655530PgiLIZ = C655530Pgi.LIZ(c655530Pgi2, FirstLevelTab.Unknown.getValue(), null, 95);
            }
            c653580PdZLIZ.h = c655530PgiLIZ;
        } else {
            xV(FirstLevelTab.OrderSongTab.getValue());
        }
        return this.o;
    }
}
