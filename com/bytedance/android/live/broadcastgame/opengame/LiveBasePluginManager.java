package com.bytedance.android.live.broadcastgame.opengame;

import X.C1428370nAG;
import X.C1431240nEt;
import X.C1431250nEu;
import X.C1459440nyN;
import X.C1462550o3O;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1464710o6s;
import X.C1465020o7N;
import X.C1465030o7O;
import X.C1465040o7P;
import X.C1465050o7Q;
import X.C1465130o7Y;
import X.C1465170o7c;
import X.C1465310o7q;
import X.C1465630o8M;
import X.C1859907Ac;
import X.InterfaceC1162304Zu;
import X.InterfaceC1464760o6x;
import X.InterfaceC1465010o7M;
import X.InterfaceC1465120o7X;
import X.InterfaceC1465420o81;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import android.view.Surface;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcastgame.InteractGameService;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.control.report.ReportPicUploader;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.view.InteractivePlayStartIntroLynxDialog;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class LiveBasePluginManager implements InterfaceC1464760o6x, InterfaceC1465420o81 {
    public final /* synthetic */ C1428370nAG a;
    public final Context b;
    public final DataCenter c;
    public final long d;
    public final ViewGroup e;
    public InterfaceC1465010o7M f;
    public String g;
    public final C1465030o7O h;
    public final C1465130o7Y i;
    public final Lazy j;
    public InterfaceC1465120o7X k;

    public final void LIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.LIZ(disposable);
    }

    @Override // X.InterfaceC1465420o81
    public final void LJFF() {
    }

    @Override // X.InterfaceC1465460o85
    public final void LJII(String str, String str2, String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
    }

    @Override // X.InterfaceC1465460o85
    public final void LJIIJ(File file, String str) {
    }

    @Override // X.InterfaceC1464760o6x
    public void LJIIJJI(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public abstract InterfaceC1465010o7M LJIILIIL(Context context, long j, DataCenter dataCenter, C1465030o7O c1465030o7O, PluginType pluginType);

    @Override // X.InterfaceC1464760o6x
    public final void LJIIL() {
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.LIZ();
        }
    }

    public void onStop() {
        this.g = null;
        this.f = null;
    }

    @Override // X.InterfaceC1464760o6x
    public final void stopGameCastToAudience() {
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.stopGameCastToAudience();
        }
    }

    @Override // X.InterfaceC1464760o6x
    public final String LJIIIIZZ() {
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            return interfaceC1465010o7M.LJ();
        }
        return null;
    }

    public final Room LJIILJJIL() {
        return (Room) this.j.getValue();
    }

    @Override // X.InterfaceC1464760o6x
    public final String getGameCategory() {
        PluginContext context;
        BootInfoService bootInfoService;
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null && (context = interfaceC1465010o7M.getContext()) != null && (bootInfoService = (BootInfoService) context.getService(BootInfoService.class)) != null) {
            return bootInfoService.LJ();
        }
        return "";
    }

    public final void LJIILL() {
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1859907Ac.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableSubscribe = RxUtilKt.LJ(observableLIZIZ).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 518), 247), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 519), 247));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZ(disposableSubscribe);
    }

    @Override // X.InterfaceC1464760o6x
    public void onDestroy() {
        ReportPicUploader.LIZJ.clear();
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.LIZIZ("on destroy");
        }
        C1465130o7Y c1465130o7Y = this.i;
        OpenPlatformBaseDebugger openPlatformBaseDebugger = c1465130o7Y.LIZIZ;
        if (openPlatformBaseDebugger != null) {
            openPlatformBaseDebugger.releaseDebug();
        }
        c1465130o7Y.LIZIZ = null;
        c1465130o7Y.LIZ = false;
        this.f = null;
        this.g = null;
        C1465030o7O c1465030o7O = this.h;
        c1465030o7O.getClass();
        C1465310o7q.LJI("销毁游戏IM", "");
        IMessageManager iMessageManager = c1465030o7O.LIZLLL;
        if (iMessageManager != null) {
            iMessageManager.release();
        }
        C1465040o7P.LIZ = 0;
        InteractGameLocalStatusUtils.LIZJ("in_game_cast", String.valueOf(false));
        this.a.LIZIZ();
    }

    @Override // X.InterfaceC1464760o6x
    public final void LIZJ(boolean z) {
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.LIZJ(z);
        }
    }

    @Override // X.InterfaceC1464760o6x
    public final void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.LIZIZ(reason);
        }
        this.f = null;
        this.g = null;
        C1465040o7P.LIZ = 0;
    }

    @Override // X.InterfaceC1464760o6x
    public final void LJI(C1463530o4y gameItem) {
        String strLIZIZ;
        String strLIZIZ2;
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start intro dialog, game name: ");
        sb.append(gameItem.b);
        sb.append(", appId: ");
        C1464280o6B c1464280o6BLIZ = gameItem.LIZ();
        if (c1464280o6BLIZ == null || (strLIZIZ = c1464280o6BLIZ.LIZIZ()) == null) {
            strLIZIZ = "null";
        }
        sb.append(strLIZIZ);
        objArr[0] = StringBuilderCache.release(sb);
        C1465310o7q.LJFF("LiveBasePluginManager", objArr);
        LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
        C1464280o6B c1464280o6BLIZ2 = gameItem.LIZ();
        if (c1464280o6BLIZ2 == null || (strLIZIZ2 = c1464280o6BLIZ2.LIZIZ()) == null) {
            strLIZIZ2 = "";
        }
        C1459440nyN c1459440nyN = ReportPicUploader.LIZJ.get(strLIZIZ2);
        Long lValueOf = null;
        if (c1459440nyN != null) {
            C1465310o7q.LJFF("LiveBasePluginManager", "startPluginWithIntroduction: game is in black list, cancel start");
            ToastUtil.centerToast(R.string.__res_0x7f11a94b);
            String str = gameItem.b;
            C1464280o6B c1464280o6BLIZ3 = gameItem.LIZ();
            if (c1464280o6BLIZ3 != null) {
                lValueOf = Long.valueOf(c1464280o6BLIZ3.LJIILL());
            }
            C1462550o3O.LJ(str, String.valueOf(lValueOf), c1459440nyN.LIZ, c1459440nyN.LIZIZ, DataCenterExtensionsKt.isAnchor(this.c, false));
            return;
        }
        C1465020o7N c1465020o7N = new C1465020o7N(this.b, gameItem, this, this.c);
        AFLambdaS328S0000000_30 fallback = AFLambdaS328S0000000_30.get$arr$(194);
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        InterfaceC1464760o6x interfaceC1464760o6x = c1465020o7N.LIZLLL;
        if (interfaceC1464760o6x != null) {
            Context context = c1465020o7N.LIZ;
            DataCenter dataCenter = c1465020o7N.LIZJ;
            C1463530o4y gameItem2 = c1465020o7N.LIZIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            Intrinsics.checkNotNullParameter(gameItem2, "gameItem");
            new InteractivePlayStartIntroLynxDialog(context, gameItem2, interfaceC1464760o6x, dataCenter).LJFF(fallback, null);
            return;
        }
        fallback.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:3:0x0007, B:6:0x0013, B:8:0x001b, B:46:0x009c, B:48:0x00ae, B:49:0x0104, B:50:0x010a, B:10:0x0023, B:16:0x0038, B:25:0x0052, B:27:0x005b, B:29:0x0061, B:30:0x0063, B:32:0x0067, B:34:0x006d, B:36:0x0071, B:37:0x0077, B:39:0x007b, B:40:0x007d, B:42:0x0081, B:44:0x0087, B:45:0x0089, B:22:0x004a, B:19:0x0041), top: B:59:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:3:0x0007, B:6:0x0013, B:8:0x001b, B:46:0x009c, B:48:0x00ae, B:49:0x0104, B:50:0x010a, B:10:0x0023, B:16:0x0038, B:25:0x0052, B:27:0x005b, B:29:0x0061, B:30:0x0063, B:32:0x0067, B:34:0x006d, B:36:0x0071, B:37:0x0077, B:39:0x007b, B:40:0x007d, B:42:0x0081, B:44:0x0087, B:45:0x0089, B:22:0x004a, B:19:0x0041), top: B:59:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C1859907Ac r8) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager.LJIILLIIL(X.07Ac):void");
    }

    @Override // X.InterfaceC1464760o6x
    public void LIZLLL(String str, Map<String, String> map) {
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.LJIIIZ(map);
        }
    }

    @Override // X.InterfaceC1465460o85
    public final void onDownloadProgress(String str, int i) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (Intrinsics.areEqual(this.g, str)) {
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactGameContextLIZJ.f.LIZ(interactGameContextLIZJ, InteractGameContext.p[4])) != null) {
                interfaceC1162304Zu.setValue(new C1465050o7Q(i));
            }
        }
    }

    @Override // X.InterfaceC1464760o6x
    public final void notifyStartLinkCastResult(boolean z, Surface surface, int i) {
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.notifyStartLinkCastResult(z, surface, i);
        }
    }

    public LiveBasePluginManager(Context context, DataCenter dataCenter, long j, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.a = new C1428370nAG();
        this.b = context;
        this.c = dataCenter;
        this.d = j;
        this.e = containerView;
        this.h = new C1465030o7O(context, j);
        this.i = new C1465130o7Y();
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(19));
        InteractGameService.Companion.getClass();
        C1464710o6s c1464710o6s = (C1464710o6s) InteractGameService.diComponent;
        c1464710o6s.getClass();
        InterfaceC1465120o7X interfaceC1465120o7X = c1464710o6s.LIZ.LJ.get();
        this.k = interfaceC1465120o7X;
        if (interfaceC1465120o7X != null) {
            interfaceC1465120o7X.LIZ();
        }
        LJIILL();
    }

    @Override // X.InterfaceC1464760o6x
    public void LJIIIZ(long j, String appId, String str, Map<String, ? extends Object> params, boolean z, boolean z2) {
        String string;
        C1463530o4y c1463530o4y;
        String str2;
        C1464280o6B c1464280o6BLIZ;
        String schema = str;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(params, "params");
        LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
        C1459440nyN c1459440nyN = ReportPicUploader.LIZJ.get(appId);
        Object customField = null;
        if (c1459440nyN != null) {
            C1465310o7q.LJFF("LiveBasePluginManager", "startPlugin: game is in black list, cancel start");
            ToastUtil.centerToast(R.string.__res_0x7f11a94b);
            Object obj = params.get("game");
            if (obj instanceof C1463530o4y) {
                c1463530o4y = (C1463530o4y) obj;
            } else {
                c1463530o4y = null;
            }
            if (c1463530o4y != null) {
                str2 = c1463530o4y.b;
            } else {
                str2 = null;
            }
            String strValueOf = String.valueOf(str2);
            if (c1463530o4y != null && (c1464280o6BLIZ = c1463530o4y.LIZ()) != null) {
                customField = Long.valueOf(c1464280o6BLIZ.LJIILL());
            }
            C1462550o3O.LJ(strValueOf, String.valueOf(customField), c1459440nyN.LIZ, c1459440nyN.LIZIZ, DataCenterExtensionsKt.isAnchor(this.c, false));
            return;
        }
        C1465310o7q.LJFF("LiveBasePluginManager", "start plugin, appId: ", appId, ", schema: ", schema);
        if (C1431250nEu.LIZ(schema)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("&version_type=debug&tech_type=13");
            schema = StringBuilderCache.release(sb);
        } else {
            LiveSchemaInfo liveSchemaInfo = LiveSchemaInfo.Companion.parse(schema);
            if (liveSchemaInfo != null) {
                customField = liveSchemaInfo.getCustomField("needPerformance");
            }
            if (Intrinsics.areEqual(customField, ProfileManager.VERSION)) {
                string = UriUtils.removeQueryParameter(UriUtils.removeQueryParameter(UriUtils.removeQueryParameter(Uri.parse(schema), "needPerformance"), "report_id"), "live_app_version").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = schema;
            }
            if (C1465170o7c.LIZ(string, appId)) {
                C1465310o7q.LJ("LiveBasePluginManager", "schema is invalid, appId: ", appId, ", schema: ", string);
                ToastUtil.centerToast(R.string.__res_0x7f11a83d);
                OpenPlatformMonitorUtils.LJIILJJIL(params, new C1465630o8M(LJIILJJIL(), null, 6), 1);
                return;
            }
            OpenPlatformMonitorUtils.LJIILJJIL(params, new C1465630o8M(LJIILJJIL(), null, 6), 0);
        }
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if (interfaceC1465010o7M != null) {
            interfaceC1465010o7M.LIZIZ("start another plugin");
        }
        PluginType.Companion.getClass();
        PluginType pluginTypeLIZ = C1431240nEt.LIZ(schema);
        if (pluginTypeLIZ == null) {
            C1465310o7q.LJFF("LiveBasePluginManager", "pluginType is null");
            ToastUtil.centerToast(R.string.__res_0x7f11a83d);
            return;
        }
        if (this.d == 0) {
            C1465310o7q.LJ("LiveBasePluginManager", "roomid is null");
            return;
        }
        C1465310o7q.LJFF("LiveBasePluginManager", "update js sdk");
        this.g = appId;
        C1465310o7q.LJFF("LiveBasePluginManager", "create runtime");
        this.f = LJIILIIL(this.b, this.d, this.c, this.h, pluginTypeLIZ);
        C1465310o7q.LJFF("LiveBasePluginManager", "do start plugin");
        InterfaceC1465010o7M interfaceC1465010o7M2 = this.f;
        if (interfaceC1465010o7M2 != null) {
            interfaceC1465010o7M2.LJIIIIZZ(schema, pluginTypeLIZ, params, z2, this);
        }
    }
}
