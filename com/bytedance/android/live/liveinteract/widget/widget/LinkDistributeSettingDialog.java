package com.bytedance.android.live.liveinteract.widget.widget;

import X.AbstractC19783912Ly;
import X.C0BP5;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C310510Bza;
import X.C310530Bzc;
import X.C310570Bzg;
import X.C310580Bzh;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC310590Bzi;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkDistributeSettingDialog extends CommonBottomDialog {
    public static final C310510Bza Companion = new C310510Bza();
    public final int RES_ID_NONE;
    public CompositeDisposable compositeDisposable;
    public final int curItemValue;
    public final String from;
    public final boolean fromHost;
    public List<C310570Bzg> itemData;
    public final Lazy mItemContainer$delegate;
    public List<View> mList;
    public final InterfaceC310590Bzi mSettingCallback;
    public String requestPage;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog.initItemView()");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39f1;
    }

    public final int getRES_ID_NONE() {
        return this.RES_ID_NONE;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final View.OnClickListener getItemListener() {
        return new ACListenerS43S0100000_6(this, 196);
    }

    private final ViewGroup getMItemContainer() {
        return (ViewGroup) this.mItemContainer$delegate.getValue();
    }

    public final void buildLinkDistributeDialog() {
        setChatControlItemData(this.itemData, getItemListener());
    }

    private final void initCancelBtn() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._15d_res_0x7f0ab6b0), new ACListenerS40S0100000_2(this, 432));
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Window window;
        super.dismiss();
        if (this.fromHost && (window = getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            window.setAttributes(attributes);
        }
    }

    private final void resetCheckState() {
        Iterator<View> it = this.mList.iterator();
        while (it.hasNext()) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(it.next(), R.id.mdz)).setImageResource(this.RES_ID_NONE);
        }
    }

    private final void initHeader() {
        View viewFindViewById;
        Map map = (Map) C0Q6W.LLLFZ.getValue(null, C0Q6W.LIZ[161]);
        if (map != null) {
            ((ImageView) findViewById(R.id.m8o)).setVisibility(0);
            String str = (String) map.get(MiPushMessage.KEY_TITLE);
            if (str != null) {
                ((TextView) findViewById(R.id._2ky_res_0x7f0ab9c5)).setText(str);
            }
            String str2 = (String) map.get("rule_url");
            if (str2 != null && (viewFindViewById = findViewById(R.id.m8o)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS29S1100000_2(this, str2, 6));
            }
        }
    }

    public final void logDistributionItemSelect() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        TalkRoomLogUtils.LJLJLLL(currentScene, linkedHashMap);
        Companion.getClass();
        linkedHashMap.put("selection", C310510Bza.LIZ());
        linkedHashMap.put("request_page", this.from);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_distribution_popup_select", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    private final void initItemView() {
        Resources resources;
        String string;
        for (C310570Bzg c310570Bzg : this.itemData) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3aaf, (ViewGroup) null);
            android_view_View_fork_by_sceneContext_setId(viewInflate, c310570Bzg.LIZJ);
            getMItemContainer().addView(viewInflate);
            Intrinsics.checkNotNull(viewInflate);
            addView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, c310570Bzg.LJ);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2kx_res_0x7f0ab9c4);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2kw_res_0x7f0ab9c3);
            if (TextUtils.isEmpty(c310570Bzg.LIZIZ)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(c310570Bzg.LIZIZ);
            }
            if (TextUtils.isEmpty(c310570Bzg.LIZ)) {
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText(c310570Bzg.LIZ);
            }
            if (this.curItemValue == c310570Bzg.LIZLLL) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mdz);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                imageView.setVisibility(0);
                imageView.setImageResource(R.drawable.__res_0x7f0831a5);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(c310570Bzg.LIZIZ);
            sb.append(c310570Bzg.LIZ);
            if (this.curItemValue == c310570Bzg.LIZLLL && (resources = getContext().getResources()) != null && (string = resources.getString(R.string.__res_0x7f11942c)) != null) {
                sb.append(string);
            }
            viewInflate.setContentDescription(sb.toString());
        }
    }

    public final void setRequestPage(String str) {
        this.requestPage = str;
    }

    private final void addView(View view) {
        this.mList.add(view);
    }

    public final String getAnnounceForAccessibilityText(View view) {
        TextView textView;
        CharSequence text;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2kx_res_0x7f0ab9c4);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) || (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) == null || (text = textView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    public final void setPickedItem(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mdz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        resetCheckState();
        ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageResource(R.drawable.__res_0x7f0831a5);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        C0BP5.LIZIZ(getWindow(), 0, 14);
        initHeader();
        initItemView();
        initCancelBtn();
        if (this.fromHost && (window = getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.5f;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            window.setAttributes(attributes);
        }
    }

    private final void logDistributionItemSelectFromSetting(ILinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        int i = C310530Bzc.LIZ[linkmicSettingStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "none";
            } else {
                str = "all";
            }
        } else {
            str = "mutual";
        }
        linkedHashMap.put("selection", str);
        linkedHashMap.put("request_page", this.from);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_distribution_popup_select", linkedHashMap, new Object[0]);
    }

    public final void sendRequest(ILinkmicAudienceSetting.LinkmicSettingStatus status) {
        IRoom value;
        Intrinsics.checkNotNullParameter(status, "status");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status", status.getValue());
            jSONObject.put("key", ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_DELEGATED_TO_FRIENDS.getValue());
            jSONObject.put("value", jSONObject2);
            jSONArray.put(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.w.lin26", "senre", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            Single<AbstractC19783912Ly> singleUpdateAudienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).updateAudienceSettings(value.getId(), jSONArray.toString());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(singleUpdateAudienceSettings.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(status, this, 50), 213), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(151), 213)));
        }
        if (TextUtils.equals("privacy_settings", this.from)) {
            logDistributionItemSelectFromSetting(status);
        }
        InterfaceC310590Bzi interfaceC310590Bzi = this.mSettingCallback;
        if (interfaceC310590Bzi != null) {
            interfaceC310590Bzi.onStatusChanged(status.getValue());
        }
    }

    public final void setChatControlItemData(List<C310570Bzg> itemData, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C310580Bzh c310580Bzh = new C310580Bzh();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2d3);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c310580Bzh.LIZIZ = strLJJIII;
        c310580Bzh.LIZJ = R.id.ovv;
        c310580Bzh.LJ = listener;
        c310580Bzh.LIZLLL = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue();
        itemData.add(new C310570Bzg(c310580Bzh));
        C310580Bzh c310580Bzh2 = new C310580Bzh();
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2d4);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c310580Bzh2.LIZIZ = strLJJIII2;
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2d5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        c310580Bzh2.LIZ = strLJJIII3;
        c310580Bzh2.LIZJ = R.id.ovw;
        c310580Bzh2.LJ = listener;
        c310580Bzh2.LIZLLL = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue();
        itemData.add(new C310570Bzg(c310580Bzh2));
        C310580Bzh c310580Bzh3 = new C310580Bzh();
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2d6);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        c310580Bzh3.LIZIZ = strLJJIII4;
        String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2d7);
        Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
        c310580Bzh3.LIZ = strLJJIII5;
        c310580Bzh3.LIZJ = R.id.ovx;
        c310580Bzh3.LIZLLL = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue();
        c310580Bzh3.LJ = listener;
        itemData.add(new C310570Bzg(c310580Bzh3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkDistributeSettingDialog(Context context, int i, String from, boolean z, InterfaceC310590Bzi interfaceC310590Bzi) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        this.curItemValue = i;
        this.from = from;
        this.fromHost = z;
        this.mSettingCallback = interfaceC310590Bzi;
        this.mItemContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 133));
        this.mList = new ArrayList();
        this.compositeDisposable = new CompositeDisposable();
        this.itemData = new ArrayList();
    }
}
