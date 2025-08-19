package com.bytedance.android.livesdk.interactivity.interactive;

import X.AnonymousClass0701;
import X.C07JV;
import X.C07NN;
import X.C1615520s27;
import X.C1618990s7i;
import X.C1631560sRz;
import X.C1636640saB;
import X.C1696306dq;
import X.C1922307Yc;
import X.C274780Aj3;
import X.InterfaceC1162304Zu;
import X.InterfaceC1419010mvA;
import X.InterfaceC1478290oSm;
import X.InterfaceC1636590sa6;
import X.InterfaceC1922107Ya;
import X.InterfaceC1923107Yk;
import Y.AConsumerS119S0100000_32;
import Y.ADListenerS716S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.animation.Animator;
import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.base.model.message.IActivityInteractiveMessage;
import com.bytedance.android.live.base.model.message.IVSInteractiveMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.lynx.api.Jsb2MethodFinder;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveDialog;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.vs.model.VSBannerInfo;
import com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus;
import com.bytedance.android.livesdk.vs.model.message.VSInRoomBannerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;
import com.bytedance.android.livesdkapi.interact.IAbsCardWindow;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS0S1100101_3;
import kotlin.jvm.internal.ALambdaS110S0400000_32;
import kotlin.jvm.internal.ALambdaS25S1100100_32;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class LiveInteractiveAnnieXHelper implements InterfaceC1922107Ya {
    public final boolean a;
    public final DataCenter b;
    public final Context c;
    public final InterfaceC1636590sa6 d;
    public final NextLiveData<Boolean> e;
    public int f;
    public WebView g;
    public Object h;
    public Object i;
    public C1922307Yc j;
    public InterfaceC1478290oSm<String, String> k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public EpisodeInteractiveDialog f6618m;
    public IAbsCardWindow n;
    public final CompositeDisposable o;
    public int p;
    public int q;
    public boolean r;
    public Integer s;

    public boolean LIZIZ() {
        return true;
    }

    public String LJIIIZ() {
        return "live_";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final <T> C1631560sRz<T> getAutoUnbindTransformer() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final Context getContext() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final DataCenter getDataCenter() {
        return this.b;
    }

    public C1922307Yc LIZLLL() {
        return new C1922307Yc();
    }

    public Map<String, String> LJI() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.d.k1();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final String getLogTag() {
        return this.d.getTag();
    }

    public final long LJIIIIZZ() {
        IRoom iRoomLJ;
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null) {
            return iRoomLJ.getRoomId();
        }
        return 0L;
    }

    public final long LJFF() {
        IRoom iRoomLJ;
        IBaseUser owner;
        String idString;
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (owner = iRoomLJ.getOwner()) != null && (idString = owner.getIdString()) != null && idString.length() != 0 && 0 == 0) {
            try {
                Long lValueOf = Long.valueOf(Long.parseLong(idString));
                if (lValueOf != null) {
                    return lValueOf.longValue();
                }
                return 0L;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.int.int5.liv103", "saftlon", "java/lang/Throwable", ProfileManager.VERSION);
                return 0L;
            }
        }
        return 0L;
    }

    public C1618990s7i LJII() {
        ViewModel viewModelLIZ;
        EpisodeInteractiveContext episodeInteractiveContext;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null);
        if (c07jvLJIJI != null) {
            viewModelLIZ = c07jvLJIJI.LIZ();
        } else {
            viewModelLIZ = null;
        }
        if (!(viewModelLIZ instanceof EpisodeInteractiveContext) || (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) episodeInteractiveContext.d.LIZ(episodeInteractiveContext, EpisodeInteractiveContext.j[2])) == null) {
            return null;
        }
        return (C1618990s7i) interfaceC1162304Zu.getValue();
    }

    public final void release() {
        ViewGroup viewGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(hashCode());
        sb.append("]release hybrid component");
        C1636640saB.LIZ(StringBuilderCache.release(sb));
        View view = this.l;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        if (LJII() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(hashCode());
            sb2.append("]release hybridCard also");
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
            AnonymousClass0701.LJIIIIZZ().LJIJI(this.h);
            this.g = null;
            this.h = null;
        }
    }

    public final JSONObject LJ() throws JSONException {
        Object obj;
        String strLIZ;
        String strLIZ2;
        JSONObject jSONObject = new JSONObject();
        if (this.b == null) {
            return jSONObject;
        }
        ILiveLogFilter iLiveLogFilterLJIILIIL = AnonymousClass0701.LJIIJJI().LJIILIIL(C274780Aj3.class);
        Object obj2 = "";
        if (!AnonymousClass0701.LJIIJJI().LJII(iLiveLogFilterLJIILIIL)) {
            obj = "";
        } else {
            if (!AnonymousClass0701.LJIIJJI().LJIIIZ(iLiveLogFilterLJIILIIL, "enter_from")) {
                strLIZ = "";
            } else {
                strLIZ = AnonymousClass0701.LJIIJJI().LIZ(iLiveLogFilterLJIILIIL, "enter_from");
            }
            if (!AnonymousClass0701.LJIIJJI().LJIIIZ(iLiveLogFilterLJIILIIL, "source")) {
                strLIZ2 = "";
            } else {
                strLIZ2 = AnonymousClass0701.LJIIJJI().LIZ(iLiveLogFilterLJIILIIL, "source");
            }
            HashMap map = new HashMap();
            AnonymousClass0701.LJIIIIZZ().dataMapping(strLIZ, strLIZ2, map);
            Object obj3 = map.get("enter_from_merge");
            if (obj3 == null) {
                obj3 = "";
            }
            Object obj4 = map.get("enter_method");
            if (obj4 != null) {
                obj2 = obj4;
            }
            obj = obj2;
            obj2 = obj3;
        }
        jSONObject.put("enter_from_merge", obj2).put("enter_method", obj).put("event_page", "live_detail").put("room_id", String.valueOf(LJIIIIZZ())).put("anchor_id", String.valueOf(LJFF()));
        for (Map.Entry<String, String> entry : LJI().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        IRoom iRoom = (IRoom) this.b.get("data_room", (String) null);
        if (iRoom != null) {
            jSONObject.put("request_id", iRoom.getRequestId()).put("log_pb", iRoom.getLog_pb());
        }
        return jSONObject;
    }

    public final void LJIIL(boolean z) throws JSONException {
        if (this.g != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("foreground", z);
                jSONObject.put("type", "app");
                jSONObject.put("args", jSONObject2);
                LJIILIIL("H5_appStateChange", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.liv103", "senfor3jse", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void LJIILLIIL(C1618990s7i interactiveInfo) {
        EpisodeInteractiveContext episodeInteractiveContext;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(interactiveInfo, "interactiveInfo");
        ViewModel viewModelLIZ = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null);
        if (c07jvLJIJI != null) {
            viewModelLIZ = c07jvLJIJI.LIZ();
        }
        if ((viewModelLIZ instanceof EpisodeInteractiveContext) && (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) episodeInteractiveContext.d.LIZ(episodeInteractiveContext, EpisodeInteractiveContext.j[2])) != null) {
            interfaceC1162304Zu.setValue(interactiveInfo);
        }
    }

    @Override // X.InterfaceC1922107Ya
    public final void B11(String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", url);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.liv103", "novspanclo3", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("LiveInteractiveHelper", e);
        }
        C1636640saB.LIZ("[" + hashCode() + "]H5_VSVoteListClosed: url: " + url);
        StringBuilder sb = new StringBuilder("[");
        sb.append(hashCode());
        sb.append("]vs panel close event");
        String toastMessage = sb.toString();
        Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        LJIILIIL("H5_VSVoteListClosed", jSONObject);
    }

    @Override // X.InterfaceC1922107Ya
    public final void H30(IActivityInteractiveMessage iActivityInteractiveMessage) {
        if (this.d.isVisible() && iActivityInteractiveMessage != null && this.g != null && iActivityInteractiveMessage.extra() != null) {
            ((InterfaceC1419010mvA) Single.just(iActivityInteractiveMessage.extra()).observeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(486), 29)).map(new AFunctionS464S0100000_32((Function1) new ALambdaS887S0100000_3(this, 774), 29)).observeOn(AndroidSchedulers.mainThread()).as(this.d.y0())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, iActivityInteractiveMessage, 209), 337), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(161), 337));
        }
    }

    @Override // X.InterfaceC1922107Ya
    public final void Os(long j) {
        ((InterfaceC1419010mvA) Single.just(new JSONObject()).observeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) new ALambdaS32S0100100_3(j, this, 13), 29)).observeOn(AndroidSchedulers.mainThread()).as(this.d.y0())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 738), 337), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(159), 337));
    }

    @Override // X.InterfaceC1922107Ya
    public final void k11(long j) {
        ((InterfaceC1419010mvA) Single.just(new JSONObject()).observeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) new ALambdaS32S0100100_3(this, j, 14), 29)).observeOn(AndroidSchedulers.mainThread()).as(this.d.y0())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(this, j, 32), 337), new AConsumerS119S0100000_32((Function1) AFLambdaS380S0000000_22.get$arr$(116), 337));
    }

    @Override // X.InterfaceC1922107Ya
    public final void FH(IVSInteractiveMessage iVSInteractiveMessage) {
        IRoom iRoomLJ;
        IRoomAuthStatus roomAuthStatus;
        VSRoomAuthStatus vSRoomAuthStatus;
        if (this.d.isVisible() && iVSInteractiveMessage != null && this.g != null && iVSInteractiveMessage.extra() != null) {
            DataCenter dataCenter = this.b;
            if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && (vSRoomAuthStatus = (VSRoomAuthStatus) roomAuthStatus.castToOrNull(VSRoomAuthStatus.class)) != null && !vSRoomAuthStatus.isEnableEpisodeInteractive()) {
                C1636640saB.LIZ("abandon Interact Message cuzz of auth.interactiveComponent is hidden");
            } else {
                ((InterfaceC1419010mvA) Single.just(iVSInteractiveMessage.extra()).observeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(488), 29)).map(new AFunctionS464S0100000_32((Function1) new ALambdaS887S0100000_3(this, 776), 29)).observeOn(AndroidSchedulers.mainThread()).as(this.d.y0())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(iVSInteractiveMessage, this, 211), 337), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(163), 337));
            }
        }
    }

    public final String LIZ(String str) {
        Uri.Builder builderAppendQueryParameter;
        String string;
        String str2;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter2;
        Uri.Builder builderAppendQueryParameter3;
        InterfaceC1923107Yk interfaceC1923107YkLJIIIIZZ = AnonymousClass0701.LJIIIIZZ();
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uriLJIILJJIL = interfaceC1923107YkLJIIIIZZ.LJIILJJIL(uri, this.b);
        if (uriLJIILJJIL != null && (builderBuildUpon = uriLJIILJJIL.buildUpon()) != null && (builderAppendQueryParameter2 = builderBuildUpon.appendQueryParameter("request_page", "top")) != null) {
            String currentUserId = C1696306dq.LIZ().getCurrentUserId();
            if (currentUserId == null) {
                currentUserId = "";
            }
            builderAppendQueryParameter = builderAppendQueryParameter2.appendQueryParameter("user_id", currentUserId);
            if (builderAppendQueryParameter != null && (builderAppendQueryParameter3 = builderAppendQueryParameter.appendQueryParameter("room_id", String.valueOf(LJIIIIZZ()))) != null) {
                builderAppendQueryParameter3.appendQueryParameter("anchor_id", String.valueOf(LJFF()));
            }
        } else {
            builderAppendQueryParameter = null;
        }
        if (builderAppendQueryParameter != null) {
            if (this.a) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            builderAppendQueryParameter.appendQueryParameter("is_hor", str2);
        }
        if (C07NN.LIZLLL(this.b).ch() && builderAppendQueryParameter != null) {
            builderAppendQueryParameter.appendQueryParameter("is_paidlive", ProfileManager.VERSION);
            builderAppendQueryParameter.appendQueryParameter("ticket_session_id", String.valueOf(C07NN.LIZLLL(this.b).LIZJ().LJIJJLI(0L, this.b)));
            builderAppendQueryParameter.appendQueryParameter("watch_paidlive_status", C07NN.LIZLLL(this.b).LIZJ().LJIIJ(this.b));
        }
        for (Map.Entry<String, String> entry : LJI().entrySet()) {
            if (builderAppendQueryParameter != null) {
                builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        if (builderAppendQueryParameter == null || (string = builderAppendQueryParameter.toString()) == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r2 = 91
            r1.append(r2)
            int r0 = r5.hashCode()
            r1.append(r0)
            java.lang.String r0 = "]on banner data"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1636640saB.LIZ(r0)
            X.0sa6 r0 = r5.d
            r0.Ae()
            X.0sa6 r0 = r5.d
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto Ld3
            if (r6 == 0) goto Ld3
            java.lang.Class<com.bytedance.android.livesdk.vs.model.VSBannerInfo> r0 = com.bytedance.android.livesdk.vs.model.VSBannerInfo.class
            X.17yn r0 = r6.castToOrNull(r0)
            com.bytedance.android.livesdk.vs.model.VSBannerInfo r0 = (com.bytedance.android.livesdk.vs.model.VSBannerInfo) r0
            r1 = 0
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getH5Url()
        L3a:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Ld3
            r5.release()
            java.lang.Class<com.bytedance.android.livesdk.vs.model.VSBannerInfo> r0 = com.bytedance.android.livesdk.vs.model.VSBannerInfo.class
            X.17yn r0 = r6.castToOrNull(r0)
            com.bytedance.android.livesdk.vs.model.VSBannerInfo r0 = (com.bytedance.android.livesdk.vs.model.VSBannerInfo) r0
            r4 = 0
            if (r0 == 0) goto L94
            boolean r0 = r0.isLynxContainerEnabled()
            if (r0 == 0) goto L94
            java.lang.Class<com.bytedance.android.livesdk.vs.model.VSBannerInfo> r0 = com.bytedance.android.livesdk.vs.model.VSBannerInfo.class
            X.17yn r0 = r6.castToOrNull(r0)
            com.bytedance.android.livesdk.vs.model.VSBannerInfo r0 = (com.bytedance.android.livesdk.vs.model.VSBannerInfo) r0
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.getLynxUrl()
        L62:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L94
            X.07Yk r0 = X.AnonymousClass0701.LJIIIIZZ()
            boolean r0 = r0.LJIJ()
            if (r0 == 0) goto L94
            r4 = 1
            java.lang.Class<com.bytedance.android.livesdk.vs.model.VSBannerInfo> r0 = com.bytedance.android.livesdk.vs.model.VSBannerInfo.class
            X.17yn r0 = r6.castToOrNull(r0)
            com.bytedance.android.livesdk.vs.model.VSBannerInfo r0 = (com.bytedance.android.livesdk.vs.model.VSBannerInfo) r0
            if (r0 == 0) goto L80
            r0.getLynxUrl()
        L80:
            com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.Boolean> r0 = r5.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La4
            android.view.View r0 = r5.l
            r5.LJIIJ(r6, r4, r0)
            return
        L94:
            java.lang.Class<com.bytedance.android.livesdk.vs.model.VSBannerInfo> r0 = com.bytedance.android.livesdk.vs.model.VSBannerInfo.class
            X.17yn r0 = r6.castToOrNull(r0)
            com.bytedance.android.livesdk.vs.model.VSBannerInfo r0 = (com.bytedance.android.livesdk.vs.model.VSBannerInfo) r0
            if (r0 == 0) goto L80
            r0.getH5Url()
            goto L80
        La2:
            r0 = r1
            goto L3a
        La4:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            int r0 = r5.hashCode()
            r1.append(r0)
            java.lang.String r0 = "]onBannerData contentView hasn't init, wait"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1636640saB.LIZ(r0)
            com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.Boolean> r3 = r5.e
            android.content.Context r2 = r5.c
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.core.app.ComponentActivity r2 = (androidx.core.app.ComponentActivity) r2
            Y.AObjectS33S0210000_32 r1 = new Y.AObjectS33S0210000_32
            r0 = 1
            r1.<init>(r5, r6, r4, r0)
            r3.observe(r2, r1)
            return
        Ld3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            int r0 = r5.hashCode()
            r1.append(r0)
            java.lang.String r0 = "]banner data is empty"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1636640saB.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper.LJIIJJI(com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo):void");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0sZy] */
    public final void LJIILJJIL(boolean z) {
        final View view = this.l;
        if (view == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setHybridComponentGone[");
        sb.append(hashCode());
        sb.append("];withAnim=");
        sb.append(z);
        sb.append(", view=");
        sb.append(view.hashCode());
        C1636640saB.LIZ(StringBuilderCache.release(sb));
        final ?? r4 = new Runnable() { // from class: X.0sZy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2 = false;
                if (!AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                    view.setVisibility(8);
                    this.p = 0;
                } else {
                    IAbsCardWindow iAbsCardWindow = this.n;
                    if (iAbsCardWindow != null && AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this;
                        iAbsCardWindow.dismissWindow();
                        liveInteractiveAnnieXHelper.p = 0;
                    }
                }
                if (view.getLayoutParams() != null) {
                    DataCenter dataCenter = this.b;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_vs_interactive_widget_region", null);
                    }
                    if (AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = this;
                        DataCenter dataCenter2 = liveInteractiveAnnieXHelper2.b;
                        if (dataCenter2 != null) {
                            IAbsCardWindow iAbsCardWindow2 = liveInteractiveAnnieXHelper2.n;
                            if (iAbsCardWindow2 != null && iAbsCardWindow2.isShowingWindow()) {
                                z2 = true;
                            }
                            dataCenter2.lambda$put$1("data_live_interactive_component_show", Boolean.valueOf(z2));
                        }
                    } else {
                        DataCenter dataCenter3 = this.b;
                        if (dataCenter3 != null) {
                            dataCenter3.lambda$put$1("data_live_interactive_component_show", Boolean.FALSE);
                        }
                    }
                    AnonymousClass0701.LJIIIIZZ().LJIIZILJ(this.b);
                }
            }
        };
        if (z) {
            view.animate().alpha(0.0f).setDuration(200L).setListener(new Animator.AnimatorListener() { // from class: X.0sa9
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    r4.run();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    r4.run();
                }
            }).start();
        } else {
            view.setAlpha(0.0f);
            r4.run();
        }
        if (!AnonymousClass0701.LJIIIIZZ().LJIIIIZZ() && this.f == 1) {
            EpisodeInteractiveDialog episodeInteractiveDialog = this.f6618m;
            if (episodeInteractiveDialog != null) {
                episodeInteractiveDialog.dismiss();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setHybridComponentGone[");
            sb2.append(hashCode());
            sb2.append("] hide dialog");
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
        }
    }

    public final void LJIILL(boolean z) {
        long j;
        if (this.b != null && this.l != null) {
            boolean z2 = true;
            if (!AnonymousClass0701.LJIIIIZZ().LJIIIIZZ() && this.f == 1) {
                EpisodeInteractiveDialog episodeInteractiveDialog = this.f6618m;
                if (episodeInteractiveDialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(episodeInteractiveDialog);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setHybridComponentVisible[");
                sb.append(hashCode());
                sb.append("] show dialog");
                C1636640saB.LIZ(StringBuilderCache.release(sb));
            }
            final View view = this.l;
            if (view == null) {
                return;
            }
            if (!AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                view.setVisibility(0);
            } else {
                IAbsCardWindow iAbsCardWindow = this.n;
                if (iAbsCardWindow != null && AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                    iAbsCardWindow.showWindow();
                }
            }
            WebView webView = this.g;
            if (webView != null) {
                UtilityKotlinExtentionsKt.LJIL(webView);
            }
            this.p = 1;
            if (!this.a) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0s4K
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        this.b.lambda$put$1("data_vs_interactive_widget_region", new RectF(iArr[0], iArr[1], r2 + view.getLayoutParams().width, iArr[1] + view.getLayoutParams().height));
                    }
                });
            }
            if (AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                DataCenter dataCenter = this.b;
                if (dataCenter != null) {
                    IAbsCardWindow iAbsCardWindow2 = this.n;
                    if (iAbsCardWindow2 == null || !iAbsCardWindow2.isShowingWindow()) {
                        z2 = false;
                    }
                    dataCenter.lambda$put$1("data_live_interactive_component_show", Boolean.valueOf(z2));
                }
            } else {
                DataCenter dataCenter2 = this.b;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_live_interactive_component_show", Boolean.TRUE);
                }
            }
            AnonymousClass0701.LJIIIIZZ().LJIIZILJ(this.b);
            if (z) {
                ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().alpha(1.0f);
                if (this.a) {
                    j = 200;
                } else {
                    j = 300;
                }
                viewPropertyAnimatorAlpha.setDuration(j).setListener(new Animator.AnimatorListener() { // from class: X.0sa4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setHybridComponentVisible[");
                        sb2.append(hashCode());
                        sb2.append("]; anim cancel, view=");
                        sb2.append(view.hashCode());
                        C1636640saB.LIZ(StringBuilderCache.release(sb2));
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        view.setAlpha(1.0f);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setHybridComponentVisible[");
                        sb2.append(hashCode());
                        sb2.append("]; anim finish, view=");
                        sb2.append(view.hashCode());
                        C1636640saB.LIZ(StringBuilderCache.release(sb2));
                    }
                }).start();
                return;
            }
            view.setAlpha(1.0f);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setHybridComponentVisible[");
            sb2.append(hashCode());
            sb2.append("]; anim false, view=");
            sb2.append(view.hashCode());
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1922107Ya
    public final void LW0(VSInRoomBannerMessage vSInRoomBannerMessage) {
        IRoom iRoomLJ;
        IRoomAuthStatus roomAuthStatus;
        VSRoomAuthStatus vSRoomAuthStatus;
        if (this.d.isVisible() && vSInRoomBannerMessage != null && this.g != null && vSInRoomBannerMessage.extra() != null) {
            DataCenter dataCenter = this.b;
            if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && (vSRoomAuthStatus = (VSRoomAuthStatus) roomAuthStatus.castToOrNull(VSRoomAuthStatus.class)) != null && !vSRoomAuthStatus.isEnableEpisodeInteractive()) {
                C1636640saB.LIZ("abandon Interact Message cuzz of auth.interactiveComponent is hidden");
            } else {
                ((InterfaceC1419010mvA) Single.just(vSInRoomBannerMessage.extra()).observeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(487), 29)).map(new AFunctionS464S0100000_32((Function1) new ALambdaS887S0100000_3(this, 775), 29)).observeOn(AndroidSchedulers.mainThread()).as(this.d.y0())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, vSInRoomBannerMessage, 210), 337), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(162), 337));
            }
        }
    }

    public final void LJIILIIL(String name, Object data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        AnonymousClass0701.LJIIIIZZ().LIZ(this.h, data, name);
    }

    public final void LJIIJ(IBannerInfo iBannerInfo, boolean z, View view) throws JSONException {
        Uri uriCreateH5SchemeByUrl;
        String h5Url;
        SSWebView sSWebViewLIZJ;
        String lynxUrl;
        String h5Url2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean zLJJJJZI;
        Boolean boolValueOf;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start initHybridComponentForAnnie[");
        sb.append(hashCode());
        sb.append("], contentView:");
        sb.append(view);
        sb.append(",bannerInfo:");
        sb.append(iBannerInfo);
        C1636640saB.LIZ(StringBuilderCache.release(sb));
        Jsb2MethodFinder jsb2MethodFinderLJIILIIL = AnonymousClass0701.LJIIIIZZ().LJIILIIL();
        this.i = jsb2MethodFinderLJIILIIL;
        if (jsb2MethodFinderLJIILIIL == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(hashCode());
            sb2.append("]register interactive jsb failed");
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append(hashCode());
            sb3.append("]register interactive jsb");
            C1636640saB.LIZ(StringBuilderCache.release(sb3));
            AnonymousClass0701.LJIIIIZZ().LJIILLIIL(new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0sZx
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
                    Integer numValueOf;
                    IRoom iRoomLJ;
                    IRoomAuthStatus roomAuthStatus;
                    IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
                    IRoomAuthStatusStyle chatStyle;
                    JSONObject jsonObject = jSONObject;
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    Intrinsics.checkNotNullParameter(callContext, "callContext");
                    LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this.a;
                    DataCenter dataCenter = liveInteractiveAnnieXHelper.b;
                    if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.getRoomAuthSpecialStyle()) != null && (chatStyle = roomAuthSpecialStyle.getChatStyle()) != null) {
                        numValueOf = Integer.valueOf(chatStyle.getUnableStyle());
                    } else {
                        numValueOf = null;
                    }
                    liveInteractiveAnnieXHelper.s = numValueOf;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("interactiveBannerShow[");
                    sb4.append(hashCode());
                    sb4.append("] jsb invoke:");
                    sb4.append(jsonObject);
                    C1636640saB.LIZ(StringBuilderCache.release(sb4));
                    int i2 = 0;
                    if (jsonObject.has("show")) {
                        boolean z2 = JSONObjectProtectorUtils.getBoolean(jsonObject, "show");
                        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = this.a;
                        liveInteractiveAnnieXHelper2.q = z2 ? 1 : 0;
                        if (liveInteractiveAnnieXHelper2.LIZIZ()) {
                            if (z2) {
                                DataCenter dataCenter2 = this.a.b;
                                if (dataCenter2 != null) {
                                    Boolean bool = Boolean.TRUE;
                                    if (Intrinsics.areEqual(dataCenter2.get("match_is_public_interact_tab", (String) bool), bool)) {
                                        this.a.LJIILL(true);
                                    }
                                }
                            } else {
                                this.a.LJIILJJIL(true);
                                DataCenter dataCenter3 = this.a.b;
                                if (dataCenter3 != null) {
                                    dataCenter3.lambda$put$1("cmd_try_show_lock_view_guide_pop", Boolean.TRUE);
                                }
                            }
                            i2 = 1;
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", i2);
                    return jSONObject2;
                }
            }, this.i, "interactiveBannerShow");
            AnonymousClass0701.LJIIIIZZ().LJIILLIIL(new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0mvd
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final JSONObject invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                    int i2;
                    JSONObject params = jSONObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context, "context");
                    String strOptString = params.optString("key");
                    String strOptString2 = params.optString("value", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        InterfaceC1478290oSm<String, String> interfaceC1478290oSm = this.a.k;
                        if (interfaceC1478290oSm != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(this.a.LJIIIZ());
                            sb4.append(strOptString);
                            interfaceC1478290oSm.put(StringBuilderCache.release(sb4), strOptString2);
                        }
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", i2);
                    return jSONObject2;
                }
            }, this.i, "interactiveSetStorage");
            AnonymousClass0701.LJIIIIZZ().LJIILLIIL(new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0mve
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final JSONObject invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                    int i2;
                    JSONObject params = jSONObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context, "context");
                    String strOptString = params.optString("key");
                    String str = null;
                    if (!TextUtils.isEmpty(strOptString)) {
                        InterfaceC1478290oSm<String, String> interfaceC1478290oSm = this.a.k;
                        if (interfaceC1478290oSm != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(this.a.LJIIIZ());
                            sb4.append(strOptString);
                            str = interfaceC1478290oSm.get(StringBuilderCache.release(sb4));
                        }
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", i2);
                    jSONObject2.put("value", str);
                    return jSONObject2;
                }
            }, this.i, "interactiveGetStorage");
            AnonymousClass0701.LJIIIIZZ().LJIILLIIL(new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.07Yi
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                    String value;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context, "context");
                    JSONObject jSONObject = new JSONObject();
                    C1922307Yc c1922307Yc = this.a.j;
                    String str = "";
                    if (c1922307Yc != null) {
                        IRoomEventHub iRoomEventHub = c1922307Yc.g;
                        if (iRoomEventHub == null) {
                            value = "";
                        } else {
                            value = iRoomEventHub.getSeiUpdate().getValue();
                            if (value != null) {
                            }
                        }
                        str = value;
                    }
                    jSONObject.put("code", !TextUtils.isEmpty(str) ? 1 : 0);
                    jSONObject.put("data", str);
                    return jSONObject;
                }
            }, this.i, "getSeiInfo");
            EpisodeInteractiveDialog episodeInteractiveDialog = this.f6618m;
            if (episodeInteractiveDialog != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(episodeInteractiveDialog, new ADListenerS716S0100000_32(this, 3));
            }
        }
        C1618990s7i c1618990s7iLJII = LJII();
        Integer numValueOf = null;
        if (c1618990s7iLJII != null && Intrinsics.areEqual(c1618990s7iLJII.LIZ, iBannerInfo)) {
            Object obj = c1618990s7iLJII.LIZJ;
            if (obj != null) {
                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null);
                if (c07jvLJIJI == null || c1618990s7iLJII.LIZIZ != c07jvLJIJI.LJJJJZI()) {
                    C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.b, null);
                    if (c07jvLJIJI2 != null) {
                        zLJJJJZI = c07jvLJIJI2.LJJJJZI();
                    } else {
                        zLJJJJZI = false;
                    }
                    c1618990s7iLJII.LIZIZ = zLJJJJZI;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('[');
                    sb4.append(hashCode());
                    sb4.append("]roomHorizontalChange: is_horizontal: ");
                    DataCenter dataCenter = this.b;
                    if (dataCenter != null) {
                        boolValueOf = Boolean.valueOf(DataCenterExtensionsKt.LIZLLL(dataCenter, true));
                    } else {
                        boolValueOf = null;
                    }
                    sb4.append(boolValueOf);
                    C1636640saB.LIZ(StringBuilderCache.release(sb4));
                    InterfaceC1923107Yk interfaceC1923107YkLJIIIIZZ = AnonymousClass0701.LJIIIIZZ();
                    JSONObject jSONObject = new JSONObject();
                    DataCenter dataCenter2 = this.b;
                    if (dataCenter2 != null && DataCenterExtensionsKt.LIZLLL(dataCenter2, true)) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("is_horizontal", i ^ 1);
                    interfaceC1923107YkLJIIIIZZ.LIZ(obj, jSONObject, "roomHorizontalChange");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("obtainHybridComponentForAnnie[");
                    sb5.append(hashCode());
                    sb5.append("]: reuse hybrid card, sendRoomHorizontalChangeJSEvent");
                    C1636640saB.LIZ(StringBuilderCache.release(sb5));
                }
            } else {
                obj = null;
            }
            this.h = obj;
            sSWebViewLIZJ = AnonymousClass0701.LJIIIIZZ().LIZJ(this.h);
        } else {
            Context context = this.c;
            if (context != null) {
                C1615520s27 c1615520s27 = new C1615520s27(!z);
                String str = "";
                if (z) {
                    VSBannerInfo vSBannerInfo = (VSBannerInfo) iBannerInfo.castToOrNull(VSBannerInfo.class);
                    if (vSBannerInfo == null || (lynxUrl = vSBannerInfo.getLynxUrl()) == null) {
                        lynxUrl = "";
                    }
                    Uri.Builder builderBuildUpon = AnnieHelper.createLynxSchemeByUrl(LIZ(lynxUrl)).buildUpon();
                    VSBannerInfo vSBannerInfo2 = (VSBannerInfo) iBannerInfo.castToOrNull(VSBannerInfo.class);
                    if (vSBannerInfo2 != null && (h5Url2 = vSBannerInfo2.getH5Url()) != null) {
                        str = h5Url2;
                    }
                    uriCreateH5SchemeByUrl = builderBuildUpon.appendQueryParameter("fallback_url", LIZ(str)).build();
                } else {
                    VSBannerInfo vSBannerInfo3 = (VSBannerInfo) iBannerInfo.castToOrNull(VSBannerInfo.class);
                    if (vSBannerInfo3 != null && (h5Url = vSBannerInfo3.getH5Url()) != null) {
                        str = h5Url;
                    }
                    uriCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(LIZ(str));
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append('[');
                sb6.append(hashCode());
                sb6.append("]load url: ");
                sb6.append(uriCreateH5SchemeByUrl);
                C1636640saB.LIZ(StringBuilderCache.release(sb6));
                InterfaceC1923107Yk interfaceC1923107YkLJIIIIZZ2 = AnonymousClass0701.LJIIIIZZ();
                Intrinsics.checkNotNull(uriCreateH5SchemeByUrl);
                Object obj2 = this.i;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("key1", "value1");
                this.h = interfaceC1923107YkLJIIIIZZ2.LIZIZ(context, uriCreateH5SchemeByUrl, obj2, linkedHashMap, new ALambdaS110S0400000_32(c1615520s27, uriCreateH5SchemeByUrl, this, iBannerInfo, 6), new ALambdaS608S0200000_32(c1615520s27, this, 61));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("obtainHybridComponentForAnnie[");
                sb7.append(hashCode());
                sb7.append("]: obtain instance ");
                sb7.append(this.g);
                C1636640saB.LIZ(StringBuilderCache.release(sb7));
                sSWebViewLIZJ = AnonymousClass0701.LJIIIIZZ().LIZJ(this.h);
            } else {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("obtainHybridComponentForAnnie[");
                sb8.append(hashCode());
                sb8.append("]: return null");
                String msg = StringBuilderCache.release(sb8);
                RuntimeException runtimeException = new RuntimeException("obtainHybridComponentForAnnie null");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALogger.e("LiveInteractive", msg, runtimeException);
                hd0("init", 0L, 1.0f, new JSONObject());
            }
        }
        if (sSWebViewLIZJ != null) {
            AnonymousClass0701.LJIIIIZZ().LJIIIZ(this.h, this.i);
            this.g = sSWebViewLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(sSWebViewLIZJ, new FrameLayout.LayoutParams(-1, -1));
            if (sSWebViewLIZJ.getParent() != null) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("initHybridComponentForAnnie[");
                sb9.append(hashCode());
                sb9.append("]: HybridCard has parentView which need to be removed");
                C1636640saB.LIZ(StringBuilderCache.release(sb9));
                ViewParent parent = sSWebViewLIZJ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, sSWebViewLIZJ);
                }
            }
            boolean z2 = view instanceof ViewGroup;
            if (z2 && (viewGroup2 = (ViewGroup) view) != null) {
                viewGroup2.addView(sSWebViewLIZJ, 0);
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("initHybridComponentForAnnie[");
            sb10.append(hashCode());
            sb10.append("], after add view, contentView now childCount:");
            if (z2 && (viewGroup = (ViewGroup) view) != null) {
                numValueOf = Integer.valueOf(viewGroup.getChildCount());
            }
            sb10.append(numValueOf);
            C1636640saB.LIZ(StringBuilderCache.release(sb10));
        }
        hd0("init", 0L, 1.0f, new JSONObject());
    }

    public LiveInteractiveAnnieXHelper(boolean z, DataCenter dataCenter, Context context, InterfaceC1636590sa6 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = z;
        this.b = dataCenter;
        this.c = context;
        this.d = callback;
        this.e = new NextLiveData<>();
        this.o = new CompositeDisposable();
    }

    @Override // X.InterfaceC1922107Ya
    public final void hd0(String type, long j, float f, JSONObject extra) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        ((InterfaceC1419010mvA) Single.just(extra).observeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) new ALambdaS0S1100101_3(type, this, j, f, 0), 29)).observeOn(AndroidSchedulers.mainThread()).as(this.d.y0())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS25S1100100_32(this, type, j, 2), 337), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(BalanceExecutionNormalLow.ID), 337));
    }
}
