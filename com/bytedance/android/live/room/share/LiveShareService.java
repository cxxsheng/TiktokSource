package com.bytedance.android.live.room.share;

import X.C0PHY;
import X.C1295704vQ;
import X.C1413100mld;
import X.C1423050n1g;
import X.C1423060n1h;
import X.C1427100n8D;
import X.C1427140n8H;
import X.C1449990nj8;
import X.C1483810obg;
import X.C1483850obk;
import X.C1484160ocF;
import X.C1484180ocH;
import X.C1484200ocJ;
import X.C1484210ocK;
import X.C14NT;
import X.C1585380rFV;
import X.C2237351Cao;
import X.C2339971Gbw;
import X.C2339991Gby;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C404910FnS;
import X.C914880Zo3;
import X.C916080Zpz;
import X.C929660aBt;
import X.C929670aBu;
import X.C951490al6;
import X.InterfaceC1259104pW;
import X.InterfaceC1408950mew;
import X.InterfaceC1485280oe3;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.data.GroupPhotoJumpDetail;
import com.bytedance.android.live.browser.jsbridge.base.ShareLiveResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMSharePostscriptConfig;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareTitleWithConListConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class LiveShareService implements ILiveShareService {
    public static final C1484180ocH Companion = new Object() { // from class: X.0ocH
    };
    public SingleSubject<C1427140n8H> liveShareResult;
    public final Lazy iHostShare$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(374));
    public final C14NT callback = new C1483850obk() { // from class: X.0n8J
        @Override // X.C1483850obk, X.C14NT
        public final void LIZ(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            SingleSubject<C1427140n8H> singleSubject = this.LIZ.liveShareResult;
            if (singleSubject != null) {
                singleSubject.onError(throwable);
                this.LIZ.release();
            }
        }

        @Override // X.C1483850obk, X.C14NT
        public final void onSuccess(String str, String str2) {
            SingleSubject<C1427140n8H> singleSubject = this.LIZ.liveShareResult;
            if (singleSubject != null) {
                singleSubject.onSuccess(new C1427140n8H(str, null, new C1427150n8I(null).LIZ));
                this.LIZ.release();
            }
        }

        @Override // X.C1483850obk, X.InterfaceC1440310nTW
        public final void LIZIZ(String str, String str2, Map<String, List<String>> map) {
            SingleSubject<C1427140n8H> singleSubject = this.LIZ.liveShareResult;
            if (singleSubject != null) {
                new C1427150n8I(null);
                singleSubject.onSuccess(new C1427140n8H(str, null, map));
                this.LIZ.release();
            }
        }
    };
    public final InterfaceC1408950mew valueCallback = new InterfaceC1408950mew() { // from class: X.0ocI
    };

    public final void release() {
        this.liveShareResult = null;
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public BaseStatefulMethod<LiveWebShareParams, Object> getShareFullParamsMethod() {
        return new C1413100mld();
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public BaseStatefulMethod<C0PHY, ShareLiveResultModel> getShareLiveMethod() {
        return new ShareLiveMethod();
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public BaseStatelessMethod<JSONObject, JSONObject> getShareScreenMethod() {
        return new C1449990nj8();
    }

    private final IHostShare getIHostShare() {
        return (IHostShare) this.iHostShare$delegate.getValue();
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public boolean enableFilterBusinessAccount() {
        return getIHostShare().enableFilterBusinessAccount();
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public Pair<Boolean, String> getSharePanelMoreText() {
        return getIHostShare().getSharePanelMoreText();
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public void addShareContactsListComponent(LiveIMShareTitleWithConListConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        getIHostShare().addShareContactsListComponent(config);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public C1585380rFV getContactUserObjById(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return getIHostShare().getContactUserById(conversationId);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public BaseStatefulMethod<C1423060n1h, Object> getShareInfoMethod(IShareInfoProvider shareInfoListener) {
        Intrinsics.checkNotNullParameter(shareInfoListener, "shareInfoListener");
        return new C1423050n1g(shareInfoListener);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public BaseStatefulMethod<LiveWebShareParams, Object> getSharePanelMethod(IShareInfoProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1483810obg(provider);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public InterfaceC1259104pW addSharePostscriptComponent(LiveIMSharePostscriptConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC1259104pW interfaceC1259104pWAddSharePostscriptComponent = getIHostShare().addSharePostscriptComponent(config);
        Intrinsics.checkNotNullExpressionValue(interfaceC1259104pWAddSharePostscriptComponent, "addSharePostscriptComponent(...)");
        return interfaceC1259104pWAddSharePostscriptComponent;
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public Map<String, String> getToUserConversationId(C1585380rFV contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Map<String, String> toUserConversationId = getIHostShare().getToUserConversationId(contact);
        Intrinsics.checkNotNullExpressionValue(toUserConversationId, "getToUserConversationId(...)");
        return toUserConversationId;
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public String getIMContactConversationId(C1585380rFV contactUser) {
        Intrinsics.checkNotNullParameter(contactUser, "contactUser");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIMContactConversationId: ");
        String string = contactUser.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(C916080Zpz.LIZIZ(string));
        ALogger.i("LiveShareService", StringBuilderCache.release(sb));
        return getIHostShare().getIMContactConversationId(contactUser);
    }

    @Override // com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService
    public Single<C1427140n8H> getShortUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getShortUrl: ");
        sb.append(url);
        ALogger.i("LiveShareService", StringBuilderCache.release(sb));
        getIHostShare().getShortUrl(url, this.valueCallback);
        SingleSubject<C1427140n8H> singleSubject = new SingleSubject<>();
        this.liveShareResult = singleSubject;
        return singleSubject;
    }

    @Override // com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService
    public Map<String, String> getLocalLifeShareParams(String shareInfo) throws JSONException {
        C404910FnS c404910FnSLIZ;
        C1484210ocK c1484210ocK;
        C2339971Gbw c2339971GbwLIZ;
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            C1484200ocJ c1484200ocJ = (C1484200ocJ) GsonHelper.get().fromJson(shareInfo, C1484200ocJ.class);
            if (c1484200ocJ == null || (c404910FnSLIZ = c1484200ocJ.LIZ()) == null) {
                return linkedHashMap;
            }
            String strLIZ = c404910FnSLIZ.LIZ();
            if (TextUtils.isEmpty(strLIZ) || (c1484210ocK = (C1484210ocK) GsonHelper.get().fromJson(strLIZ, C1484210ocK.class)) == null || (c2339971GbwLIZ = c1484210ocK.LIZ()) == null) {
                return linkedHashMap;
            }
            String strLIZIZ = c2339971GbwLIZ.LIZIZ();
            String str = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            C2339991Gby c2339991GbyLIZ = c2339971GbwLIZ.LIZ();
            if (c2339991GbyLIZ == null) {
                return linkedHashMap;
            }
            String strLIZ2 = c2339991GbyLIZ.LIZ();
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            String strValueOf = String.valueOf(c2339971GbwLIZ.LIZJ());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("play_share_id", strLIZIZ);
            jSONObject.put("share_task_fromuser_status", strValueOf);
            linkedHashMap.put("share_task_fromuser_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            linkedHashMap.put("play_id", str);
            linkedHashMap.put("play_share_id", strLIZIZ);
            linkedHashMap.put("share_module_status", strValueOf);
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.liv208", "gloclifshp", "java/lang/Exception", ProfileManager.VERSION);
            return linkedHashMap;
        }
    }

    public final void showShareDialog(C1484160ocF c1484160ocF, C14NT c14nt) {
        doDouyinShowShareDialog(c1484160ocF, c14nt);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public void cacheMob(Context context, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        getIHostShare().cacheMob(context, map);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public IJavaMethod getShareMethod(WeakReference<Context> mContextRef, IShareInfoProvider provider) {
        Intrinsics.checkNotNullParameter(mContextRef, "mContextRef");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1427100n8D(mContextRef, provider);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public boolean isShareAvailable(Activity activity, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShareAvailable \n hostShareType: ");
        sb.append(str);
        ALogger.i("LiveShareService", StringBuilderCache.release(sb));
        return getIHostShare().isShareAvailable(str, activity);
    }

    private final void doDouyinShowShareDialog(C1484160ocF c1484160ocF, C14NT c14nt) {
        if (Intrinsics.areEqual(c1484160ocF.LJIIL, Boolean.TRUE)) {
            IHostShare iHostShare = getIHostShare();
            Activity activity = c1484160ocF.LIZIZ;
            ShareParams shareParams = c1484160ocF.LIZLLL;
            if (c14nt == null) {
                c14nt = this.callback;
            }
            iHostShare.showNewShareDialog(activity, shareParams, c14nt);
            return;
        }
        IHostShare iHostShare2 = getIHostShare();
        Activity activity2 = c1484160ocF.LIZIZ;
        ShareParams shareParams2 = c1484160ocF.LIZLLL;
        if (c14nt == null) {
            c14nt = this.callback;
        }
        iHostShare2.showShareDialog(activity2, shareParams2, c14nt);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public boolean openInstallApp(Context context, String str) {
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    if (str == null) {
                        str = "";
                    }
                    Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(packageManager, str);
                    if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
                        if (context != null) {
                            AppJumpEntry.startActivityUnsafe(context, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage, TokenCert.Companion.with("bpea-screen_share_open_third_app"));
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.uti.liv596", "opins2app", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveShareHelper", e.getMessage());
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public void promotion(Activity activity, ShareParams shareParams) {
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("promotion: ");
        String string = shareParams.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(C916080Zpz.LIZIZ(string));
        ALogger.i("LiveShareService", StringBuilderCache.release(sb));
        getIHostShare().promotion(activity, shareParams);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public void reportLiveShareEvent(String event, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C2359291HGy.LIZLLL().sendLog(event, extra, C274780Aj3.class, Room.class);
        logTrace(event, extra);
    }

    public final void logTrace(String event, Map<String, String> extraMap) {
        String currentUserIdStr;
        String ownerUserIdString;
        String idStr;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (!new SSettingKey<Boolean>() { // from class: X.0OpM
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        Room currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext();
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(event, "live_share");
        c929660aBtLIZ.LJ = "webcast_client_community";
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        String currentUserIdStr2 = null;
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
        if (currentRoomFromRoomContext != null) {
            ownerUserIdString = currentRoomFromRoomContext.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        c929660aBtLIZ.LJII = ownerUserIdString;
        if (currentRoomFromRoomContext != null) {
            idStr = currentRoomFromRoomContext.getIdStr();
        } else {
            idStr = null;
        }
        c929660aBtLIZ.LJI = idStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User2 != null) {
            currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr();
        }
        c929660aBtLIZ.LIZJ = currentUserIdStr2;
        C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
        try {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "message", extraMap.toString());
            C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.liv208", "ltra1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveShareService", "IllegalArgumentException error: " + e);
        }
    }

    @Override // com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService
    public void getQrCodeInfo(int i, String objectId, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getQrCodeInfo \n schemaType: ");
        sb.append(i);
        sb.append(" \n objectId: ");
        sb.append(objectId);
        ALogger.i("LiveShareService", StringBuilderCache.release(sb));
        getIHostShare().getQrCodeInfo(i, objectId, callback);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public Disposable showGroupPhotoDialog(Context context, GroupPhotoJumpDetail groupPhotoJumpDetail, DataCenter dataCenter) {
        FragmentManager supportFragmentManager;
        ALogger.i("LiveShareService", "open GroupPhotoDialogFragment");
        if (groupPhotoJumpDetail == null) {
            ALogger.e("LiveShareService", "GroupPhotoJumpDetail is null");
            return null;
        }
        if (!new SSettingKey<Boolean>() { // from class: X.0Ona
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ALogger.i("LiveShareService", "block open GroupPhotoDialogFragment");
            return null;
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ == null || (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) == null) {
            ActivityUtil.LIZ.getClass();
            FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(ActivityUtil.LIZLLL());
            if (fragmentActivityLIZIZ2 == null || (supportFragmentManager = fragmentActivityLIZIZ2.getSupportFragmentManager()) == null) {
                ALogger.e("LiveShareService", "fragmentManager is null");
                return null;
            }
        }
        return C951490al6.LIZ(supportFragmentManager, groupPhotoJumpDetail, dataCenter);
    }

    @Override // com.bytedance.android.live.room.api.ILiveShareService
    public void getQrCodeFromUrl(int i, String objectId, String editionUid, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        Intrinsics.checkNotNullParameter(editionUid, "editionUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getQrCodeFromUrl \n schemaType: ");
        sb.append(i);
        sb.append(" \n objectId: ");
        sb.append(objectId);
        sb.append(" \n editionUid: ");
        sb.append(editionUid);
        ALogger.i("LiveShareService", StringBuilderCache.release(sb));
        getIHostShare().getQrCodeFromUrl(i, objectId, editionUid, callback);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0162  */
    @Override // com.bytedance.android.live.room.api.ILiveShareService, com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.reactivex.Single<X.C1427140n8H> share(X.C1484160ocF r13, java.lang.String r14, com.bytedance.android.live.room.api.share.model.LiveShareType r15, X.C14NT r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.share.LiveShareService.share(X.0ocF, java.lang.String, com.bytedance.android.live.room.api.share.model.LiveShareType, X.14NT):io.reactivex.Single");
    }
}
