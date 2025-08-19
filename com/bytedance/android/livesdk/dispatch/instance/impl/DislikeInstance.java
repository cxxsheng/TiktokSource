package com.bytedance.android.livesdk.dispatch.instance.impl;

import X.C04MP;
import X.C04YG;
import X.C1510005ot;
import X.C1606010rmm;
import X.C1713006gX;
import X.InterfaceC1162204Zt;
import Y.AConsumerS90S0100000_2;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.live.api.DislikeApi;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DislikeInstance {
    public Disposable LIZ;
    public WeakReference<C04MP> LIZIZ;
    public WeakReference<Bundle> LIZJ;
    public long LIZLLL;

    public final void LIZ(C1510005ot entry, IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback, String fullSchema) {
        WeakReference<C04MP> weakReference;
        String strValueOf;
        boolean z;
        boolean z2;
        Serializable serializable;
        Bundle bundle;
        String str;
        String str2;
        String str3;
        Long lValueOf;
        String strLJII;
        C04MP c04mp;
        String enterMethod;
        C04MP c04mp2;
        String strLJII2;
        C04MP c04mp3;
        String enterMethod2;
        C04MP c04mp4;
        Bundle bundle2;
        Object serializable2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        Lazy lazy = DispatchLogUtil.LIZ;
        DispatchLogUtil.InstanceType instanceType = DispatchLogUtil.InstanceType.DISLIKE;
        DispatchLogUtil.LIZLLL(4, instanceType);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        WeakReference<Bundle> weakReference2 = this.LIZJ;
        if (weakReference2 != null && weakReference2.get() != null && (weakReference = this.LIZIZ) != null && weakReference.get() != null && this.LIZLLL != 0 && value != null) {
            String str4 = "";
            if (entry.LIZ.get(MiPushCommandMessage.KEY_REASON) == null) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(entry.LIZ.get(MiPushCommandMessage.KEY_REASON));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dislike方法开始执行了 reason 是");
            sb.append(strValueOf);
            DispatchLogUtil.LIZ(StringBuilderCache.release(sb));
            Map map = new HashMap();
            WeakReference<Bundle> weakReference3 = this.LIZJ;
            if (weakReference3 != null && (bundle5 = weakReference3.get()) != null) {
                z = bundle5.getBoolean("enter_from_dou_plus", false);
            } else {
                z = false;
            }
            WeakReference<Bundle> weakReference4 = this.LIZJ;
            if (weakReference4 != null && (bundle4 = weakReference4.get()) != null) {
                z2 = bundle4.getBoolean("enter_from_effect_ad", false);
            } else {
                z2 = false;
            }
            String str5 = "live_ad";
            if (z) {
                WeakReference<Bundle> weakReference5 = this.LIZJ;
                if (weakReference5 != null && (bundle3 = weakReference5.get()) != null) {
                    serializable2 = bundle3.getSerializable("live_douplus_log_extra");
                } else {
                    serializable2 = null;
                }
                if (serializable2 instanceof HashMap) {
                    map = (Map) serializable2;
                }
            } else if (!z2) {
                str5 = "";
            } else {
                WeakReference<Bundle> weakReference6 = this.LIZJ;
                if (weakReference6 != null && (bundle = weakReference6.get()) != null) {
                    serializable = bundle.getSerializable("live_effect_ad_log_extra_map");
                } else {
                    serializable = null;
                }
                if (serializable instanceof HashMap) {
                    map = (Map) serializable;
                }
            }
            Object obj = map.get("ad_id");
            if (!(obj instanceof String)) {
                str = "";
            } else {
                str = (String) obj;
            }
            Object obj2 = map.get("value");
            if (!(obj2 instanceof String)) {
                str2 = "";
            } else {
                str2 = (String) obj2;
            }
            Object obj3 = map.get("log_extra");
            if (!(obj3 instanceof String)) {
                str3 = "";
            } else {
                str3 = (String) obj3;
            }
            IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
            WeakReference<Bundle> weakReference7 = this.LIZJ;
            if (weakReference7 != null && (bundle2 = weakReference7.get()) != null) {
                lValueOf = Long.valueOf(bundle2.getLong("enter_preview_time", 0L));
            } else {
                lValueOf = null;
            }
            long j = this.LIZLLL;
            if (iHostLiveAdLJIILIIL != null && ((z || z2) && value.enableAdLegacyDislikeRequest())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iHostLiveAdLJIILIIL.getHostDomain());
                sb2.append("/api/ad/v1/dislike/");
                String strRelease = StringBuilderCache.release(sb2);
                if (strValueOf.length() == 0) {
                    Disposable disposable = this.LIZ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C1713006gX.LIZLLL().getClass();
                    DislikeApi dislikeApi = (DislikeApi) LiveClient.get().getService(DislikeApi.class);
                    long id = value.getId();
                    UserIdCompat.Companion companion = UserIdCompat.Companion;
                    User owner = value.getOwner();
                    Intrinsics.checkNotNull(owner);
                    long awemeUserId = companion.toAwemeUserId(owner.getIdStr());
                    String requestId = value.getRequestId();
                    WeakReference<C04MP> weakReference8 = this.LIZIZ;
                    if (weakReference8 == null || (c04mp4 = weakReference8.get()) == null || (strLJII2 = c04mp4.LJII()) == null) {
                        strLJII2 = "";
                    }
                    WeakReference<C04MP> weakReference9 = this.LIZIZ;
                    if (weakReference9 != null && (c04mp3 = weakReference9.get()) != null && (enterMethod2 = c04mp3.getEnterMethod()) != null) {
                        str4 = enterMethod2;
                    }
                    this.LIZ = dislikeApi.dislikeRoomForAwemeRawData(strRelease, id, awemeUserId, requestId, "", strLJII2, str4, str, str2, str3, str5, "aweme_webcast").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(schemaCallback, (IBaseCallbackSchemaHandler.SchemaCallback<String>) 117), 70), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(schemaCallback, (IBaseCallbackSchemaHandler.SchemaCallback<String>) 118), 70));
                }
            } else if (strValueOf.length() == 0) {
                Disposable disposable2 = this.LIZ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                C1713006gX.LIZLLL().getClass();
                DislikeApi dislikeApi2 = (DislikeApi) LiveClient.get().getService(DislikeApi.class);
                long id2 = value.getId();
                UserIdCompat.Companion companion2 = UserIdCompat.Companion;
                User owner2 = value.getOwner();
                Intrinsics.checkNotNull(owner2);
                long awemeUserId2 = companion2.toAwemeUserId(owner2.getIdStr());
                String requestId2 = value.getRequestId();
                WeakReference<C04MP> weakReference10 = this.LIZIZ;
                if (weakReference10 == null || (c04mp2 = weakReference10.get()) == null || (strLJII = c04mp2.LJII()) == null) {
                    strLJII = "";
                }
                WeakReference<C04MP> weakReference11 = this.LIZIZ;
                if (weakReference11 != null && (c04mp = weakReference11.get()) != null && (enterMethod = c04mp.getEnterMethod()) != null) {
                    str4 = enterMethod;
                }
                Intrinsics.checkNotNull(lValueOf);
                this.LIZ = dislikeApi2.dislikeRoomForDouyin(id2, awemeUserId2, requestId2, "", strLJII, str4, str, str2, str3, str5, lValueOf.longValue(), j).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(schemaCallback, (IBaseCallbackSchemaHandler.SchemaCallback<String>) 119), 70), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(schemaCallback, (IBaseCallbackSchemaHandler.SchemaCallback<String>) 120), 70));
            }
            DispatchLogUtil.LIZIZ(jCurrentTimeMillis, "Dislike", "dislike", fullSchema);
            DispatchLogUtil.LIZLLL(5, instanceType);
            return;
        }
        DispatchLogUtil.LIZLLL(10, instanceType);
    }
}
