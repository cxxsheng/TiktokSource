package com.bytedance.android.live.broadcast.setting;

import X.C07OU;
import X.C0A22;
import X.C1295704vQ;
import X.C1443410nYW;
import X.C1443430nYY;
import X.C1443890nZI;
import X.C1774006qN;
import X.C1904207Rd;
import X.C303170Bnk;
import X.C303190Bnm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1950507dk;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.core.setting.LIVE_AUDIO_SUBTITLE_SETTING;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.setting.AllowAudienceRequestExplainingProducts;
import com.bytedance.android.livesdk.chatroom.ui.setting.AllowAudienceShareSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.LiveRealTimePlaybackSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.LiveRoomCommentSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.RecordReplayHighlightsSetting;
import com.bytedance.android.livesdk.chatroom.ui.setting.SyncCommerceExplainingToProductDetailPage;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public final class PreviewSettingItemProvider {
    public final InterfaceC1950507dk LIZ;
    public final StartLiveViewModel LIZIZ;
    public LiveMode LIZJ;

    public static RoomCreateInfo.ConfigItem LIZIZ() {
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value;
        RoomCreateInfo.CreatePageConfig createPageConfig;
        Map<String, RoomCreateInfo.TabConfig> map;
        RoomCreateInfo.TabConfig tabConfig;
        List<RoomCreateInfo.ConfigItem> list;
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ == null || (interfaceC1162704ZyKl1 = previewWidgetContextLIZ.kl1()) == null || (value = interfaceC1162704ZyKl1.getValue()) == null || (createPageConfig = value.H1) == null || (map = createPageConfig.b) == null || (tabConfig = map.get("audio")) == null || (list = tabConfig.a) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        RoomCreateInfo.ConfigItem configItem = null;
        while (it.hasNext()) {
            List<RoomCreateInfo.GroupConfig> list2 = ((RoomCreateInfo.ConfigItem) it.next()).n;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    List<RoomCreateInfo.ConfigItem> list3 = ((RoomCreateInfo.GroupConfig) it2.next()).b;
                    if (list3 != null) {
                        for (RoomCreateInfo.ConfigItem configItem2 : list3) {
                            String str = configItem2.a;
                            if (str != null && StringsKt__StringsJVMKt.equals$default(str, LIVE_AUDIO_SUBTITLE_SETTING.INSTANCE.getValue().getAudioSubtitleSwitchName(), false, 2, null)) {
                                configItem = configItem2;
                            }
                        }
                    }
                }
            }
        }
        return configItem;
    }

    public final List<Object> LIZJ(Context context) throws IllegalAccessException, InstantiationException {
        boolean z;
        long jLongValue;
        String value;
        InterfaceC1162704Zy<String> interfaceC1162704ZyDl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAm1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtFl1;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value2;
        final boolean z2;
        boolean zLIZ;
        boolean z3;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl12;
        RoomCreateInfo value3;
        boolean z4;
        Intrinsics.checkNotNullParameter(context, "context");
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ != null) {
            this.LIZJ = previewWidgetContextLIZ.gl1().getValue();
        }
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        if (LIZLLL(RecordReplayHighlightsSetting.class)) {
            InterfaceC1950507dk interfaceC1950507dk = this.LIZ;
            ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 218);
            ALambdaS861S0100000_30 aLambdaS861S0100000_302 = new ALambdaS861S0100000_30(this, 219);
            if (this.LIZJ == LiveMode.MEDIA) {
                z4 = true;
            } else {
                z4 = false;
            }
            arrayList.add(new RecordReplayHighlightsSetting(context, interfaceC1950507dk, true, aLambdaS861S0100000_30, aLambdaS861S0100000_302, false, z4));
        }
        if (LIZLLL(ECReplaySettingItem.class)) {
            arrayList.add(new ECReplaySettingItem(context, this.LIZ, new ALambdaS861S0100000_30(this, 220), this.LIZJ));
        }
        if (LIZLLL(LiveRealTimePlaybackSettingItem.class)) {
            InterfaceC1950507dk interfaceC1950507dk2 = this.LIZ;
            Boolean boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            arrayList.add(new LiveRealTimePlaybackSettingItem(context, interfaceC1950507dk2, boolLIZ.booleanValue(), false));
        }
        if (LIZLLL(PublishFullRecordToProfileSettingItem.class)) {
            arrayList.add(new PublishFullRecordToProfileSettingItem(this.LIZ));
        }
        if (LIZLLL(PreviewAudioSubtitleSettingItem.class)) {
            PreviewWidgetContext previewWidgetContextLIZ2 = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ2 != null && (interfaceC1162704ZyKl12 = previewWidgetContextLIZ2.kl1()) != null && (value3 = interfaceC1162704ZyKl12.getValue()) != null) {
                zLIZ = C0A22.LIZ(value3);
            } else {
                zLIZ = false;
            }
            RoomCreateInfo.ConfigItem configItemLIZIZ = LIZIZ();
            if (configItemLIZIZ != null) {
                z3 = configItemLIZIZ.l;
            } else {
                z3 = false;
            }
            arrayList.add(new PreviewAudioSubtitleSettingItem(z3, zLIZ, this.LIZ));
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (LIZLLL(SyncCommerceExplainingToProductDetailPage.class) && fragmentActivityLIZIZ != null) {
            arrayList.add(new SyncCommerceExplainingToProductDetailPage(fragmentActivityLIZIZ, true, this.LIZ));
        }
        LIZ(C1443410nYW.class, arrayList);
        if (LIZLLL(AllowAudienceRequestExplainingProducts.class) && fragmentActivityLIZIZ != null) {
            arrayList.add(new AllowAudienceRequestExplainingProducts(fragmentActivityLIZIZ, this.LIZ));
        }
        if (LIZLLL(C1774006qN.class)) {
            if (this.LIZJ == LiveMode.MEDIA) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList.add(new C1904207Rd(z2) { // from class: X.06qN
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    boolean z6;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e7f);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    boolean zLIZIZ = C1773706qK.LIZIZ();
                    if (C1773706qK.LIZJ() && !LivePluginProperties.HAS_SHOW_ANCHOR_BACKTRACK_SETTING_DOT_PRE_LIVE.LIZ().booleanValue() && !z2) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int iIntValue = C1769806ph.LIZ.getValue().intValue();
                    String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f118e7e, String.valueOf(iIntValue <= 0 ? 5 : iIntValue));
                    Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                    super(zLIZIZ, z6, false, strLJJIII, strLJJIIJ, null, 112);
                    if (this.k) {
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.HAS_SHOW_ANCHOR_BACKTRACK_SETTING_DOT_PRE_LIVE;
                        Boolean bool = Boolean.TRUE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                    }
                }

                @Override // X.C1904207Rd
                public final void LIZLLL(C07RT holder, boolean z6) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    this.n = z6;
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_ANCHOR_BACKTRACK_SWITCH;
                    Boolean boolValueOf = Boolean.valueOf(z6);
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, boolValueOf);
                    if (z6) {
                        HashMap map = new HashMap();
                        map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                        map.put("live_type", C1773706qK.LIZ(null));
                        map.put("room_id", "");
                        map.put("_param_live_platform", "live");
                        map.put("event_belong", "live");
                        map.put("event_page", "live_take_page");
                        map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_swich_open", map, new C274780Aj3());
                        return;
                    }
                    HashMap map2 = new HashMap();
                    map2.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                    map2.put("live_type", C1773706qK.LIZ(null));
                    map2.put("room_id", "");
                    map2.put("_param_live_platform", "live");
                    map2.put("event_belong", "live");
                    map2.put("event_page", "live_take_page");
                    map2.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_swich_close", map2, new Object[0]);
                }
            });
        }
        if (LIZLLL(C303190Bnm.class)) {
            arrayList.add(new C303190Bnm(this.LIZ));
        }
        LIZ(LiveRoomCommentSettingItem.class, arrayList);
        LIZ(AllowAudienceShareSettingItem.class, arrayList);
        if (LIZLLL(PreviewAudienceSeeOthersProfileSetting.class)) {
            arrayList.add(new PreviewAudienceSeeOthersProfileSetting(C1443890nZI.LIZ(), this.LIZ));
        }
        if (LIZLLL(C07OU.class)) {
            PreviewWidgetContext previewWidgetContextLIZ3 = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ3 != null && (interfaceC1162704ZyKl1 = previewWidgetContextLIZ3.kl1()) != null && (value2 = interfaceC1162704ZyKl1.getValue()) != null) {
                z = value2.D;
            } else {
                z = false;
            }
            InterfaceC1950507dk interfaceC1950507dk3 = this.LIZ;
            StartLiveViewModel startLiveViewModel = this.LIZIZ;
            if (startLiveViewModel != null && (interfaceC1162204ZtFl1 = startLiveViewModel.Fl1()) != null && interfaceC1162204ZtFl1.getValue().intValue() == 0) {
                z5 = true;
            }
            boolean z6 = !z5;
            StartLiveViewModel startLiveViewModel2 = this.LIZIZ;
            if (startLiveViewModel2 != null && (interfaceC1162204ZtAm1 = startLiveViewModel2.am1()) != null) {
                jLongValue = interfaceC1162204ZtAm1.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            StartLiveViewModel startLiveViewModel3 = this.LIZIZ;
            if (startLiveViewModel3 == null || (interfaceC1162704ZyDl1 = startLiveViewModel3.Dl1()) == null || (value = interfaceC1162704ZyDl1.getValue()) == null) {
                value = "";
            }
            arrayList.add(new C07OU(true, z, null, interfaceC1950507dk3, z6, jLongValue, value));
        }
        LIZ(C1443430nYY.class, arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(java.lang.Class<?> r8) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.setting.PreviewSettingItemProvider.LIZLLL(java.lang.Class):boolean");
    }

    public PreviewSettingItemProvider(InterfaceC1950507dk listDialogAbility, StartLiveViewModel startLiveViewModel) {
        Intrinsics.checkNotNullParameter(listDialogAbility, "listDialogAbility");
        this.LIZ = listDialogAbility;
        this.LIZIZ = startLiveViewModel;
        this.LIZJ = LiveMode.UNDEFINED;
    }

    public final void LIZ(Class cls, List list) throws IllegalAccessException, InstantiationException {
        if (LIZLLL(cls)) {
            Object objNewInstance = cls.newInstance();
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            ((ArrayList) list).add(objNewInstance);
        }
    }
}
