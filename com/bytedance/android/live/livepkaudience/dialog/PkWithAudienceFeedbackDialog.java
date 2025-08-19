package com.bytedance.android.live.livepkaudience.dialog;

import X.C0C58;
import X.C0C7M;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C297250BeC;
import X.C316590CMk;
import X.C316600CMl;
import X.InterfaceC1763706oi;
import X.InterfaceC1764106om;
import X.InterfaceC316610CMm;
import X.InterfaceC316670CMs;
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
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.FeedbackApi;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.view.PkWithAudienceFeedbackView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.rank.model.IssueCategory;
import com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS31S2100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class PkWithAudienceFeedbackDialog extends LiveDialogFragment {
    public static final C0C7M Companion = new C0C7M();
    public static String TAG = "PkWithAudienceFeedbackDialog";
    public DataCenter dataCenter;
    public InterfaceC1763706oi dialogListener;
    public TalkRoomFeedbackIssues feedbackIssues;
    public boolean isAnchor;
    public boolean isFeedBackMode;
    public Room room;
    public int scene;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int FEEDBACK_MAX_SIZE = 1000;
    public String thirdPartyScene = "";
    public String requestPage = "";

    @JvmStatic
    public static final PkWithAudienceFeedbackDialog newInstance(int i, boolean z, String str, String str2, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter, boolean z2) {
        Companion.getClass();
        return C0C7M.LIZ(i, z, str, str2, interfaceC1763706oi, dataCenter, z2);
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

    private final int getOnlineGuestCount() {
        LinkPkUserInfoCenter linkUserCenter;
        if (!this.isAnchor) {
            return 0;
        }
        InterfaceC316670CMs.r2.getClass();
        InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
        if (interfaceC316670CMsLIZ == null || (linkUserCenter = interfaceC316670CMsLIZ.getLinkUserCenter()) == null) {
            return 0;
        }
        return linkUserCenter.LIZJ();
    }

    public final void showNetError() {
        if (!isViewValid()) {
            return;
        }
        _$_findCachedViewById(R.id.imi).setVisibility(8);
        _$_findCachedViewById(R.id.r3o).setVisibility(0);
    }

    public final boolean checkSubmitInfo() {
        if (StringsKt__StringsKt.trim((CharSequence) ((PkWithAudienceFeedbackView) _$_findCachedViewById(R.id.imi)).getSelectedSubTag()).toString().length() > this.FEEDBACK_MAX_SIZE) {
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

    private final void initFeedMode() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.title);
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0d0));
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
        ((PkWithAudienceFeedbackView) _$_findCachedViewById(R.id.imi)).setListener(new InterfaceC1764106om() { // from class: X.06ol
            @Override // X.InterfaceC1764106om
            public final void LIZ() {
                this.LIZ.hideKeyBoard();
                if (TextUtils.isEmpty(((PkWithAudienceFeedbackView) this.LIZ._$_findCachedViewById(R.id.imi)).getSelectedTag())) {
                    View view_$_findCachedViewById4 = this.LIZ._$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setAlpha(0.34f);
                        return;
                    }
                    return;
                }
                View view_$_findCachedViewById5 = this.LIZ._$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
                if (view_$_findCachedViewById5 == null) {
                    return;
                }
                view_$_findCachedViewById5.setAlpha(1.0f);
            }
        });
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS41S0100000_3(this, 74));
        }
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
        C297250BeC.LJIIJJI(currentScene, linkedHashMap);
        C297250BeC.LJIIIZ(Integer.valueOf(currentScene), linkedHashMap);
        C297250BeC.LJIILJJIL(linkedHashMap);
        linkedHashMap.put("is_ksong", "0");
        if (this.isAnchor) {
            if (getOnlineGuestCount() > 0) {
                str2 = "end_ahead";
            } else {
                str2 = LiveAudienceAvatarConfig.DEFAULT;
            }
            linkedHashMap.put("request_page", str2);
        }
        C297250BeC.LJIILIIL(Integer.valueOf(currentScene), linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_chat_feedback_show", linkedHashMap, C274780Aj3.class, Room.class);
    }

    public final void initData() {
        Room room = this.room;
        if (room != null) {
            FeedbackApi.CC.getFeedbackType$default((FeedbackApi) LiveClient.get().getService(FeedbackApi.class), room.getId(), room.getId(), 8, this.thirdPartyScene, null, 16, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 476), 231), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 477), 231));
        }
    }

    public final void updateTagUI() {
        TalkRoomFeedbackIssues talkRoomFeedbackIssues;
        if (isViewValid() && (talkRoomFeedbackIssues = this.feedbackIssues) != null) {
            _$_findCachedViewById(R.id.imi).setVisibility(0);
            _$_findCachedViewById(R.id.r3o).setVisibility(8);
            PkWithAudienceFeedbackView pkWithAudienceFeedbackView = (PkWithAudienceFeedbackView) _$_findCachedViewById(R.id.imi);
            pkWithAudienceFeedbackView.getClass();
            pkWithAudienceFeedbackView.b = talkRoomFeedbackIssues;
            pkWithAudienceFeedbackView.LIZ(R.id.u6z).setVisibility(0);
            List<IssueCategory> issueCategories = talkRoomFeedbackIssues.getIssueCategories();
            if (issueCategories != null) {
                Iterator<IssueCategory> it = issueCategories.iterator();
                while (it.hasNext()) {
                    TextView textViewLIZIZ = pkWithAudienceFeedbackView.LIZIZ(it.next().getCategory());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLIZIZ, pkWithAudienceFeedbackView.h);
                    ((ViewGroup) pkWithAudienceFeedbackView.LIZ(R.id.zz8)).addView(textViewLIZIZ, new ViewGroup.LayoutParams(-2, -2));
                }
            }
        }
    }

    private final void initView() {
        if (this.isAnchor) {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0be));
            ((TextView) _$_findCachedViewById(R.id.uvg)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0b4));
            ((TextView) _$_findCachedViewById(R.id._0_i_res_0x7f0ab15e)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0b5));
        } else {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0be));
            ((TextView) _$_findCachedViewById(R.id._0_i_res_0x7f0ab15e)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0b8));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1aa_res_0x7f0ab1ce), new ACListenerS41S0100000_3(this, 75));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0_i_res_0x7f0ab15e), new ACListenerS41S0100000_3(this, 76));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._090_res_0x7f0ab120), new ACListenerS41S0100000_3(this, 77));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r3o), new ACListenerS40S0100000_2(this, 439));
        ((PkWithAudienceFeedbackView) _$_findCachedViewById(R.id.imi)).setListener(new InterfaceC1764106om() { // from class: X.06op
            @Override // X.InterfaceC1764106om
            public final void LIZ() {
                this.LIZ.hideKeyBoard();
            }
        });
        if (this.isFeedBackMode) {
            initFeedMode();
        }
    }

    public final void submitFeedback() {
        long id;
        String str;
        String ownerUserIdString;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        String selectedTag = ((PkWithAudienceFeedbackView) _$_findCachedViewById(R.id.imi)).getSelectedTag();
        String selectedSubTag = ((PkWithAudienceFeedbackView) _$_findCachedViewById(R.id.imi)).getSelectedSubTag();
        Room room = this.room;
        long id2 = 0;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        linkedHashMap.put("room_id", Long.valueOf(id));
        Room room2 = this.room;
        if (room2 != null) {
            id2 = room2.getId();
        }
        linkedHashMap.put("channel_id", Long.valueOf(id2));
        if (selectedTag == null) {
            str = "";
        } else {
            str = selectedTag;
        }
        linkedHashMap.put("issue_category", str);
        linkedHashMap.put("issue_content", selectedSubTag);
        linkedHashMap.put(Scene.SCENE_SERVICE, 8);
        linkedHashMap.put("vendor", Integer.valueOf(Config.Vendor.BYTE.getValue()));
        Room room3 = this.room;
        if (room3 == null || (ownerUserIdString = room3.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        linkedHashMap.put("self_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        boolean z = false;
        if (this.thirdPartyScene.length() > 0) {
            linkedHashMap.put("third_party_scene", this.thirdPartyScene);
        }
        JSONObject jSONObject = new JSONObject();
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        jSONObject.put("link_mode", linkMode);
        if (linkMode != 0) {
            if (linkMode != 4) {
                if (linkMode != 32) {
                    str2 = "other";
                } else {
                    str2 = "video_talk";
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
        ((InterfaceC918970Zue) ((FeedbackApi) LiveClient.get().getService(FeedbackApi.class)).feedback(linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(getActivity()))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS31S2100000_6(this, selectedTag, selectedSubTag, 3), 231), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(68), 231));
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
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0C7N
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

    public final void finishTalkRoom(boolean z) {
        if (this.isAnchor) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null) {
                interfaceC316670CMsLIZ.finishInteract("stop_normally");
                return;
            }
            return;
        }
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ == null) {
            return;
        }
        interfaceC316610CMmLIZ.disconnect("leave_normally");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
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
        C297250BeC.LJIIJJI(this.scene, linkedHashMap);
        C297250BeC.LJIIIZ(Integer.valueOf(this.scene), linkedHashMap);
        C297250BeC.LJIILIIL(Integer.valueOf(this.scene), linkedHashMap);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("has_feedback", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_chat_feedback_confirm_click", linkedHashMap, C274780Aj3.class, Room.class);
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
        C297250BeC.LJIIJJI(currentScene, linkedHashMap);
        C297250BeC.LJIIIZ(Integer.valueOf(currentScene), linkedHashMap);
        C297250BeC.LJIILJJIL(linkedHashMap);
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
        C297250BeC.LJIILIIL(Integer.valueOf(currentScene), linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_chat_feedback_success", linkedHashMap, C274780Aj3.class, Room.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a66, viewGroup, false);
    }

    @JvmStatic
    public static final PkWithAudienceFeedbackDialog newInstance(int i, boolean z, String requestPage) {
        C0C7M c0c7m = Companion;
        c0c7m.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7m.getClass();
        return C0C7M.LIZ(i, z, requestPage, null, null, null, false);
    }

    @JvmStatic
    public static final PkWithAudienceFeedbackDialog newInstance(int i, boolean z, String requestPage, String str) {
        C0C7M c0c7m = Companion;
        c0c7m.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7m.getClass();
        return C0C7M.LIZ(i, z, requestPage, str, null, null, false);
    }

    @JvmStatic
    public static final PkWithAudienceFeedbackDialog newInstance(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi) {
        C0C7M c0c7m = Companion;
        c0c7m.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7m.getClass();
        return C0C7M.LIZ(i, z, requestPage, str, interfaceC1763706oi, null, false);
    }

    @JvmStatic
    public static final PkWithAudienceFeedbackDialog newInstance(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter) {
        C0C7M c0c7m = Companion;
        c0c7m.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c7m.getClass();
        return C0C7M.LIZ(i, z, requestPage, str, interfaceC1763706oi, dataCenter, false);
    }
}
