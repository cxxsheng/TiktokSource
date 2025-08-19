package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS105S0100000_18;
import Y.AObjectS288S0100000_18;
import android.app.Activity;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.property.ImagePublishOptimizeUIExperiment;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagWordInput;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.AVSearchChallengeList;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.StableFloatChild;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.video.hashtag.helper.HashTagDataHandler;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishRecommendHashTagOptSwitch;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0U2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769950U2c extends LogicComponent<InterfaceC747040TBz> implements InterfaceC1333920khv, InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC747040TBz, TextWatcher, C0U32, InterfaceC758930Tj6 {
    public static final /* synthetic */ KProperty<Object>[] F;
    public C0U4D A;
    public String B;
    public final C0TF3 C;
    public final String D;
    public final C692300Qyv<Boolean> E;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f2313m;
    public final C680160QfL n;
    public boolean o;
    public boolean p;
    public boolean q;
    public C738400Sr5 r;
    public final ArrayList<C0U4F> s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC770040U2l f2314t;
    public HashTagMobHelper u;
    public InterfaceC770090U2q v;
    public InterfaceC770130U2u w;
    public StableFloatChild x;
    public RecyclerView y;
    public DmtStatusView z;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.D;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.InterfaceC747040TBz
    public final C692300Qyv rf0() {
        return this.E;
    }

    public final PublishData A0() {
        return ((PublishPageParams) this.c.getValue(this, F[0])).a;
    }

    public final C0TMB B0() {
        return (C0TMB) this.g.getValue(this, F[4]);
    }

    @Override // X.InterfaceC747040TBz
    public final AVRecommendHashTagResponse TH0() {
        InterfaceC770090U2q interfaceC770090U2q = this.v;
        if (interfaceC770090U2q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendHashTagViewModel");
            interfaceC770090U2q = null;
        }
        return interfaceC770090U2q.Qh();
    }

    public final FloatManager x0() {
        return (FloatManager) this.d.getValue(this, F[1]);
    }

    public final FragmentActivity z0() {
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) activityLJ;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        C759580Tk9 c759580Tk9C21;
        super.onStart();
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 != null && (c759580Tk9C21 = c0tmbB0.C21()) != null) {
            c759580Tk9C21.LIZ.addTextChangedListener(this);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        C759580Tk9 c759580Tk9C21;
        super.onStop();
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 != null && (c759580Tk9C21 = c0tmbB0.C21()) != null) {
            c759580Tk9C21.LIZ.removeTextChangedListener(this);
        }
    }

    @Override // X.InterfaceC747040TBz
    public final void sC0() {
        C738400Sr5 c738400Sr5LJI = C0TEN.LJI(A0());
        c738400Sr5LJI.LJFF = 1;
        D0(c738400Sr5LJI);
        u0();
    }

    @Override // X.InterfaceC1333920khv
    public final void LLIIIILZ() {
        DmtStatusView dmtStatusView = this.z;
        RecyclerView recyclerView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        C759160TjT.LJ(dmtStatusView);
        DmtStatusView dmtStatusView2 = this.z;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        RecyclerView recyclerView2 = this.y;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
        } else {
            recyclerView = recyclerView2;
        }
        C759160TjT.LIZ(recyclerView);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        FloatManager floatManagerX0 = x0();
        StableFloatChild stableFloatChild = this.x;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
            stableFloatChild = null;
        }
        floatManagerX0.LIZIZ(stableFloatChild);
        ((C758940Tj7) this.e.getValue(this, F[2])).LIZJ(this);
    }

    public final void t0() {
        StableFloatChild stableFloatChild = this.x;
        C0U4D c0u4d = null;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
            stableFloatChild = null;
        }
        stableFloatChild.LIZ();
        this.s.clear();
        C0U4D c0u4d2 = this.A;
        if (c0u4d2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListAdapter");
        } else {
            c0u4d = c0u4d2;
        }
        c0u4d.notifyDataSetChanged();
    }

    public final void u0() {
        C738400Sr5 c738400Sr5 = this.r;
        if (c738400Sr5 != null) {
            LLIIIILZ();
            InterfaceC748370THc interfaceC748370THc = (InterfaceC748370THc) this.l.getValue(this, F[9]);
            if (interfaceC748370THc != null) {
                interfaceC748370THc.Dd1();
            }
            InterfaceC770090U2q interfaceC770090U2q = this.v;
            if (interfaceC770090U2q == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendHashTagViewModel");
                interfaceC770090U2q = null;
            }
            interfaceC770090U2q.bb(c738400Sr5);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C769950U2c.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C769950U2c.class, "floatManager", "getFloatManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/floatmanager/FloatManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C769950U2c.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C769950U2c.class, "loginManager", "getLoginManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/LoginManager;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C769950U2c.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C769950U2c.class, "titleEditorExtraApi", "getTitleEditorExtraApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditorextra/TitleEditorExtraApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C769950U2c.class, "atFriendApi", "getAtFriendApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/atfriend/AtFriendApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C769950U2c.class, "horizontalHashTagApi", "getHorizontalHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/horizontalhashtag/HorizontalHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C769950U2c.class, "settingsListApi", "getSettingsListApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/settingslist/SettingsListApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C769950U2c.class, "publishPrefMobApi", "getPublishPrefMobApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprefmob/PublishPrefMobApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C769950U2c.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C769950U2c.class, "actionBarApi", "getActionBarApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2335081GLv s0() {
        int statusBarHeight;
        int iIntValue;
        int height;
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 == null) {
            return C2335081GLv.LJ;
        }
        C680160QfL c680160QfL = this.f2313m;
        KProperty<?>[] kPropertyArr = F;
        InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) c680160QfL.getValue(this, kPropertyArr[10]);
        if (interfaceC748890TJc != null && interfaceC748890TJc.wh1()) {
            statusBarHeight = c0tmbB0.getConfigs().LIZJ;
            C0T62 c0t62 = (C0T62) this.n.getValue(this, kPropertyArr[11]);
            if (c0t62 != null) {
                statusBarHeight += c0t62.TJ0();
            }
        } else {
            C0TEC.LIZ(A0());
            int[] iArrCB0 = c0tmbB0.cB0();
            statusBarHeight = iArrCB0[1] - ScreenUtils.getStatusBarHeight();
            iArrCB0[1] = statusBarHeight;
        }
        if (((Boolean) c0tmbB0.i01().getValue()).booleanValue()) {
            iIntValue = c0tmbB0.getConfigs().LIZIZ;
        } else if (ImagePublishOptimizeUIExperiment.LIZ() && (C0T54.LIZIZ(A0()) || C0T54.LIZJ(A0()))) {
            iIntValue = c0tmbB0.getConfigs().LIZIZ;
        } else {
            iIntValue = c0tmbB0.k91().getSecond().intValue();
        }
        int i = statusBarHeight + iIntValue;
        InterfaceC747680TEl interfaceC747680TEl = (InterfaceC747680TEl) this.j.getValue(this, kPropertyArr[7]);
        if (interfaceC747680TEl != null && !((Boolean) c0tmbB0.i01().getValue()).booleanValue()) {
            interfaceC747680TEl.WJ();
        }
        InterfaceC758870Tj0 interfaceC758870Tj0 = (InterfaceC758870Tj0) this.h.getValue(this, kPropertyArr[5]);
        if (interfaceC758870Tj0 != null) {
            if (!((Boolean) c0tmbB0.i01().getValue()).booleanValue() && interfaceC758870Tj0.isVisible()) {
                height = interfaceC758870Tj0.getHeight();
            } else {
                height = 0;
            }
            i += height;
        }
        return new C2335081GLv(0, i, x0().getClippedWidth(), (x0().getClippedHeight() - i) - ((C758940Tj7) this.e.getValue(this, kPropertyArr[2])).LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v92, types: [T, kotlin.Unit] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvDJ0;
        C692300Qyv c692300QyvIG;
        C0TMB c0tmbB0;
        LiveState liveStateI01;
        super.onCreate();
        ((C770080U2p) C0R63.LIZJ(this.b, z0()).get(C770080U2p.class)).a.observe(C0R66.LJIIIIZZ(this.b, z0()), new C058J(new ALambdaS902S0100000_18(this, 282)));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) this.f2313m.getValue(this, F[10]);
            if ((interfaceC748890TJc == null || !interfaceC748890TJc.wh1()) && (c0tmbB0 = B0()) != null && (liveStateI01 = c0tmbB0.i01()) != null) {
                liveStateI01.observe(this, new AObjectS288S0100000_18(this, 9));
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C0TMB c0tmbB02 = B0();
        if (c0tmbB02 != null && (c692300QyvIG = c0tmbB02.IG()) != null) {
            c692300QyvIG.observe(this, new AObjectS288S0100000_18(this, 10));
        }
        C680160QfL c680160QfL = this.i;
        KProperty<?>[] kPropertyArr = F;
        InterfaceC758860Tiz interfaceC758860Tiz = (InterfaceC758860Tiz) c680160QfL.getValue(this, kPropertyArr[6]);
        if (interfaceC758860Tiz != null && (c692300QyvDJ0 = interfaceC758860Tiz.DJ0()) != null) {
            c692300QyvDJ0.observe(this, new AObjectS288S0100000_18(this, 11));
        }
        ((C758940Tj7) this.e.getValue(this, kPropertyArr[2])).LIZ(this);
        ((LoginManager) this.f.getValue(this, kPropertyArr[3])).LIZJ(new C0TD6() { // from class: X.0U2x
            @Override // X.C0TD6
            public final void onLogin() {
            }
        });
        FragmentActivity fragmentActivity = z0();
        ObjectContainer diContainer = this.b;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        AbstractC770040U2l abstractC770040U2l = (AbstractC770040U2l) C0R63.LIZJ(diContainer, fragmentActivity).get(C770030U2k.class);
        this.f2314t = abstractC770040U2l;
        DmtStatusView dmtStatusView = null;
        if (abstractC770040U2l == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleHelper");
            abstractC770040U2l = null;
        }
        abstractC770040U2l.a = new InterfaceC770140U2v() { // from class: X.0U2h
            @Override // X.InterfaceC770140U2v
            public final void request(String title) {
                Intrinsics.checkNotNullParameter(title, "title");
                C769950U2c c769950U2c = this.LIZ;
                C738400Sr5 c738400Sr5 = c769950U2c.r;
                if (c738400Sr5 != null) {
                    c738400Sr5.LJI = C738390Sr4.LIZ(c769950U2c.A0().getCreationId(), title, "");
                }
                this.LIZ.u0();
            }
        };
        HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) C0R63.LIZJ(this.b, z0()).get(HashTagMobHelper.class);
        this.u = hashTagMobHelper;
        if (hashTagMobHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
            hashTagMobHelper = null;
        }
        hashTagMobHelper.a = A0().getCreationId();
        HashTagMobHelper hashTagMobHelper2 = this.u;
        if (hashTagMobHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
            hashTagMobHelper2 = null;
        }
        hashTagMobHelper2.f = this.s;
        HashTagMobHelper hashTagMobHelper3 = this.u;
        if (hashTagMobHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
            hashTagMobHelper3 = null;
        }
        AbstractC770040U2l abstractC770040U2l2 = this.f2314t;
        if (abstractC770040U2l2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleHelper");
            abstractC770040U2l2 = null;
        }
        hashTagMobHelper3.e = abstractC770040U2l2;
        StableFloatChild stableFloatChild = new StableFloatChild(C2274291DtI.LJ(this), PublishLayoutViewIds.LIZ("view_group_infini_hash_tag_list"), true);
        this.x = stableFloatChild;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stableFloatChild, R.id.kig);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.y = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        StableFloatChild stableFloatChild2 = this.x;
        if (stableFloatChild2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
            stableFloatChild2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stableFloatChild2, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.z = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        FloatManager floatManagerX0 = x0();
        StableFloatChild stableFloatChild3 = this.x;
        if (stableFloatChild3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
            stableFloatChild3 = null;
        }
        floatManagerX0.LIZ(stableFloatChild3, new AbstractC769930U2a() { // from class: X.0U2j
            @Override // X.InterfaceC2347761GoV
            public final void LIZ() {
                this.LIZ.E.LJFF(Boolean.TRUE);
            }

            @Override // X.InterfaceC2347761GoV
            public final void LIZIZ() {
                this.LIZ.E.LJFF(Boolean.FALSE);
            }
        });
        this.A = new C0U4D(C2274291DtI.LJ(this), this.a, null, this.s, this, A0().getMobData().getEditReportModel(), A0().getCreationId());
        RecyclerView recyclerView = this.y;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(C2274291DtI.LJ(this)));
        RecyclerView recyclerView2 = this.y;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
            recyclerView2 = null;
        }
        C0U4D c0u4d = this.A;
        if (c0u4d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListAdapter");
            c0u4d = null;
        }
        recyclerView2.setAdapter(c0u4d);
        if (FixCameraPerformanceStatistic.LIZ()) {
            RecyclerView recyclerView3 = this.y;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
                recyclerView3 = null;
            }
            recyclerView3.addOnScrollListener(C2311141FRt.LIZIZ("publish_recommend_hash_tag", "scroll-changed", "scroll_stop", null, new ALambdaS849S0100000_18(this, 208)));
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(C2274291DtI.LJ(this), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(C2274291DtI.LJ(this));
        builder.desc(R.string.__res_0x7f116154);
        dmtDefaultView.setStatus(builder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtDefaultView, new ACListenerS40S0100000_2(this, 3971));
        DmtStatusView dmtStatusView2 = this.z;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(C2274291DtI.LJ(this));
        builderCreateDefaultBuilder.LIZIZ("  ", C2274291DtI.LJ(this).getString(R.string.__res_0x7f116330));
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        C0U38 c0u38LIZJ = C2317371Fga.LIZLLL.LIZJ(z0(), C0R66.LJ(this.b, z0(), false), (C770080U2p) C0R63.LIZJ(this.b, z0()).get(C770080U2p.class));
        Intrinsics.checkNotNullExpressionValue(c0u38LIZJ, "createRecommendHashTagViewModel(...)");
        this.v = c0u38LIZJ;
        InterfaceC770130U2u interfaceC770130U2uLIZIZ = C2317371Fga.LIZLLL.LIZIZ(this);
        Intrinsics.checkNotNullExpressionValue(interfaceC770130U2uLIZIZ, "createChallengeSearchPresenter(...)");
        this.w = interfaceC770130U2uLIZIZ;
        C0TEC.LIZ(A0());
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 207);
        if (EditorPerfOptSwitch.LIZ().getPublishHashTagRequestOpt()) {
            Intrinsics.checkNotNull(Single.create(new SingleOnSubscribe() { // from class: X.0U2f
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C738400Sr5> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    C738400Sr5 c738400Sr5LJI = C0TEN.LJI(this.LIZ.A0());
                    c738400Sr5LJI.LJFF = 1;
                    emitter.onSuccess(c738400Sr5LJI);
                }
            }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, (C769950U2c) aLambdaS849S0100000_18, (Function0<Unit>) 80), 24), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 283), 24)));
            return;
        }
        C738400Sr5 c738400Sr5LJI = C0TEN.LJI(A0());
        c738400Sr5LJI.LJFF = 1;
        D0(c738400Sr5LJI);
        aLambdaS849S0100000_18.invoke();
    }

    @Override // X.InterfaceC758950Tj8
    public final void LJII(int i) {
        t0();
    }

    @Override // X.InterfaceC758930Tj6
    public final void LJIIJJI(int i) {
        StableFloatChild stableFloatChild = this.x;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
            stableFloatChild = null;
        }
        stableFloatChild.LIZJ(s0());
    }

    @Override // X.InterfaceC758950Tj8
    public final void onKeyboardShow(int i) {
        StableFloatChild stableFloatChild = this.x;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
            stableFloatChild = null;
        }
        stableFloatChild.LIZJ(s0());
    }

    @Override // X.InterfaceC1333920khv
    public final void Ab(Exception exc) {
        DmtStatusView dmtStatusView = this.z;
        RecyclerView recyclerView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        C759160TjT.LJ(dmtStatusView);
        DmtStatusView dmtStatusView2 = this.z;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showError();
        RecyclerView recyclerView2 = this.y;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
        } else {
            recyclerView = recyclerView2;
        }
        C759160TjT.LIZ(recyclerView);
    }

    @Override // X.C0U32
    public final void J(AVChallenge aVChallenge) {
        this.o = false;
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 != null) {
            if (aVChallenge == null) {
                return;
            } else {
                c0tmbB0.Lf0(aVChallenge, true, true);
            }
        }
        ((InterfaceC746870TBi) this.k.getValue(this, F[8])).mm0(aVChallenge, true);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.o) {
            if (StringsKt__StringsJVMKt.endsWith$default(this.B, "#", false, 2, null)) {
                E0("");
                return;
            }
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) this.B, "#", 0, false, 6, (Object) null);
            String str = this.B;
            String strSubstring = str.substring(iLastIndexOf$default + 1, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            E0(strSubstring);
            return;
        }
        t0();
    }

    public final void D0(C738400Sr5 c738400Sr5) {
        String str;
        this.r = c738400Sr5;
        if (c738400Sr5 != null) {
            try {
                C738400Sr5 c738400Sr52 = this.r;
                if (c738400Sr52 == null || (str = c738400Sr52.LJII) == null) {
                    str = "";
                }
                JSONObject jSONObject = new JSONObject(new JSONObject(str).optString("cloud_result"));
                HashTagMobHelper hashTagMobHelper = this.u;
                if (hashTagMobHelper != null) {
                    hashTagMobHelper.g = jSONObject.optString("key");
                    if (this.u == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.rec117.rec118", "initUnderstandingKeyFromParam", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void E0(String str) {
        if (C2317371Fga.LJIJI.isChildrenMode()) {
            return;
        }
        StableFloatChild stableFloatChild = this.x;
        InterfaceC770130U2u interfaceC770130U2u = null;
        InterfaceC770090U2q interfaceC770090U2q = null;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
            stableFloatChild = null;
        }
        stableFloatChild.LIZIZ(s0());
        if (TextUtils.isEmpty(str)) {
            InterfaceC770090U2q interfaceC770090U2q2 = this.v;
            if (interfaceC770090U2q2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendHashTagViewModel");
            } else {
                interfaceC770090U2q = interfaceC770090U2q2;
            }
            AVRecommendHashTagResponse aVRecommendHashTagResponseQh = interfaceC770090U2q.Qh();
            if (this.p && aVRecommendHashTagResponseQh != null) {
                this.p = false;
                F0(aVRecommendHashTagResponseQh);
                return;
            }
            this.q = true;
            C738400Sr5 c738400Sr5 = this.r;
            if (c738400Sr5 != null) {
                c738400Sr5.LJFF = 2;
            }
            u0();
            return;
        }
        this.q = false;
        InterfaceC770130U2u interfaceC770130U2u2 = this.w;
        if (interfaceC770130U2u2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeSearchPresenter");
        } else {
            interfaceC770130U2u = interfaceC770130U2u2;
        }
        interfaceC770130U2u.LIZ(str, "challenge_create");
    }

    public final void F0(AVRecommendHashTagResponse aVRecommendHashTagResponse) {
        List<C0U4F> listLIZIZ = HashTagDataHandler.LIZIZ(aVRecommendHashTagResponse);
        RecyclerView recyclerView = null;
        if (listLIZIZ.isEmpty()) {
            DmtStatusView dmtStatusView = this.z;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
            DmtStatusView dmtStatusView2 = this.z;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            C759160TjT.LIZ(dmtStatusView2);
            RecyclerView recyclerView2 = this.y;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
            } else {
                recyclerView = recyclerView2;
            }
            C759160TjT.LIZ(recyclerView);
            return;
        }
        DmtStatusView dmtStatusView3 = this.z;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        dmtStatusView3.reset();
        DmtStatusView dmtStatusView4 = this.z;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView4 = null;
        }
        C759160TjT.LIZ(dmtStatusView4);
        RecyclerView recyclerView3 = this.y;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
            recyclerView3 = null;
        }
        C759160TjT.LJ(recyclerView3);
        this.s.clear();
        this.s.addAll(listLIZIZ);
        C0U4D c0u4d = this.A;
        if (c0u4d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListAdapter");
            c0u4d = null;
        }
        c0u4d.notifyDataSetChanged();
        RecyclerView recyclerView4 = this.y;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.scrollToPosition(0);
    }

    @Override // X.InterfaceC1333920khv
    public final void Bb(AVSearchChallengeList aVSearchChallengeList) {
        List<C0U4G> items;
        if (this.q) {
            return;
        }
        if (aVSearchChallengeList != null) {
            CreativeMonitorExperiment.LJII("search_tag", new ALambdaS135S1100000_9(aVSearchChallengeList.getKeyword(), aVSearchChallengeList.logPb, 40));
        }
        RecyclerView recyclerView = null;
        if (aVSearchChallengeList != null) {
            items = aVSearchChallengeList.getItems();
        } else {
            items = null;
        }
        this.s.clear();
        if (this.o && items != null && !items.isEmpty() && !aVSearchChallengeList.isDisabled()) {
            HashTagMobHelper hashTagMobHelper = this.u;
            if (hashTagMobHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
                hashTagMobHelper = null;
            }
            hashTagMobHelper.b = aVSearchChallengeList.logPb;
            hashTagMobHelper.d = aVSearchChallengeList.getKeyword();
            hashTagMobHelper.c = aVSearchChallengeList.recommendWordMob;
            String keyword = aVSearchChallengeList.getKeyword();
            C0U4D c0u4d = this.A;
            if (c0u4d == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagListAdapter");
                c0u4d = null;
            }
            c0u4d.g = keyword;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            int i = 0;
            for (Object obj : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(C0U4F.LIZ((C0U4G) obj, false));
                i = i2;
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList);
            HashTagDataHandler.LIZ(list);
            this.s.addAll(list);
            HashTagMobHelper hashTagMobHelper2 = this.u;
            if (hashTagMobHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
                hashTagMobHelper2 = null;
            }
            hashTagMobHelper2.il1(Integer.valueOf(this.s.size()));
            DmtStatusView dmtStatusView = this.z;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
            DmtStatusView dmtStatusView2 = this.z;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            C759160TjT.LIZ(dmtStatusView2);
            RecyclerView recyclerView2 = this.y;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
                recyclerView2 = null;
            }
            C759160TjT.LJ(recyclerView2);
            StableFloatChild stableFloatChild = this.x;
            if (stableFloatChild == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
                stableFloatChild = null;
            }
            stableFloatChild.LIZIZ(s0());
        } else {
            DmtStatusView dmtStatusView3 = this.z;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView3 = null;
            }
            C759160TjT.LJ(dmtStatusView3);
            DmtStatusView dmtStatusView4 = this.z;
            if (dmtStatusView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView4 = null;
            }
            dmtStatusView4.showEmpty();
            RecyclerView recyclerView3 = this.y;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
                recyclerView3 = null;
            }
            C759160TjT.LIZ(recyclerView3);
            StableFloatChild stableFloatChild2 = this.x;
            if (stableFloatChild2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagFloatContainer");
                stableFloatChild2 = null;
            }
            stableFloatChild2.LIZ();
        }
        C0U4D c0u4d2 = this.A;
        if (c0u4d2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListAdapter");
            c0u4d2 = null;
        }
        c0u4d2.notifyDataSetChanged();
        RecyclerView recyclerView4 = this.y;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagListView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.scrollToPosition(0);
    }

    public C769950U2c(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.d = C680170QfM.LIZ(diContainer, FloatManager.class);
        this.e = C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.f = C680170QfM.LIZ(diContainer, LoginManager.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC758870Tj0.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC758860Tiz.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC747680TEl.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC746870TBi.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC748370THc.class);
        this.f2313m = C680170QfM.LIZIZ(diContainer, InterfaceC748890TJc.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0T62.class);
        this.p = true;
        this.s = new ArrayList<>();
        this.B = "";
        this.C = new C0TF3("RecommendHashTagComponent");
        this.D = "RecommendHashTagComponent";
        this.E = new C692300Qyv<>(Boolean.FALSE);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String contentText;
        int i4;
        boolean z;
        String str;
        List<TextExtraStruct> listNd1;
        C0TL3 configs;
        C0TMB c0tmbB0;
        int iEO;
        C0TMB c0tmbB02 = B0();
        if (c0tmbB02 == null || (contentText = c0tmbB02.getContentText()) == null) {
            contentText = "";
        }
        this.B = contentText;
        if (((Boolean) TmpPublishRecommendHashTagOptSwitch.LIZ.getValue()).booleanValue() && (c0tmbB0 = B0()) != null && (iEO = c0tmbB0.EO()) != -1) {
            try {
                String strSubstring = this.B.substring(0, iEO);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                this.B = strSubstring;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.rec117.rec118", "otecha1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        AbstractC770040U2l abstractC770040U2l = this.f2314t;
        if (abstractC770040U2l == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleHelper");
            abstractC770040U2l = null;
        }
        String str2 = this.B;
        abstractC770040U2l.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        abstractC770040U2l.c = str2;
        int length = this.B.length();
        C0TMB c0tmbB03 = B0();
        if (c0tmbB03 != null && (configs = c0tmbB03.getConfigs()) != null) {
            i4 = configs.LIZ;
        } else {
            i4 = UserPublishActiveness.INVALID_VALUE;
        }
        if (length > i4) {
            z = true;
        } else {
            z = false;
        }
        if (C763440TqN.LIZ(this.B) && !z) {
            this.o = true;
        } else if (StringsKt__StringsJVMKt.endsWith$default(this.B, "#", false, 2, null) && !z) {
            this.o = true;
            HashTagMobHelper hashTagMobHelper = this.u;
            if (hashTagMobHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
                hashTagMobHelper = null;
            }
            if (i3 == 0) {
                str = "clear_to_sharp";
            } else {
                str = "input_sharp";
            }
            hashTagMobHelper.gl1(str);
        } else {
            if (this.o && this.B.length() > 0) {
                HashTagMobHelper hashTagMobHelper2 = this.u;
                if (hashTagMobHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hashTagMobHelper");
                    hashTagMobHelper2 = null;
                }
                hashTagMobHelper2.fl1();
            }
            this.o = false;
            t0();
        }
        C0TMB c0tmbB04 = B0();
        if (c0tmbB04 != null && (listNd1 = c0tmbB04.nd1()) != null) {
            Iterator<T> it = listNd1.iterator();
            while (it.hasNext()) {
                if (i == ((TextExtraStruct) it.next()).getEnd() && this.B.length() == 0) {
                    this.o = false;
                }
            }
        }
        if (((Boolean) HashTagWordInput.LIZ.getValue()).booleanValue() && StringsKt__StringsJVMKt.endsWith$default(this.B, "#", false, 2, null)) {
            this.o = false;
        }
    }
}
