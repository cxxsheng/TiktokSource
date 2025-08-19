package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.C0BP5;
import X.C0C58;
import X.C0C7K;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C270180Abd;
import X.C274780Aj3;
import X.C308540BwP;
import X.C308890Bwy;
import X.C309430Bxq;
import X.C312800C7v;
import X.C313420CAf;
import X.C313820CBt;
import X.C313830CBu;
import X.C668970Q5s;
import X.InterfaceC1763306oe;
import X.InterfaceC1763606oh;
import X.InterfaceC1763706oi;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.utils.StringUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.FeedbackApi;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.TalkRoomFeedbackView;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rank.model.IssueCategory;
import com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS31S2100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class TalkRoomFeedbackDialog extends LiveDialogFragment {
    public static final C0C7K Companion = new C0C7K();
    public static String TAG = "TalkRoomFeedbackDialog";
    public DataCenter dataCenter;
    public InterfaceC1763706oi dialogListener;
    public Object extra;
    public TalkRoomFeedbackIssues feedbackIssues;
    public boolean isAnchor;
    public boolean isOnlyFeedbackMode;
    public C308890Bwy optTexts;
    public Integer playMode;
    public IRoom room;
    public int scene;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int FEEDBACK_MAX_SIZE = 1000;
    public String thirdPartyScene = "";
    public String requestPage = "";
    public boolean isHiddenFeedbackMode = ((Boolean) C668970Q5s.W1.getValue(null, C668970Q5s.LIZ[385])).booleanValue();

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String str, String str2, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter, boolean z2, C308890Bwy c308890Bwy, Integer num, Object obj) {
        Companion.getClass();
        return C0C7K.LIZ(i, z, str, str2, interfaceC1763706oi, dataCenter, z2, c308890Bwy, num, obj);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.dialogListener = null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        onFeedbackShow();
    }

    private final boolean fromScenePanelOrLinkPanel() {
        if (!Intrinsics.areEqual(this.requestPage, "scene_panel") && !Intrinsics.areEqual(this.requestPage, "link_panel")) {
            return false;
        }
        return true;
    }

    private final boolean isEqualOn() {
        if (this.scene == 5 && LinkMicPlayMode.isEqualOnVoice(this.room)) {
            return true;
        }
        return false;
    }

    public final void showNetError() {
        if (!isViewValid()) {
            return;
        }
        _$_findCachedViewById(R.id.imi).setVisibility(8);
        _$_findCachedViewById(R.id.r3o).setVisibility(0);
    }

    private final void adjuestHideFeedInfo() {
        _$_findCachedViewById(R.id._1_h_res_0x7f0ab7cd).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1_h_res_0x7f0ab7cd), new ACListenerS40S0100000_2(this, 356));
        ((TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi)).setSubitemSelectCountListener(new InterfaceC1763306oe() { // from class: X.06sx
            @Override // X.InterfaceC1763306oe
            public final void LIZ(String str, List subTag) {
                String strLJJIII;
                Intrinsics.checkNotNullParameter(subTag, "subTag");
                TalkRoomFeedbackDialog talkRoomFeedbackDialog = this.LIZ;
                if (talkRoomFeedbackDialog.isHiddenFeedbackMode) {
                    TextView textView = (TextView) talkRoomFeedbackDialog._$_findCachedViewById(R.id._0_i_res_0x7f0ab15e);
                    if (!StringUtils.isEmpty(str) && ((!subTag.isEmpty()) || !StringUtils.isEmpty(null))) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0b6);
                    } else {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0b5);
                    }
                    textView.setText(strLJJIII);
                }
            }
        });
    }

    private final void onFeedbackShow() {
        Integer num = this.playMode;
        if (num != null && num.intValue() == 16) {
            Object obj = this.extra;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C308540BwP.LIZ(obj, linkedHashMap);
            MiddlewareLiveLogger.inst().sendLog("livesdk_room_grouppk_breakoff_quest_show", linkedHashMap, C274780Aj3.class, IRoom.class);
        }
    }

    public final boolean checkSubmitInfo() {
        if (StringsKt__StringsKt.trim((CharSequence) ((TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi)).getSelectedSubTag()).toString().length() > this.FEEDBACK_MAX_SIZE) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0af);
            return false;
        }
        return true;
    }

    public final void hideKeyBoard() {
        IBinder windowToken;
        Dialog dialog = getDialog();
        Context context = getContext();
        if (dialog != null && context != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isActive()) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.imi);
                if (view_$_findCachedViewById != null) {
                    windowToken = view_$_findCachedViewById.getWindowToken();
                } else {
                    windowToken = null;
                }
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        }
    }

    private final int getOnlineGuestCount() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        if (!this.isAnchor) {
            return 0;
        }
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 32)) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ == null || (linkUserInfoCenter2 = interfaceC309910BycLIZ.getLinkUserInfoCenter()) == null) {
                return 0;
            }
            return linkUserInfoCenter2.LIZJ();
        }
        if (!C270180Abd.LIZ(linkMode, 8)) {
            return 0;
        }
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ == null || (linkUserInfoCenter = interfaceC309820ByTLIZ.getLinkUserInfoCenter()) == null) {
            return 0;
        }
        return linkUserInfoCenter.LIZJ();
    }

    private final void initSubTitleAndFeedBackContent() {
        String strLJJIII;
        String strLJJIII2;
        TextView textView = (TextView) _$_findCachedViewById(R.id.uvg);
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && LinkPanelUtilKt.LIZLLL() != 29) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0b3);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0b4);
        }
        textView.setText(strLJJIII);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.zzr);
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && LinkPanelUtilKt.LIZLLL() != 29) {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0bb);
        } else {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0bc);
        }
        textView2.setText(strLJJIII2);
    }

    private final void logShowFeedbackDialog() {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.isAnchor) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLJLLL(currentScene, linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        TalkRoomLogUtils.LJLZ(linkedHashMap);
        linkedHashMap.put("is_ksong", "0");
        if (this.isAnchor) {
            if (getOnlineGuestCount() > 0) {
                str2 = "end_ahead";
            } else {
                str2 = LiveAudienceAvatarConfig.DEFAULT;
            }
            linkedHashMap.put("request_page", str2);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_chat_feedback_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public final void initData() {
        IRoom iRoom = this.room;
        if (iRoom != null) {
            ((FeedbackApi) LiveClient.get().getService(FeedbackApi.class)).getFeedbackType(iRoom.getId(), iRoom.getId(), this.scene, this.thirdPartyScene, this.playMode).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 84), 40), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 85), 40));
        }
    }

    public final void updateTagUI() {
        TalkRoomFeedbackIssues talkRoomFeedbackIssues;
        if (isViewValid() && (talkRoomFeedbackIssues = this.feedbackIssues) != null) {
            if (!this.isOnlyFeedbackMode && this.isHiddenFeedbackMode) {
                _$_findCachedViewById(R.id.imi).setVisibility(8);
            } else {
                _$_findCachedViewById(R.id.imi).setVisibility(0);
            }
            _$_findCachedViewById(R.id.r3o).setVisibility(8);
            TalkRoomFeedbackView talkRoomFeedbackView = (TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi);
            talkRoomFeedbackView.getClass();
            talkRoomFeedbackView.b = talkRoomFeedbackIssues;
            talkRoomFeedbackView.LIZ(R.id.u6z).setVisibility(0);
            List<IssueCategory> issueCategories = talkRoomFeedbackIssues.getIssueCategories();
            if (issueCategories != null) {
                Iterator<IssueCategory> it = issueCategories.iterator();
                while (it.hasNext()) {
                    TextView textViewLIZIZ = talkRoomFeedbackView.LIZIZ(it.next().getCategory());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLIZIZ, talkRoomFeedbackView.i);
                    ((ViewGroup) talkRoomFeedbackView.LIZ(R.id.zz8)).addView(textViewLIZIZ, new ViewGroup.LayoutParams(-2, -2));
                }
            }
        }
    }

    private final void adjustOnlyFeedbackMode() {
        String str;
        TalkRoomFeedbackView talkRoomFeedbackView;
        String str2;
        String strLJJIII;
        if (this.optTexts != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.title);
            if (textView != null) {
                C308890Bwy c308890Bwy = this.optTexts;
                if (c308890Bwy == null || (strLJJIII = c308890Bwy.LIZ) == null) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d0);
                }
                textView.setText(strLJJIII);
            }
            C308890Bwy c308890Bwy2 = this.optTexts;
            if (c308890Bwy2 != null && (str2 = c308890Bwy2.LIZIZ) != null) {
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.uvg);
                if (textView2 != null) {
                    textView2.setText(str2);
                }
                TextView textView3 = (TextView) _$_findCachedViewById(R.id.uvg);
                if (textView3 != null) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A3A3A3"));
                }
            }
            C308890Bwy c308890Bwy3 = this.optTexts;
            if (c308890Bwy3 != null && (str = c308890Bwy3.LIZJ) != null && (talkRoomFeedbackView = (TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi)) != null) {
                talkRoomFeedbackView.setTagTitleText(str);
            }
        } else {
            TextView textView4 = (TextView) _$_findCachedViewById(R.id.title);
            if (textView4 != null) {
                textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0d0));
            }
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.iqu);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setAlpha(0.34f);
        }
        ((TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi)).setListener(new InterfaceC1763606oh() { // from class: X.06oj
            @Override // X.InterfaceC1763606oh
            public final void LIZ() {
                this.LIZ.hideKeyBoard();
                if (TextUtils.isEmpty(((TalkRoomFeedbackView) this.LIZ._$_findCachedViewById(R.id.imi)).getSelectedTag())) {
                    View view_$_findCachedViewById4 = this.LIZ._$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setAlpha(0.34f);
                    }
                } else {
                    View view_$_findCachedViewById5 = this.LIZ._$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
                    if (view_$_findCachedViewById5 != null) {
                        view_$_findCachedViewById5.setAlpha(1.0f);
                    }
                }
                this.LIZ.onFeedbackClick("enter");
            }
        });
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS41S0100000_3(this, 44));
        }
    }

    private final void initView() {
        String strLJJIII;
        String strLJJIII2;
        if (this.isAnchor) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.title);
            if (fromScenePanelOrLinkPanel()) {
                if (LinkPanelUtilKt.LIZLLL() == 29) {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0be);
                } else {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a54b);
                }
            } else if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && LinkPanelUtilKt.LIZLLL() != 29) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0bd);
            } else {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0be);
            }
            textView.setText(strLJJIII2);
            initSubTitleAndFeedBackContent();
            if (C309430Bxq.LJJIJL() && C309430Bxq.LJJIFFI()) {
                ((TextView) _$_findCachedViewById(R.id.uvg)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0ad));
                ((TextView) _$_findCachedViewById(R.id.uvg)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            }
            ((TextView) _$_findCachedViewById(R.id._0_i_res_0x7f0ab15e)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0b5));
        } else {
            if (this.scene == 10) {
                ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11af57));
                ((TextView) _$_findCachedViewById(R.id.uvg)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11af55));
            } else {
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
                if (LinkPanelUtilKt.LIZLLL() == 29) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0bf);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0bd);
                }
                textView2.setText(strLJJIII);
            }
            initSubTitleAndFeedBackContent();
            ((TextView) _$_findCachedViewById(R.id._0_i_res_0x7f0ab15e)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0b8));
        }
        if (this.scene == 10) {
            TalkRoomFeedbackView talkRoomFeedbackView = (TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi);
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11af56);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            talkRoomFeedbackView.setTagTitleText(strLJJIII3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1aa_res_0x7f0ab1ce), new ACListenerS41S0100000_3(this, 45));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0_i_res_0x7f0ab15e), new ACListenerS41S0100000_3(this, 46));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._090_res_0x7f0ab120), new ACListenerS41S0100000_3(this, 47));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r3o), new ACListenerS40S0100000_2(this, 357));
        ((TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi)).setListener(new InterfaceC1763606oh() { // from class: X.06ok
            @Override // X.InterfaceC1763606oh
            public final void LIZ() {
                this.LIZ.hideKeyBoard();
            }
        });
        if (this.isOnlyFeedbackMode) {
            adjustOnlyFeedbackMode();
        } else {
            if (!this.isHiddenFeedbackMode) {
                return;
            }
            adjuestHideFeedInfo();
        }
    }

    public final void submitFeedback() {
        long id;
        String str;
        String str2;
        String ownerUserIdString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        String selectedTag = ((TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi)).getSelectedTag();
        String selectedSubTag = ((TalkRoomFeedbackView) _$_findCachedViewById(R.id.imi)).getSelectedSubTag();
        if (this.isHiddenFeedbackMode && StringUtils.isEmpty(selectedSubTag)) {
            return;
        }
        IRoom iRoom = this.room;
        long id2 = 0;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        linkedHashMap.put("room_id", Long.valueOf(id));
        IRoom iRoom2 = this.room;
        if (iRoom2 != null) {
            id2 = iRoom2.getId();
        }
        linkedHashMap.put("channel_id", Long.valueOf(id2));
        String str3 = "";
        if (selectedTag == null) {
            str = "";
        } else {
            str = selectedTag;
        }
        linkedHashMap.put("issue_category", str);
        linkedHashMap.put("issue_content", selectedSubTag);
        linkedHashMap.put(Scene.SCENE_SERVICE, Integer.valueOf(this.scene));
        linkedHashMap.put("vendor", Integer.valueOf(Config.Vendor.BYTE.getValue()));
        IRoom iRoom3 = this.room;
        if (iRoom3 != null && (ownerUserIdString = iRoom3.getOwnerUserIdString()) != null) {
            str3 = ownerUserIdString;
        }
        linkedHashMap.put("anchor_id", str3);
        linkedHashMap.put("self_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        Integer num = this.playMode;
        if (num != null) {
            linkedHashMap.put("play_mode", String.valueOf(num.intValue()));
        }
        boolean z = false;
        if (this.thirdPartyScene.length() > 0) {
            linkedHashMap.put("third_party_scene", this.thirdPartyScene);
        }
        JSONObject jSONObject = new JSONObject();
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        jSONObject.put("link_mode", linkMode);
        if (linkMode != 0) {
            if (linkMode != 2) {
                if (linkMode != 8) {
                    if (linkMode != 32) {
                        str2 = "other";
                    } else {
                        str2 = "video_talk";
                    }
                } else {
                    str2 = "audio_talk";
                }
            } else {
                str2 = "video_audience";
            }
        } else {
            str2 = "none";
        }
        jSONObject.put("link_type", str2);
        if (this.isAnchor) {
            if (c0c58LJIIL.LJIJJ == 1) {
                z = true;
            }
            jSONObject.put("is_client_mixstream", z);
        }
        jSONObject.put("link_mic_str", c0c58LJIIL.LJFF);
        linkedHashMap.put("extra_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        ((InterfaceC918970Zue) ((FeedbackApi) LiveClient.get().getService(FeedbackApi.class)).feedback(linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(getActivity()))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS31S2100000_6(this, selectedTag, selectedSubTag, 1), 40), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(55), 40));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        hideKeyBoard();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0C7L
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setSoftInputMode(32);
        }
        return dialogOnCreateDialog;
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            C0BP5.LIZIZ(window, 0, 14);
        }
    }

    public final void onFeedbackClick(String clickType) {
        Integer num = this.playMode;
        if (num != null && num.intValue() == 16) {
            Object obj = this.extra;
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C308540BwP.LIZ(obj, linkedHashMap);
            linkedHashMap.put("click_type", clickType);
            MiddlewareLiveLogger.inst().sendLog("livesdk_room_grouppk_breakoff_quest_click", linkedHashMap, C274780Aj3.class, IRoom.class);
        }
    }

    public final void onFeedbackClose(String overType) {
        Integer num = this.playMode;
        if (num != null && num.intValue() == 16) {
            Object obj = this.extra;
            Intrinsics.checkNotNullParameter(overType, "overType");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C308540BwP.LIZ(obj, linkedHashMap);
            linkedHashMap.put("over_type", overType);
            MiddlewareLiveLogger.inst().sendLog("livesdk_room_grouppk_breakoff_quest_over", linkedHashMap, C274780Aj3.class, IRoom.class);
        }
    }

    public final void logFinishClick(boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.isAnchor) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        TalkRoomLogUtils.LJLJLLL(this.scene, linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(this.scene), null, linkedHashMap);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("has_feedback", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_chat_feedback_confirm_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public final void finishTalkRoom(boolean z) {
        int i;
        String str = this.requestPage;
        if (Intrinsics.areEqual(str, "bottom")) {
            i = 202;
        } else if (Intrinsics.areEqual(str, "seat")) {
            i = 201;
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 32)) {
            if (this.isAnchor) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    interfaceC309910BycLIZ.finishVideoTalk("stop_normally");
                    return;
                }
                return;
            }
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null) {
                return;
            }
            interfaceC309940ByfLIZ.S7(i, !z, true, null);
            return;
        }
        if (!C270180Abd.LIZ(linkMode, 8)) {
            return;
        }
        if (this.isAnchor) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ == null) {
                return;
            }
            interfaceC309820ByTLIZ.finishAudioTalk(this.requestPage);
            return;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ == null) {
            return;
        }
        iVoiceChatGuestServiceLIZ.disconnect(i, false, !z, true, null);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
        logShowFeedbackDialog();
    }

    public final void logSubmitFeedbackSuccess(String str, String str2) {
        String str3;
        String str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.isAnchor) {
            str3 = "anchor";
        } else {
            str3 = "guest";
        }
        linkedHashMap.put("user_type", str3);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLJLLL(currentScene, linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        TalkRoomLogUtils.LJLZ(linkedHashMap);
        linkedHashMap.put("is_ksong", "0");
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("first_feedback", str);
        linkedHashMap.put("second_feedback", str2);
        if (this.isAnchor) {
            if (getOnlineGuestCount() > 0) {
                str4 = "end_ahead";
            } else {
                str4 = LiveAudienceAvatarConfig.DEFAULT;
            }
            linkedHashMap.put("request_page", str4);
        }
        if (isEqualOn()) {
            linkedHashMap.put("function_type", "party");
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_chat_feedback_success", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ab9, viewGroup, false);
    }

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String requestPage) {
        C0C7K c0c7k = Companion;
        c0c7k.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7k.getClass();
        return C0C7K.LIZ(i, z, requestPage, null, null, null, false, null, null, null);
    }

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String requestPage, String str) {
        C0C7K c0c7k = Companion;
        c0c7k.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7k.getClass();
        return C0C7K.LIZ(i, z, requestPage, str, null, null, false, null, null, null);
    }

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi) {
        C0C7K c0c7k = Companion;
        c0c7k.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7k.getClass();
        return C0C7K.LIZ(i, z, requestPage, str, interfaceC1763706oi, null, false, null, null, null);
    }

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter) {
        C0C7K c0c7k = Companion;
        c0c7k.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7k.getClass();
        return C0C7K.LIZ(i, z, requestPage, str, interfaceC1763706oi, dataCenter, false, null, null, null);
    }

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter, boolean z2) {
        C0C7K c0c7k = Companion;
        c0c7k.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7k.getClass();
        return C0C7K.LIZ(i, z, requestPage, str, interfaceC1763706oi, dataCenter, z2, null, null, null);
    }

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter, boolean z2, C308890Bwy c308890Bwy) {
        C0C7K c0c7k = Companion;
        c0c7k.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7k.getClass();
        return C0C7K.LIZ(i, z, requestPage, str, interfaceC1763706oi, dataCenter, z2, c308890Bwy, null, null);
    }

    @JvmStatic
    public static final TalkRoomFeedbackDialog newInstance(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter, boolean z2, C308890Bwy c308890Bwy, Integer num) {
        C0C7K c0c7k = Companion;
        c0c7k.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7k.getClass();
        return C0C7K.LIZ(i, z, requestPage, str, interfaceC1763706oi, dataCenter, z2, c308890Bwy, num, null);
    }
}
