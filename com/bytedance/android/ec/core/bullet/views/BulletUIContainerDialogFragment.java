package com.bytedance.android.ec.core.bullet.views;

import X.C1548770qIS;
import X.C1552380qOH;
import X.C617810O4y;
import X.InterfaceC1031370cpw;
import X.InterfaceC1552440qON;
import X.InterfaceC617820O4z;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.bullet.ECBulletBase;
import com.bytedance.android.ec.core.bullet.rifle.ECRifleOpenUtil;
import com.bytedance.android.ec.core.bullet.utils.ECBulletUriBuilder;
import com.bytedance.android.ec.core.bullet.utils.LynxUtils;
import com.bytedance.android.ec.core.bullet.views.BulletUIContainerDialogFragment;
import com.bytedance.android.ec.core.bullet.views.IncubatingException;
import com.bytedance.android.ec.core.monitor.ECBusinessMonitor;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class BulletUIContainerDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C1548770qIS Companion = new C1548770qIS();
    public static final List<BulletUIContainerDialogFragment> dialogsStack = new ArrayList();
    public Activity act;
    public C1552380qOH config;
    public Function1<? super String, Unit> containerCB;
    public InterfaceC1031370cpw keyboardController;
    public Function1<? super String, Unit> loadStatusCB;
    public BulletContainerView lynxContentView;
    public FrameLayout mContentFrameLayout;
    public Function0<Unit> mHideCB;
    public IKitViewService mKitView;
    public IRifleContainerViewHandler rifleHandler;
    public InterfaceC1552440qON triggerOriginController;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/core/bullet/views/BulletUIContainerDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BulletUIContainerDialogFragment";
    }

    private final void resumeWhenBack() {
        InterfaceC1552440qON interfaceC1552440qON = this.triggerOriginController;
        if (interfaceC1552440qON != null) {
            interfaceC1552440qON.LIZJ();
        }
    }

    public final void dismissForever() {
        InterfaceC1552440qON interfaceC1552440qON = this.triggerOriginController;
        if (interfaceC1552440qON != null) {
            interfaceC1552440qON.LIZ();
        }
    }

    public final String containerID() {
        String sessionId;
        IKitViewService iKitViewService = this.mKitView;
        if (iKitViewService == null || (sessionId = iKitViewService.getSessionId()) == null) {
            return "";
        }
        return sessionId;
    }

    public final void resumeHideWhenBackToTop() {
        C1552380qOH c1552380qOH = this.config;
        if (c1552380qOH != null && c1552380qOH.LIZJ == 3) {
            resumeWhenBack();
        }
    }

    private final void handleOffLastLogic() {
        C1552380qOH c1552380qOH = this.config;
        if (c1552380qOH != null && c1552380qOH.LIZJ == 1) {
            C1548770qIS c1548770qIS = Companion;
            String str = c1552380qOH.LJIILIIL;
            c1548770qIS.getClass();
            BulletUIContainerDialogFragment bulletUIContainerDialogFragmentLIZ = C1548770qIS.LIZ(str);
            if (bulletUIContainerDialogFragmentLIZ != null) {
                bulletUIContainerDialogFragmentLIZ.resumeWhenBack();
            }
        }
    }

    private final void releaseResources() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BulletUIContainerDialogFragment_releaseResources");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0qOJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BulletContainerView bulletContainerView = this.a.lynxContentView;
                if (bulletContainerView != null) {
                    bulletContainerView.release();
                }
                IRifleContainerViewHandler iRifleContainerViewHandler = this.a.rifleHandler;
                if (iRifleContainerViewHandler != null) {
                    iRifleContainerViewHandler.release();
                }
            }
        }, 100L);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            hideSoftInput(window);
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            hideSoftInput(window);
        }
        if (getFragmentManager() != null) {
            super.dismissAllowingStateLoss();
        }
    }

    public final void listenLifeCycle() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 componentCallbacks2 = this.act;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0qIR
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) throws JSONException {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        notifyPayTerminated();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    IKitViewService iKitViewService = this.a.mKitView;
                    if (iKitViewService != null) {
                        iKitViewService.sendEvent("rifle_container_disappear", null);
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                private final void notifyPayTerminated() throws JSONException {
                    String strContainerID;
                    IKitViewService iKitViewService = this.a.mKitView;
                    if (iKitViewService != null) {
                        JSONObject jSONObject = new JSONObject();
                        BulletUIContainerDialogFragment bulletUIContainerDialogFragment = this.a;
                        JSONObject jSONObject2 = new JSONObject();
                        C1548770qIS c1548770qIS = BulletUIContainerDialogFragment.Companion;
                        String containerID = bulletUIContainerDialogFragment.containerID();
                        c1548770qIS.getClass();
                        Intrinsics.checkNotNullParameter(containerID, "containerID");
                        BulletUIContainerDialogFragment bulletUIContainerDialogFragment2 = (BulletUIContainerDialogFragment) CollectionsKt___CollectionsKt.lastOrNull((List) BulletUIContainerDialogFragment.dialogsStack);
                        if (bulletUIContainerDialogFragment2 != null) {
                            strContainerID = bulletUIContainerDialogFragment2.containerID();
                        } else {
                            strContainerID = null;
                        }
                        jSONObject2.put("isTop", Intrinsics.areEqual(strContainerID, containerID));
                        jSONObject2.put("containerID", bulletUIContainerDialogFragment.containerID());
                        jSONObject.put("data", jSONObject2);
                        jSONObject.put("eventName", "lynx_view_appear");
                        iKitViewService.sendEvent("notification", jSONObject);
                    }
                    IKitViewService iKitViewService2 = this.a.mKitView;
                    if (iKitViewService2 != null) {
                        iKitViewService2.sendEvent("rifle_container_appear", null);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.vie3.bul16", "ost", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    private final void handleOnLastLogic() {
        C1552380qOH c1552380qOH = this.config;
        if (c1552380qOH != null) {
            int i = c1552380qOH.LIZJ;
            if (i != 0) {
                if (i == 3) {
                    C1548770qIS c1548770qIS = Companion;
                    String str = c1552380qOH.LJIILIIL;
                    c1548770qIS.getClass();
                    BulletUIContainerDialogFragment bulletUIContainerDialogFragmentLIZ = C1548770qIS.LIZ(str);
                    if (bulletUIContainerDialogFragmentLIZ != null) {
                        bulletUIContainerDialogFragmentLIZ.hideAndWaitResume(null);
                        return;
                    }
                    return;
                }
                return;
            }
            C1548770qIS c1548770qIS2 = Companion;
            String str2 = c1552380qOH.LJIILIIL;
            c1548770qIS2.getClass();
            BulletUIContainerDialogFragment bulletUIContainerDialogFragmentLIZ2 = C1548770qIS.LIZ(str2);
            if (bulletUIContainerDialogFragmentLIZ2 == null) {
                return;
            }
            bulletUIContainerDialogFragmentLIZ2.dismissForever();
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0qOM] */
    private final void configKeyboard() {
        Dialog dialog;
        final Window window;
        C1552380qOH c1552380qOH = this.config;
        if (c1552380qOH != null && c1552380qOH.LJIIL && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            final ?? r4 = new InterfaceC617820O4z() { // from class: X.0qOM
                @Override // X.InterfaceC617820O4z
                public final void LIZ(int i) {
                    boolean z;
                    InterfaceC1031370cpw interfaceC1031370cpw = this.LIZ.keyboardController;
                    if (interfaceC1031370cpw != null) {
                        if (i > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC1031370cpw.LIZIZ(i, z);
                    }
                }
            };
            if ((window.getAttributes().flags & 512) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
            }
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
            final int[] iArr = {C617810O4y.LIZ(window)};
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0O50
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() throws Resources.NotFoundException {
                    int iLIZ = C617810O4y.LIZ(window);
                    if (iArr[0] != iLIZ) {
                        r4.LIZ(iLIZ);
                        iArr[0] = iLIZ;
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getViewTreeObserver(), onGlobalLayoutListener);
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setTag(-8, onGlobalLayoutListener);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        IKitViewService iKitViewService = this.mKitView;
        if (iKitViewService != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("containerID", containerID());
            jSONObject.put("data", jSONObject2);
            jSONObject.put("eventName", "onClosePanel");
            iKitViewService.sendEvent("notification", jSONObject);
        }
        releaseResources();
        Companion.getClass();
        List<BulletUIContainerDialogFragment> list = dialogsStack;
        list.remove(this);
        BulletUIContainerDialogFragment bulletUIContainerDialogFragment = (BulletUIContainerDialogFragment) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        if (bulletUIContainerDialogFragment != null) {
            bulletUIContainerDialogFragment.resumeHideWhenBackToTop();
        }
        handleOffLastLogic();
        Function1<? super String, Unit> function1 = this.loadStatusCB;
        if (function1 != null) {
            function1.invoke("destroy");
        }
    }

    public final void hideAndWaitResume(Function0<Unit> function0) {
        this.mHideCB = function0;
        InterfaceC1552440qON interfaceC1552440qON = this.triggerOriginController;
        if (interfaceC1552440qON != null) {
            interfaceC1552440qON.LIZLLL();
        }
    }

    private final void hideSoftInput(View view) {
        Object systemService;
        Context context = getContext();
        if (context != null) {
            systemService = context.getSystemService("input_method");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    private final View constructLynxView(C1552380qOH c1552380qOH) {
        if (ECRifleOpenUtil.checkIsRifleUrl(c1552380qOH.LIZLLL)) {
            ECBusinessMonitor.INSTANCE.monitorHybridSchemaFromOuter(c1552380qOH.LIZLLL, true, false);
            return constructRifleView(c1552380qOH);
        }
        ECBusinessMonitor.INSTANCE.monitorHybridSchemaFromOuter(c1552380qOH.LIZLLL, false, false);
        return constructBulletView(c1552380qOH);
    }

    private final View constructRifleView(C1552380qOH c1552380qOH) {
        Activity activity = this.act;
        IRifleContainerViewHandler iRifleContainerViewHandler = null;
        if (activity == null) {
            return null;
        }
        String str = c1552380qOH.LIZLLL;
        Bundle bundleCreateLynxBundle = LynxUtils.INSTANCE.createLynxBundle(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1552380qOH.LIZIZ));
        FrameLayout frameLayout = new FrameLayout(activity);
        IRifleContainerHandler iRifleContainerHandlerOpenWithView = ECRifleOpenUtil.openWithView(activity, frameLayout, str, bundleCreateLynxBundle, new ViewGroup.LayoutParams(-1, -1), new BaseUriLoadDelegate() { // from class: X.0qO6
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadStart(uri, iBulletContainer);
                Function1<? super String, Unit> function1 = this.a.loadStatusCB;
                if (function1 != null) {
                    function1.invoke("start");
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<? super String, Unit> function1 = this.a.containerCB;
                if (function1 != null) {
                    function1.invoke("");
                }
                Function1<? super String, Unit> function12 = this.a.loadStatusCB;
                if (function12 != null) {
                    function12.invoke("fail");
                }
                this.a.dismissAllowingStateLoss();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                BulletUIContainerDialogFragment bulletUIContainerDialogFragment = this.a;
                bulletUIContainerDialogFragment.mKitView = iKitViewService;
                BulletUIContainerDialogFragment.Companion.getClass();
                BulletUIContainerDialogFragment.dialogsStack.add(bulletUIContainerDialogFragment);
                this.a.listenLifeCycle();
                BulletUIContainerDialogFragment bulletUIContainerDialogFragment2 = this.a;
                Function1<? super String, Unit> function1 = bulletUIContainerDialogFragment2.containerCB;
                if (function1 != null) {
                    function1.invoke(bulletUIContainerDialogFragment2.containerID());
                }
                Function1<? super String, Unit> function12 = this.a.loadStatusCB;
                if (function12 != null) {
                    function12.invoke("success");
                }
            }
        }, null);
        if (iRifleContainerHandlerOpenWithView != null) {
            if (iRifleContainerHandlerOpenWithView instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerOpenWithView;
            }
            this.rifleHandler = iRifleContainerViewHandler;
        }
        return frameLayout;
    }

    private final void hideSoftInput(Window window) {
        View currentFocus = window.getCurrentFocus();
        if (currentFocus == null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            currentFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findViewWithTag("keyboardTagView");
            if (currentFocus == null) {
                currentFocus = new EditText(window.getContext());
                currentFocus.setTag("keyboardTagView");
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(currentFocus, 0, 0);
            }
            currentFocus.requestFocus();
        }
        hideSoftInput(currentFocus);
    }

    private final BulletContainerView constructBulletView(C1552380qOH c1552380qOH) {
        Set<String> queryParameterNames;
        Activity activity = this.act;
        if (activity == null) {
            return null;
        }
        BulletContainerView bulletContainerView = new BulletContainerView(activity, null, 0);
        bulletContainerView.bind(ECBulletBase.INSTANCE.getEcBid());
        Context context = bulletContainerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IBulletContainer.DefaultImpls.setLoadingView$default(bulletContainerView, new ECStatusView(context, null, 0), 0, 0, 0, 0, 0, 62, null);
        Bundle bundleCreateLynxBundle = LynxUtils.INSTANCE.createLynxBundle(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1552380qOH.LIZIZ));
        Uri uriOldToNew = ECBulletUriBuilder.INSTANCE.oldToNew(c1552380qOH.LIZLLL);
        Uri uri = Uri.parse(c1552380qOH.LIZLLL);
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                bundleCreateLynxBundle.putString(str, uri.getQueryParameter(str));
            }
        }
        bulletContainerView.loadUri(uriOldToNew, bundleCreateLynxBundle, new IBulletLifeCycle.Base() { // from class: X.0qO5
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Function1<? super String, Unit> function1 = this.a.loadStatusCB;
                if (function1 != null) {
                    function1.invoke("start");
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri2, Throwable e) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<? super String, Unit> function1 = this.a.containerCB;
                if (function1 != null) {
                    function1.invoke("");
                }
                Function1<? super String, Unit> function12 = this.a.loadStatusCB;
                if (function12 != null) {
                    function12.invoke("fail");
                }
                this.a.dismissAllowingStateLoss();
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                BulletUIContainerDialogFragment bulletUIContainerDialogFragment = this.a;
                bulletUIContainerDialogFragment.mKitView = iKitViewService;
                BulletUIContainerDialogFragment.Companion.getClass();
                BulletUIContainerDialogFragment.dialogsStack.add(bulletUIContainerDialogFragment);
                this.a.listenLifeCycle();
                BulletUIContainerDialogFragment bulletUIContainerDialogFragment2 = this.a;
                Function1<? super String, Unit> function1 = bulletUIContainerDialogFragment2.containerCB;
                if (function1 != null) {
                    function1.invoke(bulletUIContainerDialogFragment2.containerID());
                }
                Function1<? super String, Unit> function12 = this.a.loadStatusCB;
                if (function12 != null) {
                    function12.invoke("success");
                }
            }
        });
        return bulletContainerView;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Context context = getContext();
        if (context != null) {
            C1552380qOH c1552380qOH = this.config;
            if (c1552380qOH != null && c1552380qOH.LJIIL) {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120448;
            } else {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120459;
            }
            ImmersiveAppCompatDialog immersiveAppCompatDialog = new ImmersiveAppCompatDialog(context, i) { // from class: com.bytedance.android.ec.core.bullet.views.BulletUIContainerDialogFragment.onCreateDialog.1
                @Override // android.app.Dialog
                public void onBackPressed() {
                    C1552380qOH c1552380qOH2 = BulletUIContainerDialogFragment.this.config;
                    if (c1552380qOH2 != null && c1552380qOH2.LJIIJJI) {
                        super.onBackPressed();
                    }
                }
            };
            Window window = immersiveAppCompatDialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            Window window2 = immersiveAppCompatDialog.getWindow();
            if (window2 != null) {
                C1552380qOH c1552380qOH2 = this.config;
                if (c1552380qOH2 != null && c1552380qOH2.LJIIL) {
                    i2 = 16;
                } else {
                    i2 = 48;
                }
                window2.setSoftInputMode(i2);
            }
            return immersiveAppCompatDialog;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0qOK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IncubatingException {
                BulletUIContainerDialogFragment bulletUIContainerDialogFragment = this.a;
                C1552380qOH c1552380qOH = bulletUIContainerDialogFragment.config;
                if (c1552380qOH != null) {
                    View view2 = view;
                    bulletUIContainerDialogFragment.constructUIBody(view2.getWidth(), view2.getHeight(), c1552380qOH);
                }
            }
        });
        try {
            C1552380qOH c1552380qOH = this.config;
            if (c1552380qOH != null) {
                str = c1552380qOH.LJI;
            } else {
                str = null;
            }
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.vie3.bul16", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
        }
        configKeyboard();
        handleOnLastLogic();
        Function1<? super String, Unit> function1 = this.loadStatusCB;
        if (function1 != null) {
            function1.invoke("create");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            this.mContentFrameLayout = frameLayout;
            return frameLayout;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void constructUIBody(int r16, int r17, X.C1552380qOH r18) throws com.bytedance.android.ec.core.bullet.views.IncubatingException {
        /*
            Method dump skipped, instructions count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.bullet.views.BulletUIContainerDialogFragment.constructUIBody(int, int, X.0qOH):void");
    }

    public final BulletUIContainerDialogFragment initBaseParams(Activity act, C1552380qOH config, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(config, "config");
        this.act = act;
        this.config = config;
        this.containerCB = function1;
        this.loadStatusCB = function12;
        return this;
    }
}
