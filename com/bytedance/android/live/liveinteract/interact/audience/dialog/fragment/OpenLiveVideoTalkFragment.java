package com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment;

import X.C0Q6W;
import X.C1621630sBy;
import X.C309430Bxq;
import X.InterfaceC1882570yyq;
import Y.ACListenerS74S0100000_37;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragment;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class OpenLiveVideoTalkFragment extends LiveDialogFragment {
    public Map<Integer, View> _$_findViewCache;
    public final Context activity;
    public boolean autoOpen;
    public final InterfaceC1882570yyq callback;
    public final boolean isTest1;
    public int scene;
    public final String source;
    public int uiLayout;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/dialog/fragment/OpenLiveVideoTalkFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OpenLiveVideoTalkFragment";
    }

    public final Context getActivity() {
        return this.activity;
    }

    public final boolean getAutoOpen() {
        return this.autoOpen;
    }

    public final InterfaceC1882570yyq getCallback() {
        return this.callback;
    }

    public final int getScene() {
        return this.scene;
    }

    public final String getSource() {
        return this.source;
    }

    public final int getUiLayout() {
        return this.uiLayout;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void show() {
        Context context = this.activity;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        super.show(supportFragmentManager, "OpenLiveVideoTalkFragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void sendLogSettingShow() {
        /*
            r4 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4.putCommonParams(r3)
            boolean r0 = r4.autoOpen
            if (r0 == 0) goto L41
            int r1 = r4.scene
            r0 = 12
            if (r1 != r0) goto L38
            java.lang.String r1 = "party"
        L14:
            java.lang.String r0 = "layout_type"
            r3.put(r0, r1)
            int r1 = r4.uiLayout
            r0 = 1
            if (r1 == r0) goto L35
            r0 = 5
            if (r1 == r0) goto L35
            java.lang.String r1 = "0"
        L23:
            java.lang.String r0 = "empty_seat_show"
            r3.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_anchor_livetakepage_chatroom_setting_show"
            r2.sendLog(r0, r3, r1)
            return
        L35:
            java.lang.String r1 = "1"
            goto L23
        L38:
            int r1 = r4.scene
            r0 = 8
            if (r1 != r0) goto L41
            java.lang.String r1 = "radio"
            goto L14
        L41:
            java.lang.String r1 = "live"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragment.sendLogSettingShow():void");
    }

    private final void updateView() {
        boolean z = false;
        if (this.autoOpen) {
            if (this.scene == 8) {
                ((Switch) _$_findCachedViewById(R.id.zqn)).setChecked(true);
                _$_findCachedViewById(R.id.ntl).setBackgroundResource(R.drawable.__res_0x7f08728b);
                _$_findCachedViewById(R.id.mx9).setBackground(null);
                ((ImageView) _$_findCachedViewById(R.id.ntl)).setSelected(true);
                ((ImageView) _$_findCachedViewById(R.id.mx9)).setSelected(false);
                Switch r2 = (Switch) _$_findCachedViewById(R.id.zos);
                if (!this.isTest1 ? this.uiLayout == 7 : this.uiLayout == 1) {
                    z = true;
                }
                r2.setChecked(z);
                UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id._2j__res_0x7f0ab9a9));
                UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.dpy));
                sendLogSettingShow();
                return;
            }
            if (this.scene == 12) {
                ((Switch) _$_findCachedViewById(R.id.zqn)).setChecked(true);
                _$_findCachedViewById(R.id.ntl).setBackground(null);
                _$_findCachedViewById(R.id.mx9).setBackgroundResource(R.drawable.__res_0x7f08728b);
                ((ImageView) _$_findCachedViewById(R.id.mx9)).setSelected(true);
                ((ImageView) _$_findCachedViewById(R.id.ntl)).setSelected(false);
                Switch r22 = (Switch) _$_findCachedViewById(R.id.zos);
                if (!this.isTest1 ? this.uiLayout == 2 : this.uiLayout == 5) {
                    z = true;
                }
                r22.setChecked(z);
                UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id._2j__res_0x7f0ab9a9));
                UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.dpy));
                sendLogSettingShow();
                return;
            }
        }
        ((Switch) _$_findCachedViewById(R.id.zqn)).setChecked(false);
        UtilityKotlinExtentionsKt.LJIJJ(_$_findCachedViewById(R.id._2j__res_0x7f0ab9a9));
        UtilityKotlinExtentionsKt.LJIJJ(_$_findCachedViewById(R.id.dpy));
    }

    public final void setAutoOpen(boolean z) {
        this.autoOpen = z;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setUiLayout(int i) {
        this.uiLayout = i;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
    }

    private final void putCommonParams(HashMap<String, String> map) {
        map.put("live_type", "video_live");
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        strLJJJJZI.toString();
        map.put("anchor_id", strLJJJJZI);
        map.put("request_page", this.source);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void sendLogSettingSwitch(java.lang.String r5) {
        /*
            r4 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4.putCommonParams(r3)
            boolean r0 = r4.autoOpen
            if (r0 == 0) goto L34
            int r1 = r4.scene
            r0 = 12
            if (r1 != r0) goto L2b
            java.lang.String r1 = "party"
        L14:
            java.lang.String r0 = "function_type"
            r3.put(r0, r1)
            java.lang.String r0 = "action_type"
            r3.put(r0, r5)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_anchor_livetakepage_chatroom_setting_switch"
            r2.sendLog(r0, r3, r1)
            return
        L2b:
            int r1 = r4.scene
            r0 = 8
            if (r1 != r0) goto L34
            java.lang.String r1 = "radio"
            goto L14
        L34:
            java.lang.String r1 = "live"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragment.sendLogSettingSwitch(java.lang.String):void");
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void switchTalkRoom(boolean z) {
        String str;
        int i;
        if (z) {
            this.autoOpen = true;
            if (this.scene == 0) {
                this.scene = 8;
            }
            if (this.uiLayout == 0) {
                if (this.isTest1) {
                    i = 7;
                } else {
                    i = 1;
                }
                this.uiLayout = i;
            }
            this.callback.LIZ(this.scene, this.uiLayout, true);
        } else {
            this.autoOpen = false;
            this.callback.LIZ(0, 0, false);
        }
        updateView();
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        sendLogSettingSwitch(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendLogLayoutSwitch(java.lang.String r5) {
        /*
            r4 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4.putCommonParams(r3)
            boolean r0 = r4.autoOpen
            if (r0 == 0) goto L46
            int r1 = r4.scene
            r0 = 12
            if (r1 != r0) goto L3d
            java.lang.String r1 = "party"
        L14:
            java.lang.String r0 = "layout_type"
            r3.put(r0, r1)
            int r1 = r4.uiLayout
            r0 = 1
            if (r1 == r0) goto L3a
            r0 = 5
            if (r1 == r0) goto L3a
            java.lang.String r1 = "0"
        L23:
            java.lang.String r0 = "empty_seat_show"
            r3.put(r0, r1)
            java.lang.String r0 = "switch_type"
            r3.put(r0, r5)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_anchor_livetakepage_chatroom_layout_switch"
            r2.sendLog(r0, r3, r1)
            return
        L3a:
            java.lang.String r1 = "1"
            goto L23
        L3d:
            int r1 = r4.scene
            r0 = 8
            if (r1 != r0) goto L46
            java.lang.String r1 = "radio"
            goto L14
        L46:
            java.lang.String r1 = "live"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragment.sendLogLayoutSwitch(java.lang.String):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.isTest1) {
            ((TextView) _$_findCachedViewById(R.id._178_res_0x7f0ab71f)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b24));
        } else {
            ((TextView) _$_findCachedViewById(R.id._178_res_0x7f0ab71f)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b23));
        }
        updateView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.zqn), new CompoundButton.OnCheckedChangeListener() { // from class: X.0zJl
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.switchTalkRoom(z);
            }
        });
        LiveAccessibilityHelper.LIZIZ(_$_findCachedViewById(R.id.ntl), C1621630sBy.LJJIII(R.string.__res_0x7f119cf8), true);
        LiveAccessibilityHelper.LIZIZ(_$_findCachedViewById(R.id.mx9), C1621630sBy.LJJIII(R.string.__res_0x7f119b2a), true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ntl), new ACListenerS74S0100000_37(this, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.mx9), new ACListenerS74S0100000_37(this, 6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.zos), new CompoundButton.OnCheckedChangeListener() { // from class: X.0yyr
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int scene = this.a.getScene();
                if (scene != 8) {
                    if (scene == 12) {
                        OpenLiveVideoTalkFragment openLiveVideoTalkFragment = this.a;
                        int i = 2;
                        if (!openLiveVideoTalkFragment.isTest1 ? !z : z) {
                            i = 5;
                        }
                        openLiveVideoTalkFragment.setUiLayout(i);
                    }
                } else {
                    OpenLiveVideoTalkFragment openLiveVideoTalkFragment2 = this.a;
                    int i2 = 7;
                    if (!openLiveVideoTalkFragment2.isTest1 ? !z : z) {
                        i2 = 1;
                    }
                    openLiveVideoTalkFragment2.setUiLayout(i2);
                }
                this.a.getCallback().LIZ(this.a.getScene(), this.a.getUiLayout(), this.a.getAutoOpen());
                this.a.sendLogLayoutSwitch("seat_fit");
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a50, viewGroup, false);
    }

    public OpenLiveVideoTalkFragment(Context activity, String source, boolean z, int i, int i2, InterfaceC1882570yyq callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.activity = activity;
        this.source = source;
        this.autoOpen = z;
        this.scene = i;
        this.uiLayout = i2;
        this.callback = callback;
        this._$_findViewCache = new LinkedHashMap();
        this.isTest1 = C0Q6W.LJJLJ().isTest1("link_dynamic_window_open_ab");
    }
}
