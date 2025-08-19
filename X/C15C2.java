package X;

import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15C2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15C2 {
    public static WeakReference<Fragment> LIZ;

    public static void LIZIZ(PermissionScene permissionScene) {
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin != null) {
            iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(permissionScene, new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Cv
                @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
                public final PermissionType getPermissionType() {
                    return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
                }

                @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
                public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                    return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DW
                        @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                        public final void onLoadFailed(FailedType failedType) {
                            Intrinsics.checkNotNullParameter(failedType, "failedType");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadFailed");
                            sb.append(failedType);
                            C1EWF.LIZIZ(6, "LivePushGuideHelper", StringBuilderCache.release(sb));
                        }

                        @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                        public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                            Fragment fragment;
                            FragmentActivity activity;
                            Dialog dialog;
                            IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                            Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                            WeakReference<Fragment> weakReference = C15C2.LIZ;
                            DialogFragment dialogFragmentMakeDefaultPushPermissionGuideDialog = null;
                            if (weakReference != null && (fragment = weakReference.get()) != null && (activity = fragment.getActivity()) != null && !activity.isFinishing()) {
                                Lazy lazy = ServiceCache.LIZ;
                                InterfaceC1303000ju3 interfaceC1303000ju3 = (InterfaceC1303000ju3) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC1303000ju3.class);
                                if (interfaceC1303000ju3 != null && interfaceC1303000ju3.isDialogShowing()) {
                                    return;
                                }
                                IPushApi iPushApiCreateIPushApibyMonsterPlugin2 = PushService.createIPushApibyMonsterPlugin(false);
                                if (iPushApiCreateIPushApibyMonsterPlugin2 != null) {
                                    dialogFragmentMakeDefaultPushPermissionGuideDialog = iPushApiCreateIPushApibyMonsterPlugin2.makeDefaultPushPermissionGuideDialog(uiComponent, new C15GR() { // from class: X.15DV
                                        @Override // X.InterfaceC20533815Gj
                                        public final InterfaceC20534015Gl LIZ() {
                                            return null;
                                        }

                                        @Override // X.InterfaceC20533815Gj
                                        public final C15E7 LIZIZ() {
                                            return null;
                                        }

                                        @Override // X.InterfaceC20533815Gj
                                        public final InterfaceC20534115Gm LIZJ() {
                                            return null;
                                        }

                                        @Override // X.InterfaceC320030CZq
                                        public final Map<String, Object> LIZLLL() {
                                            return null;
                                        }
                                    });
                                }
                                Fragment fragmentFindFragmentByTag = fragment.getChildFragmentManager().findFragmentByTag("PushPermissionGuideDialog");
                                if ((fragmentFindFragmentByTag != null || (fragmentFindFragmentByTag = dialogFragmentMakeDefaultPushPermissionGuideDialog) != null) && (fragmentFindFragmentByTag instanceof DialogFragment)) {
                                    DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                                    if (dialogFragment.getDialog() != null && (dialog = dialogFragment.getDialog()) != null && dialog.isShowing()) {
                                        return;
                                    }
                                }
                                if (fragment.isResumed()) {
                                    if (dialogFragmentMakeDefaultPushPermissionGuideDialog == null) {
                                        return;
                                    } else {
                                        dialogFragmentMakeDefaultPushPermissionGuideDialog.showNow(fragment.getChildFragmentManager(), "PushPermissionGuideDialog");
                                    }
                                } else if (dialogFragmentMakeDefaultPushPermissionGuideDialog == null) {
                                    return;
                                }
                                Dialog dialog2 = dialogFragmentMakeDefaultPushPermissionGuideDialog.getDialog();
                                if (dialog2 != null && dialog2.isShowing()) {
                                    InterfaceC1303000ju3 interfaceC1303000ju32 = (InterfaceC1303000ju3) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC1303000ju3.class);
                                    if (interfaceC1303000ju32 != null) {
                                        interfaceC1303000ju32.LJIILIIL();
                                    }
                                    if (dialogFragmentMakeDefaultPushPermissionGuideDialog == null) {
                                        return;
                                    }
                                }
                                Lifecycle lifecycle = dialogFragmentMakeDefaultPushPermissionGuideDialog.getLifecycle();
                                if (lifecycle == null) {
                                    return;
                                }
                                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0ju1
                                    @Override // androidx.lifecycle.LifecycleEventObserver
                                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                        if (event == Lifecycle.Event.ON_DESTROY) {
                                            destroy();
                                        }
                                    }

                                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                    public final void destroy() {
                                        Lazy lazy2 = ServiceCache.LIZ;
                                        InterfaceC1303000ju3 interfaceC1303000ju33 = (InterfaceC1303000ju3) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC1303000ju3.class);
                                        if (interfaceC1303000ju33 != null) {
                                            interfaceC1303000ju33.remove();
                                        }
                                    }
                                });
                            }
                        }
                    };
                }
            });
        }
    }

    public static void LIZ(String str, HashMap map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.push.LivePushGuideHelper", "com.ss.android.ugc.aweme.live.push.LivePushGuideHelper", "logPermissionGuideEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }
}
