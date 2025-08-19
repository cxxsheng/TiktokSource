package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.livesdkapi.floatview.InnerFloatViewTAG;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Zmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914140Zmr {
    public static DataCenter LIZJ;
    public static final C2388441IVb LJI;
    public static final List<Pair<IInnerFloatWindowSceneInterceptor, Integer>> LIZ = new ArrayList();
    public static final List<IInnerFloatWindowManager> LIZIZ = new ArrayList();
    public static final C914110Zmo LIZLLL = new InterfaceC20519615Ax() { // from class: X.0Zmo
        @Override // X.InterfaceC20519615Ax
        public final void LIZJ() {
        }

        @Override // X.InterfaceC20519615Ax
        public final void onCallEnd() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC20519615Ax
        public final void LIZ() {
            String strTag;
            Iterator it = ((ArrayList) C914140Zmr.LIZ).iterator();
            while (true) {
                strTag = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String tag = InnerFloatViewTAG.TAG_LINKMIC_ONLINE_FLOAT.getTag();
                IInnerFloatWindowSceneInterceptor iInnerFloatWindowSceneInterceptor = (IInnerFloatWindowSceneInterceptor) ((Pair) next).getFirst();
                if (iInnerFloatWindowSceneInterceptor != null) {
                    strTag = iInnerFloatWindowSceneInterceptor.tag();
                }
                if (TextUtils.equals(tag, strTag)) {
                    strTag = next;
                    break;
                }
            }
            if (strTag == null) {
                C914140Zmr.LIZIZ(0L, "call", true);
            }
        }

        @Override // X.InterfaceC20519615Ax
        public final void LIZIZ() {
            String strTag;
            Object next;
            String tag;
            Iterator it = ((ArrayList) C914140Zmr.LIZ).iterator();
            do {
                strTag = null;
                if (it.hasNext()) {
                    next = it.next();
                    tag = InnerFloatViewTAG.TAG_LINKMIC_ONLINE_FLOAT.getTag();
                    IInnerFloatWindowSceneInterceptor iInnerFloatWindowSceneInterceptor = (IInnerFloatWindowSceneInterceptor) ((Pair) next).getFirst();
                    if (iInnerFloatWindowSceneInterceptor != null) {
                        strTag = iInnerFloatWindowSceneInterceptor.tag();
                    }
                } else {
                    return;
                }
            } while (!TextUtils.equals(tag, strTag));
            if (next != null) {
                C914140Zmr.LIZIZ(0L, "call", true);
            }
        }
    };
    public static final C914170Zmu LJ = new C15B8() { // from class: X.0Zmu
        @Override // X.C15B8
        public final void LIZ() {
        }

        @Override // X.C15B8
        public final void onReceiveServerStatus(boolean z) {
            if (z) {
                C914140Zmr.LIZIZ(0L, "teen mode on", true);
            }
        }
    };
    public static final C914160Zmt LJFF = new C15BY() { // from class: X.0Zmt
        @Override // X.C15BY
        public final void LLJLLL(int i) {
            if (i != 2 && i != 3) {
                return;
            }
            C914140Zmr.LIZIZ(0L, "user logout or switch account", true);
        }
    };

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Zmo] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Zmu] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Zmt] */
    static {
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        LJI = new C2388441IVb(applicationLIZ, new InterfaceC2388451IVc() { // from class: X.0Zms
            @Override // X.InterfaceC2388451IVc
            public final void LIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void LIZIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void onPause(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void onResume(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void onStop(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2388451IVc
            public final void LIZJ() {
                Iterator it = ((ArrayList) C914140Zmr.LIZIZ).iterator();
                while (it.hasNext()) {
                    IInnerFloatWindowManager iInnerFloatWindowManager = (IInnerFloatWindowManager) it.next();
                    if (iInnerFloatWindowManager != null && iInnerFloatWindowManager.LLLLIIL()) {
                        iInnerFloatWindowManager.showFloatWindow();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("show window for reason: ");
                        sb.append("back to app");
                        ALogger.i("InnerFloatWindowTracker", StringBuilderCache.release(sb));
                    }
                }
            }

            @Override // X.InterfaceC2388451IVc
            public final void LIZLLL(Context context) {
                Iterator it = ((ArrayList) C914140Zmr.LIZIZ).iterator();
                while (it.hasNext()) {
                    IInnerFloatWindowManager iInnerFloatWindowManager = (IInnerFloatWindowManager) it.next();
                    if (iInnerFloatWindowManager != null && iInnerFloatWindowManager.LLLLIIL() && iInnerFloatWindowManager.LJJJJLI()) {
                        IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(iInnerFloatWindowManager, 0L, null, false, 3, null);
                        C914040Zmh.LIZ("exit to desktop");
                    }
                }
                Iterator it2 = ((ArrayList) C914140Zmr.LIZIZ).iterator();
                while (it2.hasNext()) {
                    IInnerFloatWindowManager iInnerFloatWindowManager2 = (IInnerFloatWindowManager) it2.next();
                    if (iInnerFloatWindowManager2 != null && iInnerFloatWindowManager2.floatWindowIsShowing() && (!LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN.LIZ().booleanValue() || iInnerFloatWindowManager2.LLJJI())) {
                        iInnerFloatWindowManager2.hideFloatWindow();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hide window for reason: ");
                        sb.append("exit to desktop");
                        ALogger.i("InnerFloatWindowTracker", StringBuilderCache.release(sb));
                    }
                }
            }

            @Override // X.InterfaceC2388451IVc
            public final void onStart(Activity activity) {
                String str;
                Intrinsics.checkNotNullParameter(activity, "activity");
                List<Pair<IInnerFloatWindowSceneInterceptor, Integer>> list = C914140Zmr.LIZ;
                String localClassName = activity.getLocalClassName();
                Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "VideoRecordNewActivity", false, 2, (Object) null)) {
                    String localClassName2 = activity.getLocalClassName();
                    Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "XmojiFaceRecordActivity", false, 2, (Object) null)) {
                        return;
                    }
                }
                Iterator it = ((ArrayList) C914140Zmr.LIZIZ).iterator();
                while (it.hasNext()) {
                    IInnerFloatWindowManager iInnerFloatWindowManager = (IInnerFloatWindowManager) it.next();
                    if (iInnerFloatWindowManager != null && iInnerFloatWindowManager.LLLLIIL()) {
                        String localClassName3 = activity.getLocalClassName();
                        Intrinsics.checkNotNullExpressionValue(localClassName3, "getLocalClassName(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "VideoRecordNewActivity", false, 2, (Object) null)) {
                            str = "VideoRecordNewActivity";
                        } else {
                            str = "";
                        }
                        IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(iInnerFloatWindowManager, 0L, str, false, 5, null);
                        C914040Zmh.LIZ("enter publish page");
                    }
                }
            }
        });
        for (C0CIS c0cis : C0CIS.LIZLLL) {
            LIZIZ.add(c0cis.LIZ);
            LIZ.add(new Pair<>(c0cis.LIZIZ, Integer.valueOf(c0cis.LIZJ)));
        }
        List<Pair<IInnerFloatWindowSceneInterceptor, Integer>> list = LIZ;
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator() { // from class: X.02Bi
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t3).getSecond(), (Integer) ((Pair) t2).getSecond());
                }
            });
        }
        if (LiveFlavorUtils.isDouyin) {
            IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
            if (iHostApp != null) {
                iHostApp.registerLiveLifeCycleListener(LJI);
            }
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iMiddlewareHostBusiness != null) {
                iMiddlewareHostBusiness.registerCallStatusListener(LIZLLL);
            }
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null) {
                iHostBusiness.registerTeenModeStatusListener(LJ);
            }
            IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness2 != null) {
                iHostBusiness2.registerLoginOrLogoutListener(LJFF);
            }
        }
    }

    public static boolean LIZ() {
        Room value;
        boolean zBooleanValue;
        DataCenter dataCenter;
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            Boolean value2 = LIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean value3 = ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY.INSTANCE.getValue();
        Integer value4 = new SSettingKey<Integer>() { // from class: X.04U2
        }.getValue();
        if ((value4 != null && value4.intValue() == 0 && !zBooleanValue && !value3.booleanValue()) || !C940140aSn.LIZIZ() || PadConfigUtils.LIZJ() || LinkPanelUtilKt.LJIILIIL(null) || (dataCenter = LIZJ) == null || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            return false;
        }
        Boolean value5 = new SSettingKey<Boolean>() { // from class: X.0Or2
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        if (TextUtils.equals((CharSequence) dataCenter.get("user_distribution_source", ""), "chat") && !value5.booleanValue()) {
            return false;
        }
        IMediaReplayService iMediaReplayService = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class);
        if (iMediaReplayService != null && iMediaReplayService.isReplaySync(DataCenterExtensionsKt.room(dataCenter).getId())) {
            return false;
        }
        if ((dataCenter.get("data_live_mode", (String) LiveMode.VIDEO) == LiveMode.AUDIO && !zBooleanValue && !value3.booleanValue()) || !C07NN.LIZLLL(dataCenter).Dg(PaidSceneEnum.PAID_ROOM, null) || !C07NN.LIZLLL(dataCenter).hg(PaidInteractEntry.CONTROL_ENTRY_FLOAT_WINDOW)) {
            return false;
        }
        return true;
    }

    public static void LIZJ(boolean z, HashMap map) {
        Room room;
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            IInnerFloatWindowSceneInterceptor iInnerFloatWindowSceneInterceptor = (IInnerFloatWindowSceneInterceptor) ((Pair) it.next()).getFirst();
            if (iInnerFloatWindowSceneInterceptor != null && iInnerFloatWindowSceneInterceptor.canShow()) {
                C0CIT c0cit = new C0CIT(false);
                c0cit.LIZLLL = map;
                c0cit.LJ = z;
                DataCenter dataCenter = LIZJ;
                if (dataCenter != null) {
                    room = DataCenterExtensionsKt.room(dataCenter);
                } else {
                    room = null;
                }
                iInnerFloatWindowSceneInterceptor.showFloat(room, c0cit);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("first start of TAG: ");
                sb.append(iInnerFloatWindowSceneInterceptor.tag());
                String reason = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("show window for reason: ");
                sb2.append(reason);
                ALogger.i("InnerFloatWindowTracker", StringBuilderCache.release(sb2));
                return;
            }
        }
    }

    public static void LIZIZ(long j, String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            IInnerFloatWindowManager iInnerFloatWindowManager = (IInnerFloatWindowManager) it.next();
            if (iInnerFloatWindowManager != null && iInnerFloatWindowManager.LLLLIIL()) {
                iInnerFloatWindowManager.dismissFloatWindow(j, reason, z);
                C914040Zmh.LIZ(reason);
            }
        }
    }
}
