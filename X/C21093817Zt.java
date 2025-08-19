package X;

import Y.AActionS591S0100000_30;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21093817Zt implements C17AI, C07VH {
    public final InterfaceC21093917Zu a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21093817Zt(InterfaceC21093917Zu hostService) {
        Intrinsics.checkNotNullParameter(hostService, "hostService");
        this.a = hostService;
    }

    @Override // X.InterfaceC210086172z
    public final String appendCommonParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.a.appendCommonParams(url);
    }

    @Override // X.C17AI
    public final void qj0(C17MI card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.a.ck0(card.Md());
    }

    @Override // X.C17AI
    public final Uri hb(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a.qK().getClass();
        return OfflineImageUtils.getWebpUri(key);
    }

    @Override // X.C17AI
    public final Disposable qk(InterfaceC1417900mtN factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        BaseJSBridgeMethodFactory baseJSBridgeMethodFactory = new BaseJSBridgeMethodFactory(factory) { // from class: X.0mtR
            public final InterfaceC1417900mtN LIZ;

            {
                Intrinsics.checkNotNullParameter(factory, "originalFactory");
                this.LIZ = factory;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatelessMethod<?, ?>> provideStatelessMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(this.LIZ.LIZJ(manager));
                linkedHashMap.putAll(this.LIZ.LIZIZ(manager));
                return linkedHashMap;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(this.LIZ.LIZLLL(manager));
                Map<String, InterfaceC1418390muA<Object, ?>> mapLIZ = this.LIZ.LIZ(manager);
                ArrayList arrayList = new ArrayList(mapLIZ.size());
                for (final Map.Entry<String, InterfaceC1418390muA<Object, ?>> entry : mapLIZ.entrySet()) {
                    arrayList.add(TuplesKt.to(entry.getKey(), new BaseStatefulMethod.Provider() { // from class: X.0mu9
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return ((InterfaceC1418390muA) entry.getValue()).provideMethod();
                        }
                    }));
                }
                MapsKt__MapsKt.putAll(linkedHashMap, arrayList);
                return linkedHashMap;
            }
        };
        JSBridgeService.INSTANCE.registerExternalMethodFactory(baseJSBridgeMethodFactory);
        Disposable disposableLIZ = Disposables.LIZ(new AActionS591S0100000_30(baseJSBridgeMethodFactory, 30));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC210086172z
    public final Disposable tx(C1417930mtQ factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (factory instanceof InterfaceC1417900mtN) {
            return qk((InterfaceC1417900mtN) factory);
        }
        return qk(new C1417920mtP(factory));
    }

    @Override // X.C17AI
    public final Observable<InterfaceC1640960sh9> JP0(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Observable map = this.a.registerJsEventSubscriber(name).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(154), 90));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17AI
    public final void na(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        this.a.na(context, uriString);
    }

    @Override // X.C17AI, X.InterfaceC210086172z
    public final void sendEventToAllJsBridges(String eventName, Object data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.sendEventToAllJsBridges(eventName, data);
    }

    @Override // X.C17AI
    public final String appendFeedCommonParams(String url, IRoom room) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(room, "room");
        return this.a.appendFeedCommonParams(url, room);
    }

    @Override // X.C17AI
    public final C21092917Zk IC0(Context context, Uri uri, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        return W40(context, uri, null, function1);
    }

    @Override // X.C17AI
    public final void py0(Context context, String url, Function1<? super InterfaceC21094417Zz, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        final C1482050oYq c1482050oYqBuildFullScreenWebPage = this.a.buildFullScreenWebPage(context, url);
        function1.invoke(new InterfaceC21094417Zz(c1482050oYqBuildFullScreenWebPage) { // from class: X.17Zx
            public final InterfaceC21094517a0 LIZ;

            {
                Intrinsics.checkNotNullParameter(c1482050oYqBuildFullScreenWebPage, "builder");
                this.LIZ = c1482050oYqBuildFullScreenWebPage;
            }

            @Override // X.InterfaceC21094417Zz
            public final void LIZ(Function1<? super InterfaceC21094617a1, Unit> action) {
                Intrinsics.checkNotNullParameter(action, "action");
                final InterfaceC21094517a0 interfaceC21094517a0 = this.LIZ;
                action.invoke(new InterfaceC21094617a1(interfaceC21094517a0) { // from class: X.17Zy
                    public final InterfaceC21094517a0 LIZ;

                    @Override // X.InterfaceC21094617a1
                    public final void LIZIZ() {
                        this.LIZ.LIZ();
                    }

                    @Override // X.InterfaceC21094617a1
                    public final void LIZ(String str) {
                        this.LIZ.setTitle(str);
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC21094517a0, "builder");
                        this.LIZ = interfaceC21094517a0;
                    }
                });
            }
        });
        c1482050oYqBuildFullScreenWebPage.LIZIZ();
    }

    @Override // X.C17AI, X.InterfaceC210086172z
    public final C21142817hn W7(Context context, Uri uri, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        C21143017hp c21143017hp = new C21143017hp();
        if (uri != null) {
            c21143017hp.LIZ = uri;
        }
        if (function1 != null) {
            function1.invoke(c21143017hp);
        }
        HybridDialog hybridDialogShowHybridDialog = this.a.showHybridDialog(context, new C21140317hO(c21143017hp.LIZ, c21143017hp.LIZIZ, c21143017hp.LIZLLL).LIZ(), new C21244617yD(c21143017hp.LIZJ), null, null);
        if (hybridDialogShowHybridDialog != null) {
            return new C21142817hn(c21143017hp, hybridDialogShowHybridDialog);
        }
        return null;
    }

    @Override // X.C17AI
    public final C21142717hm bD(Context context, Uri uri, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        C17ZN c17zn = new C17ZN();
        if (uri != null) {
            c17zn.LIZ = uri;
        }
        if (function1 != null) {
            function1.invoke(c17zn);
        }
        HybridCard hybridCard = this.a.getHybridCard(context, new C21140317hO(c17zn.LIZ, c17zn.LIZIZ, c17zn.LIZLLL).LIZ(), new C21244617yD(c17zn.LIZJ), null);
        if (hybridCard == null) {
            return null;
        }
        return new C21142717hm(hybridCard, c17zn);
    }

    @Override // X.C17AI
    public final C21142817hn eY(Context context, Uri uri, Function1 function1) {
        HybridDialog hybridDialog;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        IHybridComponent iHybridComponentW71 = this.a.w71(context, uri);
        if (!(iHybridComponentW71 instanceof HybridDialog) || (hybridDialog = (HybridDialog) iHybridComponentW71) == null) {
            return null;
        }
        C21143017hp c21143017hp = new C21143017hp();
        if (function1 != null) {
            function1.invoke(c21143017hp);
        }
        return new C21142817hn(c21143017hp, hybridDialog);
    }

    @Override // X.C17AI
    public final void addHybridDebugTool(Context context, ViewGroup viewGroup, String url, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(url, "url");
        this.a.addHybridDebugTool(context, viewGroup, url, z);
    }

    @Override // X.C17AI
    public final C21092917Zk W40(Context context, Uri uri, Object obj, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        C21094017Zv c21094017Zv = new C21094017Zv();
        if (uri != null) {
            c21094017Zv.LIZ = uri;
        }
        if (function1 != null) {
            function1.invoke(c21094017Zv);
        }
        return new C21092917Zk(((InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class)).Sc1(context, c21094017Zv.LIZ, new C21244617yD(c21094017Zv.LIZJ), c21094017Zv.LJ, obj, c21094017Zv.LJFF));
    }
}
