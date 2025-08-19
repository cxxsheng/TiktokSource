package com.bytedance.android.live.broadcast.permission;

import X.C04PG;
import X.C1419480mvv;
import X.C1419500mvx;
import X.C1419540mw1;
import X.C1634230sWI;
import X.C1887107Ko;
import X.C303170Bnk;
import X.C944660aa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419440mvr;
import X.InterfaceC1419470mvu;
import X.InterfaceC1419550mw2;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.BroadcastRoomApi;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastPermissionCheckManager {
    public final C1419480mvv LIZ;
    public final InterfaceC1419550mw2 LIZIZ;
    public WeakReference<Activity> LIZJ;
    public WeakReference<LifecycleOwner> LIZLLL;
    public Disposable LJ;
    public final List<InterfaceC1419470mvu> LJFF;

    public final void LIZIZ() {
        Iterator<T> it = this.LJFF.iterator();
        while (it.hasNext()) {
            ((InterfaceC1419470mvu) it.next()).destroy();
        }
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public final void LIZJ(InterfaceC1419440mvr interfaceC1419440mvr) {
        int i;
        int i2;
        int i3;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        BroadcastRoomApi broadcastRoomApi = (BroadcastRoomApi) LiveBroadcastBaseClient.LIZ(BroadcastRoomApi.class);
        GenerateApiMap generateApiMap = new GenerateApiMap();
        this.LIZ.LIZLLL.getClass();
        LifecycleOwner lifecycleOwner = null;
        generateApiMap.putIfNotNull(MiPushMessage.KEY_TITLE, null);
        this.LIZ.LIZLLL.getClass();
        generateApiMap.putIfNotNull("cover_uri", null);
        HashMap<String, String> map = generateApiMap.getMap();
        Intrinsics.checkNotNull(map);
        map.put("live_room_mode", "0");
        map.put("check_scene", this.LIZ.LIZJ);
        map.putAll(this.LIZ.LJI);
        LiveMode liveMode = this.LIZ.LIZIZ;
        if (liveMode == null) {
            i = -1;
        } else {
            i = C04PG.LIZ[liveMode.ordinal()];
        }
        int i4 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            map.put("live_room_mode", "2");
                            if (LivePluginProperties.LIVE_SETTING_COMMENT_OPEN.LIZ().booleanValue()) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            map.put("chat_auth", String.valueOf(i2));
                            if (LivePluginProperties.LIVE_SETTING_AUDIENCE_SHARE_OPEN.LIZ().booleanValue()) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            map.put("share_auth", String.valueOf(i3));
                            map.put("introduction", LivePluginProperties.LIVE_PREVIEW_MEDEA_INTRODUCTION.LIZ());
                            PreviewWidgetContext.H.getClass();
                            PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
                            if (previewWidgetContextLIZ == null || (interfaceC1162204ZtRl1 = previewWidgetContextLIZ.rl1()) == null || !interfaceC1162204ZtRl1.getValue().booleanValue()) {
                                i4 = 2;
                            }
                            map.put("digg_auth", String.valueOf(i4));
                            if (LivePluginProperties.LIVE_START_SYNC_XT_CHECKED.LIZ().booleanValue()) {
                                str = "douyin,xigua";
                            } else {
                                str = "douyin";
                            }
                            map.put("deliver", str);
                        }
                    } else {
                        map.put("screen_shot", ProfileManager.VERSION);
                        if (this.LIZ.LIZLLL == null) {
                            i4 = 0;
                        }
                        map.put("orientation", String.valueOf(i4));
                    }
                } else {
                    map.put("third_party", ProfileManager.VERSION);
                }
            } else {
                map.put("live_audio", ProfileManager.VERSION);
                map.put("live_room_mode", "3");
            }
        } else {
            map.put("acquaintance", ProfileManager.VERSION);
        }
        Observable<String> observableObserveOn = broadcastRoomApi.checkPermission(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        WeakReference<LifecycleOwner> weakReference = this.LIZLLL;
        if (weakReference != null) {
            lifecycleOwner = weakReference.get();
        }
        this.LJ = ((InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 170), 102), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, interfaceC1419440mvr, 19), 102));
    }

    public static void LIZ(BroadcastPermissionCheckManager broadcastPermissionCheckManager, int i) {
        if (i == 0) {
            broadcastPermissionCheckManager.LIZIZ.onSuccess();
        } else {
            broadcastPermissionCheckManager.LIZIZ.onFail(i);
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_PERMISSION_CHECK, null, null, null);
            c944660aa5LIZJ.LIZJ(String.valueOf(i));
            c944660aa5LIZJ.LIZ().LIZ();
        }
        broadcastPermissionCheckManager.LIZIZ();
        C1419540mw1 c1419540mw1 = C1419540mw1.a;
        c1419540mw1.getClass();
        C1419540mw1.b.clear();
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(c1419540mw1);
    }

    public BroadcastPermissionCheckManager(Activity activity, LifecycleOwner lifecycleOwner, C1419480mvv dataContext, InterfaceC1419550mw2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = dataContext;
        this.LIZIZ = callback;
        this.LIZJ = new WeakReference<>(activity);
        this.LIZLLL = new WeakReference<>(lifecycleOwner);
        this.LJFF = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1419470mvu() { // from class: X.0mvs
            @Override // X.InterfaceC1419470mvu
            public final void destroy() {
            }

            @Override // X.InterfaceC1419470mvu
            public final boolean LIZIZ(C1419480mvv dataContext2) {
                Intrinsics.checkNotNullParameter(dataContext2, "dataContext");
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{20054, 20061, 30010}).contains(Integer.valueOf(dataContext2.LIZ));
            }

            @Override // X.InterfaceC1419470mvu
            public final void LIZ(WeakReference<Activity> weakReference, WeakReference<LifecycleOwner> weakReference2, C1419480mvv dataContext2, InterfaceC1419440mvr callback2) {
                String str;
                Intrinsics.checkNotNullParameter(dataContext2, "dataContext");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                if (weakReference != null && weakReference.get() != null) {
                    IHostVerify iHostVerify = (IHostVerify) ServiceManager.LJIIJ(IHostVerify.class);
                    Activity activity2 = weakReference.get();
                    String str2 = dataContext2.LJ;
                    Bundle bundle = new Bundle();
                    if (dataContext2.LIZIZ == LiveMode.THIRD_PARTY) {
                        str = "obs";
                    } else {
                        str = "show";
                    }
                    bundle.putString("live_type", str);
                    bundle.putBoolean("use_new_cert_api", C1408580meL.LIZ);
                    iHostVerify.verifyForStartLive(activity2, 109, str2, bundle, (InterfaceC1417500msj) new C1419420mvp(dataContext2.LIZ, dataContext2, callback2));
                }
            }
        }, new C1419500mvx(), new InterfaceC1419470mvu() { // from class: X.0mvt
            @Override // X.InterfaceC1419470mvu
            public final void destroy() {
            }

            @Override // X.InterfaceC1419470mvu
            public final boolean LIZIZ(C1419480mvv dataContext2) {
                Intrinsics.checkNotNullParameter(dataContext2, "dataContext");
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4003025, 4003033}).contains(Integer.valueOf(dataContext2.LIZ));
            }

            @Override // X.InterfaceC1419470mvu
            public final void LIZ(WeakReference<Activity> weakReference, WeakReference<LifecycleOwner> weakReference2, C1419480mvv dataContext2, InterfaceC1419440mvr callback2) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(dataContext2, "dataContext");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                if (weakReference != null && weakReference.get() != null) {
                    IHostVerify iHostVerify = (IHostVerify) ServiceManager.LJIIJ(IHostVerify.class);
                    Activity activity2 = weakReference.get();
                    String str3 = dataContext2.LJ;
                    Bundle bundle = new Bundle();
                    if (dataContext2.LIZIZ == LiveMode.THIRD_PARTY) {
                        str = "obs";
                    } else {
                        str = "show";
                    }
                    bundle.putString("live_type", str);
                    int i = dataContext2.LIZ;
                    if (i != 4003025) {
                        if (i != 4003033) {
                            str2 = "";
                        } else {
                            str2 = "risk_live_take";
                        }
                    } else {
                        str2 = "e_commerce_live";
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        bundle.putString("enter_from", str2);
                    }
                    bundle.putBoolean("use_new_cert_api", C1408580meL.LIZ);
                    iHostVerify.verifyForStartLive(activity2, 109, str3, bundle, (InterfaceC1417500msj) new C1419420mvp(dataContext2.LIZ, dataContext2, callback2));
                }
            }
        });
    }
}
