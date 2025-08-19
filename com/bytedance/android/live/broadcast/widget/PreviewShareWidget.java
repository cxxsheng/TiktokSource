package com.bytedance.android.live.broadcast.widget;

import X.C1409110mfC;
import X.C1419050mvE;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1463580o53;
import X.C1634230sWI;
import X.C1820206xp;
import X.C1820306xq;
import X.C1873907Fm;
import X.C20675715oe;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C280530AsK;
import X.InterfaceC1093570eSG;
import X.InterfaceC1419010mvA;
import X.InterfaceC1440310nTW;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "SHARE")
/* loaded from: classes25.dex */
public final class PreviewShareWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final boolean q;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewShareWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3888;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1419050mvE.LIZ.getClass();
        C1419050mvE.LIZ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewShareWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    public PreviewShareWidget() {
        Boolean value = C1820306xq.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.q = value.booleanValue();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("streaming_type", "general"), TuplesKt.to("event_belong", "event_belong"), TuplesKt.to("user_type", "anchor"));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String idString;
        super.onCreate();
        C1409110mfC.LIZ = false;
        C1409110mfC.LIZIZ = "";
        if (C1409110mfC.LIZJ.booleanValue()) {
            Jg().bl1(AFLambdaS388S0000000_30.get$arr$(88));
        }
        this.k = new ALambdaS914S0100000_30(this, 457);
        if (C1820206xp.LIZ.getValue().booleanValue()) {
            C1419050mvE c1419050mvE = C1419050mvE.LIZ;
            String strLIZLLL = C1441520nVT.LIZLLL();
            c1419050mvE.getClass();
            C1419050mvE.LIZJ(this, strLIZLLL);
        }
        if (C1441540nVV.LIZIZ()) {
            this.l = new ALambdaS861S0100000_30(this, 313);
            return;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && (idString = currentUser.getIdString()) != null && C280530AsK.LIZIZ(idString)) {
            ((InterfaceC1419010mvA) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().LLILZ(idString).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 458), 203), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 459), 203));
        } else {
            xh();
        }
    }

    public final void zh() {
        C1463580o53 c1463580o53;
        final LiveMode value = Jg().gl1().getValue();
        String value2 = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, r[0])).cm1().getValue();
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        RoomCreateInfo value3 = Jg().kl1().getValue();
        if (value3 != null) {
            c1463580o53 = value3.W;
        } else {
            c1463580o53 = null;
        }
        C20675715oe c20675715oeBuildUponUser = ShareParams.buildUponUser(User.from(currentUser));
        c20675715oeBuildUponUser.LJJJJZ = new InterfaceC1093570eSG() { // from class: X.0nTT
            @Override // X.InterfaceC1093570eSG
            public final void f() {
            }

            @Override // X.InterfaceC1093570eSG
            public final void k() {
            }
        };
        c20675715oeBuildUponUser.LJIILL = value2;
        String str = "";
        c20675715oeBuildUponUser.LJIILJJIL = "";
        c20675715oeBuildUponUser.LJIJJ = true;
        if (C1409110mfC.LIZJ.booleanValue() && c1463580o53 != null && c1463580o53.d && c1463580o53.c.length() > 0) {
            c20675715oeBuildUponUser.LJJLIIIJLJLI = c1463580o53.c;
        }
        c20675715oeBuildUponUser.LJJIJL = ShareScene.PRE_LIVE;
        c20675715oeBuildUponUser.LIZIZ = 0L;
        c20675715oeBuildUponUser.LLIIII = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            Map<String, String> map = filter.getMap();
            Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
            linkedHashMap.putAll(map);
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter2 != null) {
            Map<String, String> map2 = filter2.getMap();
            Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
            linkedHashMap.putAll(map2);
        }
        linkedHashMap.put("anchor_id", C1441520nVT.LIZLLL());
        linkedHashMap.put("live_type", C1441520nVT.LJII(value));
        c20675715oeBuildUponUser.LJJIIZ = linkedHashMap;
        C1419050mvE.LIZ.getClass();
        c20675715oeBuildUponUser.LJJJJ = C1419050mvE.LIZLLL;
        if (currentUser.isEnableShowCommerceSale()) {
            HashMap map3 = new HashMap();
            map3.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            map3.put("enter_from", "live");
            map3.put("author_id", currentUser.getIdString());
            map3.put("user_id", currentUser.getIdString());
            map3.put("share_content", "live");
            String secUid = currentUser.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            map3.put("secuid", str);
            map3.put("share_action_type", "click");
            C2359291HGy.LIZLLL().sendLogNoPrefix("ecom_share_button_click", map3, new C274780Aj3(), Room.class);
            Bundle bundleLIZIZ = c20675715oeBuildUponUser.LIZIZ();
            if (bundleLIZIZ != null) {
                map3.put("is_ec_shopping", ProfileManager.VERSION);
                String json = SerializeUtilKt.toJson(map3);
                if (json != null) {
                    bundleLIZIZ.putString("ecom_share_track_params", json);
                }
            }
        }
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        c1873907Fm.LIZLLL = c20675715oeBuildUponUser.LIZ();
        c1873907Fm.LJIIL = this.q;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c1873907Fm.LIZIZ = (Activity) context;
        iLiveShareService.share(c1873907Fm.LIZ(), "PreviewShareWidget", LiveShareType.SHARE_DIALOG, new InterfaceC1440310nTW() { // from class: X.0nTV
            @Override // X.C14NT
            public final void LIZ(Throwable th) {
            }

            @Override // X.C14NT
            public final boolean LIZJ(ShareParams shareParams) {
                return false;
            }

            @Override // X.C14NT
            public final void onSuccess(String platform, String shareType) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(shareType, "shareType");
                LIZIZ(platform, shareType, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1440310nTW
            public final void LIZIZ(String str2, String str3, Map<String, List<String>> map4) {
                Map mapLJFF = C1441520nVT.LJFF(this.LIZ.g, "live_take_page", value);
                mapLJFF.put("request_page", "live_take_page");
                mapLJFF.put("streaming_type", "general");
                mapLJFF.put("user_type", "anchor");
                mapLJFF.put("event_belong", "live");
                if (str2 == null) {
                    str2 = "";
                }
                mapLJFF.put("share_platform", str2);
                mapLJFF.put("enter_from", "share_panel");
                if (map4 != null) {
                    HashMap map5 = (HashMap) map4;
                    List list = (List) map5.get("to_user_ids");
                    List list2 = (List) map5.get("conversation_ids");
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            mapLJFF.put("to_user_id", it.next());
                            C2359291HGy.LIZLLL().sendLog("share", mapLJFF, new Object[0]);
                        }
                    }
                    if (list2 != null) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            mapLJFF.put("conversation_id", it2.next());
                            C2359291HGy.LIZLLL().sendLog("share", mapLJFF, new Object[0]);
                        }
                    }
                    if (CollectionUtils.isEmpty(list) && CollectionUtils.isEmpty(list2)) {
                        C2359291HGy.LIZLLL().sendLog("share", mapLJFF, new Object[0]);
                        return;
                    }
                    return;
                }
                C2359291HGy.LIZLLL().sendLog("share", mapLJFF, new Object[0]);
            }
        });
        if (C1441540nVV.LIZ().booleanValue()) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Map<String, String> mapLJFF = C1441520nVT.LJFF(this.g, "live_take_page", value);
            mapLJFF.put("request_page", "live_take_page");
            mapLJFF.put("streaming_type", "general");
            mapLJFF.put("user_type", "anchor");
            mapLJFF.put("event_belong", "event_belong");
            iLiveLoggerLIZLLL.sendLog("share_icon_click", mapLJFF, new Object[0]);
        }
    }
}
