package com.bytedance.android.livesdk.chatroom.replay.interact.video;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.AnonymousClass0718;
import X.AnonymousClass0731;
import X.C06IF;
import X.C06IL;
import X.C06JH;
import X.C06LK;
import X.C06YM;
import X.C070G;
import X.C073T;
import X.C074V;
import X.C1132004Od;
import X.C1263404qD;
import X.C1486650ogG;
import X.C1503405np;
import X.C1621630sBy;
import X.C1622406Gt;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1634230sWI;
import X.C1696306dq;
import X.C1702906eu;
import X.C1704306f8;
import X.C1704406f9;
import X.C1704906fE;
import X.C1705606fL;
import X.C1706206fR;
import X.C1706406fT;
import X.C1706506fU;
import X.C1706606fV;
import X.C1706706fW;
import X.C1706906fY;
import X.C1707006fZ;
import X.C1707106fa;
import X.C1707206fb;
import X.C1707706fg;
import X.C1707806fh;
import X.C1708206fl;
import X.C1712206gP;
import X.C1721806hx;
import X.C1819006xd;
import X.C18420073f;
import X.C1872707Fa;
import X.C187O;
import X.C21234017wV;
import X.C284470Ayg;
import X.C289910BHu;
import X.DialogInterfaceOnKeyListenerC1564905xk;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1564405xf;
import X.InterfaceC1566005xv;
import X.InterfaceC1669606Yx;
import X.InterfaceC1706806fX;
import X.InterfaceC1707306fc;
import X.InterfaceC1774706qU;
import X.InterfaceC1818706xa;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import X.InterfaceC918970Zue;
import Y.AFunctionS439S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.replay.profilecard.ReplayLiveProfileDialogV2;
import com.bytedance.android.livesdk.chatroom.replay.ui.ReplayInteractionDelegateUIState;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public abstract class ReplayAbsInteractionFragment extends DialogFragment implements InterfaceC1774706qU, WeakHandler.IHandler, Observer<KVData>, SceneInterface {
    public static final C1707006fZ Companion = new Object() { // from class: X.06fZ
    };
    public static final TokenCert NETWORK_CERT = TokenCert.Companion.with("bpea-videoabsinteractionfragment_get_network_type");
    public final CompositeDisposable compositeSubscription = new CompositeDisposable();
    public DataCenter dataCenter;
    public Episode episode;
    public boolean isAddedBefore;
    public LayerConfig layerConfig;
    public final String mEnterLiveSource;
    public WeakHandler mHandler;
    public boolean mIsPaused;
    public boolean mIsResumed;
    public boolean mIsViewValid;
    public InterfaceC1564405xf mLayerManager;
    public FrameLayout mLayerMasterView;
    public final DialogInterface.OnKeyListener mOnKeyListener;
    public final DialogInterfaceOnKeyListenerC1564905xk mOnKeyListenerWeakImpl;
    public ReplayLiveProfileDialogV2 mProfileDialogV2;
    public C06IL mRefreshInteractionLayerController;
    public IBaseUser mUserInRoom;
    public C1705606fL mWidgetManager;
    public Runnable taskOnResume;
    public final SingleObserver<IBaseUser> userObserver;
    public AnonymousClass0718 videoEngine;

    public abstract void applyData();

    public void com_bytedance_android_livesdk_chatroom_replay_interact_video_ReplayAbsInteractionFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/replay/interact/video/ReplayAbsInteractionFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ReplayAbsInteractionFragment";
    }

    @Override // X.InterfaceC1774706qU
    public void hideViews() {
    }

    public void initViews(View view) {
    }

    @Override // X.InterfaceC1774706qU
    public boolean interceptClose(Runnable runnable) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_livesdk_chatroom_replay_interact_video_ReplayAbsInteractionFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public abstract void prepareChildWidgets(View view, Bundle bundle);

    @Override // X.InterfaceC1774706qU
    public Fragment self() {
        return this;
    }

    @Override // X.InterfaceC1774706qU
    public abstract /* synthetic */ void showViews();

    public final CompositeDisposable getCompositeSubscription() {
        return this.compositeSubscription;
    }

    public final WeakHandler getMHandler() {
        return this.mHandler;
    }

    public final boolean getMIsPaused() {
        return this.mIsPaused;
    }

    public final boolean getMIsResumed() {
        return this.mIsResumed;
    }

    public final boolean getMIsViewValid() {
        return this.mIsViewValid;
    }

    public final InterfaceC1564405xf getMLayerManager() {
        return this.mLayerManager;
    }

    public final FrameLayout getMLayerMasterView() {
        return this.mLayerMasterView;
    }

    public final C1705606fL getMWidgetManager() {
        return this.mWidgetManager;
    }

    @Override // X.InterfaceC1774706qU
    public boolean isAddedBefore() {
        return this.isAddedBefore;
    }

    public boolean isViewValid() {
        return this.mIsViewValid;
    }

    public final DataCenter getDataCenter() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return dataCenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        return null;
    }

    public final LayerConfig getLayerConfig() {
        if (this.layerConfig == null) {
            this.layerConfig = createLayerConfig();
        }
        LayerConfig layerConfig = this.layerConfig;
        Intrinsics.checkNotNull(layerConfig);
        return layerConfig;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C284470Ayg.LJI("onPause");
        this.mIsResumed = false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        controllerCall(AFLambdaS355S0000000_3.get$arr$(180));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        controllerCall(AFLambdaS355S0000000_3.get$arr$(181));
    }

    @Override // X.InterfaceC1774706qU
    public void hideFloatFragment() {
        if (getActivity() != null) {
            C1706406fT.LIZ().dismissAllWebDialogs(getActivity());
        }
    }

    public void removeGiftView() {
        if (!this.mIsViewValid) {
            return;
        }
        getDataCenter().lambda$put$1("cmd_stop_special_gift", Boolean.TRUE);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.05xk] */
    public ReplayAbsInteractionFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ReplayAbsInteractionFragment_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mEnterLiveSource = "";
        this.mOnKeyListener = new DialogInterface.OnKeyListener() { // from class: X.06fQ
            public boolean a;

            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialog, int i, KeyEvent event) {
                boolean z;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(event, "event");
                if (i != 25 && i != 24) {
                    z = false;
                } else {
                    z = true;
                }
                if (C2308711FIk.LIZ && z) {
                    AnonymousClass0701.LJFF().LJIIJJI(i, event);
                    return false;
                }
                if (event.getAction() == 0) {
                    this.a = true;
                    return false;
                }
                if (4 != i || !this.a) {
                    return false;
                }
                this.a = false;
                return true;
            }
        };
        final WeakReference weakReference = new WeakReference(this.mOnKeyListener);
        this.mOnKeyListenerWeakImpl = new DialogInterface.OnKeyListener(weakReference) { // from class: X.05xk
            public final WeakReference<DialogInterface.OnKeyListener> a;

            {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
                this.a = weakReference;
            }

            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialog, int i, KeyEvent event) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.a.get() == null) {
                    return false;
                }
                DialogInterface.OnKeyListener onKeyListener = this.a.get();
                Intrinsics.checkNotNull(onKeyListener);
                return onKeyListener.onKey(dialog, i, event);
            }
        };
        this.userObserver = new SingleObserver<IBaseUser>() { // from class: X.06fO
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.queryUserFailed(e);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.getCompositeSubscription().add(d);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(IBaseUser iBaseUser) {
                IUserAttr userAttrExt;
                IUserAttr userAttrExt2;
                IBaseUser iUser = iBaseUser;
                Intrinsics.checkNotNullParameter(iUser, "iUser");
                if (this.a.isViewValid()) {
                    ReplayAbsInteractionFragment replayAbsInteractionFragment = this.a;
                    replayAbsInteractionFragment.mUserInRoom = iUser;
                    replayAbsInteractionFragment.getDataCenter().lambda$put$1("data_user_in_room", this.a.mUserInRoom);
                    IBaseUser iBaseUser2 = this.a.mUserInRoom;
                    if (iBaseUser2 != null && (userAttrExt2 = iBaseUser2.getUserAttrExt()) != null) {
                        C1696306dq.LIZ().updateCurrentUserAttr(userAttrExt2);
                    }
                    IBaseUser iBaseUser3 = this.a.mUserInRoom;
                    if (iBaseUser3 != null) {
                        userAttrExt = iBaseUser3.getUserAttrExt();
                        if (userAttrExt != null) {
                            C18419073e c18419073eLIZ = C1706706fW.LIZ();
                            String strLIZIZ = C1706706fW.LIZ().LIZIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Query self user info success, is admin: ");
                            sb.append(userAttrExt.isAdmin());
                            c18419073eLIZ.i(strLIZIZ, StringBuilderCache.release(sb));
                        }
                    } else {
                        userAttrExt = null;
                    }
                    IBaseUser currentUser = C1696306dq.LIZ().getCurrentUser();
                    if (currentUser != null) {
                        currentUser.setUserAttrExt(userAttrExt);
                    }
                }
            }
        };
    }

    public final boolean isScreenPortrait() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 9}).contains(Integer.valueOf(OrientationUtils.LIZ()));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C284470Ayg.LJI("onDestroyView");
        C1712206gP.LIZIZ().LJIIJ();
        this.compositeSubscription.clear();
        getDataCenter().removeObserver(this);
        this.mIsViewValid = false;
        super.onDestroyView();
        controllerCall(AFLambdaS355S0000000_3.get$arr$(179));
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LIZIZ(getDataCenter());
    }

    public void prepareGlobalData() {
        AnonymousClass0701.LIZLLL().LJJIIZ(getDataCenter());
        DataCenter dataCenter = getDataCenter();
        dataCenter.lambda$put$1("data_is_portrait", Boolean.valueOf(isScreenPortrait()));
        dataCenter.lambda$put$1("data_is_anchor", Boolean.FALSE);
        ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).updatePortrait(isScreenPortrait());
    }

    private final LayerConfig createLayerConfig() {
        ElementBuilderMap elementBuilderMap = new ElementBuilderMap();
        C1705606fL c1705606fL = this.mWidgetManager;
        Intrinsics.checkNotNull(c1705606fL);
        elementBuilderMap.put(C06LK.class, new C1622406Gt(c1705606fL));
        LayerConfig layerConfig = new LayerConfig();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        layerConfig.LIZJ(new C06IF(context, getDataCenter()));
        layerConfig.LIZLLL(new InterfaceC1566005xv<C06IF>() { // from class: X.06JE
            @Override // X.InterfaceC1566005xv
            public final Class LIZ(LayerIndex layerIndex, LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                ReplayInteractionDelegateUIState replayInteractionDelegateUIState = (ReplayInteractionDelegateUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayInteractionDelegateUIState.class);
                replayInteractionDelegateUIState.getClass();
                if (replayInteractionDelegateUIState.LJIILIIL(4)) {
                    return (Class) ((Map) replayInteractionDelegateUIState.LIZLLL.getValue()).get(layerIndex);
                }
                return (Class) ((Map) replayInteractionDelegateUIState.LIZJ.getValue()).get(layerIndex);
            }
        });
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(getDataCenter().hashCode()));
        Intrinsics.checkNotNull(c1631206KdLIZ);
        layerConfig.LIZIZ(c1631206KdLIZ);
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        layerConfig.LJIIIZ = viewModelProviderOf;
        layerConfig.LIZ(elementBuilderMap);
        return layerConfig;
    }

    private final void startFetchMessage() throws Exception {
        IMessageManager iMessageManagerLJIIJJI = C1712206gP.LIZIZ().LJIIJJI(getDataCenter());
        if (iMessageManagerLJIIJJI != null) {
            try {
                iMessageManagerLJIIJJI.startMessage();
                boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                String name = ThreadMethodProxy.currentThread().getName();
                C1706706fW.LIZ().d("ttlive_msg", "start query message, isMain=" + zAreEqual + ", name=" + name);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int3.vi.rep37", "stfetme", "java/lang/Exception", ProfileManager.VERSION);
                if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isLocalTest()) {
                    throw e;
                }
            }
        }
    }

    public void continueAfterWidgetLoaded() throws Exception {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtTl1 = replayDataContextLIZIZ.tl1()) != null && interfaceC1162204ZtTl1.getValue().booleanValue() && !NetworkUtils.isNetworkAvailable(getContext())) {
            return;
        }
        startFetchMessage();
        C1712206gP.LIZIZ().LJII();
        if (C1696306dq.LIZ().isLogin()) {
            queryUserForAttr();
        }
        C1132004Od.LIZ.getClass();
        C284470Ayg.LJI("continueAfterWidgetLoaded");
        IRoomState iRoomStateFetchRoomState = fetchRoomState();
        if (iRoomStateFetchRoomState != null) {
            controllerCall(new ALambdaS887S0100000_3(iRoomStateFetchRoomState, 291));
        }
        controllerCall(AFLambdaS355S0000000_3.get$arr$(175));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C284470Ayg.LJI("onDestroy");
        WeakHandler weakHandler = this.mHandler;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        AnonymousClass0701.LIZLLL().LJIIZILJ(true);
        super.onDestroy();
        controllerCall(AFLambdaS355S0000000_3.get$arr$(178));
        int iHashCode = hashCode();
        ReplayInteractionFragmentScope replayInteractionFragmentScope = C1702906eu.LIZ;
        if (replayInteractionFragmentScope != null && replayInteractionFragmentScope.getInteractionFragmentHashCode() == iHashCode) {
            ReplayInteractionFragmentScope replayInteractionFragmentScope2 = C1702906eu.LIZ;
            if (replayInteractionFragmentScope2 != null && C21234017wV.LIZIZ(replayInteractionFragmentScope2)) {
                C21234017wV.LIZJ(replayInteractionFragmentScope2);
            }
            C1702906eu.LIZ = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("leaveInteractionFragmentScope:");
            sb.append(iHashCode);
            ALogger.e("ReplayInteractionFragmentScopeUtil", StringBuilderCache.release(sb));
        }
    }

    private final IRoomState fetchRoomState() {
        JSONObject jSONObject;
        Bundle bundle = new Bundle();
        Map<String, String> map = null;
        if (this.episode == null) {
            C284470Ayg.LJI("episode is null");
            return null;
        }
        C074V c074vLIZ = C1706506fU.LIZ();
        Episode episode = this.episode;
        ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(getDataCenter()).LIZJ(ReplayEpisodeLog.class);
        if (iLiveLogFilterLIZJ != null) {
            map = iLiveLogFilterLIZJ.getMap();
        }
        Map<String, String> mapLJFF = c074vLIZ.LJFF(episode, map);
        HashMap map2 = new HashMap();
        if (getDataCenter() != null) {
            map2.put("pop_type", getDataCenter().get("data_enter_room_pop_type", ""));
            try {
                String str = (String) getDataCenter().get("data_enter_ecom_live_params", "");
                if (TextUtils.isEmpty(str)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(str);
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObject.optString(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int3.vi.rep37", "fetrosta1", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("[build_room_state]", e);
            }
        }
        Episode episode2 = this.episode;
        Intrinsics.checkNotNull(episode2);
        return buildRoomState(bundle, episode2, mapLJFF, map2);
    }

    private final void queryUserForAttr() throws Throwable {
        String secUid;
        Long lValueOf;
        Episode episode;
        Episode episode2;
        IBaseUser currentUser = C1696306dq.LIZ().getCurrentUser();
        String strLIZ = null;
        if (currentUser != null && currentUser.getSecUid() != null) {
            HashMap map = new HashMap();
            map.put("target_uid", C1696306dq.LIZ().getCurrentUserId());
            IBaseUser currentUser2 = C1696306dq.LIZ().getCurrentUser();
            if (currentUser2 == null || (secUid = currentUser2.getSecUid()) == null) {
                secUid = "";
            }
            map.put("sec_target_uid", secUid);
            map.put("packed_level", String.valueOf(C1696306dq.LIZ().LJIIJ()));
            map.put("request_from", "admin");
            String currentUserId = C1696306dq.LIZ().getCurrentUserId();
            C1819006xd c1819006xdLIZ = C06JH.LIZ();
            if (c1819006xdLIZ != null && (episode2 = c1819006xdLIZ.a) != null) {
                lValueOf = Long.valueOf(episode2.getId());
            } else {
                lValueOf = null;
            }
            C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
            if (c1819006xdLIZ2 != null && (episode = c1819006xdLIZ2.a) != null) {
                strLIZ = C1708206fl.LIZ(episode);
            }
            C1696306dq.LIZ().LJFF(map, currentUserId, lValueOf, strLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(182), 15)).subscribe(this.userObserver);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        final FragmentActivity activity;
        final Long lValueOf;
        super.onResume();
        C284470Ayg.LJI("onResume");
        this.mIsResumed = true;
        if (this.taskOnResume != null) {
            C284470Ayg.LJI("continue room enter on resume");
            Runnable runnable = this.taskOnResume;
            if (runnable != null) {
                runnable.run();
            }
            this.taskOnResume = null;
        }
        Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
        C1707706fg.LIZ().getClass();
        if (C1704306f8.LIZ() && !AnonymousClass0731.LJI.LIZ().booleanValue() && C1704306f8.LIZ && !AnonymousClass0731.LIZJ.LIZ().booleanValue() && !AnonymousClass0731.LIZLLL.LIZ().booleanValue() && (activity = getActivity()) != null) {
            final ReplayFloatWindowManager replayFloatWindowManagerLIZ = C1707706fg.LIZ();
            final Context context = getContext();
            Episode episode = this.episode;
            if (episode != null) {
                lValueOf = Long.valueOf(episode.getId());
            } else {
                lValueOf = null;
            }
            replayFloatWindowManagerLIZ.getClass();
            PluginProperty<Boolean> pluginProperty = AnonymousClass0731.LIZJ;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            ArrayList arrayList = new ArrayList();
            C1263404qD c1263404qD = new C1263404qD();
            c1263404qD.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11addf);
            c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.06fB
                public final /* synthetic */ boolean LIZIZ = false;

                @Override // X.InterfaceC1818706xa
                public final void LIZ(CommonAlertDialog commonAlertDialog) {
                    Long l;
                    if (this.LIZIZ && (l = lValueOf) != null) {
                        long jLongValue = l.longValue();
                        InterfaceC1818206xV interfaceC1818206xVLIZLLL = C1704906fE.LIZLLL();
                        if (interfaceC1818206xVLIZLLL != null) {
                            interfaceC1818206xVLIZLLL.LLLZL(jLongValue);
                        }
                    }
                    DataCenter dataCenter = replayFloatWindowManagerLIZ.LJ;
                    if (dataCenter != null) {
                        C1721806hx.LIZ(dataCenter).LIZLLL("mini_window_open_recommend_popup_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vs_click_type", "not_open")), new Object[0]);
                    }
                }
            };
            arrayList.add(c1263404qD);
            C1263404qD c1263404qD2 = new C1263404qD();
            c1263404qD2.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11ade0);
            c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.06fA
                @Override // X.InterfaceC1818706xa
                public final void LIZ(CommonAlertDialog commonAlertDialog) {
                    if (!C1704206f7.LIZ().LIZIZ(context)) {
                        C1704206f7.LIZ().LIZ(context);
                    }
                    PluginProperty pluginProperty2 = new PluginProperty("toolbar_vs_video_float_window_shown", Boolean.FALSE);
                    Boolean bool2 = Boolean.TRUE;
                    C289910BHu.LJ(pluginProperty2, bool2);
                    PluginProperty<Boolean> pluginProperty3 = AnonymousClass0731.LJI;
                    pluginProperty3.getClass();
                    C289910BHu.LJ(pluginProperty3, bool2);
                    PluginProperty<Boolean> pluginProperty4 = AnonymousClass0731.LIZLLL;
                    pluginProperty4.getClass();
                    C289910BHu.LJ(pluginProperty4, bool2);
                    replayFloatWindowManagerLIZ.LJ(activity);
                    DataCenter dataCenter = replayFloatWindowManagerLIZ.LJ;
                    if (dataCenter != null) {
                        C1721806hx.LIZ(dataCenter).LIZLLL("mini_window_open_recommend_popup_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vs_click_type", "open_now")), new Object[0]);
                    }
                }
            };
            arrayList.add(c1263404qD2);
            C1872707Fa c1872707Fa = new C1872707Fa(activity);
            c1872707Fa.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11ade1);
            c1872707Fa.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b2f4);
            c1872707Fa.LJFF = arrayList;
            CommonAlertDialog commonAlertDialogLIZ = c1872707Fa.LIZ();
            DataCenter dataCenter = replayFloatWindowManagerLIZ.LJ;
            if (dataCenter != null) {
                C1721806hx.LIZ(dataCenter).LIZLLL("mini_window_open_recommend_popup_show", null, new Object[0]);
            }
            commonAlertDialogLIZ.setCanceledOnTouchOutside(false);
        }
        this.mIsPaused = false;
    }

    @Override // X.InterfaceC1774706qU
    public void setAddedBefore(boolean z) {
        this.isAddedBefore = z;
    }

    public final void setMHandler(WeakHandler weakHandler) {
        this.mHandler = weakHandler;
    }

    public final void setMIsPaused(boolean z) {
        this.mIsPaused = z;
    }

    public final void setMIsResumed(boolean z) {
        this.mIsResumed = z;
    }

    public final void setMIsViewValid(boolean z) {
        this.mIsViewValid = z;
    }

    public final void setMLayerManager(InterfaceC1564405xf interfaceC1564405xf) {
        this.mLayerManager = interfaceC1564405xf;
    }

    public final void setMLayerMasterView(FrameLayout frameLayout) {
        this.mLayerMasterView = frameLayout;
    }

    public final void setMWidgetManager(C1705606fL c1705606fL) {
        this.mWidgetManager = c1705606fL;
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C070G, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ReplayAbsInteractionFragment.class, "showProfileData", "showProfileData(Lcom/bytedance/android/livesdk/chatroom/replay/base/model/ReplayShowProfileData;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C070G c070g) {
            invoke2(c070g);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C070G c070g) {
            ((ReplayAbsInteractionFragment) this.receiver).showProfileData(c070g);
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void queryUserFailed(Throwable th) {
        if (th instanceof ApiServerException) {
            ((ApiException) th).getErrorCode();
        }
    }

    public final void register(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.compositeSubscription;
        Intrinsics.checkNotNull(disposable);
        compositeDisposable.add(disposable);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!this.mIsViewValid) {
            return;
        }
        Object obj = msg.obj;
        if (obj instanceof ApiServerException) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            queryUserFailed((Throwable) obj);
        } else if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) throws Exception {
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded")) {
                continueAfterWidgetLoaded();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(null);
        C284470Ayg.LJI("onCreate");
        setStyle(1, R.style.__res_0x7f120c52);
        setCancelable(false);
        AnonymousClass0701.LIZLLL().LJJIIZI(getActivity());
        Disposable disposableLJIILLIIL = AnonymousClass0701.LJFF().LJIILLIIL(new AnonymousClass1(this));
        if (disposableLJIILLIIL != null) {
            RxUtilKt.LIZIZ(disposableLJIILLIIL, this.compositeSubscription);
        }
        controllerCall(AFLambdaS355S0000000_3.get$arr$(177));
    }

    @Override // X.InterfaceC1774706qU
    public void onRefresh(Object data) {
        List<Widget> list;
        Intrinsics.checkNotNullParameter(data, "data");
        C1705606fL c1705606fL = this.mWidgetManager;
        if (c1705606fL != null && (list = c1705606fL.widgets) != null) {
            for (LifecycleOwner lifecycleOwner : list) {
                if (lifecycleOwner instanceof InterfaceC1707306fc) {
                    ((InterfaceC1707306fc) lifecycleOwner).onRefresh(data);
                }
            }
        }
    }

    private final void oldOnViewCreated(Bundle bundle) {
        C284470Ayg.LJI("oldOnViewCreated started");
        View view = getView();
        if (view == null) {
            C284470Ayg.LJI("oldOnViewCreated return due to getView is null");
            return;
        }
        getDataCenter().observeForever("cmd_widget_loaded", this);
        prepareWidgetManager(view, bundle);
        prepareWidget(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setSoftInputMode(50);
            }
            dialog.setOnKeyListener(this.mOnKeyListenerWeakImpl);
        }
        C284470Ayg.LJI("oldOnViewCreated end");
    }

    public void controllerCall(Function1<? super ILiveRoomController, Unit> call) {
        long j;
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.episode != null) {
            C18420073f c18420073fLIZ = C1706606fV.LIZ();
            Episode episode = this.episode;
            if (episode != null) {
                j = episode.attachRoomId;
            } else {
                j = 0;
            }
            DataCenter dataCenter = getDataCenter();
            AnonymousClass0701.LJII().LIZIZ();
            Object obj = dataCenter.get("room_controller_unique_key", (String) 0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ILiveRoomController iLiveRoomControllerLIZIZ = c18420073fLIZ.LIZIZ(((Number) obj).intValue(), j);
            if (iLiveRoomControllerLIZIZ != null) {
                call.invoke(iLiveRoomControllerLIZIZ);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        super.onActivityCreated(bundle);
        C284470Ayg.LJI("onActivityCreated");
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.B.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[29])) != null) {
            interfaceC1162304Zu.setValue(new InterfaceC1144304Sw() { // from class: X.06fP
                @Override // X.InterfaceC1144304Sw
                public final Object get() {
                    FragmentManager supportFragmentManager;
                    ReplayAbsInteractionFragment replayAbsInteractionFragment = this.LIZ;
                    FragmentActivity activity = replayAbsInteractionFragment.getActivity();
                    if (activity != null) {
                        supportFragmentManager = activity.getSupportFragmentManager();
                    } else {
                        supportFragmentManager = null;
                    }
                    return TuplesKt.to(replayAbsInteractionFragment, supportFragmentManager);
                }
            });
        }
        controllerCall(new ALambdaS887S0100000_3(this, 292));
        controllerCall(new ALambdaS887S0100000_3(this, 293));
        IRoomState iRoomStateFetchRoomState = fetchRoomState();
        if (iRoomStateFetchRoomState != null) {
            controllerCall(new ALambdaS887S0100000_3(iRoomStateFetchRoomState, 294));
        }
        controllerCall(AFLambdaS355S0000000_3.get$arr$(176));
        oldOnViewCreated(bundle);
    }

    @Override // X.InterfaceC1774706qU
    public void refreshWidget(C1706906fY c1706906fY) {
        C06YM c06ymProvideVSPlayerViewControlService;
        Integer num;
        Integer num2;
        LayerContext layerContextLJ;
        C06IF c06if;
        C06IL c06il;
        Integer num3 = null;
        if (this.mRefreshInteractionLayerController == null) {
            LayerConfig layerConfig = this.layerConfig;
            if (layerConfig != null) {
                layerContextLJ = layerConfig.LJ();
            } else {
                layerContextLJ = null;
            }
            if (layerContextLJ instanceof C06IF) {
                c06if = (C06IF) layerContextLJ;
            } else {
                c06if = null;
            }
            InterfaceC1564405xf interfaceC1564405xf = this.mLayerManager;
            if (c06if != null && interfaceC1564405xf != null) {
                c06il = new C06IL(c06if, interfaceC1564405xf);
            } else {
                c06il = null;
            }
            this.mRefreshInteractionLayerController = c06il;
        }
        C06IL c06il2 = this.mRefreshInteractionLayerController;
        if (c06il2 != null) {
            if (c1706906fY != null) {
                num3 = c1706906fY.LIZIZ;
            }
            if (num3 != null) {
                if (num3.intValue() == 1) {
                    LayerDescriptorList layerDescriptorList = c06il2.LIZJ;
                    if ((layerDescriptorList instanceof ArrayList) && layerDescriptorList != null) {
                        Iterator<LayerDescriptor<? extends LayerContext>> it = layerDescriptorList.iterator();
                        while (it.hasNext()) {
                            ElementType elementTypeLJIILLIIL = it.next().LJIILLIIL(c06il2.LIZ);
                            if (c06il2.LJFF.contains(elementTypeLJIILLIIL)) {
                                c06il2.LIZIZ.Ha1(elementTypeLJIILLIIL);
                            }
                        }
                    }
                } else if (num3.intValue() == 2) {
                    LayerDescriptorList layerDescriptorList2 = c06il2.LIZJ;
                    if ((layerDescriptorList2 instanceof ArrayList) && layerDescriptorList2 != null) {
                        Iterator<LayerDescriptor<? extends LayerContext>> it2 = layerDescriptorList2.iterator();
                        while (it2.hasNext()) {
                            ElementType elementTypeLJIILLIIL2 = it2.next().LJIILLIIL(c06il2.LIZ);
                            if (c06il2.LJ.contains(elementTypeLJIILLIIL2)) {
                                c06il2.LIZIZ.Ha1(elementTypeLJIILLIIL2);
                            }
                        }
                    }
                }
            }
            LayerDescriptorList layerDescriptorList3 = c06il2.LIZJ;
            if ((layerDescriptorList3 instanceof ArrayList) && layerDescriptorList3 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it3 = layerDescriptorList3.iterator();
                while (it3.hasNext()) {
                    ElementType elementTypeLJIILLIIL3 = it3.next().LJIILLIIL(c06il2.LIZ);
                    if (c06il2.LIZLLL.contains(elementTypeLJIILLIIL3)) {
                        c06il2.LIZIZ.Ha1(elementTypeLJIILLIIL3);
                    }
                }
            }
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            if (ReplayRoomFragmentScopeUtil.LIZ(C1707106fa.class).LJII()) {
                LayerDescriptorList layerDescriptorList4 = c06il2.LIZJ;
                if ((layerDescriptorList4 instanceof ArrayList) && layerDescriptorList4 != null) {
                    Iterator<LayerDescriptor<? extends LayerContext>> it4 = layerDescriptorList4.iterator();
                    while (it4.hasNext()) {
                        ElementType elementTypeLJIILLIIL4 = it4.next().LJIILLIIL(c06il2.LIZ);
                        if (c06il2.LJI.contains(elementTypeLJIILLIIL4)) {
                            c06il2.LIZIZ.Ha1(elementTypeLJIILLIIL4);
                        }
                    }
                }
            }
            if ((c1706906fY == null || (num2 = c1706906fY.LIZIZ) == null || num2.intValue() != 0) && (c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(c06il2.LIZ.LIZLLL)) != null) {
                c06ymProvideVSPlayerViewControlService.setVisibilityStatus(true);
            }
            LayerDescriptorList layerDescriptorList5 = new LayerDescriptorList();
            if (c1706906fY != null && (num = c1706906fY.LIZIZ) != null) {
                if (num.intValue() == 1) {
                    LayerDescriptorList layerDescriptorList6 = c06il2.LIZJ;
                    if ((layerDescriptorList6 instanceof ArrayList) && layerDescriptorList6 != null) {
                        Iterator<LayerDescriptor<? extends LayerContext>> it5 = layerDescriptorList6.iterator();
                        while (it5.hasNext()) {
                            LayerDescriptor<? extends LayerContext> next = it5.next();
                            if (c06il2.LJ.contains(next.LJIILLIIL(c06il2.LIZ))) {
                                layerDescriptorList5.add(next);
                            }
                        }
                    }
                } else if (num.intValue() == 2) {
                    LayerDescriptorList layerDescriptorList7 = c06il2.LIZJ;
                    if ((layerDescriptorList7 instanceof ArrayList) && layerDescriptorList7 != null) {
                        Iterator<LayerDescriptor<? extends LayerContext>> it6 = layerDescriptorList7.iterator();
                        while (it6.hasNext()) {
                            LayerDescriptor<? extends LayerContext> next2 = it6.next();
                            if (c06il2.LJFF.contains(next2.LJIILLIIL(c06il2.LIZ))) {
                                layerDescriptorList5.add(next2);
                            }
                        }
                    }
                }
            }
            LayerDescriptorList layerDescriptorList8 = c06il2.LIZJ;
            if ((layerDescriptorList8 instanceof ArrayList) && layerDescriptorList8 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it7 = layerDescriptorList8.iterator();
                while (it7.hasNext()) {
                    LayerDescriptor<? extends LayerContext> next3 = it7.next();
                    if (c06il2.LIZLLL.contains(next3.LJIILLIIL(c06il2.LIZ))) {
                        layerDescriptorList5.add(next3);
                    }
                }
            }
            ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
            if (ReplayRoomFragmentScopeUtil.LIZ(C1707106fa.class).LJII()) {
                LayerDescriptorList layerDescriptorList9 = c06il2.LIZJ;
                if ((layerDescriptorList9 instanceof ArrayList) && layerDescriptorList9 != null) {
                    Iterator<LayerDescriptor<? extends LayerContext>> it8 = layerDescriptorList9.iterator();
                    while (it8.hasNext()) {
                        LayerDescriptor<? extends LayerContext> next4 = it8.next();
                        if (c06il2.LJI.contains(next4.LJIILLIIL(c06il2.LIZ))) {
                            layerDescriptorList5.add(next4);
                        }
                    }
                }
            }
            c06il2.LIZIZ.Mm0(layerDescriptorList5);
        }
    }

    @Override // X.InterfaceC1774706qU
    public void showProfileData(C070G c070g) {
        String idString;
        String idString2;
        boolean z;
        String str;
        ReplayLiveProfileDialogV2 replayLiveProfileDialogV2;
        IBaseUser owner;
        if (c070g != null && this.mIsViewValid) {
            ReplayLiveProfileDialogV2 replayLiveProfileDialogV22 = this.mProfileDialogV2;
            boolean z2 = true;
            if ((replayLiveProfileDialogV22 != null && replayLiveProfileDialogV22.isShowing()) || getActivity() == null || this.mIsPaused) {
                return;
            }
            IBaseUserBase iBaseUserBase = (IBaseUserBase) getDataCenter().get("data_user_in_room");
            String str2 = "";
            if (iBaseUserBase == null || (idString = iBaseUserBase.getIdString()) == null) {
                idString = "";
            }
            Episode episode = this.episode;
            if (episode == null || (owner = episode.getOwner()) == null || (idString2 = owner.getIdString()) == null) {
                idString2 = "";
            }
            DataCenter dataCenter = getDataCenter();
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            HashMap map = new HashMap();
            IBaseUser iBaseUser = c070g.LIZ;
            if (iBaseUser != null) {
                String idString3 = iBaseUser.getIdString();
                if (idString3 != null) {
                    str2 = idString3;
                }
            } else {
                str2 = c070g.LJIIJ;
                str2.toString();
            }
            map.put("to_user_id", str2);
            String str3 = c070g.LIZIZ;
            if (str3 == null) {
                str3 = "others";
            }
            map.put("vs_click_position", str3);
            String str4 = c070g.LJI;
            if (!TextUtils.isEmpty(idString) && TextUtils.equals(idString, idString2)) {
                z = true;
            } else {
                z = false;
            }
            if (TextUtils.isEmpty(str2) || !TextUtils.equals(str2, idString2)) {
                z2 = false;
            }
            if (z) {
                if (z2) {
                    str = "official_account_to_official_account";
                } else {
                    str = "official_account_to_audience";
                }
            } else if (z2) {
                str = "audience_to_official_account";
            } else {
                InterfaceC1706806fX.f4.getClass();
                if (C1707806fh.LIZIZ.contains(str4)) {
                    str = "audience_to_singer";
                } else {
                    str = "audience_to_audience";
                }
            }
            map.put("vs_click_relation_type", str);
            C1721806hx.LIZ(dataCenter).LIZLLL("click_user", map, new Object[0]);
            DataCenter dataCenter2 = getDataCenter();
            IRoom iRoom = DataCenterExtensionsKt.LIZ;
            Intrinsics.checkNotNullParameter(dataCenter2, "<this>");
            Episode episodeLJI = DataCenterExtensionsKt.LJI(dataCenter2);
            if (episodeLJI != null) {
                FragmentActivity activity = getActivity();
                if (activity == null) {
                    return;
                }
                ReplayLiveProfileDialogV2 replayLiveProfileDialogV23 = ReplayLiveProfileDialogV2.getInstance(activity, isScreenPortrait(), episodeLJI, c070g);
                this.mProfileDialogV2 = replayLiveProfileDialogV23;
                if (replayLiveProfileDialogV23 != null) {
                    replayLiveProfileDialogV23.setEnterLiveSource(this.mEnterLiveSource);
                }
                ReplayLiveProfileDialogV2 replayLiveProfileDialogV24 = this.mProfileDialogV2;
                if (replayLiveProfileDialogV24 != null) {
                    replayLiveProfileDialogV24.setDataCenter(getDataCenter());
                }
                FragmentManager fragmentManager = getFragmentManager();
                if (fragmentManager == null || (replayLiveProfileDialogV2 = this.mProfileDialogV2) == null) {
                    return;
                }
                replayLiveProfileDialogV2.show(fragmentManager, "VsLiveProfileDialogV2");
                return;
            }
            throw new IllegalStateException("got vs compat room failed");
        }
    }

    public <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(consumer);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C284470Ayg.LJI("onViewCreated");
        this.mIsViewValid = true;
        Boolean bool = (Boolean) getDataCenter().get("data_is_anchor", (String) Boolean.FALSE);
        if (C1503405np.LIZIZ && C1503405np.LIZJ && !bool.booleanValue()) {
            view.setFitsSystemWindows(false);
        } else {
            view.setFitsSystemWindows(true);
        }
        initViews(view);
    }

    public final void prepareWidget(View view, Bundle bundle) {
        InterfaceC1669606Yx interfaceC1669606YxLJ;
        C06YM c06ymProvideVSPlayerViewControlService;
        C1705606fL c1705606fL = this.mWidgetManager;
        if (c1705606fL != null && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(c1705606fL.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.LJII(c1705606fL);
        }
        controllerCall(new ALambdaS887S0100000_3(this, 295));
        prepareChildWidgets(view, bundle);
    }

    @Override // X.InterfaceC1774706qU
    public void setData(DataCenter dataCenter, AnonymousClass0718 videoEngine) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(videoEngine, "videoEngine");
        setDataCenter(dataCenter);
        this.videoEngine = videoEngine;
        applyData();
        this.episode = (Episode) dataCenter.get("data_vs_episode_data", (String) new Episode());
    }

    private final void prepareWidgetManager(View view, Bundle bundle) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1705606fL c1705606fL;
        int i = C1705606fL.k;
        Intrinsics.checkNotNullParameter(this, "fragment");
        C1705606fL c1705606fL2 = new C1705606fL();
        c1705606fL2.config(null, this, view, getContext(), WidgetFrameworkOptHelper.LIZLLL());
        this.mWidgetManager = c1705606fL2;
        c1705606fL2.c = C187O.LIZJ();
        C1705606fL c1705606fL3 = this.mWidgetManager;
        if (c1705606fL3 != null) {
            c1705606fL3.setDataCenter(getDataCenter());
        }
        if ((getContext() instanceof AppCompatActivity) && (c1705606fL = this.mWidgetManager) != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            c1705606fL.mViewPool = ViewPools.obtainViewPool((AppCompatActivity) context);
        }
        C1706406fT.LIZ().LIZLLL(this.mWidgetManager);
        prepareGlobalData();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.P.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[44])) != null) {
            interfaceC1162304Zu.setValue(this.mWidgetManager);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        C1706206fR c1706206fR;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1707206fb.class);
        abstractC1711206gFLIZ.getClass();
        if (abstractC1711206gFLIZ.LJIILIIL(2) && abstractC1711206gFLIZ.LJIILIIL(1) && abstractC1711206gFLIZ.LJIILIIL(8) && !abstractC1711206gFLIZ.LJIILIIL(4)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3eb6, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qj__res_0x7f0a6df7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            c1706206fR = new C1706206fR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        } else {
            FrameLayout frameLayout = new FrameLayout(inflater.getContext());
            c1706206fR = new C1706206fR(frameLayout, frameLayout);
        }
        this.mLayerMasterView = c1706206fR.LIZIZ;
        return c1706206fR.LIZ;
    }

    public IRoomState buildRoomState(Bundle extra, Episode episode, Map<String, String> eventParams, Map<String, String> enterRoomParams) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
        return C1706506fU.LIZ().LJJIJLIJ(isScreenPortrait(), extra, episode, eventParams, enterRoomParams, new ALambdaS834S0100000_3(this, 137));
    }
}
