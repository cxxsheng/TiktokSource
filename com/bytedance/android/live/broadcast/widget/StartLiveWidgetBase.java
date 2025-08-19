package com.bytedance.android.live.broadcast.widget;

import X.AbstractC1421000myN;
import X.AnonymousClass0284;
import X.AnonymousClass0632;
import X.AnonymousClass0671;
import X.C07E8;
import X.C0H50;
import X.C0QCN;
import X.C1134404Pb;
import X.C12M5;
import X.C1408580meL;
import X.C1416480mr5;
import X.C1416500mr7;
import X.C1416660mrN;
import X.C1417230msI;
import X.C1420910myE;
import X.C1422750n1C;
import X.C1439740nSb;
import X.C1440830nUM;
import X.C1441520nVT;
import X.C1445030nb8;
import X.C1445510nbu;
import X.C1445710ncE;
import X.C1445880ncV;
import X.C1448250ngK;
import X.C1448580ngr;
import X.C1448770nhA;
import X.C1450620nk9;
import X.C1454900nr3;
import X.C1596210rWy;
import X.C1901330zT6;
import X.C2359291HGy;
import X.C289910BHu;
import X.C915090ZoO;
import X.C936910aNa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1417500msj;
import X.InterfaceC1447940nfp;
import X.InterfaceC1591300rP3;
import Y.ACListenerS13S1201000_30;
import Y.ACListenerS61S1200000_30;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.BroadcastRoomApi;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.VerifyResultEnum;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveAction;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveCostMonitor;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.model.Challenge;
import com.bytedance.android.live.broadcast.monitor.BroadcastCreateRoomApiMonitor;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.StreamHeapOptConfig;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_BROADCAST_CUSTOM_TOAST;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public abstract class StartLiveWidgetBase extends AbstractC1421000myN {
    public static final /* synthetic */ KProperty<Object>[] E;
    public PreviewAudioInteractModeViewModel C;
    public EffectLivePreviewActivityProxy q;
    public C1445510nbu r;

    /* renamed from: t, reason: collision with root package name */
    public Intent f5703t;
    public long v;
    public InterfaceC1447940nfp x;
    public C0QCN y;
    public final boolean s = true;
    public final String u = "";
    public String w = "live_take_page";
    public final Lazy z = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy A = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
    public final Lazy B = IPreviewWidget.DefaultImpls.LIZIZ(this, C1420910myE.class);
    public final Lazy D = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 62));

    public abstract void Hh();

    public abstract String Kh();

    public String Lh() {
        return null;
    }

    public InterfaceC1417500msj Qh() {
        return null;
    }

    public boolean Uh() {
        return true;
    }

    public abstract void ai(String str, Room room, LiveMode liveMode, Challenge challenge, String str2, boolean z);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a146";
    }

    public void oi() {
    }

    @Override // X.AbstractC1421000myN, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x033f A[Catch: Exception -> 0x0395, all -> 0x0725, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x038b A[Catch: Exception -> 0x0395, all -> 0x0725, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03e7 A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x045e A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04d2 A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0506 A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x050f A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0556 A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05a9 A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05cb A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05fc A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x060d A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0623 A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x068d A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06d4 A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x071d A[Catch: all -> 0x0725, Exception -> 0x0728, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0732 A[Catch: Exception -> 0x079f, all -> 0x091c, TRY_ENTER, TryCatch #17 {Exception -> 0x079f, all -> 0x091c, blocks: (B:136:0x03b1, B:272:0x0732, B:274:0x0738, B:276:0x0748, B:278:0x074e, B:280:0x0752, B:287:0x077a, B:291:0x0793, B:281:0x0756), top: B:395:0x03b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0761 A[Catch: Exception -> 0x0861, all -> 0x0865, TRY_ENTER, TryCatch #0 {all -> 0x0865, blocks: (B:57:0x01a5, B:63:0x01de, B:68:0x0208, B:90:0x02b8, B:93:0x02ce, B:98:0x02dd, B:99:0x02e9, B:100:0x02ef, B:101:0x02f1, B:106:0x0313, B:113:0x0331, B:116:0x0344, B:123:0x035d, B:128:0x0378, B:133:0x0398, B:146:0x03d5, B:154:0x0402, B:162:0x044c, B:165:0x0491, B:168:0x04d4, B:179:0x0502, B:182:0x050b, B:185:0x0516, B:191:0x054c, B:195:0x055e, B:201:0x05a3, B:214:0x05cf, B:219:0x05f3, B:223:0x0606, B:227:0x0617, B:228:0x061c, B:234:0x063b, B:243:0x0662, B:244:0x0685, B:245:0x0687, B:252:0x069f, B:263:0x070c, B:270:0x072b, B:283:0x0764, B:284:0x0770, B:285:0x0772, B:289:0x077e, B:294:0x07a2, B:282:0x0761, B:262:0x0702, B:67:0x0201, B:62:0x01d1), top: B:371:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x077a A[Catch: Exception -> 0x079f, all -> 0x091c, TRY_ENTER, TryCatch #17 {Exception -> 0x079f, all -> 0x091c, blocks: (B:136:0x03b1, B:272:0x0732, B:274:0x0738, B:276:0x0748, B:278:0x074e, B:280:0x0752, B:287:0x077a, B:291:0x0793, B:281:0x0756), top: B:395:0x03b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0793 A[Catch: Exception -> 0x079f, all -> 0x091c, TRY_ENTER, TRY_LEAVE, TryCatch #17 {Exception -> 0x079f, all -> 0x091c, blocks: (B:136:0x03b1, B:272:0x0732, B:274:0x0738, B:276:0x0748, B:278:0x074e, B:280:0x0752, B:287:0x077a, B:291:0x0793, B:281:0x0756), top: B:395:0x03b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0818 A[Catch: Exception -> 0x085d, all -> 0x091a, TryCatch #8 {Exception -> 0x085d, blocks: (B:295:0x07b9, B:297:0x07f7, B:299:0x07fd, B:301:0x0804, B:304:0x0825, B:303:0x0818), top: B:384:0x07b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x08a2 A[Catch: all -> 0x091a, TryCatch #13 {all -> 0x091a, blocks: (B:331:0x0869, B:333:0x08a2, B:334:0x08a6, B:295:0x07b9, B:297:0x07f7, B:299:0x07fd, B:301:0x0804, B:304:0x0825, B:303:0x0818), top: B:384:0x07b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0927  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x030a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x03a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x02b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d1 A[Catch: all -> 0x0865, Exception -> 0x0868, TRY_ENTER, TryCatch #0 {all -> 0x0865, blocks: (B:57:0x01a5, B:63:0x01de, B:68:0x0208, B:90:0x02b8, B:93:0x02ce, B:98:0x02dd, B:99:0x02e9, B:100:0x02ef, B:101:0x02f1, B:106:0x0313, B:113:0x0331, B:116:0x0344, B:123:0x035d, B:128:0x0378, B:133:0x0398, B:146:0x03d5, B:154:0x0402, B:162:0x044c, B:165:0x0491, B:168:0x04d4, B:179:0x0502, B:182:0x050b, B:185:0x0516, B:191:0x054c, B:195:0x055e, B:201:0x05a3, B:214:0x05cf, B:219:0x05f3, B:223:0x0606, B:227:0x0617, B:228:0x061c, B:234:0x063b, B:243:0x0662, B:244:0x0685, B:245:0x0687, B:252:0x069f, B:263:0x070c, B:270:0x072b, B:283:0x0764, B:284:0x0770, B:285:0x0772, B:289:0x077e, B:294:0x07a2, B:282:0x0761, B:262:0x0702, B:67:0x0201, B:62:0x01d1), top: B:371:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0201 A[Catch: all -> 0x0865, Exception -> 0x0868, TRY_ENTER, TryCatch #0 {all -> 0x0865, blocks: (B:57:0x01a5, B:63:0x01de, B:68:0x0208, B:90:0x02b8, B:93:0x02ce, B:98:0x02dd, B:99:0x02e9, B:100:0x02ef, B:101:0x02f1, B:106:0x0313, B:113:0x0331, B:116:0x0344, B:123:0x035d, B:128:0x0378, B:133:0x0398, B:146:0x03d5, B:154:0x0402, B:162:0x044c, B:165:0x0491, B:168:0x04d4, B:179:0x0502, B:182:0x050b, B:185:0x0516, B:191:0x054c, B:195:0x055e, B:201:0x05a3, B:214:0x05cf, B:219:0x05f3, B:223:0x0606, B:227:0x0617, B:228:0x061c, B:234:0x063b, B:243:0x0662, B:244:0x0685, B:245:0x0687, B:252:0x069f, B:263:0x070c, B:270:0x072b, B:283:0x0764, B:284:0x0770, B:285:0x0772, B:289:0x077e, B:294:0x07a2, B:282:0x0761, B:262:0x0702, B:67:0x0201, B:62:0x01d1), top: B:371:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c8 A[Catch: Exception -> 0x02da, all -> 0x0725, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d2 A[Catch: Exception -> 0x02da, all -> 0x0725, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0725, blocks: (B:26:0x00c9, B:28:0x00cf, B:30:0x00ea, B:31:0x00ee, B:33:0x0111, B:34:0x0115, B:36:0x0126, B:37:0x012a, B:59:0x01bf, B:61:0x01c3, B:65:0x01f1, B:70:0x0218, B:74:0x023d, B:76:0x0250, B:79:0x027d, B:80:0x0282, B:82:0x0295, B:84:0x02a3, B:85:0x02ae, B:92:0x02c8, B:95:0x02d2, B:103:0x030a, B:105:0x030e, B:108:0x031e, B:110:0x0324, B:112:0x032c, B:115:0x033f, B:118:0x034a, B:120:0x0350, B:122:0x0358, B:125:0x0363, B:127:0x0369, B:130:0x038b, B:135:0x03a6, B:138:0x03b7, B:140:0x03c7, B:141:0x03c9, B:148:0x03e7, B:150:0x03f7, B:151:0x03fb, B:158:0x0414, B:159:0x043b, B:161:0x0441, B:164:0x045e, B:167:0x04d2, B:170:0x04e1, B:172:0x04e7, B:174:0x04f1, B:176:0x04f7, B:178:0x04fd, B:181:0x0506, B:184:0x050f, B:187:0x0523, B:193:0x0556, B:197:0x0582, B:203:0x05a9, B:205:0x05b1, B:207:0x05b9, B:208:0x05c1, B:212:0x05cb, B:216:0x05e2, B:218:0x05ee, B:221:0x05fc, B:225:0x060d, B:230:0x0623, B:232:0x0629, B:233:0x0634, B:236:0x0649, B:238:0x0653, B:240:0x065b, B:242:0x065f, B:247:0x068d, B:249:0x0695, B:250:0x0699, B:255:0x06d4, B:265:0x071d, B:259:0x06e7, B:261:0x06f5, B:199:0x0593), top: B:373:0x00c9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ki(final com.bytedance.android.livesdkapi.depend.model.live.Room r19, com.bytedance.android.live.broadcast.model.Challenge r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase.ki(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.live.broadcast.model.Challenge, boolean):void");
    }

    private final Dialog Mh() {
        return (Dialog) this.D.getValue();
    }

    public final StartLiveEventViewModel Nh() {
        return (StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.A, this, E[1]);
    }

    public final StartLiveViewModel Oh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.z, this, E[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        getCompositeDisposable().dispose();
    }

    public String Jh() throws Resources.NotFoundException {
        String string = this.context.getResources().getString(R.string.__res_0x7f1194c1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean Wh() {
        Pair<Integer, Integer> value = Oh().rl1().getValue();
        if (value == null || value.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final void pi() {
        boolean z;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.PREVIEW_HAS_SELECTED_STICKER;
        if (Jg().el1().getValue() != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public final void Ih() {
        final StreamHeapOptConfig value = AnonymousClass0632.LIZ.getValue();
        if (C0H50.LIZ() > 500.0d && Jg().gl1().getValue() == LiveMode.VIDEO && value.getEnable()) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.1I1v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (value.isV2()) {
                        HeapGCOptimizerV2.optimize(this.context, value.getTriggerGCValue(), value.getDiffGCValue(), value.getExpandHeapValue());
                    } else {
                        HeapGCOptimizer.optimize(this.context, value.getMinFreeRatio(), value.getMaxFreeRatio(), value.getForegroundMulRatio());
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Vh() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Oh().Vl1().LIZ(new ALambdaS914S0100000_30(objectRef, (Ref.ObjectRef<String>) 492));
        String str = (String) objectRef.element;
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public final void ui() {
        if (Mh().isShowing()) {
            ALogger.e("StartLiveWidget", "dismiss dialog realStartLive finally");
            Mh().dismiss();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dismiss loading, finally: ");
            sb.append(System.currentTimeMillis());
            ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
        }
    }

    public final void vi() {
        if (!Mh().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Mh());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show loading: ");
            sb.append(System.currentTimeMillis());
            ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
            this.v = SystemClock.uptimeMillis();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StartLiveWidgetBase.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StartLiveWidgetBase.class, "startLiveEventViewModel", "getStartLiveEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StartLiveWidgetBase.class, "previewSelectTitleContext", "getPreviewSelectTitleContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewSelectTitleContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        C1448250ngK proxy = new InterfaceC1591300rP3() { // from class: X.0ngK
            @Override // X.InterfaceC1591300rP3
            public final boolean LIZ(String uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveActionHandler.class);
                Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                boolean zHandle = ((IBaseLiveActionHandler) iServiceLJIIJ).handle(C1621630sBy.LJI(), uri);
                if (!zHandle) {
                    TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on message schema jump failed for schema :\n");
                    sb.append(uri);
                    TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
                }
                return zHandle;
            }
        };
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        ((HashMap) C1596210rWy.LJI.LIZ).put(InterfaceC1591300rP3.class, proxy);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        Disposable disposableSubscribe;
        super.onCreate();
        BroadcastService.Companion.getClass();
        C1439740nSb c1439740nSbLIZJ = ((C1454900nr3) BroadcastService.diComponent).LIZJ();
        this.x = c1439740nSbLIZJ.LIZ.LJFF.get();
        this.y = c1439740nSbLIZJ.LIZ.LJIIJ.get();
        Sh(Oh());
        ((LiveData) Nh().i.getValue()).observe(this, new AObjectS167S0100000_30(this, 30));
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1417230msI.class);
        if (observableLIZIZ != null && (disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 493), 225))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }

    public void Fh() {
        List<Class> allLiveActivity;
        if (Th(Jg().gl1().getValue())) {
            return;
        }
        if (Jg().pl1().getValue().booleanValue() && (allLiveActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllLiveActivity()) != null) {
            Iterator<T> it = allLiveActivity.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((Class) next).isInstance(C1901330zT6.LIZ(this.context))) {
                    if (next != null) {
                        ALogger.i(LLIZ(), "finish activity by fragment.");
                        Nh().al1().postValue(1);
                        return;
                    }
                }
            }
        }
        ALogger.i(LLIZ(), "finish activity direct.");
        if (C1445030nb8.LIZ()) {
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ((Activity) context).finish();
        } else {
            if (C1440830nUM.LIZJ() && !(this instanceof C1445710ncE)) {
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
                Context context2 = this.context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                iHostBusiness.finishVideoRecordPage((Activity) context2);
                return;
            }
            Context context3 = this.context;
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ((Activity) context3).finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wi() {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase.wi():void");
    }

    public void si(String str) {
        Oh().mk1();
    }

    public static boolean Ch(Room room) {
        return "2".equals(room.anchorAbMap.get("audience_linkmic_continue"));
    }

    public final boolean Th(LiveMode liveMode) {
        if (Jg().pl1().getValue().booleanValue() && !liveMode.isStreamingBackground) {
            return true;
        }
        return false;
    }

    public final boolean Eh(Room room) {
        C1445510nbu c1445510nbu;
        LiveMode value = Jg().gl1().getValue();
        int i = C1134404Pb.LIZ[value.ordinal()];
        if (i != 2 && i != 3) {
            if (i == 4 && (((c1445510nbu = this.r) != null && c1445510nbu.LIZ != 1) || room.getStreamType() != value)) {
                return false;
            }
        } else if (room.getStreamType() != value) {
            return false;
        }
        return true;
    }

    public static void ci(Room room) {
        if (!((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).isNeedProtectUnderage()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString());
        map.put("room_id", Long.valueOf(room.getId()));
        map.put("anchor_id", room.getOwnerUserIdString());
        C936910aNa.LJII("ttlive_teen_open_live_room_success", 0, map);
    }

    public Bundle Dh(String str) {
        String str2;
        String authTypeStr;
        Bundle bundle = new Bundle();
        if (Jg().gl1().getValue() == LiveMode.THIRD_PARTY) {
            str2 = "obs";
        } else {
            str2 = "show";
        }
        bundle.putString("live_type", str2);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("enter_from", str);
        }
        bundle.putBoolean("use_new_cert_api", C1408580meL.LIZ);
        PermissionResult value = Jg().ol1().getValue();
        if (value != null && (authTypeStr = value.getAuthTypeStr()) != null) {
            bundle.putString("account_type", authTypeStr);
        }
        return bundle;
    }

    public void Sh(StartLiveViewModel context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Disposable disposableSubscribe = context.Xl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 490), 225));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        Disposable disposableSubscribe2 = context.getRoom().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 491), 225));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        Disposable disposableSubscribe3 = ((InterfaceC1162204Zt) context.V.LIZ(context, StartLiveViewModel.B4[42])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS890S0100000_6(this, 59), 225));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe3);
    }

    public final void onRequestRecordPermissionEvent(Intent intent) {
        LiveMode value;
        if (intent == null) {
            return;
        }
        C1448770nhA.LIZJ = SystemClock.uptimeMillis();
        C1448580ngr.LIZLLL = SystemClock.uptimeMillis();
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.PERMISSION_DIALOG_SHOW);
        C1445880ncV.LIZLLL = SystemClock.elapsedRealtime() - C1445880ncV.LJFF;
        C1445880ncV.LJFF = 0L;
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", MapsKt__MapsKt.mapOf(TuplesKt.to("action_name", "system_alert_show"), TuplesKt.to("first_part_duration", String.valueOf(C1445880ncV.LIZLLL)), TuplesKt.to("time_stamp", String.valueOf(SystemClock.elapsedRealtime()))), new Object[0]);
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Oh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        CoreLinkTrace.LJIIIIZZ(value, "game_broadcast_core_trace_show_permission");
        startActivityForResult(intent, 20001);
    }

    public final void qi(ApiServerException apiServerException) {
        String value;
        String str;
        int i = 3;
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new LiveMode[]{LiveMode.AUDIO, LiveMode.SCREEN_RECORD, LiveMode.THIRD_PARTY}).contains(Jg().gl1().getValue()) && (value = C915090ZoO.LIZ.getValue()) != null && value.length() != 0) {
            int i2 = C1134404Pb.LIZ[Jg().gl1().getValue().ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        str = "error";
                    } else {
                        str = "pc_live";
                    }
                } else {
                    str = "screen_live";
                }
            } else {
                str = "audio_live";
            }
            switch (apiServerException.getErrorCode()) {
                case 4003029:
                case 4003060:
                    i = 2;
                    break;
                case 4003031:
                case 4003061:
                    break;
                default:
                    i = -1;
                    break;
            }
            String string = Uri.parse(Uri.parse(value).getQueryParameter("url")).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, str).appendQueryParameter("apply_status", String.valueOf(i)).appendQueryParameter("enter_from", Kh()).build().toString();
            Uri uri = Uri.parse(value);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            String string2 = AnonymousClass0284.LIZ(uri, string).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(this.context, string2);
        }
    }

    public final void bi(Room room) {
        Object objValueOf;
        long id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on room change, enter: ");
        sb.append(System.currentTimeMillis());
        sb.append(",this:[");
        sb.append(hashCode());
        sb.append("],roomId:");
        if (room != null) {
            objValueOf = Long.valueOf(room.getId());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
        boolean z = true;
        if (!Room.isValid(room)) {
            if (Mh().isShowing()) {
                ALogger.e(LLIZ(), "dismiss dialog onRoomChange");
                Mh().dismiss();
            }
            IllegalStateException illegalStateException = new IllegalStateException("invalid room");
            ExceptionUtils.handleException(this.context, illegalStateException, Jh());
            if (Jg().gl1().getValue() != LiveMode.AUDIO) {
                z = false;
            }
            BroadcastCreateRoomApiMonitor.LJIIZILJ(z, illegalStateException);
            TimeCostUtil.LIZ(TimeCostUtil.Tag.CreateLive);
            LiveBroadcastBaseMonitor.LIZJ();
        } else {
            C0QCN c0qcn = this.y;
            if (c0qcn != null) {
                c0qcn.LLILLJJLI("live_take_detail");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on room change, #1: ");
            sb2.append(System.currentTimeMillis());
            ALogger.d("LiveUxTracer", StringBuilderCache.release(sb2));
            C0QCN c0qcn2 = this.y;
            if (c0qcn2 != null) {
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                c0qcn2.LLIILZL(id);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("on room change, #2: ");
            sb3.append(System.currentTimeMillis());
            ALogger.d("LiveUxTracer", StringBuilderCache.release(sb3));
            EffectLivePreviewActivityProxy effectLivePreviewActivityProxy = this.q;
            if (effectLivePreviewActivityProxy != null) {
                if (Jg().gl1().getValue() != LiveMode.VIDEO) {
                    z = false;
                }
                effectLivePreviewActivityProxy.LIZJ(z);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("on room change, #3: ");
            sb4.append(System.currentTimeMillis());
            ALogger.d("LiveUxTracer", StringBuilderCache.release(sb4));
            Intrinsics.checkNotNull(room);
            Xh(room, false);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_take_button_verify", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "success")), new Object[0]);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("on room change, leave: ");
        sb5.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x047c  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ei(android.os.Message r15) {
        /*
            Method dump skipped, instructions count: 1674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase.ei(android.os.Message):void");
    }

    public static void Zh(String str, Map map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("anchor_id", C1441520nVT.LIZLLL());
        map2.put("toast_content", str);
        if (map != null) {
            map2.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_page_toast_show", map2, new Object[0]);
    }

    public final void hi(Intent intent, LiveHashTag liveHashTag) {
        Oh().Vl1().LIZ(new ALambdaS503S0200000_30(intent, liveHashTag, 46));
        Oh().Vl1().LIZ(new ALambdaS914S0100000_30(liveHashTag, 494));
    }

    public static void Yh(C07E8 c07e8, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", C1441520nVT.LIZLLL());
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(c07e8.LJFF()));
        linkedHashMap.put("type", String.valueOf(c07e8.LJIIIZ()));
        Map<String, String> mapLIZ = c07e8.LIZ();
        if (mapLIZ != null) {
            linkedHashMap.putAll(mapLIZ);
        }
        linkedHashMap.put("click_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_create_room_common_block_popup_click", linkedHashMap, new Object[0]);
    }

    public final void li(Room room, boolean z) {
        StartLiveViewModel startLiveViewModelOh = Oh();
        long streamId = ((Room) ((InterfaceC1162304Zu) startLiveViewModelOh.W.LIZ(startLiveViewModelOh, StartLiveViewModel.B4[43])).getValue()).getStreamId();
        if (streamId != 0) {
            if (z) {
                C1450620nk9.LIZJ(room, 3);
            } else if (room != null) {
                long roomId = room.getRoomId();
                String ownerUserIdString = room.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                C1450620nk9.LIZIZ(4, roomId, ownerUserIdString, String.valueOf(streamId));
            }
        }
        C1450620nk9.LIZJ(room, 1);
    }

    public final void xi(ApiServerException exception, int i) throws Resources.NotFoundException {
        String prompt;
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (TextUtils.isEmpty(exception.getPrompt())) {
            prompt = Jh();
        } else {
            prompt = exception.getPrompt();
        }
        exception.setPrompt(null);
        LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 5);
        builder.LIZ.LJIIJ = true;
        builder.LJI(R.string.__res_0x7f11a53b);
        builder.LJFF(R.string.__res_0x7f11a539);
        builder.LIZIZ(0, R.string.__res_0x7f11a53a, new ACListenerS13S1201000_30(i, this, exception, prompt, 0));
        builder.LIZIZ(1, R.string.__res_0x7f11a538, new ACListenerS61S1200000_30(this, exception, prompt, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e3 A[PHI: r0
      0x00e3: PHI (r0v17 java.lang.String) = (r0v16 java.lang.String), (r0v27 java.lang.String) binds: [B:27:0x00e0, B:22:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Xh(com.bytedance.android.livesdkapi.depend.model.live.Room r12, boolean r13) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r0 = "room"
            r6 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4 = r11
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r4.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r7 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r7 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r7
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r4.Oh()
            X.04Zy r0 = r0.cl1()
            java.lang.Object r8 = r0.getValue()
            java.lang.String r5 = X.C1445270nbW.LIZIZ(r7)
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r3 = r4.Oh()
            X.0alE r2 = r3.o
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.bytedance.android.live.broadcast.preview.StartLiveViewModel.B4
            r0 = 9
            r0 = r1[r0]
            java.lang.Object r0 = r2.LIZ(r3, r0)
            X.04Zu r0 = (X.InterfaceC1162304Zu) r0
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.livesdk.model.XTCategory r2 = (com.bytedance.android.livesdk.model.XTCategory) r2
            int[] r1 = X.C1134404Pb.LIZ
            int r0 = r7.ordinal()
            r1 = r1[r0]
            r0 = 1
            java.lang.String r9 = ""
            if (r1 == r0) goto Lc7
            r0 = 2
            if (r1 == r0) goto Lb4
            r0 = 3
            if (r1 != r0) goto L85
            java.lang.String r0 = r2.getMGameCategoryName()
            if (r0 == 0) goto L57
            r9 = r0
        L57:
            int r0 = r9.length()
            if (r0 != 0) goto L79
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r4.Oh()
            X.04Zt r0 = r0.kl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.CategoryNode r0 = (com.bytedance.android.live.broadcast.api.model.CategoryNode) r0
            if (r0 == 0) goto L79
            java.lang.Long r0 = r0.categoryId
            if (r0 == 0) goto L79
            long r0 = r0.longValue()
            java.lang.String r9 = java.lang.String.valueOf(r0)
        L79:
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r4.Oh()
            X.04Zy r0 = r0.ll1()
            java.lang.Object r8 = r0.getValue()
        L85:
            com.bytedance.android.live.broadcast.model.Challenge r8 = (com.bytedance.android.live.broadcast.model.Challenge) r8
            r10 = r13
            r4.ai(r5, r6, r7, r8, r9, r10)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "on room change, realStartLive, before: "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "LiveUxTracer"
            com.bytedance.android.live.core.log.ALogger.d(r0, r1)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r1 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_BROADCAST_START_CONTINUE
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            r4.ki(r6, r8, r10)
            return
        Lb4:
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r4.Oh()
            X.04Zt r0 = r0.il1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.CategoryNode r0 = (com.bytedance.android.live.broadcast.api.model.CategoryNode) r0
            java.lang.String r0 = r0.title
            if (r0 != 0) goto Le3
            goto L85
        Lc7:
            r2.getMCategoryId()
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r4.Oh()
            X.04Zt r0 = r0.il1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.CategoryNode r0 = (com.bytedance.android.live.broadcast.api.model.CategoryNode) r0
            java.lang.Long r0 = r0.categoryId
            if (r0 == 0) goto L85
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto Le3
            goto L85
        Le3:
            r9 = r0
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase.Xh(com.bytedance.android.livesdkapi.depend.model.live.Room, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ji(org.json.JSONObject r9, android.content.Intent r10) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase.ji(org.json.JSONObject, android.content.Intent):void");
    }

    public static final void ti(C07E8 c07e8, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", C1441520nVT.LIZLLL());
        Map<String, String> mapLIZ = c07e8.LIZ();
        if (mapLIZ != null) {
            linkedHashMap.putAll(mapLIZ);
        }
        if (str2 != null) {
            linkedHashMap.put("click_type", str2);
        }
        C2359291HGy.LIZLLL().sendLog(str, linkedHashMap, new Object[0]);
    }

    public void Bh(ApiServerException exception, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C1416480mr5.LIZ(4).LIZ(new C1416500mr7((Activity) context, exception.getExtra(), Dh(enterFrom), null, new C1416660mrN(this, enterFrom, str)));
    }

    public final void Rh(Context context, Throwable th, String str) throws Resources.NotFoundException {
        if (LIVE_ENABLE_BROADCAST_CUSTOM_TOAST.INSTANCE.getValue().booleanValue() && !NotificationManagerCompat.from(this.context).areNotificationsEnabled()) {
            ALogger.e("StartLiveWidget", "areNotificationsEnabled is false");
            ExceptionUtils.showPopupToast(context, str);
        } else {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ExceptionUtils.handleException(context, th, str);
        }
        Hh();
    }

    public void gi(ApiServerException exception, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C1416480mr5.LIZ(4).LIZ(new C1416500mr7((Activity) context, exception.getExtra(), Dh(enterFrom), Qh(), new C1416660mrN(this, enterFrom, str)));
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 20001) {
            Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
            OpenLiveCostMonitor.LIZIZ(OpenLiveAction.PERMISSION_DIALOG_HIDE);
            LiveMode value = null;
            if (i2 == -1 && this.context.getApplicationContext().getSystemService("media_projection") != null) {
                RxBus.LIZJ().LIZ(new LiveEvent(43));
                C1448770nhA.LJFF(true);
                C1448580ngr.LJ(true);
                InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Oh().vl1();
                if (interfaceC1162204ZtVl1 != null) {
                    value = interfaceC1162204ZtVl1.getValue();
                }
                CoreLinkTrace.LJIIIIZZ(value, "game_broadcast_core_trace_click_permission_grant");
                InterfaceC1447940nfp interfaceC1447940nfp = this.x;
                if (interfaceC1447940nfp != null) {
                    interfaceC1447940nfp.LIZIZ(intent);
                }
                this.f5703t = intent;
                Oh().mc1();
                C1445880ncV.LJI = SystemClock.elapsedRealtime();
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", MapsKt__MapsKt.mapOf(TuplesKt.to("action_name", "system_alert_confirm"), TuplesKt.to("time_stamp", String.valueOf(SystemClock.elapsedRealtime()))), new Object[0]);
                return;
            }
            InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12 = Oh().vl1();
            if (interfaceC1162204ZtVl12 != null) {
                value = interfaceC1162204ZtVl12.getValue();
            }
            CoreLinkTrace.LJIIIIZZ(value, "game_broadcast_core_trace_click_permission_deny");
            C1448770nhA.LJFF(false);
            C1448580ngr.LJ(false);
            C1422750n1C.LIZ(R.string.__res_0x7f11afff, this.context);
            if (Mh().isShowing()) {
                Mh().dismiss();
                return;
            }
            return;
        }
        if (i2 == ((IHostVerify) ServiceManager.LJIIJ(IHostVerify.class)).getResultCode() && i == 10001) {
            Oh().mc1();
        }
    }

    public final void yi(Integer num, String str, String str2, String str3, String str4) {
        int value;
        Observable<C12M5> observableVerifyResultUpload;
        Observable<C12M5> observableSubscribeOn;
        Observable<C12M5> observableObserveOn;
        Disposable disposableSubscribe;
        if (!new SSettingKey<Boolean>() { // from class: X.0Oop
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        if (num != null && num.intValue() == 1) {
            value = VerifyResultEnum.VerifyResultSuccess.getValue();
        } else {
            value = VerifyResultEnum.VerifyResultFailed.getValue();
        }
        if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(str3)) {
            str3 = "risk_live_take";
            if (!TextUtils.equals("risk_live_take", str2) && !TextUtils.equals("e_commerce_live", str2)) {
                str3 = "live_take";
            }
        }
        BroadcastRoomApi broadcastRoomApi = (BroadcastRoomApi) LiveBroadcastBaseClient.LIZ(BroadcastRoomApi.class);
        if (broadcastRoomApi != null && (observableVerifyResultUpload = broadcastRoomApi.verifyResultUpload(str3, value, str, str4)) != null && (observableSubscribeOn = observableVerifyResultUpload.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(91), 225), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(92), 225))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }
}
