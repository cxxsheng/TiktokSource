package com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.setting;

import X.AbstractC1602330rgq;
import X.C04W5;
import X.C05F3;
import X.C1602310rgo;
import X.C1602320rgp;
import X.C1602370rgu;
import X.C637200OsF;
import X.InterfaceC1602380rgv;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager.SimpleSettingManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.barrage.ChangeSettingSource;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SimpleZDanmakuSettingDialogFragment extends LiveDialogFragment implements InterfaceC1602380rgv {
    public static final C1602320rgp Companion = new C1602320rgp();
    public TextView closeButton;
    public final C1602310rgo danmakuSetting;
    public C04W5 openParams;
    public TextView resetButton;
    public final Lazy settingComponents$delegate;

    @JvmStatic
    public static final void open(Context context, C04W5 c04w5) {
        Companion.getClass();
        C1602320rgp.LIZ(context, c04w5);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/zdanmaku/simplewidget/setting/SimpleZDanmakuSettingDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SimpleZDanmakuSettingDialogFragment";
    }

    public final List<AbstractC1602330rgq> getSettingComponents() {
        return (List) this.settingComponents$delegate.getValue();
    }

    @Override // X.InterfaceC1602380rgv
    public void notifySimpleDanmakuConfigChange() {
        PluginProperty<Integer> pluginProperty = SimpleSettingManager.LIZ;
        RxBus.LIZJ().LIZ(C1602370rgu.LIZ);
    }

    public SimpleZDanmakuSettingDialogFragment() {
        PluginProperty<Integer> pluginProperty = SimpleSettingManager.LIZ;
        this.danmakuSetting = SimpleSettingManager.LIZIZ();
        this.settingComponents$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 353));
    }

    private final void configCloseButton() {
        TextView textView = this.closeButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 916)));
        }
    }

    private final void configResetButton() {
        TextView textView = this.resetButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 917)));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (isVertical()) {
            i = R.style.__res_0x7f120b78;
        } else {
            i = R.style.__res_0x7f120c94;
        }
        setStyle(1, i);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Iterator<T> it = getSettingComponents().iterator();
        while (it.hasNext()) {
            ((AbstractC1602330rgq) it.next()).LJ();
        }
    }

    @Override // X.InterfaceC1602380rgv
    public void saveSimpleDanmakuConfigSP(ChangeSettingSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        PluginProperty<Integer> pluginProperty = SimpleSettingManager.LIZ;
        SimpleSettingManager.LJ(this.danmakuSetting, source);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveSimpleDanmakuConfigSP: ");
        sb.append(this.danmakuSetting);
        C637200OsF.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Iterator<T> it = getSettingComponents().iterator();
        while (it.hasNext()) {
            ((AbstractC1602330rgq) it.next()).LIZLLL();
        }
        configResetButton();
        configCloseButton();
        sendLog("livesdk_preview_bullet_comment_setting_panel_show", null);
    }

    @Override // X.InterfaceC1602380rgv
    public void sendLog(String name, Map<String, String> map) {
        String str;
        String str2;
        String str3;
        String str4;
        String idStr;
        Room room;
        String ownerUserIdString;
        Room room2;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_page", "live");
        C04W5 c04w5 = this.openParams;
        String str5 = "";
        if (c04w5 == null || (map5 = c04w5.LIZIZ) == null || (str = map5.get("action_type")) == null) {
            str = "";
        }
        linkedHashMap.put("action_type", str);
        C04W5 c04w52 = this.openParams;
        if (c04w52 == null || (map4 = c04w52.LIZIZ) == null || (str2 = map4.get("enter_from_merge")) == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_from_merge", str2);
        C04W5 c04w53 = this.openParams;
        if (c04w53 == null || (map3 = c04w53.LIZIZ) == null || (str3 = map3.get("enter_method")) == null) {
            str3 = "";
        }
        linkedHashMap.put("enter_method", str3);
        C04W5 c04w54 = this.openParams;
        if (c04w54 == null || (map2 = c04w54.LIZIZ) == null || (str4 = map2.get("request_id")) == null) {
            str4 = "";
        }
        linkedHashMap.put("request_id", str4);
        C04W5 c04w55 = this.openParams;
        if (c04w55 == null || (room2 = c04w55.LIZ) == null || (idStr = room2.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        C04W5 c04w56 = this.openParams;
        if (c04w56 != null && (room = c04w56.LIZ) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            str5 = ownerUserIdString;
        }
        linkedHashMap.put("anchor_id", str5);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        MiddlewareLiveLogger.inst().sendLog(name, linkedHashMap, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ea3, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            for (AbstractC1602330rgq abstractC1602330rgq : getSettingComponents()) {
                abstractC1602330rgq.LIZJ(inflater, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, abstractC1602330rgq.LIZ()));
            }
            this.resetButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v45);
            this.closeButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dw5);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
