package X;

import X.InterfaceC1340780ksz;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectController;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectMob;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectRequester;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectSuccessBarComponent;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ktM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341010ktM<V extends InterfaceC1340780ksz> implements InterfaceC1341090ktU<V> {
    public InterfaceC1340760ksx<C0G0A, V, BaseResponse> LIZ;
    public InterfaceC1074120dwt<C0G0A> LIZIZ;
    public final C1340750ksw LIZJ = C1340750ksw.LIZ;

    @Override // X.InterfaceC1341090ktU
    public final void LIZIZ(Function3<? super EventMapBuilder, ? super Boolean, ? super Aweme, Unit> function3) {
        this.LIZIZ = new MusicCardCollectMob(function3);
    }

    @Override // X.InterfaceC1341090ktU
    public final void LIZ(final Function1<? super C1340940ktF, Unit> paramsBuilder) {
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        this.LIZ = (InterfaceC1340760ksx<C0G0A, V, BaseResponse>) new InterfaceC1340760ksx<C0G0A, V, BaseResponse>(paramsBuilder) { // from class: X.0ktD
            public final C1340940ktF LIZ;

            @Override // X.InterfaceC1340760ksx
            public final Set<InterfaceC1340810kt2<C0G0A, V, BaseResponse>> LIZ() {
                return SetsKt__SetsKt.mutableSetOf(new C1340710kss(), new MusicCardCollectSuccessBarComponent(this.LIZ.LIZ));
            }

            {
                Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
                C1340940ktF c1340940ktF = new C1340940ktF();
                paramsBuilder.invoke(c1340940ktF);
                this.LIZ = c1340940ktF;
            }
        };
    }

    public final CollectClient<C0G0A, C0G63, V, BaseResponse> LIZJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MusicCardCollectRequester musicCardCollectRequester = new MusicCardCollectRequester();
        C1340960ktH c1340960ktH = new C1340960ktH();
        C1341020ktN c1341020ktN = new CollectEventManager<C0G0A>() { // from class: X.0ktN
            @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager, com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager
            public final void LIZIZ(InterfaceC1340790kt0 interfaceC1340790kt0, ICollectEventManager.CollectEventReason reason, String from) {
                int i;
                MusicModel musicModelConvertToMusicModel;
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LIZIZ(collectData, reason, from);
                ICollectEventManager.CollectEventReason collectEventReason = ICollectEventManager.CollectEventReason.COLLECT_SUCCESS;
                if (reason == collectEventReason || reason == ICollectEventManager.CollectEventReason.UN_COLLECT_SUCCESS) {
                    if (reason == collectEventReason) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    Music music = collectData.LIZ.getMusic();
                    if (music != null) {
                        musicModelConvertToMusicModel = music.convertToMusicModel();
                    } else {
                        musicModelConvertToMusicModel = null;
                    }
                    C1335550kkY c1335550kkY = new C1335550kkY(i, musicModelConvertToMusicModel);
                    c1335550kkY.LIZJ = from;
                    EventBusWrapper.post(c1335550kkY);
                }
            }
        };
        C1341150kta<C0G0A, C0G63, BaseResponse> c1341150kta = new C1341150kta<C0G0A, C0G63, BaseResponse>() { // from class: X.0ktZ
            @Override // X.C1341150kta, X.InterfaceC1341170ktc
            public final void LIZIZ(boolean z) {
                Aweme aweme;
                super.LIZIZ(z);
                C0G63 c0g63 = (C0G63) this.LIZ;
                if (c0g63 != null && (aweme = c0g63.LIZ) != null) {
                    AwemeService.LJIJI().LJIIJ(!z ? 1 : 0, aweme);
                }
            }

            @Override // X.C1341150kta, X.InterfaceC1341170ktc
            public final void LIZLLL(boolean z) {
                Aweme aweme;
                C0G63 c0g63 = (C0G63) this.LIZ;
                if (c0g63 != null && (aweme = c0g63.LIZ) != null) {
                    AwemeService.LJIJI().LJIIJ(z ? 1 : 0, aweme);
                }
            }

            @Override // X.C1341150kta, X.InterfaceC1341170ktc
            public final void LJ(Object response, boolean z) {
                Intrinsics.checkNotNullParameter(response, "response");
            }
        };
        InterfaceC1340760ksx interfaceC1340760ksx = this.LIZ;
        if (interfaceC1340760ksx == null) {
            interfaceC1340760ksx = this.LIZJ;
        }
        InterfaceC1074120dwt musicCardCollectMob = this.LIZIZ;
        if (musicCardCollectMob == null) {
            musicCardCollectMob = new MusicCardCollectMob(null);
        }
        return new CollectClient<>(musicCardCollectRequester, c1340960ktH, c1341020ktN, interfaceC1340760ksx, c1341150kta, musicCardCollectMob, new InterfaceC1341230kti<C0G0A, BaseResponse>() { // from class: X.0ktS
            @Override // X.InterfaceC1341230kti
            public final void LJFF(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0) {
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectAllow tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                ALog.i("MusicCardCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZ(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, int i) {
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectDisAllow tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" errorCode ");
                sb.append(i);
                ALog.i("MusicCardCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZIZ(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, String from) {
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(from, "from");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectClick tag: ");
                sb.append(tag2);
                sb.append(" from ");
                sb.append(from);
                sb.append(' ');
                sb.append(collectData.id());
                ALog.i("MusicCardCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZJ(Class downgradeType, String tag2, String msg) {
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDowngrade tag: ");
                sb.append(tag2);
                sb.append(" downgradeType class ");
                sb.append(downgradeType.getName());
                sb.append(' ');
                sb.append(msg);
                ALog.i("MusicCardCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LJII(InterfaceC1340790kt0 interfaceC1340790kt0, String tag2, boolean z) {
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectRequestStart tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" toCollect ");
                sb.append(z);
                ALog.i("MusicCardCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZLLL(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, BaseResponse response) {
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectRequestSuccess tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" toCollect ");
                sb.append(z);
                ALog.i("MusicCardCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LJ(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, Exception ex) {
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(ex, "ex");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectRequestError tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" toCollect ");
                sb.append(z);
                ALog.e("MusicCardCollectLogger", StringBuilderCache.release(sb), ex);
            }

            @Override // X.InterfaceC1341230kti
            public final void LJI(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, ICollectEventManager.CollectEventReason reason, String from) {
                C0G0A collectData = (C0G0A) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(from, "from");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectStatusChange tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" collect ");
                sb.append(z);
                sb.append(" reason ");
                sb.append(reason);
                sb.append(" from ");
                sb.append(from);
                ALog.i("MusicCardCollectLogger", StringBuilderCache.release(sb));
            }
        }, new InterfaceC1341300ktp<C0G0A, BaseResponse>() { // from class: X.0ktg
            public static void LIZJ(CollectClient collectClient, boolean z, Map map) {
                String str;
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "0"), TuplesKt.to("enter_from", collectClient.LJI()), TuplesKt.to("call_from", collectClient.LJIIIIZZ));
                mapMutableMapOf.putAll(map);
                JSONObject jSONObject = new JSONObject(MapsKt__MapsKt.toMap(mapMutableMapOf));
                if (z) {
                    str = "collect_music_card";
                } else {
                    str = "uncollect_music_card";
                }
                MonitorUtils.monitorEvent(str, jSONObject, null, null);
            }

            @Override // X.InterfaceC1341300ktp
            public final void LIZIZ(CollectClient client, InterfaceC1340790kt0 data, boolean z, String tag2, Object response) {
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(response, "response");
                LIZJ(client, z, MapsKt__MapsKt.emptyMap());
            }

            @Override // X.InterfaceC1341300ktp
            public final void LIZ(CollectClient client, InterfaceC1340790kt0 data, boolean z, String tag2, Exception ex) {
                int errorCode;
                int i;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(ex, "ex");
                if (ex instanceof NetworkNotAvailabeException) {
                    errorCode = -1;
                    i = 0;
                } else if (ex instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) ex;
                    int statusCode = cronetIOException.getStatusCode();
                    if (400 <= statusCode && statusCode < 600) {
                        errorCode = cronetIOException.getStatusCode();
                        i = 1;
                    } else {
                        errorCode = -2;
                        i = 2;
                    }
                } else if (ex instanceof ApiServerException) {
                    errorCode = ((ApiException) ex).getErrorCode();
                    if (400 <= errorCode && errorCode < 600) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                } else {
                    errorCode = 0;
                    i = 0;
                }
                LIZJ(client, z, MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", String.valueOf(errorCode)), TuplesKt.to(PushMessageHelper.ERROR_TYPE, String.valueOf(i))));
            }
        }, tag, new CollectController());
    }
}
