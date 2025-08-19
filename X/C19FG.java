package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live_ad.common.view.LiveAdCardRoundedFrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19FG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19FG implements InterfaceC21553619Gp, ByteXGenericLifecycleObserver {
    public final Activity a;
    public final C19FM b;
    public final C05E6 c;
    public final C19FN d;
    public final C18NO e;
    public final IRoomState f;
    public final String g;
    public final Lazy h;
    public ImageView i;
    public IRifleContainerViewHandler j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4496m;
    public long n;
    public long o;
    public long p;
    public final Map<String, String> q;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyed();
        }
    }

    @Override // X.InterfaceC21553619Gp
    public final boolean LIZ() {
        return this.l;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyed() {
        release();
    }

    @Override // X.InterfaceC21553619Gp
    public final boolean LIZIZ() {
        if (this.k && !this.f4496m) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21553619Gp
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final LiveAdCardRoundedFrameLayout getContainer() {
        return (LiveAdCardRoundedFrameLayout) this.h.getValue();
    }

    @Override // X.InterfaceC21553619Gp
    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        this.b.LIZ(this.g, null);
        this.b.LIZJ(hashCode());
        this.b.onDestory();
        ComponentCallbacks2 componentCallbacks2 = this.a;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        IRifleContainerViewHandler iRifleContainerViewHandler = this.j;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
    }

    public static List LIZJ(final ContextProviderFactory contextProviderFactory) {
        List<IBridgeMethod> arrayList;
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            iAdHybridServiceLIZ.LJFF();
            arrayList = C1489880olT.LIZ.LIZ(contextProviderFactory, CollectionsKt__CollectionsJVMKt.listOf("cardStatus"));
        } else {
            arrayList = new ArrayList<>();
        }
        return CollectionsKt___CollectionsKt.plus((Collection<? extends BaseBridgeMethod>) CollectionsKt___CollectionsKt.plus((Collection<? extends BaseBridgeMethod>) arrayList, new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pHM
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "cardClick";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                LiveOuterService.LLLLLLIL().LJJJZ(params, jSONObject);
                iReturn.onSuccess(jSONObject);
            }
        }), new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pHK
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "getPageData";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                JSONObject jSONObject;
                InterfaceC1509640pHL interfaceC1509640pHL;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IContextProvider provider = getContextProviderFactory().getProvider(InterfaceC1509640pHL.class);
                if (provider == null || (interfaceC1509640pHL = (InterfaceC1509640pHL) provider.provideInstance()) == null || (jSONObject = interfaceC1509640pHL.getRawData()) == null) {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("card_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                iReturn.onRawSuccess(jSONObject2);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C19FG(android.app.Activity r18, com.bytedance.android.livesdkapi.room.state.IRoomState r19, X.C19FM r20, X.C19FN r21, X.C21553319Gm r22, X.C18NO r23, boolean r24, boolean r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19FG.<init>(android.app.Activity, com.bytedance.android.livesdkapi.room.state.IRoomState, X.19FM, X.19FN, X.19Gm, X.18NO, boolean, boolean):void");
    }
}
