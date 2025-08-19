package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegateKt;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.abmock.ImBulletCardOptions;
import com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.bullet.bean.CardInfo;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.1Fpv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class ViewOnAttachStateChangeListenerC2323161Fpv extends BulletContainerView implements InterfaceC2323081Fpn, View.OnAttachStateChangeListener, InterfaceC1745860vQL, ByteXGenericLifecycleObserver {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f4883J;
    public boolean K;
    public Lifecycle L;
    public Lifecycle M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4884O;
    public boolean P;
    public final String a;
    public final IBulletService b;
    public LynxInitDataWrapper c;
    public ContextProviderFactory d;
    public Bundle e;
    public int f;
    public String g;
    public long h;
    public IKitViewService i;
    public final List<IEvent> j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4885m;
    public boolean n;
    public ClientData o;
    public ImDynamicPatch p;
    public BusinessLoadLifecycle q;
    public IBulletLifeCycle r;
    public C2323021Fph s;

    /* renamed from: t, reason: collision with root package name */
    public final C2323031Fpi f4886t;
    public boolean u;
    public Map<String, String> v;
    public String w;
    public HashMap<String, Object> x;
    public Map<String, ? extends Object> y;
    public String z;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public IBulletLifeCycle getBulletLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public IBulletPerfClient getBulletPerfClient() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onFirstScreenCallBack() {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(HunterContext hunterContext) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessUri(IHunterUri iHunterUri) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onJSRuntimeReady() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBulletStart(String str, Uri uri) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) {
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onPageUpdate() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onLifecycleDestroy();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void setAsyncInit(boolean z) {
    }

    public long getAsyncInitDuration() {
        return this.h;
    }

    @Override // X.InterfaceC1745860vQL, com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public String getBundle() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public String getCacheFrom() {
        return this.g;
    }

    @Override // X.InterfaceC1745860vQL
    public String getChannel() {
        return this.E;
    }

    @Override // X.InterfaceC1745860vQL
    public ContextProviderFactory getContextFactory() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public IBulletLifeCycle getMBulletLifeCycle() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public BusinessLoadLifecycle getMBusinessLoadLifecycle() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public ClientData getMClientData() {
        return this.o;
    }

    @Override // X.InterfaceC1745860vQL
    public int getMHeight() {
        return this.l;
    }

    public final C2323021Fph getMImBulletLoadDurationHelper() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public ImDynamicPatch getMImDynamicPatch() {
        return this.p;
    }

    @Override // X.InterfaceC1745860vQL
    public boolean getMSampleLoad() {
        return this.f4885m;
    }

    @Override // X.InterfaceC1745860vQL
    public int getMWidth() {
        return this.k;
    }

    public final String getScene() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public final void releaseView() {
        release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0584  */
    /* JADX WARN: Type inference failed for: r2v125 */
    /* JADX WARN: Type inference failed for: r2v126, types: [java.util.HashMap<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v151 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    @Override // X.InterfaceC1745860vQL, com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1745880vQN r29, androidx.lifecycle.LifecycleOwner r30, android.content.Context r31) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC2323161Fpv.LIZIZ(X.0vQN, androidx.lifecycle.LifecycleOwner, android.content.Context):void");
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public Uri getCurUri() {
        return getCurrentUri();
    }

    public final void LJJ() {
        PlatformAbility.LIZIZ.getLocalTest().LIZIZ();
    }

    public long getTimestampStartBullet() {
        return this.s.a.optLong("timestamp_start_bullet");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onBulletViewCreate();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onBulletViewRelease();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onClose();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadLynxEnd() {
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadLynxEnd();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadLynxStart() {
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadLynxStart();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onOpen();
        }
    }

    @Override // X.InterfaceC1745860vQL
    public final Object LJ() {
        JSONObject jSONObject;
        Object objOpt;
        C2323021Fph c2323021Fph = this.s;
        if (c2323021Fph == null || (jSONObject = c2323021Fph.a) == null || (objOpt = jSONObject.opt("from_type")) == null) {
            return 0L;
        }
        return objOpt;
    }

    public final void adjustSize() {
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onFirstScreenCallBack();
        }
        onMeasureUpdate(getWidth(), getHeight());
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseEnd() {
        this.s.LJ(null, "timestamp_end_client_data_parse");
        this.s.LIZIZ("duration_client_data_parse");
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadClientDataParseEnd();
        }
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseStart() {
        this.s.LJ(null, "timestamp_start_client_data_parse");
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadClientDataParseStart();
        }
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseEnd() {
        this.s.LJ(null, "timestamp_end_server_data_parse");
        this.s.LIZIZ("duration_server_data_parse");
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadRawDataParseEnd();
        }
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseStart() {
        this.s.LJ(null, "timestamp_start_server_data_parse");
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadRawDataParseStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "hide");
        LJIJJLI("viewVisible", jSONObject);
    }

    public final boolean LJJIIJZLJL() {
        if ((Intrinsics.areEqual(getCacheFrom(), "preloadScroll") || Intrinsics.areEqual(getCacheFrom(), "preloadEnter") || Intrinsics.areEqual(getCacheFrom(), "preloadIdle")) && Intrinsics.areEqual(this.f4883J, "loadUri")) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onLifecycleDestroy() {
        String messageId;
        String str;
        MessageInfo messageInfo;
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        String str2 = "";
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
            str2 = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        iBulletService.LJIIJ(messageId, str2, "onLifecycleDestroy", "走到onLifecycleDestroy", StringBuilderCache.release(sb));
        release();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() throws JSONException {
        String messageId;
        String str;
        MessageInfo messageInfo;
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        String str2 = "";
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
            str2 = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        iBulletService.LJIIJ(messageId, str2, "onResume", "走到onResume", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        LJIJJLI("viewVisible", jSONObject);
    }

    public final void LJJI() {
        String messageId;
        String str;
        MessageInfo messageInfo;
        String messageId2;
        String str2;
        MessageInfo messageInfo2;
        String str3 = "";
        if (getUri() == null) {
            IBulletService iBulletService = this.b;
            ClientData mClientData = getMClientData();
            if (mClientData == null || (messageInfo2 = mClientData.getMessageInfo()) == null || (messageId2 = messageInfo2.getMessageId()) == null) {
                messageId2 = "";
            }
            ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
            if (mImDynamicPatch != null && (str2 = mImDynamicPatch.card_type) != null) {
                str3 = str2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cacheFrom=#");
            sb.append(getCacheFrom());
            sb.append(",uri为空");
            iBulletService.LJI(messageId2, str3, "bulletLoadUri", "bulletLoadUri", StringBuilderCache.release(sb));
            return;
        }
        this.i = null;
        IBulletService iBulletService2 = this.b;
        ClientData mClientData2 = getMClientData();
        if (mClientData2 == null || (messageInfo = mClientData2.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch2 = getMImDynamicPatch();
        if (mImDynamicPatch2 != null && (str = mImDynamicPatch2.card_type) != null) {
            str3 = str;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheFrom=#");
        sb2.append(getCacheFrom());
        sb2.append(",channel: ");
        sb2.append(getChannel());
        sb2.append(", bundle: ");
        sb2.append(getBundle());
        iBulletService2.LJIIJ(messageId, str3, "bind", "bind走到bulletLoadUri", StringBuilderCache.release(sb2));
        this.N = false;
        onLoadBulletStart("loadUri");
        Uri uri = getUri();
        Intrinsics.checkNotNull(uri);
        loadUri(uri, this.e, getContextFactory(), this);
    }

    public final void LJJIII() {
        String messageId;
        String str;
        MessageInfo messageInfo;
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        String str2 = "";
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch != null && (str = mImDynamicPatch.card_type) != null) {
            str2 = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        iBulletService.LJIIJ(messageId, str2, "onLoadEnd", "走到onLoadEnd", StringBuilderCache.release(sb));
        this.s.LJ(null, "timestamp_end_load");
        this.s.LIZIZ("duration_load");
        this.f4886t.LIZJ("bullet_res_from", this.w);
        this.s.LJFF("cache_from", getCacheFrom());
        this.s.LJFF("duration_bind_thread", String.valueOf(getAsyncInitDuration()));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1FqB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual(this.a.f4883J, "reloadTemplate") || Intrinsics.areEqual(this.a.f4883J, "reloadTemplateWithGlobalProps") || Intrinsics.areEqual(this.a.f4883J, "updateData") || (Intrinsics.areEqual(this.a.f4883J, "cacheOnShow") && this.a.f4884O)) {
                    this.a.adjustSize();
                }
            }
        });
        if (!LJJIIJZLJL()) {
            C2323021Fph c2323021Fph = this.s;
            if (!c2323021Fph.b) {
                C1866710yZG.LJI("douyin_fe_lynx_container_perf_client", c2323021Fph.a);
                c2323021Fph.b = true;
            }
        }
        LJJ();
        InterfaceC1747610vTA hunter = PlatformAbility.LIZIZ.getHunter();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getChannel());
        sb2.append('/');
        sb2.append(getBundle());
        hunter.LIZLLL(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws JSONException {
        String messageId;
        String cardKey;
        CardInfo cardInfo;
        CardInfo cardInfo2;
        MessageInfo messageInfo;
        super.onDetachedFromWindow();
        IBulletService iBulletService = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("container-onDetachedFromWindow:msgId:");
        ClientData mClientData = getMClientData();
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        sb.append(messageId);
        iBulletService.LJIIL(StringBuilderCache.release(sb));
        if (!this.n) {
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("type", "hide");
            pairArr[1] = TuplesKt.to("from", "container");
            ClientData mClientData2 = getMClientData();
            String cardType = null;
            if (mClientData2 != null && (cardInfo2 = mClientData2.getCardInfo()) != null) {
                cardKey = cardInfo2.getCardKey();
            } else {
                cardKey = null;
            }
            pairArr[2] = TuplesKt.to("card_key", String.valueOf(cardKey));
            ClientData mClientData3 = getMClientData();
            if (mClientData3 != null && (cardInfo = mClientData3.getCardInfo()) != null) {
                cardType = cardInfo.getCardType();
            }
            pairArr[3] = TuplesKt.to("card_type", String.valueOf(cardType));
            C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            LJIJJLI("pageScroll", jSONObject);
        }
        this.n = true;
    }

    public final void LJJIFFI() {
        String messageId;
        boolean z;
        String cardKey;
        String cardType;
        String str;
        String messageId2;
        MessageInfo messageInfo;
        CardInfo cardInfo;
        CardInfo cardInfo2;
        String str2;
        MessageInfo messageInfo2;
        String messageId3;
        String str3;
        String strOptString;
        String cardKey2;
        String cardType2;
        String messageId4;
        MessageInfo messageInfo3;
        CardInfo cardInfo3;
        CardInfo cardInfo4;
        JSONObject jSONObject;
        MessageInfo messageInfo4;
        String strOptString2;
        JSONObject jSONObject2;
        List<IEvent> list = this.j;
        ArrayList arrayList = new ArrayList();
        for (IEvent iEvent : list) {
            IEvent iEvent2 = iEvent;
            if (Intrinsics.areEqual(iEvent2.getName(), "pageScroll")) {
                Object params = iEvent2.getParams();
                if ((params instanceof JSONObject) && (jSONObject2 = (JSONObject) params) != null) {
                    strOptString2 = jSONObject2.optString("type");
                } else {
                    strOptString2 = null;
                }
                if (Intrinsics.areEqual(strOptString2, "show")) {
                    arrayList.add(iEvent);
                }
            }
        }
        String str4 = "";
        if (this.i != null && this.N) {
            for (IEvent iEvent3 : this.j) {
                IBulletService iBulletService = this.b;
                ClientData mClientData = getMClientData();
                if (mClientData == null || (messageInfo4 = mClientData.getMessageInfo()) == null || (messageId3 = messageInfo4.getMessageId()) == null) {
                    messageId3 = "";
                }
                ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
                if (mImDynamicPatch == null || (str3 = mImDynamicPatch.card_type) == null) {
                    str3 = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cacheFrom=#");
                sb.append(getCacheFrom());
                sb.append(",checkAndSend:");
                sb.append(iEvent3.getName());
                sb.append(' ');
                sb.append(iEvent3.getParams());
                iBulletService.LJIIJ(messageId3, str3, "checkAndSend", "checkAndSend走到sendEvent", StringBuilderCache.release(sb));
                IKitViewService iKitViewService = this.i;
                if (iKitViewService != null) {
                    iKitViewService.sendEvent(iEvent3.getName(), iEvent3.getParams());
                }
                if (Intrinsics.areEqual(iEvent3.getName(), "pageScroll")) {
                    Object params2 = iEvent3.getParams();
                    if ((params2 instanceof JSONObject) && (jSONObject = (JSONObject) params2) != null) {
                        strOptString = jSONObject.optString("type");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "show")) {
                        Pair[] pairArr = new Pair[7];
                        pairArr[0] = TuplesKt.to("type", "show");
                        pairArr[1] = TuplesKt.to("from", "container");
                        ClientData mClientData2 = getMClientData();
                        if (mClientData2 != null && (cardInfo4 = mClientData2.getCardInfo()) != null) {
                            cardKey2 = cardInfo4.getCardKey();
                        } else {
                            cardKey2 = null;
                        }
                        pairArr[2] = TuplesKt.to("card_key", String.valueOf(cardKey2));
                        ClientData mClientData3 = getMClientData();
                        if (mClientData3 != null && (cardInfo3 = mClientData3.getCardInfo()) != null) {
                            cardType2 = cardInfo3.getCardType();
                        } else {
                            cardType2 = null;
                        }
                        pairArr[3] = TuplesKt.to("card_type", String.valueOf(cardType2));
                        pairArr[4] = TuplesKt.to("stage", "checkAndSend");
                        pairArr[5] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "success");
                        ClientData mClientData4 = getMClientData();
                        if (mClientData4 != null && (messageInfo3 = mClientData4.getMessageInfo()) != null) {
                            messageId4 = messageInfo3.getMessageId();
                        } else {
                            messageId4 = null;
                        }
                        pairArr[6] = TuplesKt.to("msgId", String.valueOf(messageId4));
                        C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr));
                    }
                }
            }
            ((ArrayList) this.j).clear();
            return;
        }
        IBulletService iBulletService2 = this.b;
        ClientData mClientData5 = getMClientData();
        if (mClientData5 == null || (messageInfo2 = mClientData5.getMessageInfo()) == null || (messageId = messageInfo2.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch2 = getMImDynamicPatch();
        if (mImDynamicPatch2 != null && (str2 = mImDynamicPatch2.card_type) != null) {
            str4 = str2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheFrom=#");
        sb2.append(getCacheFrom());
        sb2.append(",currentKitView为空？");
        if (this.i == null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(", isRuntimeReady: ");
        sb2.append(this.N);
        iBulletService2.LJIIJ(messageId, str4, "checkAndSend", "走到checkAndSend", StringBuilderCache.release(sb2));
        if (C1748690vUu.LIZIZ(arrayList)) {
            Pair[] pairArr2 = new Pair[7];
            pairArr2[0] = TuplesKt.to("type", "show");
            pairArr2[1] = TuplesKt.to("from", "container");
            ClientData mClientData6 = getMClientData();
            if (mClientData6 != null && (cardInfo2 = mClientData6.getCardInfo()) != null) {
                cardKey = cardInfo2.getCardKey();
            } else {
                cardKey = null;
            }
            pairArr2[2] = TuplesKt.to("card_key", String.valueOf(cardKey));
            ClientData mClientData7 = getMClientData();
            if (mClientData7 != null && (cardInfo = mClientData7.getCardInfo()) != null) {
                cardType = cardInfo.getCardType();
            } else {
                cardType = null;
            }
            pairArr2[3] = TuplesKt.to("card_type", String.valueOf(cardType));
            pairArr2[4] = TuplesKt.to("stage", "checkAndSend");
            if (this.i == null) {
                str = "currentKitView is null";
            } else {
                str = "isRuntimeReady is false";
            }
            pairArr2[5] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str);
            ClientData mClientData8 = getMClientData();
            if (mClientData8 != null && (messageInfo = mClientData8.getMessageInfo()) != null) {
                messageId2 = messageInfo.getMessageId();
            } else {
                messageId2 = null;
            }
            pairArr2[6] = TuplesKt.to("msgId", String.valueOf(messageId2));
            C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr2));
        }
    }

    public final void load() {
        String messageId;
        String str;
        String messageId2;
        String str2;
        MessageInfo messageInfo;
        String messageId3;
        String str3;
        MessageInfo messageInfo2;
        String messageId4;
        LynxView lynxView;
        String str4;
        MessageInfo messageInfo3;
        MessageInfo messageInfo4;
        String messageId5;
        String str5;
        MessageInfo messageInfo5;
        IBulletService iBulletService = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("走到load(),cacheFrom=#");
        sb.append(getCacheFrom());
        iBulletService.LJIIL(StringBuilderCache.release(sb));
        String str6 = "";
        if (getUri() == null) {
            IBulletService iBulletService2 = this.b;
            ClientData mClientData = getMClientData();
            if (mClientData == null || (messageInfo5 = mClientData.getMessageInfo()) == null || (messageId5 = messageInfo5.getMessageId()) == null) {
                messageId5 = "";
            }
            ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
            if (mImDynamicPatch != null && (str5 = mImDynamicPatch.card_type) != null) {
                str6 = str5;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uri为空,cacheFrom=#");
            sb2.append(getCacheFrom());
            iBulletService2.LJI(messageId5, str6, TrackLoadSettingsAtom.TYPE, TrackLoadSettingsAtom.TYPE, StringBuilderCache.release(sb2));
            return;
        }
        ImBulletCardOptions imBulletCardOptions = ImBulletCardOptions.LIZ;
        String channel = getChannel();
        String bundle = getBundle();
        imBulletCardOptions.getClass();
        boolean z = true;
        this.K = !ImBulletCardOptions.LIZIZ(channel, bundle);
        imBulletCardOptions.getClass();
        C1745910vQQ c1745910vQQLIZ = ImBulletCardOptions.LIZ();
        if (c1745910vQQLIZ == null || c1745910vQQLIZ.LIZIZ() != 1 || ImBulletCardOptions.LIZIZ(getChannel(), getBundle())) {
            z = false;
        }
        IBulletService iBulletService3 = this.b;
        ClientData mClientData2 = getMClientData();
        if (mClientData2 == null || (messageInfo4 = mClientData2.getMessageInfo()) == null || (messageId = messageInfo4.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch2 = getMImDynamicPatch();
        if (mImDynamicPatch2 == null || (str = mImDynamicPatch2.card_type) == null) {
            str = "";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cacheFrom=#");
        sb3.append(getCacheFrom());
        sb3.append(",mLastSchema=");
        sb3.append(this.A);
        sb3.append("\n, mSchema=");
        sb3.append(this.D);
        sb3.append("\n, mLastBundle=");
        sb3.append(this.C);
        sb3.append("\n, mBundle=");
        sb3.append(getBundle());
        sb3.append("\nmLastChannel=");
        sb3.append(this.B);
        sb3.append(", channel=");
        sb3.append(getChannel());
        sb3.append("\nisCardReloadWhiteList:");
        sb3.append(this.K);
        iBulletService3.LJIIJ(messageId, str, "bind", "beforeload", StringBuilderCache.release(sb3));
        if (this.i != null && Intrinsics.areEqual(this.A, this.D) && this.P) {
            IBulletService iBulletService4 = this.b;
            ClientData mClientData3 = getMClientData();
            if (mClientData3 == null || (messageInfo3 = mClientData3.getMessageInfo()) == null || (messageId4 = messageInfo3.getMessageId()) == null) {
                messageId4 = "";
            }
            ImDynamicPatch mImDynamicPatch3 = getMImDynamicPatch();
            if (mImDynamicPatch3 != null && (str4 = mImDynamicPatch3.card_type) != null) {
                str6 = str4;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("channel: ");
            sb4.append(getChannel());
            sb4.append(", bundle: ");
            sb4.append(getBundle());
            iBulletService4.LJIIJ(messageId4, str6, "bind", "bind走到bulletUpdate", StringBuilderCache.release(sb4));
            onLoadBulletStart("updateData");
            IKitViewService iKitViewService = this.i;
            View viewRealView = null;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            }
            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                lynxView.updateData(HunterBulletDelegateKt.toTemplateData(this.c));
            }
        } else if (this.i != null && Intrinsics.areEqual(this.A, this.D) && this.K) {
            IBulletService iBulletService5 = this.b;
            ClientData mClientData4 = getMClientData();
            if (mClientData4 == null || (messageInfo2 = mClientData4.getMessageInfo()) == null || (messageId3 = messageInfo2.getMessageId()) == null) {
                messageId3 = "";
            }
            ImDynamicPatch mImDynamicPatch4 = getMImDynamicPatch();
            if (mImDynamicPatch4 != null && (str3 = mImDynamicPatch4.card_type) != null) {
                str6 = str3;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("cacheFrom=#");
            sb5.append(getCacheFrom());
            sb5.append(",channel: ");
            sb5.append(getChannel());
            sb5.append(", bundle: ");
            sb5.append(getBundle());
            iBulletService5.LJIIJ(messageId3, str6, "bind", "bulletReloadTemplate", StringBuilderCache.release(sb5));
            onLoadBulletStart("reloadTemplate");
            BulletCardView.reloadTemplate$default(this, getContextFactory(), this, false, 4, null);
        } else if (z && this.i != null && Intrinsics.areEqual(this.C, getBundle()) && Intrinsics.areEqual(this.B, getChannel())) {
            IBulletService iBulletService6 = this.b;
            ClientData mClientData5 = getMClientData();
            if (mClientData5 == null || (messageInfo = mClientData5.getMessageInfo()) == null || (messageId2 = messageInfo.getMessageId()) == null) {
                messageId2 = "";
            }
            ImDynamicPatch mImDynamicPatch5 = getMImDynamicPatch();
            if (mImDynamicPatch5 != null && (str2 = mImDynamicPatch5.card_type) != null) {
                str6 = str2;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("cacheFrom=#");
            sb6.append(getCacheFrom());
            sb6.append(",channel: ");
            sb6.append(getChannel());
            sb6.append(", bundle: ");
            sb6.append(getBundle());
            iBulletService6.LJIIJ(messageId2, str6, "bind", "bulletReloadTemplateWithGlobalProps", StringBuilderCache.release(sb6));
            onLoadBulletStart("reloadTemplateWithGlobalProps");
            GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
            KitType kitType = KitType.LYNX;
            Uri uri = getUri();
            Intrinsics.checkNotNull(uri);
            String bid = getBid();
            String sessionId = getSessionId();
            globalPropsHelper.getClass();
            reloadTemplateWithGlobalProps(getContextFactory(), getMBulletLifeCycle(), GlobalPropsHelper.LJIILIIL(kitType, uri, bid, sessionId, false));
        } else {
            try {
                LJJI();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bul.imd5", "lo", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" bullet card bulletLoadUri error:");
                sb7.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb7));
            }
        }
        setPreloading(false);
        LJJ();
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        String messageId;
        String messageId2;
        String cardKey;
        String cardType;
        String str;
        MessageInfo messageInfo;
        CardInfo cardInfo;
        CardInfo cardInfo2;
        String str2;
        MessageInfo messageInfo2;
        String cardKey2;
        String cardType2;
        MessageInfo messageInfo3;
        CardInfo cardInfo3;
        CardInfo cardInfo4;
        String messageId3;
        String cardKey3;
        String cardType3;
        MessageInfo messageInfo4;
        CardInfo cardInfo5;
        CardInfo cardInfo6;
        String str3;
        MessageInfo messageInfo5;
        MessageInfo messageInfo6;
        super.onAttachedToWindow();
        IBulletService iBulletService = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("container-onAttachedToWindow:msgId:");
        ClientData mClientData = getMClientData();
        String str4 = "";
        if (mClientData == null || (messageInfo6 = mClientData.getMessageInfo()) == null || (messageId = messageInfo6.getMessageId()) == null) {
            messageId = "";
        }
        sb.append(messageId);
        iBulletService.LJIIL(StringBuilderCache.release(sb));
        String messageId4 = null;
        if (getMImDynamicPatch() != null && this.f4884O) {
            if (this.n) {
                IBulletService iBulletService2 = this.b;
                ClientData mClientData2 = getMClientData();
                if (mClientData2 == null || (messageInfo5 = mClientData2.getMessageInfo()) == null || (messageId3 = messageInfo5.getMessageId()) == null) {
                    messageId3 = "";
                }
                ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
                if (mImDynamicPatch != null && (str3 = mImDynamicPatch.card_type) != null) {
                    str4 = str3;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cacheFrom=#");
                sb2.append(getCacheFrom());
                iBulletService2.LJIIJ(messageId3, str4, "onAttachedToWindow", "onAttachedToWindow走到sendShowToFe", StringBuilderCache.release(sb2));
                Pair[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("type", "show");
                pairArr[1] = TuplesKt.to("from", "container");
                ClientData mClientData3 = getMClientData();
                if (mClientData3 != null && (cardInfo6 = mClientData3.getCardInfo()) != null) {
                    cardKey3 = cardInfo6.getCardKey();
                } else {
                    cardKey3 = null;
                }
                pairArr[2] = TuplesKt.to("card_key", String.valueOf(cardKey3));
                ClientData mClientData4 = getMClientData();
                if (mClientData4 != null && (cardInfo5 = mClientData4.getCardInfo()) != null) {
                    cardType3 = cardInfo5.getCardType();
                } else {
                    cardType3 = null;
                }
                pairArr[3] = TuplesKt.to("card_type", String.valueOf(cardType3));
                pairArr[4] = TuplesKt.to("stage", "onAttachedToWindow");
                pairArr[5] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "success");
                ClientData mClientData5 = getMClientData();
                if (mClientData5 != null && (messageInfo4 = mClientData5.getMessageInfo()) != null) {
                    messageId4 = messageInfo4.getMessageId();
                }
                pairArr[6] = TuplesKt.to("msgId", String.valueOf(messageId4));
                C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "show");
                LJIJJLI("pageScroll", jSONObject);
            } else {
                Pair[] pairArr2 = new Pair[7];
                pairArr2[0] = TuplesKt.to("type", "show");
                pairArr2[1] = TuplesKt.to("from", "container");
                ClientData mClientData6 = getMClientData();
                if (mClientData6 != null && (cardInfo4 = mClientData6.getCardInfo()) != null) {
                    cardKey2 = cardInfo4.getCardKey();
                } else {
                    cardKey2 = null;
                }
                pairArr2[2] = TuplesKt.to("card_key", String.valueOf(cardKey2));
                ClientData mClientData7 = getMClientData();
                if (mClientData7 != null && (cardInfo3 = mClientData7.getCardInfo()) != null) {
                    cardType2 = cardInfo3.getCardType();
                } else {
                    cardType2 = null;
                }
                pairArr2[3] = TuplesKt.to("card_type", String.valueOf(cardType2));
                pairArr2[4] = TuplesKt.to("stage", "onAttachedToWindow");
                pairArr2[5] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "mIsDetached");
                ClientData mClientData8 = getMClientData();
                if (mClientData8 != null && (messageInfo3 = mClientData8.getMessageInfo()) != null) {
                    messageId4 = messageInfo3.getMessageId();
                }
                pairArr2[6] = TuplesKt.to("msgId", String.valueOf(messageId4));
                C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr2));
            }
            this.n = false;
            return;
        }
        IBulletService iBulletService3 = this.b;
        ClientData mClientData9 = getMClientData();
        if (mClientData9 == null || (messageInfo2 = mClientData9.getMessageInfo()) == null || (messageId2 = messageInfo2.getMessageId()) == null) {
            messageId2 = "";
        }
        ImDynamicPatch mImDynamicPatch2 = getMImDynamicPatch();
        if (mImDynamicPatch2 != null && (str2 = mImDynamicPatch2.card_type) != null) {
            str4 = str2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cacheFrom=#");
        sb3.append(getCacheFrom());
        sb3.append(", isHandleSetup: ");
        sb3.append(this.f4884O);
        sb3.append(", mImDynamicPatch: ");
        sb3.append(getMImDynamicPatch());
        iBulletService3.LJIIJ(messageId2, str4, "onAttachedToWindow", "isHandleSetup、mImDynamicPatch异常", StringBuilderCache.release(sb3));
        Pair[] pairArr3 = new Pair[7];
        pairArr3[0] = TuplesKt.to("type", "show");
        pairArr3[1] = TuplesKt.to("from", "container");
        ClientData mClientData10 = getMClientData();
        if (mClientData10 != null && (cardInfo2 = mClientData10.getCardInfo()) != null) {
            cardKey = cardInfo2.getCardKey();
        } else {
            cardKey = null;
        }
        pairArr3[2] = TuplesKt.to("card_key", String.valueOf(cardKey));
        ClientData mClientData11 = getMClientData();
        if (mClientData11 != null && (cardInfo = mClientData11.getCardInfo()) != null) {
            cardType = cardInfo.getCardType();
        } else {
            cardType = null;
        }
        pairArr3[3] = TuplesKt.to("card_type", String.valueOf(cardType));
        pairArr3[4] = TuplesKt.to("stage", "onAttachedToWindow");
        if (getMImDynamicPatch() == null) {
            str = "mImDynamicPatch == null";
        } else {
            str = "isHandleSetup == false";
        }
        pairArr3[5] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str);
        ClientData mClientData12 = getMClientData();
        if (mClientData12 != null && (messageInfo = mClientData12.getMessageInfo()) != null) {
            messageId4 = messageInfo.getMessageId();
        }
        pairArr3[6] = TuplesKt.to("msgId", String.valueOf(messageId4));
        C1866710yZG.LJFF("bullet_page_scroll", MapsKt__MapsKt.mapOf(pairArr3));
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onTimingInfoBack(Map<String, Object> map) {
        BusinessLoadLifecycle.DefaultImpls.onTimingInfoBack(this, map);
    }

    @Override // X.InterfaceC1745860vQL
    public void setAsyncInitDuration(long j) {
        this.h = j;
    }

    public void setContextFactory(ContextProviderFactory contextProviderFactory) {
        this.d = contextProviderFactory;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setMBulletLifeCycle(IBulletLifeCycle iBulletLifeCycle) {
        this.r = iBulletLifeCycle;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setMBusinessLoadLifecycle(BusinessLoadLifecycle businessLoadLifecycle) {
        this.q = businessLoadLifecycle;
    }

    public void setMClientData(ClientData clientData) {
        this.o = clientData;
    }

    public void setMHeight(int i) {
        this.l = i;
    }

    public void setMImDynamicPatch(ImDynamicPatch imDynamicPatch) {
        this.p = imDynamicPatch;
    }

    public void setMSampleLoad(boolean z) {
        this.f4885m = z;
    }

    public void setMWidth(int i) {
        this.k = i;
    }

    @Override // X.InterfaceC1745860vQL
    public void setPreloading(boolean z) {
        this.H = z;
    }

    public void setTimingInfo(Map<String, String> map) {
        this.v = map;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setZoom(boolean z) {
        this.G = z;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindEnd(HunterBindParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewStart(HunterCreateViewParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void setBundle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.F = str;
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setCacheFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.E = str;
    }

    public final void setMImBulletLoadDurationHelper(C2323021Fph c2323021Fph) {
        Intrinsics.checkNotNullParameter(c2323021Fph, "<set-?>");
        this.s = c2323021Fph;
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onContainerIdCallBack(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onContainerIdCallBack(id);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public void setTimestampStartBiz(long j) {
        this.s.LJ(Long.valueOf(j), "timestamp_start_business");
        this.u = true;
    }

    private final void setCurVars(IKitViewService iKitViewService) {
        LynxView lynxView;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            lynxView.addLynxViewClient(new LynxViewClient() { // from class: X.0OE0
                @Override // com.lynx.tasm.LynxViewClient
                public final void onTimingSetup(Map<String, Object> map) {
                    super.onTimingSetup(map);
                }
            });
        }
        this.i = iKitViewService;
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBusinessStart(ImDynamicPatch imDynamicPatch) {
        if (!this.u) {
            this.s.LJ(null, "timestamp_start_business");
        }
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadBusinessStart(imDynamicPatch);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bul.imd5", "com_ss_android_ugc_aweme_im_bullet_ImDefaultBulletContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBulletStart(String str) {
        String str2;
        View viewRealView;
        LynxView lynxView;
        if (this.I && !this.H) {
            IKitViewService iKitViewService = this.i;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            } else {
                viewRealView = null;
            }
            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                lynxView.startLynxRuntime();
            }
            this.I = false;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.f4883J = str2;
        LJJ();
        this.s.LJFF("from_type", str);
        this.s.LJ(null, "timestamp_start_bullet");
        this.s.LIZIZ("duration_business");
        this.s.LIZJ(getMImDynamicPatch());
        this.s.LJFF("bullet_res_from", this.z);
        this.s.b = false;
        C2323031Fpi c2323031Fpi = this.f4886t;
        c2323031Fpi.d = false;
        c2323031Fpi.LIZ(getMImDynamicPatch());
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onLoadBulletStart(str, getUri());
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onLoadStart(uri, iBulletContainer);
        }
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onMeasureUpdate(int i, int i2) {
        BusinessLoadLifecycle mBusinessLoadLifecycle = getMBusinessLoadLifecycle();
        if (mBusinessLoadLifecycle != null) {
            mBusinessLoadLifecycle.onMeasureUpdate(i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public final void setContainerSizeFlag(int i, int i2) {
        setMWidth(i);
        setMHeight(i2);
        this.f = 1;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onFallback(uri, e);
        }
    }

    public final boolean LJJII(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4 = null;
        if (map != null) {
            obj = map.get("raw_data_extra");
        } else {
            obj = null;
        }
        if (map2 != null) {
            obj2 = map2.get("raw_data_extra");
        } else {
            obj2 = null;
        }
        if (Intrinsics.areEqual(obj, obj2)) {
            if (map != null) {
                obj3 = map.get("update_data_extra");
            } else {
                obj3 = null;
            }
            if (map2 != null) {
                obj4 = map2.get("update_data_extra");
            }
            if (Intrinsics.areEqual(obj3, obj4)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC2323161Fpv(Context context, String scene) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.b = IMBulletService.LJIILIIL();
        this.e = new Bundle();
        this.g = "noCache";
        this.j = new ArrayList();
        this.n = true;
        this.s = new C2323021Fph(scene);
        this.f4886t = new C2323031Fpi(scene);
        this.w = "";
        this.z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.f4883J = "";
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    public final void LJIJJLI(final String eventName, final JSONObject params) {
        String messageId;
        String str;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch == null || (str = mImDynamicPatch.card_type) == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        sb.append(",eventName: ");
        sb.append(eventName);
        sb.append(", params: ");
        sb.append(params);
        sb.append(", channel: ");
        sb.append(getChannel());
        sb.append(", bundle: ");
        sb.append(getBundle());
        iBulletService.LJIIJ(messageId, str, "sendEventToFeBiz", "sendEventToFeBiz", StringBuilderCache.release(sb));
        ((ArrayList) this.j).add(new IEvent(eventName, params) { // from class: X.1FqE
            public final String LIZ;
            public final JSONObject LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = eventName;
                this.LIZIZ = params;
            }
        });
        LJJIFFI();
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        String messageId;
        String str;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch == null || (str = mImDynamicPatch.card_type) == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        iBulletService.LJIIJ(messageId, str, "onKitViewCreate", "走到onKitViewCreate", StringBuilderCache.release(sb));
        onContainerIdCallBack(getSessionId());
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onKitViewCreate(uri, iKitViewService);
        }
        setCurVars(iKitViewService);
        LJJ();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        String messageId;
        MessageInfo messageInfo;
        super.onMeasure(i, i2);
        if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMeasure:messageId:");
            ClientData mClientData = getMClientData();
            if (mClientData != null && (messageInfo = mClientData.getMessageInfo()) != null) {
                messageId = messageInfo.getMessageId();
            } else {
                messageId = null;
            }
            sb.append(messageId);
            sb.append(" width:");
            sb.append(getMeasuredWidth());
            sb.append(" height:");
            sb.append(getMeasuredHeight());
            StringBuilderCache.release(sb);
            setMWidth(getMeasuredWidth());
            setMHeight(getMeasuredHeight());
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1FqD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnAttachStateChangeListenerC2323161Fpv viewOnAttachStateChangeListenerC2323161Fpv = this.a;
                    viewOnAttachStateChangeListenerC2323161Fpv.onMeasureUpdate(viewOnAttachStateChangeListenerC2323161Fpv.getMeasuredWidth(), this.a.getMeasuredHeight());
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        String messageId;
        String str;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onRuntimeReady(uri, iKitViewService);
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch == null || (str = mImDynamicPatch.card_type) == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        iBulletService.LJIIJ(messageId, str, "onRuntimeReady", "走到onRuntimeReady", StringBuilderCache.release(sb));
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onRuntimeReady(uri, iKitViewService);
        }
        this.N = true;
        LJJIFFI();
    }

    public final void LJJIIJ(int i, int i2) {
        String messageId;
        int iIntValue;
        Integer num;
        Integer num2;
        MessageInfo messageInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setContainerSize:messageId:");
        ClientData mClientData = getMClientData();
        if (mClientData != null && (messageInfo = mClientData.getMessageInfo()) != null) {
            messageId = messageInfo.getMessageId();
        } else {
            messageId = null;
        }
        sb.append(messageId);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        StringBuilderCache.release(sb);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        int iIntValue2 = 0;
        if (i != -2) {
            if (i != -1) {
                if (i > 0) {
                    layoutParams.width = i;
                } else {
                    layoutParams.width = 0;
                }
            } else {
                this.e.putInt("lynx_preset_width_spec", 0);
            }
        } else {
            ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
            if (mImDynamicPatch != null && (num = mImDynamicPatch.default_width) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            layoutParams.width = iIntValue;
        }
        if (i2 != -2) {
            if (i2 != -1) {
                if (i2 > 0) {
                    layoutParams.height = i2;
                } else {
                    layoutParams.height = 0;
                }
            } else {
                this.e.putInt("lynx_preset_height_spec", 0);
            }
        } else {
            ImDynamicPatch mImDynamicPatch2 = getMImDynamicPatch();
            if (mImDynamicPatch2 != null && (num2 = mImDynamicPatch2.default_height) != null) {
                iIntValue2 = num2.intValue();
            }
            layoutParams.width = iIntValue2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        String messageId;
        String str;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch == null || (str = mImDynamicPatch.card_type) == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        sb.append(",uri is ");
        sb.append(uri);
        sb.append(", error:");
        sb.append(e);
        iBulletService.LJI(messageId, str, "onLoadFail", "onLoadFail", StringBuilderCache.release(sb));
        super.onLoadFail(uri, e);
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onLoadFail(uri, e);
        }
        this.f4886t.LIZJ("status_load", ProfileManager.VERSION);
        this.f4886t.LIZJ("error_desc", e.getMessage());
        this.f4886t.LIZJ("bullet_res_from", this.z);
        C2323031Fpi c2323031Fpi = this.f4886t;
        if (!c2323031Fpi.d) {
            C1866710yZG.LJI("douyin_fe_lynx_container_load", c2323031Fpi.c);
            c2323031Fpi.d = true;
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        String messageId;
        String str;
        String str2;
        BulletRLContext resourceContext;
        MessageInfo messageInfo;
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBulletService iBulletService = this.b;
        ClientData mClientData = getMClientData();
        if (mClientData == null || (messageInfo = mClientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
            messageId = "";
        }
        ImDynamicPatch mImDynamicPatch = getMImDynamicPatch();
        if (mImDynamicPatch == null || (str = mImDynamicPatch.card_type) == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheFrom=#");
        sb.append(getCacheFrom());
        iBulletService.LJIIJ(messageId, str, "onLoadUriSuccess", "走到onLoadUriSuccess", StringBuilderCache.release(sb));
        super.onLoadUriSuccess(uri, iKitViewService);
        BulletContext bulletContext = getBulletContext();
        if (bulletContext == null || (resourceContext = bulletContext.getResourceContext()) == null || (str2 = resourceContext.LIZ) == null) {
            str2 = "unknown";
        }
        this.w = str2;
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onLoadUriSuccess(uri, iKitViewService);
        }
        LJJIII();
        this.f4886t.LIZJ("status_load", "0");
        this.f4886t.LIZJ("bullet_res_from", this.w);
        if (!LJJIIJZLJL()) {
            C2323031Fpi c2323031Fpi = this.f4886t;
            if (!c2323031Fpi.d) {
                C1866710yZG.LJI("douyin_fe_lynx_container_load", c2323031Fpi.c);
                c2323031Fpi.d = true;
            }
        }
    }

    @Override // X.InterfaceC1745860vQL
    public final boolean LJII(ImDynamicPatch imDynamicPatch, ClientData clientData, Map<String, ? extends Object> map) {
        if (Intrinsics.areEqual(imDynamicPatch, getMImDynamicPatch()) && Intrinsics.areEqual(clientData, getMClientData()) && !LJJII(map, this.y)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1745860vQL
    public final boolean LJIILIIL(ImDynamicPatch imDynamicPatch, ClientData clientData, Map<String, ? extends Object> map) {
        if (Intrinsics.areEqual(imDynamicPatch, getMImDynamicPatch()) && Intrinsics.areEqual(clientData, getMClientData()) && LJJII(map, this.y)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onKitViewDestroy(uri, iKitViewService, th);
        }
        this.i = null;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        IBulletLifeCycle mBulletLifeCycle = getMBulletLifeCycle();
        if (mBulletLifeCycle != null) {
            mBulletLifeCycle.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        }
    }
}
