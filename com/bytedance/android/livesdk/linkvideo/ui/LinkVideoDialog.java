package com.bytedance.android.livesdk.linkvideo.ui;

import X.C04YF;
import X.C07F3;
import X.C0XF0;
import X.C0XNL;
import X.C13362054r;
import X.C1423605ax;
import X.C1621630sBy;
import X.C182I;
import X.C182L;
import X.C182M;
import X.C182P;
import X.C182Q;
import X.C182R;
import X.C182S;
import X.C182T;
import X.C21240417xX;
import X.C21240517xY;
import X.C21254017zj;
import X.C287760B9n;
import X.C409370Fue;
import X.C849740XEz;
import X.C921340ZyT;
import X.InterfaceC13360054p;
import X.InterfaceC1702306eo;
import Y.AObjectS180S0100000_43;
import Y.ASListenerS14S0200000_42;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.linkvideo.DialogLifecycleOwner;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoManager;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog;
import com.bytedance.android.livesdk.linkvideo.ui.LinkVideoDialog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.avframework.engine.AudioDeviceModule;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class LinkVideoDialog extends LiveDialogFragment implements InterfaceC13360054p, View.OnClickListener {
    public static final C921340ZyT Companion = new Object() { // from class: X.0ZyT
    };
    public static String EMPTY_IMAGE_URL;
    public C849740XEz adapter;
    public AudioDeviceModule.AudioRenderSink audioRenderSink;
    public Button btnAgain;
    public Button btnCancel;
    public Button btnLink;
    public int channels;
    public View clContainer;
    public View clTip;
    public View clTop;
    public int currentState;
    public int dialogHeight;
    public View flLoading;
    public FragmentManager fm;
    public final WeakHandler handler;
    public boolean isAnchor;
    public boolean isChooseAgain;
    public boolean isFirstPlay;
    public boolean isFirstPlayLogSuccess;
    public boolean isListFetched;
    public boolean isShowTip;
    public ImageView ivBack;
    public HSImageView ivEmpty;
    public ImageView ivQuestion;
    public int lastVisiblePosition;
    public FrameLayout liveContainer;
    public View llEmpty;
    public View llReload;
    public C21254017zj loadMoreScrollListener;
    public LiveDoubleColorBallAnimationView loadingAnimView;
    public VideoTab pendingExposedTab;
    public long playingId;
    public Map<Integer, Long> position2Id;
    public long previewId;
    public long previewSelectId;
    public RecyclerView recyclerView;
    public Button reloadButton;
    public Room room;
    public View rootView;
    public int samples;
    public final MutableLiveData<C409370Fue> selectedAwemeVideo;
    public View textureView;
    public TextView tvLinkSuccessTag;
    public TextView tvTitle;
    public C182I viewModel;
    public int state = 1;
    public String extra = "";
    public final Lazy lifecycleOwner$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(403));
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public boolean isFirstFromPreview = true;

    private final long getPlayerWrapperPointer() {
        return 0L;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final View getClContainer() {
        return this.clContainer;
    }

    public final int getDialogHeight() {
        return this.dialogHeight;
    }

    public final int getLastVisiblePosition() {
        return this.lastVisiblePosition;
    }

    public final Map<Integer, Long> getPosition2Id() {
        return this.position2Id;
    }

    public final long getPreviewSelectId() {
        return this.previewSelectId;
    }

    public final MutableLiveData<C409370Fue> getSelectedAwemeVideo() {
        return this.selectedAwemeVideo;
    }

    public final boolean isShowTip() {
        return this.isShowTip;
    }

    public final void handleSelectedIdChanged() {
        C849740XEz c849740XEz = this.adapter;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
    }

    private final DialogLifecycleOwner getLifecycleOwner() {
        return (DialogLifecycleOwner) this.lifecycleOwner$delegate.getValue();
    }

    private final void hideEmpty() {
        View view = this.llEmpty;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void hideRetry() {
        View view = this.llReload;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void showLoading() {
        View view = this.flLoading;
        if (view != null) {
            view.setVisibility(0);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.loadingAnimView;
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.startAnimate();
        }
    }

    private final void showRetry() {
        View view = this.llReload;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC13360054p
    public C409370Fue providerSelectedVideo() {
        MutableLiveData<C409370Fue> mutableLiveData = this.selectedAwemeVideo;
        if (mutableLiveData != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    private final void setGravityBottom() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
            }
            if (window != null) {
                window.setAttributes(attributes);
            }
        }
    }

    public final void handleLoadMore() {
        addLoadingMoreFooter();
        C182I c182i = this.viewModel;
        if (c182i != null) {
            c182i.Yk1(new C182T(false, false));
        }
    }

    public final void hideLoading() {
        View view = this.flLoading;
        if (view != null) {
            view.setVisibility(8);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.loadingAnimView;
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.stopAnimate();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, C1621630sBy.LIZJ(484.0f));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ZyT] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_video_comment_empty_list_image.png");
        EMPTY_IMAGE_URL = StringBuilderCache.release(sb);
    }

    private final void addLoadingMoreFooter() {
        C849740XEz c849740XEz = this.adapter;
        List<?> list = null;
        if (c849740XEz != null) {
            list = c849740XEz.a;
        }
        if (TypeIntrinsics.isMutableList(list) && list != null) {
            int size = list.size();
            list.add(new C21240517xY(1));
            C849740XEz c849740XEz2 = this.adapter;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyItemInserted(size);
            }
        }
    }

    private final void releasePlay() {
        View view;
        FragmentManager childFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager2;
        FragmentTransaction fragmentTransactionBeginTransaction;
        View view2 = this.textureView;
        if (view2 != null && view2.getVisibility() == 0 && (view = this.textureView) != null && view.getParent() != null && (childFragmentManager = getChildFragmentManager()) != null && (fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("LinkVideoDialogPreview")) != null && (childFragmentManager2 = getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager2.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private final void showEmpty() {
        ILinkVideoTeaLog linkVideoTea;
        View view = this.llEmpty;
        if (view != null) {
            view.setVisibility(0);
        }
        ImageLoader.LJIIJ(this.ivEmpty, EMPTY_IMAGE_URL);
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (linkVideoTea = iRoomModuleService.getLinkVideoTea()) != null) {
            linkVideoTea.showLinkVideoEmpty(this.isChooseAgain, C1423605ax.LIZ());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        CompositeDisposable compositeDisposable;
        super.onDestroyView();
        C07F3.LIZLLL().LJFF();
        C182I c182i = this.viewModel;
        if (c182i != null && (compositeDisposable = c182i.b) != null) {
            compositeDisposable.clear();
        }
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        ((LifecycleRegistry) getLifecycleOwner().a.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        CompositeDisposable compositeDisposable2 = this.compositeDisposable;
        if (compositeDisposable2 != null) {
            compositeDisposable2.clear();
        }
        releasePlay();
        logVisibleVideoIds();
    }

    public LinkVideoDialog() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.182V
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "LinkVideoDialog_<init>_handler");
        this.handler = weakHandler;
        this.selectedAwemeVideo = new MutableLiveData<>();
        this.position2Id = new LinkedHashMap();
        this.isFirstPlayLogSuccess = true;
        this.isFirstPlay = true;
    }

    private final void logVisibleVideoIds() {
        ILinkVideoTeaLog linkVideoTea;
        String string;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null) {
            linkVideoTea = iRoomModuleService.getLinkVideoTea();
        } else {
            linkVideoTea = null;
        }
        int i = this.lastVisiblePosition;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                Long l = this.position2Id.get(Integer.valueOf(i2));
                if (l != null && l.longValue() > 0 && linkVideoTea != null) {
                    boolean z = this.isChooseAgain;
                    String strLIZ = C1423605ax.LIZ();
                    Long l2 = this.position2Id.get(Integer.valueOf(i2));
                    if (l2 != null) {
                        string = l2.toString();
                    } else {
                        string = null;
                    }
                    linkVideoTea.showLinkVideo(z, strLIZ, string);
                }
                if (i2 != i) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    private final void initData() {
        boolean zBooleanValue;
        FragmentActivity fragmentActivity;
        MutableLiveData<C182L> mutableLiveData;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (interfaceC1702306eoIsAnchor = middlewareRoomContextLIZ.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.isAnchor = zBooleanValue;
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C182I c182i = (C182I) ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory() { // from class: X.0jpJ
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new C182I();
                }
            }).get(C182I.class);
            if (c182i != null) {
                c182i.a = new MutableLiveData<>();
                c182i.b = new CompositeDisposable();
                c182i.c = null;
                c182i.d = Boolean.FALSE;
                c182i.e = new ArrayList();
            } else {
                c182i = null;
            }
            this.viewModel = c182i;
            if (c182i != null && (mutableLiveData = c182i.a) != null) {
                mutableLiveData.observe(getLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 32));
            }
            MutableLiveData<C409370Fue> mutableLiveData2 = this.selectedAwemeVideo;
            if (mutableLiveData2 != null) {
                mutableLiveData2.setValue(null);
                mutableLiveData2.observe(getLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 33));
            }
        }
    }

    public final void setClContainer(View view) {
        this.clContainer = view;
    }

    public final void setDialogHeight(int i) {
        this.dialogHeight = i;
    }

    public final void setLastVisiblePosition(int i) {
        this.lastVisiblePosition = i;
    }

    public final void setPreviewSelectId(long j) {
        this.previewSelectId = j;
    }

    public final void setShowTip(boolean z) {
        this.isShowTip = z;
    }

    public final void setPosition2Id(Map<Integer, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.position2Id = map;
    }

    private final void updateTip(boolean z) {
        WeakHandler weakHandler;
        int i;
        View view = this.clTip;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (z && (weakHandler = this.handler) != null) {
            weakHandler.postDelayed(new Runnable() { // from class: X.182O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = this.a.clTip;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            }, 5000L);
        }
    }

    @Override // X.InterfaceC13360054p
    public void clickCover(long j) {
        if (j <= 0) {
            ToastUtil.centerToast(R.string.__res_0x7f1190cd);
            return;
        }
        this.previewSelectId = j;
        updatePage(2);
        startQueryAwemeVideoInfo(j);
    }

    private final void fetchVideoListFailure(Throwable th) {
        List<?> list;
        removeLoadingMoreFooter(true);
        C849740XEz c849740XEz = this.adapter;
        if (c849740XEz != null && (list = c849740XEz.a) != null && !list.isEmpty()) {
            ExceptionUtils.handleException(getContext(), th);
        } else {
            hideLoading();
            showRetry();
        }
    }

    private final void removeLoadingMoreFooter(boolean z) {
        C849740XEz c849740XEz;
        C21254017zj c21254017zj = this.loadMoreScrollListener;
        if (c21254017zj != null) {
            c21254017zj.d = 0;
        }
        C849740XEz c849740XEz2 = this.adapter;
        List<?> list = null;
        if (c849740XEz2 != null) {
            list = c849740XEz2.a;
        }
        if (TypeIntrinsics.isMutableList(list) && list != null && list.size() > 0) {
            int size = list.size() - 1;
            if (list.get(size) instanceof C21240517xY) {
                list.remove(size);
                if (z && (c849740XEz = this.adapter) != null) {
                    c849740XEz.notifyItemRemoved(size);
                }
            }
        }
    }

    private final void startQueryAwemeVideoInfo(long j) {
        if (j <= 0) {
            ToastUtil.centerToast(R.string.__res_0x7f1190cd);
            return;
        }
        this.playingId = j;
        showLoading();
        Disposable disposableQueryAweme = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).queryAweme(j, new IMiddlewareHostBusiness.AwemeQueryCallBack() { // from class: X.15Ch
            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onBatchSuccess(HashMap<Long, Object> map) {
            }

            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onSuccess(Object obj, long j2) {
                if (obj != null) {
                    this.LIZ.loadLiveAwemeVideoPlayerWidget(obj);
                    this.LIZ.hideLoading();
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11b218);
                    this.LIZ.hideLoading();
                    this.LIZ.updatePage(1);
                }
            }

            @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeQueryCallBack
            public final void onFailure(String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    ToastUtil.centerToast(str2);
                } else if (!TextUtils.isEmpty(str3)) {
                    ToastUtil.centerToast(str3);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f1190cd);
                }
                this.LIZ.hideLoading();
                this.LIZ.updatePage(1);
            }
        });
        if (disposableQueryAweme != null) {
            RxUtilKt.LIZIZ(disposableQueryAweme, this.compositeDisposable);
        }
    }

    public final TextureView findTextureView(ViewGroup viewGroup) {
        TextureView textureViewFindTextureView;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (textureViewFindTextureView = findTextureView((ViewGroup) childAt)) != null) {
                return textureViewFindTextureView;
            }
        }
        return null;
    }

    public final C409370Fue getVideoFromId(long j) {
        List<?> list;
        C409370Fue c409370Fue;
        Long lLIZIZ;
        C849740XEz c849740XEz = this.adapter;
        if (c849740XEz != null && (list = c849740XEz.a) != null) {
            for (Object obj : list) {
                if ((obj instanceof C409370Fue) && (lLIZIZ = (c409370Fue = (C409370Fue) obj).LIZIZ()) != null && lLIZIZ.longValue() == j) {
                    return c409370Fue;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setStyle(1, R.style.__res_0x7f120b79);
        ((LifecycleRegistry) getLifecycleOwner().a.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_START);
        initData();
    }

    public final void handleViewEvent(C182L c182l) {
        if (c182l instanceof C182P) {
            hideEmpty();
            hideLoading();
            hideRetry();
            renderFetchVideoList(((C182P) c182l).LIZ);
            this.isListFetched = true;
            return;
        }
        if (c182l instanceof C182M) {
            fetchVideoListFailure(((C182M) c182l).LIZ);
            updateTip(false);
            return;
        }
        if (c182l instanceof C182Q) {
            hideLoading();
            hideRetry();
            showEmpty();
            updateTip(false);
            return;
        }
        if (c182l instanceof C182R) {
            hideEmpty();
            hideRetry();
            showLoading();
            updateTip(false);
            return;
        }
        if (!(c182l instanceof C182S)) {
            return;
        }
        hideLoading();
        hideEmpty();
        showRetry();
        updateTip(false);
    }

    public final void loadLiveAwemeVideoPlayerWidget(Object obj) {
        int iLJIIIZ;
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        if (PadConfigUtils.LIZJ()) {
            iLJIIIZ = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070de9);
        } else {
            iLJIIIZ = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070de8) - (C1621630sBy.LIZJ(484.0f) - this.dialogHeight);
        }
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentV2 livePureVideoPlayFragmentV2 = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).getLivePureVideoPlayFragmentV2(obj, iLJIIIZ, getContext(), getPlayerWrapperPointer());
        if (livePureVideoPlayFragmentV2 != null) {
            livePureVideoPlayFragmentV2.setPlayOnResume(false);
            livePureVideoPlayFragmentV2.setCallback(new IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback() { // from class: X.182J
                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onDismiss() {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPausePlay(String str, long j, String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPlayCompletedFirstTime(String str) {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPlayFailed(String str, String str2) {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onResumePlay(String str, String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onShow() {
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onRenderFirstFrame(String str) {
                    View view;
                    LinkVideoDialog linkVideoDialog = this.LIZ;
                    linkVideoDialog.textureView = linkVideoDialog.findTextureView(linkVideoDialog.liveContainer);
                    LinkVideoDialog linkVideoDialog2 = this.LIZ;
                    if (linkVideoDialog2.currentState == 3) {
                        View view2 = linkVideoDialog2.textureView;
                        Object parent = null;
                        if (view2 != null) {
                            parent = view2.getParent();
                        }
                        if ((parent instanceof View) && (view = (View) parent) != null) {
                            view.performClick();
                        }
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback
                public final void onPlaying(String str) {
                    ILinkVideoTeaLog linkVideoTea;
                    String str2;
                    LinkVideoDialog linkVideoDialog = this.LIZ;
                    if (linkVideoDialog.currentState == 3 && linkVideoDialog.isFirstPlayLogSuccess) {
                        linkVideoDialog.isFirstPlayLogSuccess = false;
                        return;
                    }
                    if (linkVideoDialog.isFirstPlay) {
                        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                        if (iRoomModuleService != null && (linkVideoTea = iRoomModuleService.getLinkVideoTea()) != null) {
                            if (this.LIZ.currentState == 2) {
                                str2 = "related_video";
                            } else {
                                str2 = "related_video_done";
                            }
                            linkVideoTea.playLinkVideo(str2, C1423605ax.LIZ(), String.valueOf(this.LIZ.playingId));
                        }
                        this.LIZ.isFirstPlay = false;
                    }
                }
            });
            Fragment fragmentAsFragment = livePureVideoPlayFragmentV2.asFragment();
            if (fragmentAsFragment != null && (childFragmentManager = getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(R.id.o91, fragmentAsFragment, "LinkVideoDialogPreview");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderFetchVideoList(X.C407580Frl r8) {
        /*
            r7 = this;
            r2 = 1
            if (r8 == 0) goto L98
            java.lang.Boolean r0 = r8.LIZ()
            if (r0 == 0) goto L98
            boolean r6 = r0.booleanValue()
        Ld:
            r1 = 0
            r7.removeLoadingMoreFooter(r1)
            X.0XEz r0 = r7.adapter
            r4 = 0
            if (r0 == 0) goto L96
            java.util.List<?> r3 = r0.a
        L18:
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableList(r3)
            if (r0 != 0) goto L1f
            r3 = r4
        L1f:
            r5 = 2
            if (r8 == 0) goto L52
            java.util.List r4 = r8.LIZJ()
            if (r4 == 0) goto L52
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L52
            if (r3 == 0) goto L35
            r3.addAll(r4)
        L35:
            if (r6 != 0) goto L47
            X.17zj r0 = r7.loadMoreScrollListener
            if (r0 == 0) goto L3d
            r0.d = r5
        L3d:
            if (r3 == 0) goto L47
            X.17xY r0 = new X.17xY
            r0.<init>(r5)
            r3.add(r0)
        L47:
            X.0XEz r0 = r7.adapter
            if (r0 == 0) goto L52
            r0.notifyDataSetChanged()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L73
        L52:
            if (r6 != 0) goto L92
            if (r3 == 0) goto L8e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L8e
            X.17zj r0 = r7.loadMoreScrollListener
            if (r0 == 0) goto L62
            r0.d = r5
        L62:
            if (r3 == 0) goto L6c
            X.17xY r0 = new X.17xY
            r0.<init>(r5)
            r3.add(r0)
        L6c:
            X.0XEz r0 = r7.adapter
            if (r0 == 0) goto L73
            r0.notifyDataSetChanged()
        L73:
            if (r3 == 0) goto L8d
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L8d
            boolean r0 = r7.isShowTip
            if (r0 != 0) goto L8d
            if (r3 == 0) goto L88
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L88
            r1 = 1
        L88:
            r7.updateTip(r1)
            r7.isShowTip = r2
        L8d:
            return
        L8e:
            r7.showEmpty()
            goto L73
        L92:
            r7.removeLoadingMoreFooter(r2)
            goto L73
        L96:
            r3 = r4
            goto L18
        L98:
            r6 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.linkvideo.ui.LinkVideoDialog.renderFetchVideoList(X.0Frl):void");
    }

    public void com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog__onClick$___twin___(View view) {
        ILinkVideoTeaLog linkVideoTea;
        ILinkVideoManager linkVideoManager;
        ILinkVideoTeaLog linkVideoTea2;
        ILinkVideoManager linkVideoManager2;
        Long lLIZIZ;
        long jLongValue;
        ILinkVideoTeaLog linkVideoTea3;
        String str;
        ILinkVideoManager linkVideoManager3;
        ILinkVideoTeaLog linkVideoTea4;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.cm2) {
            C182I c182i = this.viewModel;
            if (c182i != null) {
                c182i.Yk1(new C182T(true, true));
                return;
            }
            return;
        }
        int i = 0;
        if (id == R.id.iv_back) {
            int i2 = this.currentState;
            if (i2 == 1) {
                dismiss();
                return;
            }
            if (i2 != 2) {
                return;
            }
            updatePage(1);
            releasePlay();
            Button button = this.btnLink;
            if (button == null) {
                return;
            }
            if (providerSelectedVideo() == null) {
                i = 8;
            }
            button.setVisibility(i);
            return;
        }
        if (id == R.id.neo) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                C287760B9n c287760B9n = C287760B9n.LIZ;
                String str2 = this.extra;
                if (str2 == null) {
                    str2 = "";
                }
                c287760B9n.goIntroduceDialog(supportFragmentManager, str2, false);
            }
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService == null || (linkVideoTea4 = iRoomModuleService.getLinkVideoTea()) == null) {
                return;
            }
            linkVideoTea4.clickIntroductionIcon(C1423605ax.LIZ());
            return;
        }
        if (id == R.id.cj1) {
            if (this.currentState == 2) {
                jLongValue = this.previewSelectId;
            } else {
                C409370Fue c409370FueProviderSelectedVideo = providerSelectedVideo();
                if (c409370FueProviderSelectedVideo != null && (lLIZIZ = c409370FueProviderSelectedVideo.LIZIZ()) != null) {
                    jLongValue = lLIZIZ.longValue();
                }
                ToastUtil.centerToast(R.string.__res_0x7f1190cd);
                return;
            }
            if (jLongValue > 0) {
                this.previewSelectId = jLongValue;
                IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService2 != null && (linkVideoManager3 = iRoomModuleService2.getLinkVideoManager()) != null) {
                    linkVideoManager3.linkVideo(jLongValue);
                }
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119fbd));
                IRoomModuleService iRoomModuleService3 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService3 != null && (linkVideoTea3 = iRoomModuleService3.getLinkVideoTea()) != null) {
                    if (this.currentState == 1) {
                        str = "related_video";
                    } else {
                        str = "video_play";
                    }
                    linkVideoTea3.clickLinkVideoBtn(str, C1423605ax.LIZ(), String.valueOf(jLongValue));
                }
                if (this.currentState == 2) {
                    releasePlay();
                }
                updatePage(3);
                startQueryAwemeVideoInfo(jLongValue);
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f1190cd);
            return;
        }
        if (id == R.id.btn_cancel) {
            IRoomModuleService iRoomModuleService4 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService4 != null && (linkVideoManager2 = iRoomModuleService4.getLinkVideoManager()) != null) {
                linkVideoManager2.clearLinkedVideoId();
            }
            dismiss();
            ToastUtil.centerToast(R.string.__res_0x7f119228);
            IRoomModuleService iRoomModuleService5 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService5 == null || (linkVideoTea2 = iRoomModuleService5.getLinkVideoTea()) == null) {
                return;
            }
            linkVideoTea2.clickCancelLinkVideoBtn(C1423605ax.LIZ());
            return;
        }
        if (id != R.id.ceh) {
            return;
        }
        this.isChooseAgain = true;
        IRoomModuleService iRoomModuleService6 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService6 != null && (linkVideoManager = iRoomModuleService6.getLinkVideoManager()) != null) {
            linkVideoManager.clearLinkedVideoId();
        }
        releasePlay();
        updatePage(1);
        if (this.state == 1 || !this.isFirstFromPreview) {
            C409370Fue videoFromId = getVideoFromId(this.previewSelectId);
            if (videoFromId == null) {
                videoFromId = new C409370Fue(null, null, null, null, null, false);
                videoFromId.LIZLLL(Long.valueOf(this.previewSelectId));
            }
            selectedCurrent(videoFromId, false);
        }
        IRoomModuleService iRoomModuleService7 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService7 == null || (linkVideoTea = iRoomModuleService7.getLinkVideoTea()) == null) {
            return;
        }
        linkVideoTea.clickAgainLinkVideoBtn(C1423605ax.LIZ());
    }

    public final void initViews(View view) {
        C182I c182i;
        if (view == null) {
            return;
        }
        this.flLoading = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i1d);
        this.llReload = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pp_);
        Button button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cm2);
        ImageView imageView = null;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        } else {
            button = null;
        }
        this.reloadButton = button;
        this.llEmpty = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.phm);
        this.ivEmpty = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4gx_res_0x7f0ac5c0);
        this.loadingAnimView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axi);
        this.clTip = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds5);
        Button button2 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj1);
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, this);
        } else {
            button2 = null;
        }
        this.btnLink = button2;
        Button button3 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btn_cancel);
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, this);
        } else {
            button3 = null;
        }
        this.btnCancel = button3;
        Button button4 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ceh);
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, this);
        } else {
            button4 = null;
        }
        this.btnAgain = button4;
        this.clTop = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds__res_0x7f0a1cdc);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cp8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.182N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setDialogHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
                }
            });
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.clContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.liveContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o91);
        this.tvLinkSuccessTag = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2la_res_0x7f0ab9d5);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086a08);
        if (drawableLJIIJJI != null) {
            drawableLJIIJJI.setBounds(C1621630sBy.LIZJ(4.0f), 0, C1621630sBy.LIZJ(12.0f) + C1621630sBy.LIZJ(4.0f), C1621630sBy.LIZJ(12.0f));
            TextView textView = this.tvLinkSuccessTag;
            if (textView != null) {
                textView.setCompoundDrawables(drawableLJIIJJI, null, null, null);
            }
        }
        C849740XEz c849740XEz = new C849740XEz();
        this.adapter = c849740XEz;
        c849740XEz.a = new ArrayList();
        C849740XEz c849740XEz2 = this.adapter;
        if (c849740XEz2 != null) {
            c849740XEz2.LLLLJI(C409370Fue.class, new C13362054r(this));
        }
        C849740XEz c849740XEz3 = this.adapter;
        if (c849740XEz3 != null) {
            c849740XEz3.LLLLJI(C21240517xY.class, new C0XF0<C21240517xY, C21240417xX>() { // from class: X.17xW
                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder viewHolder) {
                    LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
                    C21240417xX holder = (C21240417xX) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder.c == 1 && (liveDoubleColorBallAnimationView = holder.a) != null) {
                        liveDoubleColorBallAnimationView.startAnimate();
                    }
                }

                @Override // X.C0XF0
                public final void LJFF(RecyclerView.ViewHolder viewHolder) {
                    LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
                    C21240417xX holder = (C21240417xX) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder.c == 1 && (liveDoubleColorBallAnimationView = holder.a) != null) {
                        liveDoubleColorBallAnimationView.stopAnimate();
                    }
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e60, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C21240417xX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C21240517xY c21240517xY) {
                    C21240417xX holder = (C21240417xX) viewHolder;
                    C21240517xY item = c21240517xY;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    int i = item.LIZ;
                    holder.c = i;
                    if (i == 1) {
                        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = holder.a;
                        if (liveDoubleColorBallAnimationView != null) {
                            liveDoubleColorBallAnimationView.setVisibility(0);
                        }
                        TextView textView2 = holder.b;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = holder.a;
                    if (liveDoubleColorBallAnimationView2 != null) {
                        liveDoubleColorBallAnimationView2.setVisibility(8);
                    }
                    TextView textView3 = holder.b;
                    if (textView3 == null) {
                        return;
                    }
                    textView3.setVisibility(0);
                }
            });
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.182H
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                List arrayList;
                C849740XEz c849740XEz4 = this.LIZ.adapter;
                if (c849740XEz4 == null || (arrayList = c849740XEz4.a) == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.size() > 0 && i < arrayList.size() && (arrayList.get(i) instanceof C21240517xY)) {
                    return 3;
                }
                return 1;
            }
        });
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RE
                /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void getItemOffsets(android.graphics.Rect r4, android.view.View r5, androidx.recyclerview.widget.RecyclerView r6, androidx.recyclerview.widget.RecyclerView.State r7) {
                    /*
                        r3 = this;
                        java.lang.String r0 = "outRect"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        java.lang.String r0 = "parent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "state"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        int r2 = r6.getChildAdapterPosition(r5)
                        r1 = 0
                        if (r2 < 0) goto L37
                        float r0 = X.C13362054r.d
                        int r0 = X.C13362054r.e
                        if (r2 >= r0) goto L37
                        r4.top = r1
                    L23:
                        float r0 = X.C13362054r.d
                        int r0 = X.C13362054r.e
                        int r2 = r2 % r0
                        if (r2 != 0) goto L31
                        r4.left = r1
                    L2c:
                        r4.right = r1
                        r4.bottom = r1
                        return
                    L31:
                        float r0 = X.C13362054r.d
                        int r0 = (int) r0
                        r4.left = r0
                        goto L2c
                    L37:
                        float r0 = X.C13362054r.d
                        float r0 = X.C13362054r.d
                        int r0 = (int) r0
                        r4.top = r0
                        goto L23
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C05RE.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                }
            });
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.adapter);
        }
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS14S0200000_42(this, gridLayoutManager, 2));
        }
        C849740XEz c849740XEz4 = this.adapter;
        if (c849740XEz4 != null) {
            c849740XEz4.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.182K
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    List<?> list;
                    C409370Fue c409370Fue;
                    long jLongValue;
                    super.onChanged();
                    C849740XEz c849740XEz5 = this.LIZ.adapter;
                    if (c849740XEz5 != null && (list = c849740XEz5.a) != null) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            Object obj = list.get(i);
                            if ((obj instanceof C409370Fue) && (c409370Fue = (C409370Fue) obj) != null) {
                                Map<Integer, Long> position2Id = this.LIZ.getPosition2Id();
                                Integer numValueOf = Integer.valueOf(i);
                                Long lLIZIZ = c409370Fue.LIZIZ();
                                if (lLIZIZ != null) {
                                    jLongValue = lLIZIZ.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                position2Id.put(numValueOf, Long.valueOf(jLongValue));
                            }
                        }
                        LinkVideoDialog linkVideoDialog = this.LIZ;
                        if (linkVideoDialog.state != 1 && linkVideoDialog.isFirstFromPreview) {
                            linkVideoDialog.isFirstFromPreview = false;
                            C409370Fue videoFromId = linkVideoDialog.getVideoFromId(linkVideoDialog.getPreviewSelectId());
                            if (videoFromId == null) {
                                return;
                            }
                            this.LIZ.selectedCurrent(videoFromId, false);
                        }
                    }
                }
            });
        }
        C21254017zj c21254017zj = new C21254017zj(gridLayoutManager, new ALambdaS874S0100000_43(this, 93));
        this.loadMoreScrollListener = c21254017zj;
        RecyclerView recyclerView5 = this.recyclerView;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(c21254017zj);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        } else {
            imageView2 = null;
        }
        this.ivBack = imageView2;
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.neo);
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
            imageView = imageView3;
        }
        this.ivQuestion = imageView;
        if (this.state == 1 && (c182i = this.viewModel) != null) {
            c182i.Yk1(new C182T(true, true));
        }
    }

    public final void updatePage(int i) {
        ILinkVideoTeaLog linkVideoTea;
        C182I c182i;
        ILinkVideoTeaLog linkVideoTea2;
        ILinkVideoTeaLog linkVideoTea3;
        this.currentState = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ImageView imageView = this.ivBack;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    RecyclerView recyclerView = this.recyclerView;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(8);
                    }
                    ImageView imageView2 = this.ivQuestion;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    TextView textView = this.tvTitle;
                    if (textView != null) {
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a45c));
                    }
                    Button button = this.btnLink;
                    if (button != null) {
                        button.setVisibility(8);
                    }
                    Button button2 = this.btnCancel;
                    if (button2 != null) {
                        button2.setVisibility(0);
                    }
                    Button button3 = this.btnAgain;
                    if (button3 != null) {
                        button3.setVisibility(0);
                    }
                    FrameLayout frameLayout = this.liveContainer;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    TextView textView2 = this.tvLinkSuccessTag;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    this.isFirstPlayLogSuccess = true;
                    this.isFirstPlay = true;
                    updateTip(false);
                    IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                    if (iRoomModuleService != null && (linkVideoTea3 = iRoomModuleService.getLinkVideoTea()) != null) {
                        linkVideoTea3.showIntroductionIcon(C1423605ax.LIZ());
                        return;
                    }
                    return;
                }
                return;
            }
            ImageView imageView3 = this.ivBack;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
            ImageView imageView4 = this.ivQuestion;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            TextView textView3 = this.tvTitle;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ab54));
            }
            Button button4 = this.btnLink;
            if (button4 != null) {
                button4.setVisibility(0);
            }
            Button button5 = this.btnCancel;
            if (button5 != null) {
                button5.setVisibility(8);
            }
            Button button6 = this.btnAgain;
            if (button6 != null) {
                button6.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.liveContainer;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            TextView textView4 = this.tvLinkSuccessTag;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            this.isFirstPlay = true;
            updateTip(false);
            IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService2 == null || (linkVideoTea2 = iRoomModuleService2.getLinkVideoTea()) == null) {
                return;
            }
            linkVideoTea2.showLinkVideoBtn("video_play", C1423605ax.LIZ());
            return;
        }
        ImageView imageView5 = this.ivBack;
        if (imageView5 != null) {
            imageView5.setVisibility(0);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setVisibility(0);
        }
        ImageView imageView6 = this.ivQuestion;
        if (imageView6 != null) {
            imageView6.setVisibility(0);
        }
        TextView textView5 = this.tvTitle;
        if (textView5 != null) {
            textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119379));
        }
        Button button7 = this.btnLink;
        if (button7 != null) {
            button7.setVisibility(8);
        }
        Button button8 = this.btnCancel;
        if (button8 != null) {
            button8.setVisibility(8);
        }
        Button button9 = this.btnAgain;
        if (button9 != null) {
            button9.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.liveContainer;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(8);
        }
        TextView textView6 = this.tvLinkSuccessTag;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        if (this.state != 1 && this.isFirstFromPreview && (c182i = this.viewModel) != null) {
            c182i.Yk1(new C182T(true, true));
        }
        IRoomModuleService iRoomModuleService3 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService3 == null || (linkVideoTea = iRoomModuleService3.getLinkVideoTea()) == null) {
            return;
        }
        linkVideoTea.showIntroductionIcon(C1423605ax.LIZ());
    }

    public static void com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LinkVideoDialog linkVideoDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkVideoDialog, view);
        } else {
            OperateMonitor.onClick(view, linkVideoDialog.getClass().getName());
            com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkVideoDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LinkVideoDialog linkVideoDialog, View view) {
        String simpleName;
        linkVideoDialog.com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(linkVideoDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.lin18.ui.LinkVideoDialog", "com_bytedance_android_livesdk_linkvideo_ui_LinkVideoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void updateGray(boolean z, long j) {
        List<?> list;
        List<?> list2;
        boolean z2;
        if (z) {
            C849740XEz c849740XEz = this.adapter;
            if (c849740XEz != null && (list2 = c849740XEz.a) != null) {
                for (Object obj : list2) {
                    if (obj instanceof C409370Fue) {
                        C409370Fue c409370Fue = (C409370Fue) obj;
                        Long lLIZIZ = c409370Fue.LIZIZ();
                        if (lLIZIZ != null && lLIZIZ.longValue() == j) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        c409370Fue.LJFF = z2;
                    }
                }
                return;
            }
            return;
        }
        C849740XEz c849740XEz2 = this.adapter;
        if (c849740XEz2 != null && (list = c849740XEz2.a) != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof C409370Fue) {
                    ((C409370Fue) obj2).LJFF = false;
                }
            }
        }
    }

    @Override // X.InterfaceC13360054p
    public void selectedCurrent(C409370Fue c409370Fue, boolean z) {
        boolean z2;
        long jLongValue;
        IRoomModuleService iRoomModuleService;
        ILinkVideoTeaLog linkVideoTea;
        Long lLIZIZ;
        Long lLIZIZ2;
        if (c409370Fue != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        long jLongValue2 = 0;
        if (c409370Fue != null && (lLIZIZ2 = c409370Fue.LIZIZ()) != null) {
            jLongValue = lLIZIZ2.longValue();
        } else {
            jLongValue = 0;
        }
        updateGray(z2, jLongValue);
        MutableLiveData<C409370Fue> mutableLiveData = this.selectedAwemeVideo;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(c409370Fue);
        }
        if (z && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (linkVideoTea = iRoomModuleService.getLinkVideoTea()) != null) {
            boolean z3 = this.isChooseAgain;
            String strLIZ = C1423605ax.LIZ();
            if (c409370Fue != null && (lLIZIZ = c409370Fue.LIZIZ()) != null) {
                jLongValue2 = lLIZIZ.longValue();
            }
            linkVideoTea.linkVideoClick(z3, strLIZ, String.valueOf(jLongValue2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        long j;
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d391a, viewGroup, true);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        setGravityBottom();
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("key_state", 1);
        } else {
            i = 1;
        }
        this.state = i;
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 != null && (string = arguments2.getString("key_extra", "")) != null) {
            str = string;
        }
        this.extra = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            j = arguments3.getLong("key_preview_id", 0L);
        } else {
            j = 0;
        }
        this.previewId = j;
        initViews(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        updatePage(this.state);
        if (this.state != 1) {
            long j2 = this.previewId;
            if (j2 > 0) {
                this.previewSelectId = j2;
                startQueryAwemeVideoInfo(j2);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f1190cd);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
