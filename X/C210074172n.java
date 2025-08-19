package X;

import Y.AConsumerS130S0100000_43;
import Y.ADListenerS438S0200000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS1S0001100_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS3S0101100_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS94S0200000_43;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.AnchorLinkTopViewConfirmationDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPkLaunchDialogNew;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorPersonalPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkLaunchDialogV2;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkMatchingDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.pk.pklaunch.MultiPkModeType;
import com.bytedance.android.live.revlink.impl.multianchor.pk.pklaunch.presenter.MultiPkLaunchPresenter;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.Observables;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.172n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210074172n extends LiveWidget implements InterfaceC20906416kl, AnonymousClass1731, Observer<KVData> {
    public IRoom a;
    public C210076172p c;
    public MultiPkLaunchPresenter d;
    public LinkCommonDialogFragment e;
    public LiveDialogFragment f;
    public MultiAnchorTeamPkMatchingDialog g;
    public C17MJ h;
    public InterfaceC20941316qO i;
    public final CompositeDisposable b = new CompositeDisposable();
    public final CompositeDisposable j = new CompositeDisposable();
    public final AObjectS180S0100000_43 k = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 159);
    public final C210079172s l = new C20868316ec() { // from class: X.172s
        @Override // X.C20868316ec, X.InterfaceC20939616q7
        public final void LJI() throws JSONException {
            String str;
            InterfaceC20941316qO linkUserCenter;
            C17MJ c17mj = this.a.h;
            if (c17mj != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "is_organizer");
                InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
                if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && linkUserCenter.LLILLJJLI(C20986716xi.LIZJ())) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject.put("data", str);
                C17NE<?> c17neM8 = c17mj.m8();
                if (c17neM8 != null) {
                    c17neM8.sendJsEvent("H5_webcastNotification", jSONObject);
                }
            }
        }

        @Override // X.C20868316ec, X.InterfaceC20939616q7
        public final void LIZLLL(int i, List list) throws JSONException {
            this.a.uh();
        }

        @Override // X.C20868316ec, X.InterfaceC20939616q7
        public final void LJII(int i, int i2) throws JSONException {
            this.a.uh();
        }
    };

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20906416kl
    public final void rg() {
        LinkCommonDialogFragment linkCommonDialogFragment = this.e;
        if (linkCommonDialogFragment != null) {
            linkCommonDialogFragment.dismiss();
        }
        this.e = null;
    }

    public static String Kg() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C20876516fw c20876516fwLJJIIJ = C20901916k2.LJJIIJ();
        if (c20876516fwLJJIIJ != null && (interfaceC1162204ZtCl1 = c20876516fwLJJIIJ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
            return "2";
        }
        return "0";
    }

    public final C210075172o Lg() {
        InterfaceC1702506eq interfaceC1702506eq;
        C210076172p c210076172p = this.c;
        if (c210076172p != null && (interfaceC1702506eq = (InterfaceC1702506eq) c210076172p.d.LIZ(c210076172p, C210076172p.h[1])) != null) {
            return (C210075172o) interfaceC1702506eq.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC20906416kl
    public final void aa() {
        MultiAnchorTeamPkMatchingDialog multiAnchorTeamPkMatchingDialog = this.g;
        if (multiAnchorTeamPkMatchingDialog != null && multiAnchorTeamPkMatchingDialog.isShowing()) {
            return;
        }
        MultiAnchorTeamPkMatchingDialog multiAnchorTeamPkMatchingDialog2 = new MultiAnchorTeamPkMatchingDialog();
        this.g = multiAnchorTeamPkMatchingDialog2;
        C1408090mdY.LIZ(this.context, multiAnchorTeamPkMatchingDialog2);
    }

    @Override // X.InterfaceC20906416kl
    public final void H7() {
        LiveDialogFragment liveDialogFragment = this.f;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            return;
        }
        AnonymousClass1735 anonymousClass1735 = MultiAnchorTeamPkUserInviteDialog.Companion;
        DataCenter dataCenter = this.dataCenter;
        anonymousClass1735.getClass();
        MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog = new MultiAnchorTeamPkUserInviteDialog();
        multiAnchorTeamPkUserInviteDialog.mDataCenter = dataCenter;
        multiAnchorTeamPkUserInviteDialog.mType = 1;
        this.f = multiAnchorTeamPkUserInviteDialog;
        C1408090mdY.LIZ(this.context, multiAnchorTeamPkUserInviteDialog);
        C210075172o c210075172oLg = Lg();
        if (c210075172oLg != null) {
            c210075172oLg.LIZLLL++;
            AnonymousClass1768.LJJJJL.setValue(null, AnonymousClass1768.LIZ[47], Boolean.TRUE);
        }
    }

    public final boolean Ig() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ;
        InterfaceC20908616l7 interfaceC20908616l7Q;
        HashMap<String, Integer> mapD51;
        String ownerUserIdString;
        if (getCurrentScene() == 1 || (interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ()) == null || (interfaceC20908616l7Q = interfaceC20901816k1LJIIJ.Q()) == null || (mapD51 = interfaceC20908616l7Q.D51()) == null) {
            return false;
        }
        IRoom iRoomLIZ = C20986716xi.LIZ();
        if (iRoomLIZ == null || (ownerUserIdString = iRoomLIZ.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        Integer num = mapD51.get(ownerUserIdString);
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 3 && iIntValue != 4) {
            return false;
        }
        return true;
    }

    public final String Jg() {
        List<IAnchorLinkUser> listLIZ;
        InterfaceC20964616u9 interfaceC20964616u9LJJIJIL = C20901916k2.LJJIJIL();
        if (interfaceC20964616u9LJJIJIL != null && interfaceC20964616u9LJJIJIL.isMatching()) {
            return "2";
        }
        InterfaceC20941316qO interfaceC20941316qO = this.i;
        if (interfaceC20941316qO != null && (listLIZ = interfaceC20941316qO.LIZ()) != null && (!listLIZ.isEmpty())) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.InterfaceC20906416kl
    public final void W1() {
        DialogFragment dialogFragmentJ60;
        C17MJ c17mj = this.h;
        if (c17mj != null && (dialogFragmentJ60 = c17mj.j60()) != null) {
            dialogFragmentJ60.dismiss();
        }
        this.h = null;
        LiveDialogFragment liveDialogFragment = this.f;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            LiveDialogFragment liveDialogFragment2 = this.f;
            if (liveDialogFragment2 != null) {
                liveDialogFragment2.dismiss();
            }
            this.f = null;
        }
    }

    public final int getCurrentScene() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C270180Abd.LIZ(iLIZJ, 4)) {
            return 1;
        }
        if (!C270180Abd.LIZ(iLIZJ, 64)) {
            return 0;
        }
        return 7;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        W1();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C210075172o c210075172oLg = Lg();
        if (c210075172oLg != null) {
            c210075172oLg.LIZIZ("destroy");
        }
        this.b.dispose();
        this.j.dispose();
        MultiPkLaunchPresenter multiPkLaunchPresenter = this.d;
        if (multiPkLaunchPresenter != null) {
            multiPkLaunchPresenter.detachView();
        }
        this.d = null;
    }

    public final void uh() throws JSONException {
        C17MJ c17mj = this.h;
        if (c17mj != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "invite_battle_button_status");
            jSONObject.put("data", Jg());
            C17NE<?> c17neM8 = c17mj.m8();
            if (c17neM8 != null) {
                c17neM8.sendJsEvent("H5_webcastNotification", jSONObject);
            }
        }
    }

    @Override // X.InterfaceC20906416kl
    public final void w8() {
        int i;
        if (getCurrentScene() == 1) {
            i = 4;
        } else {
            i = 3;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnchorLinkTopViewConfirmationDialog(i, dataCenter, context, null));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IRoom room;
        InterfaceC1162704Zy<AnonymousClass1730> interfaceC1162704ZyZk1;
        Observable<AbstractC1443570nYm<AnonymousClass1730>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C17G4 roomContext;
        super.onCreate();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(roomContext, 250));
            this.c = (C210076172p) pairLIZ.getFirst();
            C183Q.LIZ(Reflection.getOrCreateKotlinClass(InterfaceC20901516jy.class), (C1627510sLS) pairLIZ.getFirst());
            C210076172p c210076172p = (C210076172p) pairLIZ.getFirst();
            C951570alE c951570alE = c210076172p.c;
            KProperty<?>[] kPropertyArr = C210076172p.h;
            ((InterfaceC1702506eq) c951570alE.LIZ(c210076172p, kPropertyArr[0])).LIZLLL(this);
            C210076172p c210076172p2 = (C210076172p) pairLIZ.getFirst();
            ((InterfaceC1702506eq) c210076172p2.d.LIZ(c210076172p2, kPropertyArr[1])).LIZLLL(new C210075172o(C20868716eg.LIZ(), C20901916k2.LJIIJ()));
            this.b.add((Disposable) pairLIZ.getSecond());
        }
        this.b.add(RxBus.LIZJ().LIZIZ(C20865316e8.class).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 574), 994)));
        MultiPkLaunchPresenter multiPkLaunchPresenter = new MultiPkLaunchPresenter();
        this.d = multiPkLaunchPresenter;
        multiPkLaunchPresenter.attachView(this);
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.a = room;
        C210076172p c210076172p3 = this.c;
        if (c210076172p3 != null && (interfaceC1162704ZyZk1 = c210076172p3.Zk1()) != null && (observableOnValueChanged = interfaceC1162704ZyZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 573), 993))) != null) {
            this.b.add(disposableSubscribe);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_what_audience_join_self_link", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("cmd_what_audience_join_guest_link", this);
        }
    }

    @Override // X.InterfaceC20906416kl
    public final void I1() {
        int i;
        boolean z;
        C210075172o c210075172oLg;
        C210075172o c210075172oLg2;
        C210075172o c210075172oLg3;
        Observable<Long> observableIntervalRange;
        LiveDialogFragment liveDialogFragment = this.f;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            return;
        }
        if (C20903616kJ.LIZ()) {
            i = 3;
        } else {
            i = 6;
        }
        C210082172v c210082172vLJIILL = C20901916k2.LJIILL();
        if (c210082172vLJIILL != null && c210082172vLJIILL.LIZ() && AnonymousClass1701.LIZ.LIZLLL().getEnableOnCLick()) {
            z = true;
        } else {
            z = false;
        }
        if (z && ((((c210075172oLg = Lg()) != null && (C20867316eS.LIZ(c210075172oLg.LJ) >= PageSessionHandleDelay.DEFAULT || !c210075172oLg.LJFF || i != c210075172oLg.LJI)) || ((c210075172oLg2 = Lg()) != null && c210075172oLg2.LIZ(i) != null)) && (c210075172oLg3 = Lg()) != null)) {
            C210082172v c210082172vLIZJ = c210075172oLg3.LIZJ();
            if (c210082172vLIZJ != null && c210082172vLIZJ.LIZ() && AnonymousClass1701.LIZ.LIZLLL().getInterval() > 0) {
                if (c210075172oLg3.LJ().length() <= 0) {
                    AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
                    long interval = anonymousClass1701.LIZLLL().getInterval();
                    int count = anonymousClass1701.LIZLLL().getCount();
                    Disposable disposable = c210075172oLg3.LJIIIZ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    c210075172oLg3.LJIIJ = false;
                    if (count < 0) {
                        Scheduler schedulerComputation = Schedulers.computation();
                        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                        observableIntervalRange = Observable.interval(0L, interval, TimeUnit.MILLISECONDS, schedulerComputation);
                        Intrinsics.checkNotNullExpressionValue(observableIntervalRange, "interval(startDelayMilli….MILLISECONDS, scheduler)");
                    } else {
                        Observables observables = Observables.INSTANCE;
                        Scheduler schedulerComputation2 = Schedulers.computation();
                        Intrinsics.checkNotNullExpressionValue(schedulerComputation2, "computation()");
                        observables.getClass();
                        observableIntervalRange = Observable.intervalRange(0L, count, 0L, interval, TimeUnit.MILLISECONDS, schedulerComputation2);
                        Intrinsics.checkNotNullExpressionValue(observableIntervalRange, "intervalRange(start, cou….MILLISECONDS, scheduler)");
                    }
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    c210075172oLg3.LJIIIZ = observableIntervalRange.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c210075172oLg3, 394), 719));
                }
            } else {
                c210075172oLg3.LJI();
            }
        }
        AnonymousClass1734 anonymousClass1734 = MultiAnchorLinkUserInviteDialog.Companion;
        DataCenter dataCenter = this.dataCenter;
        anonymousClass1734.getClass();
        MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog = new MultiAnchorLinkUserInviteDialog();
        multiAnchorLinkUserInviteDialog.mDataCenter = dataCenter;
        multiAnchorLinkUserInviteDialog.mType = 1;
        this.f = multiAnchorLinkUserInviteDialog;
        C1408090mdY.LIZ(this.context, multiAnchorLinkUserInviteDialog);
        C210075172o c210075172oLg4 = Lg();
        if (c210075172oLg4 != null) {
            c210075172oLg4.LIZJ++;
            AnonymousClass1768.LJJJJJL.setValue(null, AnonymousClass1768.LIZ[46], Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC20906416kl
    public final void Ue(int i) throws JSONException {
        C17MJ c17mj = this.h;
        if (c17mj != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "chorus_msg");
            jSONObject.put("data", i);
            C17NE<?> c17neM8 = c17mj.m8();
            if (c17neM8 != null) {
                c17neM8.sendJsEvent("H5_webcastNotification", jSONObject);
            }
        }
    }

    @Override // X.InterfaceC20906416kl
    public final void Va(JsonObject jsonObject) {
        int asInt;
        String asString;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        if (jsonObject != null && (jsonElement2 = jsonObject.get("type")) != null) {
            asInt = jsonElement2.getAsInt();
        } else {
            asInt = -1;
        }
        if (asInt == MultiPkModeType.BOTH.ordinal()) {
            if (jsonObject != null && (jsonElement = jsonObject.get("battle_config_setting_str")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            w2((IBattleConfigSetting) C637402Tx.LIZ(asString, IBattleConfigSetting.class), null);
            return;
        }
        if (asInt == MultiPkModeType.PERSONAL.ordinal()) {
            rg();
            MultiAnchorPersonalPkLaunchDialogV2 multiAnchorPersonalPkLaunchDialogV2 = new MultiAnchorPersonalPkLaunchDialogV2(null);
            multiAnchorPersonalPkLaunchDialogV2.setPageSource("npk_connect");
            C1408090mdY.LIZ(this.context, multiAnchorPersonalPkLaunchDialogV2);
            multiAnchorPersonalPkLaunchDialogV2.setOnDismissListener(new ADListenerS438S0200000_43(this, multiAnchorPersonalPkLaunchDialogV2, 3));
            this.e = multiAnchorPersonalPkLaunchDialogV2;
            th(1, null);
            return;
        }
        if (asInt != MultiPkModeType.TEAM.ordinal()) {
            return;
        }
        Af(true, null, null);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        String key;
        Object obj2;
        C17MJ c17mj;
        Object obj3;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            String str = ProfileManager.VERSION;
            if (iHashCode != 1080946897) {
                if (iHashCode == 2140954685 && key.equals("cmd_what_audience_join_self_link") && (c17mj = this.h) != null) {
                    JSONObject jSONObject = new JSONObject();
                    if (kVData == null || !Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE)) {
                        obj3 = "0";
                    } else {
                        obj3 = ProfileManager.VERSION;
                    }
                    jSONObject.put("left", obj3);
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter == null || !Intrinsics.areEqual(dataCenter.get("cmd_what_audience_join_guest_link", (String) Boolean.FALSE), Boolean.TRUE)) {
                        str = "0";
                    }
                    jSONObject.put("right", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", "pk_audience_count");
                    jSONObject2.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    C17NE<?> c17neM8 = c17mj.m8();
                    if (c17neM8 != null) {
                        c17neM8.sendJsEvent("H5_webcastNotification", jSONObject2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("cmd_what_audience_join_guest_link") || this.h == null) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 == null || !Intrinsics.areEqual(dataCenter2.get("cmd_what_audience_join_self_link", (String) Boolean.FALSE), Boolean.TRUE)) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            jSONObject3.put("left", obj2);
            if (kVData == null || !Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE)) {
                str = "0";
            }
            jSONObject3.put("right", str);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", "pk_audience_count");
            jSONObject4.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        }
    }

    @Override // X.InterfaceC20906416kl
    public final void w2(IBattleConfigSetting iBattleConfigSetting, AnonymousClass1742 anonymousClass1742) {
        IBattleSelfData iBattleSelfData;
        C20914616m5 c20914616m5LJI;
        rg();
        MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew = new MultiAnchorPkLaunchDialogNew(this.dataCenter, anonymousClass1742);
        if (iBattleConfigSetting == null) {
            iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Default.getType());
            C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
            if (c20905416kbLJJJJL != null && (c20914616m5LJI = c20905416kbLJJJJL.LJI()) != null) {
                iBattleSelfData = c20914616m5LJI.b;
            } else {
                iBattleSelfData = null;
            }
            iBattleConfigSetting.setSelfData(iBattleSelfData);
        }
        multiAnchorPkLaunchDialogNew.setBattleConfigSetting(iBattleConfigSetting);
        multiAnchorPkLaunchDialogNew.setPageSource("npk_connect");
        C1408090mdY.LIZ(this.context, multiAnchorPkLaunchDialogNew);
        multiAnchorPkLaunchDialogNew.setOnDismissListener(new ADListenerS438S0200000_43(this, multiAnchorPkLaunchDialogNew, 2));
        this.e = multiAnchorPkLaunchDialogNew;
    }

    public final void th(int i, IBattleConfigSetting iBattleConfigSetting) {
        String strLIZIZ;
        int modeTab;
        IBattleConfigSetting iBattleConfigSettingLIZ;
        Long lValueOf;
        Long lValueOf2;
        long jLIZJ;
        Disposable disposableSubscribe;
        IBattleShellConfig shellConfig;
        IBattleShellConfig shellConfig2;
        InterfaceC1162704Zy<AnonymousClass1730> interfaceC1162704ZyZk1;
        AnonymousClass1730 value;
        IMultiPKModeInfo iMultiPKModeInfo;
        InterfaceC1162704Zy<AnonymousClass1730> interfaceC1162704ZyZk12;
        AnonymousClass1730 value2;
        IMultiPKModeInfo iMultiPKModeInfo2;
        if (iBattleConfigSetting != null) {
            strLIZIZ = C637402Tx.LIZIZ(iBattleConfigSetting);
        } else {
            strLIZIZ = "";
        }
        C210076172p c210076172p = this.c;
        if (c210076172p != null && (interfaceC1162704ZyZk12 = c210076172p.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (iMultiPKModeInfo2 = value2.LIZ) != null) {
            modeTab = iMultiPKModeInfo2.getModeTab();
        } else {
            modeTab = 1;
        }
        C210076172p c210076172p2 = this.c;
        if (c210076172p2 != null && (interfaceC1162704ZyZk1 = c210076172p2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (iMultiPKModeInfo = value.LIZ) != null) {
            iBattleConfigSettingLIZ = C210077172q.LIZ(iMultiPKModeInfo);
        } else {
            iBattleConfigSettingLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySwitchMultiPkMode current=(");
        sb.append(modeTab);
        sb.append(", ");
        if (iBattleConfigSettingLIZ != null && (shellConfig2 = iBattleConfigSettingLIZ.getShellConfig()) != null) {
            lValueOf = Long.valueOf(shellConfig2.getType());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(") target=(");
        sb.append(i);
        sb.append(", ");
        if (iBattleConfigSetting != null && (shellConfig = iBattleConfigSetting.getShellConfig()) != null) {
            lValueOf2 = Long.valueOf(shellConfig.getType());
        } else {
            lValueOf2 = null;
        }
        sb.append(lValueOf2);
        sb.append(')');
        C21223317um.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        long roomId = 0;
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        IRoom iRoom = this.a;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        }
        Observable observableLJJIIZ = interfaceC20981816wvLIZ.LJJIIZ(i, jLIZJ, roomId, strLIZIZ);
        if (observableLJJIIZ != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJJIIZ.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS3S0101100_43(jCurrentTimeMillis, i, this, 3), 990), new AConsumerS130S0100000_43((Object) new AObjectS1S0001100_43(i, jCurrentTimeMillis, 1), 991))) != null) {
                this.b.add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20906416kl
    public final void mf(int i, int i2) {
        InterfaceC20941316qO linkUserCenter;
        String str;
        Long lValueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        long duration;
        InterfaceC20941316qO interfaceC20941316qO;
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC20941316qO interfaceC20941316qO2;
        List<IAnchorLinkUser> onlineUserList2;
        IAnchorLinkUser iAnchorLinkUser;
        IBaseUser user;
        String nickName;
        String string;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        C20905416kb c20905416kbLJJJJL;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        MutableLiveData mutableLiveDataR3;
        IBaseUser iBaseUser;
        InterfaceC20910516lQ battleSettings;
        InterfaceC20941316qO linkUserCenter2;
        AbstractC20930516oe abstractC20930516oeOv0;
        if (this.dataCenter == null) {
            return;
        }
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        String str7 = (String) AnonymousClass1701.LJJIIJZLJL.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[27]);
        if (!TextUtils.isEmpty(str7)) {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII != null) {
                linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter();
            } else {
                linkUserCenter = null;
            }
            this.i = linkUserCenter;
            if (linkUserCenter != null) {
                linkUserCenter.LJIJ(this.l);
            }
            InterfaceC20941316qO interfaceC20941316qO3 = this.i;
            if (interfaceC20941316qO3 != null) {
                interfaceC20941316qO3.LIZLLL(getCurrentScene(), 4, "show_link_list_dialog");
            }
            C1641610siC c1641610siC = new C1641610siC(str7);
            C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
            Ig();
            boolean zIg = Ig();
            String str8 = ProfileManager.VERSION;
            if (!zIg) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c1641610siCLIZLLL.LIZIZ("role", str);
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf = null;
            }
            c1641610siCLIZLLL.LIZIZ("channel_id", String.valueOf(lValueOf));
            InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
            if (interfaceC20912116lgLJJJJ == null || (abstractC20930516oeOv0 = interfaceC20912116lgLJJJJ.Ov0()) == null || !(abstractC20930516oeOv0 instanceof C20958016t5)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1641610siCLIZLLL.LIZIZ("from_type", str2);
            c1641610siCLIZLLL.LIZIZ("select_top_panel", String.valueOf(i2));
            C1615770s2W c1615770s2W = C1615770s2W.LIZ;
            c1615770s2W.getClass();
            ReadOnlyProperty readOnlyProperty = C1615770s2W.LIZLLL;
            KProperty<?>[] kPropertyArr = C1615770s2W.LIZIZ;
            if (!((Boolean) readOnlyProperty.getValue(c1615770s2W, kPropertyArr[1])).booleanValue()) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c1641610siCLIZLLL.LIZIZ("enable_chorus", str3);
            C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService == null || !chorusService.LJ()) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            c1641610siCLIZLLL.LIZIZ("chorus_opened", str4);
            float fFloatValue = ((Number) C671060QDt.LIZLLL.getValue(null, C671060QDt.LIZ[2])).floatValue();
            if (fFloatValue > 0.0f && fFloatValue < ((Number) C1615770s2W.LIZJ.getValue(c1615770s2W, kPropertyArr[0])).floatValue()) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            c1641610siCLIZLLL.LIZIZ("device_support_chorus", str5);
            InterfaceC20872216fF interfaceC20872216fFLJJII2 = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII2 == null || (linkUserCenter2 = interfaceC20872216fFLJJII2.getLinkUserCenter()) == null || !linkUserCenter2.LLILLJJLI(C20986716xi.LIZJ())) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            c1641610siCLIZLLL.LIZIZ("is_organizer", str6);
            c1641610siCLIZLLL.LIZIZ("invite_user_button_status", Kg());
            c1641610siCLIZLLL.LIZIZ("invite_battle_button_status", Jg());
            InterfaceC20912116lg interfaceC20912116lgLJJJJ2 = C20901916k2.LJJJJ();
            if (interfaceC20912116lgLJJJJ2 != null && (battleSettings = interfaceC20912116lgLJJJJ2.getBattleSettings()) != null) {
                duration = battleSettings.getDuration();
            } else {
                duration = 300;
            }
            c1641610siCLIZLLL.LIZIZ("current_duration", String.valueOf(duration));
            c1641610siCLIZLLL.LIZIZ("setting_duration", String.valueOf(AnonymousClass1768.LJII()));
            if (getCurrentScene() != 1 ? (interfaceC20941316qO = this.i) == null || (onlineUserList = interfaceC20941316qO.getOnlineUserList()) == null || onlineUserList.size() <= 0 || (interfaceC20941316qO2 = this.i) == null || (onlineUserList2 = interfaceC20941316qO2.getOnlineUserList()) == null || (iAnchorLinkUser = onlineUserList2.get(0)) == null || (user = iAnchorLinkUser.getUser()) == null || (nickName = user.getNickName()) == null : (c20905416kbLJJJJL = C20901916k2.LJJJJL()) == null || (interfaceC20905916kgLJII = c20905416kbLJJJJL.LJII()) == null || (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) == null || (iBaseUser = (IBaseUser) mutableLiveDataR3.getValue()) == null || (nickName = iBaseUser.getNickName()) == null) {
                nickName = "对方主播";
            }
            c1641610siCLIZLLL.LIZIZ("opposite_user_name", nickName);
            InterfaceC20941316qO interfaceC20941316qO4 = this.i;
            if (interfaceC20941316qO4 == null || (string = Integer.valueOf(interfaceC20941316qO4.LLILZ()).toString()) == null) {
                string = "2";
            }
            c1641610siCLIZLLL.LIZIZ("anchor_connect_status", string);
            c1641610siCLIZLLL.LIZIZ(Scene.SCENE_SERVICE, String.valueOf(getCurrentScene()));
            IVoteSetting iVoteSetting = (IVoteSetting) ((FlexModel) C21248617yr.LIZLLL(IVoteSetting.class));
            Preference preference = AnonymousClass1768.LJLL;
            KProperty<?>[] kPropertyArr2 = AnonymousClass1768.LIZ;
            iVoteSetting.setVoteType(((Number) preference.getValue(null, kPropertyArr2[87])).longValue());
            iVoteSetting.setVoteDes((String) AnonymousClass1768.LJLLI.getValue(null, kPropertyArr2[88]));
            iVoteSetting.setDurationTime(AnonymousClass1768.LJ());
            c1641610siCLIZLLL.LIZIZ("vote_setting", C637402Tx.LIZIZ(iVoteSetting));
            c1641610siCLIZLLL.LIZIZ("tab_index", String.valueOf(i));
            if (!C170G.LIZ) {
                str8 = "0";
            }
            c1641610siCLIZLLL.LIZIZ("support_nine_linker", str8);
            InterfaceC210086172z interfaceC210086172z = (InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.h = interfaceC210086172z.W7(context, c1641610siC.LIZJ(), null);
            InterfaceC20912116lg interfaceC20912116lgLJJJJ3 = C20901916k2.LJJJJ();
            if (interfaceC20912116lgLJJJJ3 != null) {
                LiveData<AbstractC20930516oe> liveDataN61 = interfaceC20912116lgLJJJJ3.n61();
                Intrinsics.checkNotNullParameter(liveDataN61, "<this>");
                MediatorLiveData mediatorLiveData = new MediatorLiveData();
                mediatorLiveData.addSource(liveDataN61, new AObjectS94S0200000_43((Object) interfaceC20912116lgLJJJJ3, (MediatorLiveData<Integer>) mediatorLiveData, (InterfaceC20901816k1) 1));
                mediatorLiveData.observeForever(this.k);
            }
            C20876516fw c20876516fwLJJIIJ = C20901916k2.LJJIIJ();
            if (c20876516fwLJJIIJ != null && (interfaceC1162204ZtCl1 = c20876516fwLJJIIJ.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 572), 992))) != null) {
                this.j.add(disposableSubscribe);
            }
            C17MJ c17mj = this.h;
            if (c17mj != null) {
                c17mj.CQ(new AObjectS521S0100000_43(this, 249));
            }
        }
    }

    @Override // X.InterfaceC20906416kl
    public final void s5(IBattleConfigSetting iBattleConfigSetting, AnonymousClass1743 pageSource) {
        C20910316lO c20910316lOA;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        boolean z;
        InterfaceC20896516jA interfaceC20896516jALIZ;
        C20910316lO c20910316lOA2;
        NextLiveData<Boolean> nextLiveDataIF0;
        NextLiveData<Boolean> nextLiveDataZN0;
        C20884516hE c20884516hELLJZIJLIL;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20912116lg interfaceC20912116lgU1;
        PkAnchorLauncher pkAnchorLauncherZk1;
        MutableLiveData mutableLiveData;
        T value;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        C20910316lO c20910316lOA3;
        InterfaceC20910516lQ battleSettings;
        ICustomConfig iCustomConfig;
        C20927916oE c20927916oE;
        IBattleShellConfig iBattleShellConfig;
        AnonymousClass1747 anonymousClass1747;
        InterfaceC20901816k1 interfaceC20901816k12;
        InterfaceC20914916m8 interfaceC20914916m8LLJJJIL;
        String strLIZ;
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        ISpecifyGiftConfig specifyGiftConfig = iBattleConfigSetting.getSpecifyGiftConfig();
        if (specifyGiftConfig != null) {
            ISpecifyGiftConfig iSpecifyGiftConfig = null;
            IClientAttachedInfo iClientAttachedInfoLIZIZ = null;
            if (C20903616kJ.LIZJ()) {
                C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
                if (c20905416kbLJJJJL != null && (interfaceC20901816k12 = c20905416kbLJJJJL.LIZIZ) != null && (interfaceC20914916m8LLJJJIL = interfaceC20901816k12.LLJJJIL()) != null) {
                    C20939916qA c20939916qALJII = C20901916k2.LJII();
                    if (c20939916qALJII != null) {
                        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                        String strLJIIZILJ = "";
                        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
                            strLIZ = "";
                        }
                        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
                        if (c20900016jjLJJJJZI2 != null) {
                            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
                        }
                        iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, pageSource, "focus_gift", null, null, strLJIIZILJ, strLIZ, 28);
                    }
                    interfaceC20914916m8LLJJJIL.JB(new C20914416m3(iBattleConfigSetting, iClientAttachedInfoLIZIZ));
                    return;
                }
                return;
            }
            if (getCurrentScene() != 7) {
                return;
            }
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null && onlineUserList.size() != 2) {
                C20900116jk c20900116jkLJIIL = C20901916k2.LJIIL();
                if (c20900116jkLJIIL != null && c20900116jkLJIIL.LJI()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int iOrdinal = ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Multiple_Again.ordinal();
                    long jLJII = AnonymousClass1768.LJII();
                    Pair pair = TuplesKt.to(new AnonymousClass1749(specifyGiftConfig), "focus_gift");
                    AnonymousClass1744 anonymousClass1744 = (AnonymousClass1744) pair.getFirst();
                    String str = (String) pair.getSecond();
                    C20926816o3 c20926816o3LJJIJ = C20901916k2.LJJIJ();
                    if (c20926816o3LJJIJ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inviteMultiPk inviteType=");
                        sb.append(iOrdinal);
                        sb.append(" multiPkMode=");
                        sb.append(0);
                        sb.append(" duration=");
                        sb.append(jLJII);
                        C21223317um.LIZJ(4, "ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb), null);
                        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
                        if (interfaceC20912116lgLJJJJ != null && (battleSettings = interfaceC20912116lgLJJJJ.getBattleSettings()) != null) {
                            long battleId = battleSettings.getBattleId();
                            if ((anonymousClass1744 instanceof AnonymousClass1747) && (anonymousClass1747 = (AnonymousClass1747) anonymousClass1744) != null) {
                                iCustomConfig = anonymousClass1747.LIZIZ;
                            } else {
                                iCustomConfig = null;
                            }
                            boolean zLIZIZ = interfaceC20912116lgLJJJJ.Ov0().LIZIZ();
                            PkBaseDataContext.PKModType pKModType = PkBaseDataContext.PKModType.Default;
                            C1758210vkG c1758210vkG = new C1758210vkG(iOrdinal, 0, zLIZIZ, false, battleId);
                            if (iCustomConfig != null) {
                                c20927916oE = new C20927916oE(iCustomConfig);
                            } else {
                                c20927916oE = null;
                            }
                            if (anonymousClass1744 instanceof AnonymousClass1748) {
                                iBattleShellConfig = ((AnonymousClass1748) anonymousClass1744).LIZIZ;
                            } else {
                                iBattleShellConfig = null;
                            }
                            if (anonymousClass1744 instanceof AnonymousClass1749) {
                                iSpecifyGiftConfig = ((AnonymousClass1749) anonymousClass1744).LIZIZ;
                            }
                            c20926816o3LJJIJ.Zk1(new C20927216o7(pKModType, jLJII, null, c1758210vkG, null, c20927916oE, iBattleShellConfig, iSpecifyGiftConfig, anonymousClass1744, 0L, pageSource), null);
                        }
                    }
                    InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
                    if (interfaceC20901816k1LJIIJ == null || (c20910316lOA3 = interfaceC20901816k1LJIIJ.a()) == null) {
                        return;
                    }
                    C20910316lO.LIZ(c20910316lOA3, this.a, true, str, true, false, 16);
                    return;
                }
                C20905416kb c20905416kbLJJJJL2 = C20901916k2.LJJJJL();
                if (c20905416kbLJJJJL2 != null && (interfaceC20905916kgLJII = c20905416kbLJJJJL2.LJII()) != null && !interfaceC20905916kgLJII.rI0()) {
                    C21198317qk.LIZ(R.string.__res_0x7f119c87, 0);
                    C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
                    if (c20920816n5LJJJJJL != null) {
                        c20920816n5LJJJJJL.LIZLLL(0);
                    }
                } else {
                    InterfaceC20901816k1 interfaceC20901816k1LJIIJ2 = C20901916k2.LJIIJ();
                    if (interfaceC20901816k1LJIIJ2 != null && (c20884516hELLJZIJLIL = interfaceC20901816k1LJIIJ2.LLJZIJLIL()) != null && (interfaceC20901816k1 = c20884516hELLJZIJLIL.LIZ) != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null && (pkAnchorLauncherZk1 = interfaceC20912116lgU1.zk1()) != null && (mutableLiveData = pkAnchorLauncherZk1.LJIILLIIL) != null && (value = mutableLiveData.getValue()) != 0 && (value instanceof C20929116oQ)) {
                        C21198317qk.LIZ(R.string.__res_0x7f11aa98, 0);
                    } else {
                        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
                        if ((interfaceC20896516jALIZ2 != null && (nextLiveDataZN0 = interfaceC20896516jALIZ2.zN0()) != null && Intrinsics.areEqual(nextLiveDataZN0.getValue(), Boolean.TRUE)) || ((interfaceC20896516jALIZ = C20868716eg.LIZ()) != null && (nextLiveDataIF0 = interfaceC20896516jALIZ.IF0()) != null && Intrinsics.areEqual(nextLiveDataIF0.getValue(), Boolean.TRUE))) {
                            C21198317qk.LIZ(R.string.__res_0x7f119c88, 0);
                        } else {
                            C20920816n5 c20920816n5LJJJJJL2 = C20901916k2.LJJJJJL();
                            if (c20920816n5LJJJJJL2 != null) {
                                c20920816n5LJJJJJL2.LIZLLL(1);
                            }
                            InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
                            if (interfaceC20906416klLJJIFFI != null) {
                                interfaceC20906416klLJJIFFI.w2(iBattleConfigSetting, null);
                            }
                            InterfaceC20901816k1 interfaceC20901816k1LJIIJ3 = C20901916k2.LJIIJ();
                            if (interfaceC20901816k1LJIIJ3 == null || (c20910316lOA2 = interfaceC20901816k1LJIIJ3.a()) == null) {
                                return;
                            }
                            C20910316lO.LIZ(c20910316lOA2, this.a, false, "focus_gift", false, false, 56);
                            return;
                        }
                    }
                }
                C21223317um.LIZJ(4, "ttlive_anchor_link_panel", "intercept openMultiPkStartPanel", null);
                return;
            }
            InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
            if (interfaceC20907116ksLJIJI != null) {
                interfaceC20907116ksLJIJI.Pb(new C20914216m1(null, false, null, 0, null, false, iBattleConfigSetting, null, 122879));
            }
            InterfaceC20901816k1 interfaceC20901816k1LJIIJ4 = C20901916k2.LJIIJ();
            if (interfaceC20901816k1LJIIJ4 == null || (c20910316lOA = interfaceC20901816k1LJIIJ4.a()) == null) {
                return;
            }
            C20910316lO.LIZ(c20910316lOA, this.a, true, "focus_gift", false, false, 56);
        }
    }

    @Override // X.InterfaceC20906416kl
    public final void Af(boolean z, IBattleConfigSetting iBattleConfigSetting, AnonymousClass1742 anonymousClass1742) {
        rg();
        if (anonymousClass1742 == null) {
            anonymousClass1742 = new AnonymousClass1742(C20901916k2.LJIIJ());
        }
        MultiAnchorTeamPkLaunchDialogV2 multiAnchorTeamPkLaunchDialogV2 = new MultiAnchorTeamPkLaunchDialogV2(anonymousClass1742);
        multiAnchorTeamPkLaunchDialogV2.setBattleConfigSetting(iBattleConfigSetting);
        multiAnchorTeamPkLaunchDialogV2.setOnDismissListener(new ADListenerS438S0200000_43(this, multiAnchorTeamPkLaunchDialogV2, 4));
        this.e = multiAnchorTeamPkLaunchDialogV2;
        C1408090mdY.LIZ(this.context, multiAnchorTeamPkLaunchDialogV2);
        if (z) {
            th(2, iBattleConfigSetting);
        }
    }
}
