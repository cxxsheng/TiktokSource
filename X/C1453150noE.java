package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.savedstate.SavedStateRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.RoomCreateStatusHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0noE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453150noE extends C04YA implements C04ZY, InterfaceC1302820jtl {
    public static final /* synthetic */ int f = 0;
    public View c;
    public InterfaceC15942065x d;
    public final C1453030no2 e = new C1453030no2(this);

    @Override // X.C04ZY
    public final void D0() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/broadcast/v2/NewLiveBroadcastShellFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewLiveBroadcastShellFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.e.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ALogger.e("NewLiveBroadcastFunctionBridge", "shell onPause");
        this.e.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.e.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.e.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.e.onStop();
    }

    @Override // X.InterfaceC1302820jtl
    public final void CJ() {
        InterfaceC638270Oty interfaceC638270OtyLJ;
        InterfaceC1453760npD interfaceC1453760npD;
        C1453030no2 c1453030no2 = this.e;
        if (c1453030no2 == null) {
            interfaceC638270OtyLJ = null;
        } else {
            interfaceC638270OtyLJ = c1453030no2.LJ(C1453610noy.class, this);
        }
        C1453610noy c1453610noy = (C1453610noy) interfaceC638270OtyLJ;
        if (c1453610noy != null && (interfaceC1453760npD = c1453610noy.g) != null) {
            interfaceC1453760npD.K2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C04ZY
    public final boolean onBackPressed() {
        InterfaceC1449930nj2 interfaceC1449930nj2;
        FragmentActivity activity;
        String packageName;
        RoomCreateStatusHelper roomCreateStatusHelper;
        String tag;
        C1453030no2 c1453030no2 = this.e;
        c1453030no2.getClass();
        ALogger.i("LiveBroadcastFunctionBridge", "LiveBroadcastShellFragment#onBackPressed");
        FragmentActivity activity2 = c1453030no2.a.getActivity();
        if (activity2 == null) {
            return false;
        }
        List<Fragment> fragments = activity2.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<Fragment> it = fragments.iterator();
        while (true) {
            String simpleName = null;
            if (it.hasNext()) {
                Fragment next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check fragment,tag = ");
                if (next != 0) {
                    tag = next.getTag();
                } else {
                    tag = null;
                }
                sb.append(tag);
                sb.append(", class = ");
                if (next != 0) {
                    simpleName = next.getClass().getSimpleName();
                }
                sb.append(simpleName);
                ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
                if ((next instanceof InterfaceC1129004Mz) && ((InterfaceC1129004Mz) next).onBackPressed()) {
                    break;
                }
            } else {
                C1453660np3 c1453660np3 = (C1453660np3) c1453030no2.LJII().LIZLLL(Reflection.getOrCreateKotlinClass(C1453660np3.class));
                if (c1453660np3 != null && (roomCreateStatusHelper = c1453660np3.c) != null) {
                    boolean z = c1453660np3.b.LIZIZ().LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mRoomCreateStatusHelper check ");
                    sb2.append(roomCreateStatusHelper.Yk1());
                    sb2.append(", ");
                    sb2.append(z);
                    sb2.append(" , ");
                    sb2.append(c1453660np3.LIZ());
                    ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb2));
                    if (roomCreateStatusHelper.Yk1() && !z && !c1453660np3.LIZ()) {
                        boolean z2 = roomCreateStatusHelper.b;
                        NewBroadcastMonitor.LJIIL(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_BLOCK_BACKPRESS_WITH_ROOM_CREATING, String.valueOf(z2));
                        if (!z2) {
                            ALogger.i("LiveBroadcastFunctionBridge", "isRoomCreating, block onBackPressed");
                        }
                    }
                }
                if (C1433410nIO.LIZ.getValue().booleanValue()) {
                    FragmentActivity activity3 = c1453030no2.a.getActivity();
                    if (!c1453030no2.e.LJI) {
                        C04YG c04yg = RoomContext.R9;
                        Object value = c1453030no2.f3360m.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, (DataCenter) value, 0L, 2);
                        if (roomContextLIZLLL != null && roomContextLIZLLL.Kn1().getValue().booleanValue() && roomContextLIZLLL.Fn1().getValue().booleanValue() && (activity = c1453030no2.a.getActivity()) != null && activity.isTaskRoot()) {
                            if (activity3 != null) {
                                packageName = activity3.getPackageName();
                            } else {
                                packageName = null;
                            }
                            Intent launchIntentForPackage = ToolUtils.getLaunchIntentForPackage(activity3, packageName);
                            if (activity3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, launchIntentForPackage);
                            }
                        }
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mIsLoadingFragment = ");
                sb3.append(c1453030no2.c);
                ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb3));
                if (c1453030no2.e.LIZ && ((interfaceC1449930nj2 = (InterfaceC1449930nj2) c1453030no2.LJII().LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1449930nj2.class))) == null || interfaceC1449930nj2.getRoom() == null)) {
                    c1453030no2.LJI(null);
                }
                return c1453030no2.c;
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e.onCreate();
    }

    @Override // X.InterfaceC1302820jtl
    public final void LLLLIL(String sourceParams) {
        InterfaceC1453760npD interfaceC1453760npD;
        Intrinsics.checkNotNullParameter(sourceParams, "sourceParams");
        try {
            InterfaceC638270Oty interfaceC638270OtyLJ = null;
            if (StringsKt__StringsKt.contains$default((CharSequence) sourceParams, (CharSequence) "connect_status", false, 2, (Object) null)) {
                Bundle bundle = new Bundle();
                bundle.putString("sourceParams", sourceParams);
                C1453030no2 c1453030no2 = this.e;
                if (c1453030no2 != null) {
                    interfaceC638270OtyLJ = c1453030no2.LJ(C1453610noy.class, this);
                }
                C1453610noy c1453610noy = (C1453610noy) interfaceC638270OtyLJ;
                if (c1453610noy != null && (interfaceC1453760npD = c1453610noy.g) != null) {
                    interfaceC1453760npD.LJJJLZIJ(bundle);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.v2.NewLiveBroadcastShellFragment", "updateSourceParams", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        InterfaceC1453990npa interfaceC1453990npa;
        SavedStateRegistry savedStateRegistry;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        final C1453030no2 c1453030no2 = this.e;
        c1453030no2.getClass();
        if (C1408600meN.LIZ.getValue().booleanValue() && (interfaceC1453990npa = (InterfaceC1453990npa) c1453030no2.LJII().LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1453990npa.class))) != null && interfaceC1453990npa.dI()) {
            try {
                FragmentActivity activity = c1453030no2.a.getActivity();
                if (activity != null && (savedStateRegistry = activity.getSavedStateRegistry()) != null) {
                    savedStateRegistry.LIZIZ("shell_frag_save_state", new InterfaceC1303250juS() { // from class: X.0jtq
                        @Override // X.InterfaceC1303250juS
                        public final Bundle saveState() {
                            Bundle bundle;
                            String string;
                            Bundle bundle2;
                            String string2;
                            Bundle bundle3 = new Bundle();
                            C1453030no2 c1453030no22 = c1453030no2;
                            bundle3.putBoolean("fragment_save_state_not_in_liveStreaming", true);
                            Bundle arguments = c1453030no22.a.getArguments();
                            if (arguments != null && (bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null && (string2 = bundle2.getString("extra_live_from_type")) != null) {
                                bundle3.putString("extra_live_from_type", string2);
                            }
                            Bundle arguments2 = c1453030no22.a.getArguments();
                            if (arguments2 != null && (bundle = arguments2.getBundle(MiPushMessage.KEY_EXTRA)) != null && (string = bundle.getString("extra_live_source_params")) != null) {
                                bundle3.putString("extra_live_source_params", string);
                            }
                            return bundle3;
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.v2.sce.BroadcastShellScene", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("NewLiveBroadcastFunctionBridge", e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0252  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttach(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1453150noE.onAttach(android.content.Context):void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC1452980nnx interfaceC1452980nnx = (InterfaceC1452980nnx) this.e.LJII().LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1452980nnx.class));
        if (interfaceC1452980nnx != null) {
            interfaceC1452980nnx.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d385d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1453030no2 c1453030no2 = this.e;
        c1453030no2.getClass();
        View rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d385d, viewGroup, false);
        c1453030no2.b.b = rootView;
        C1453080no7 c1453080no7 = c1453030no2.j;
        Intrinsics.checkNotNull(rootView);
        c1453080no7.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        WidgetManager widgetManager = c1453080no7.c;
        if (widgetManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            widgetManager = null;
        }
        widgetManager.contentView = rootView;
        return rootView;
    }
}
