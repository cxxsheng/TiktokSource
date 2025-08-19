package com.bytedance.android.live.revlink.impl.pk.dialog;

import O.O;
import X.AbstractC20930616of;
import X.AnonymousClass1701;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C14OD;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1639270seQ;
import X.C173U;
import X.C179O;
import X.C179P;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903816kL;
import X.C20903916kM;
import X.C20905416kb;
import X.C20921316nA;
import X.C20924716ni;
import X.C20931016oj;
import X.C20931116ok;
import X.C20935716pU;
import X.C20935816pV;
import X.C20936016pX;
import X.C20954316sU;
import X.C20991216yR;
import X.C210230178n;
import X.C210257179o;
import X.C21198317qk;
import X.C658270Pl8;
import X.InterfaceC1645700son;
import X.InterfaceC20862716di;
import X.InterfaceC20867216eR;
import X.InterfaceC20912116lg;
import X.InterfaceC20981816wv;
import X.InterfaceC210021170m;
import X.InterfaceC918970Zue;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS67S1200000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackDialog;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.PkFeedbackView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IPkFeedbackIssues;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkFeedbackDialog extends LiveDialogFragment {
    public View.OnClickListener anotherGameListener;
    public IBattleRecord battleRecord;
    public long channelId;
    public DataCenter dataCenter;
    public C179P feedBackCallBack;
    public boolean isAnchor;
    public boolean isFinishPk;
    public View.OnClickListener pkEndListener;
    public InterfaceC210021170m rematchListener;
    public IRoom room;
    public boolean selectReportEmpty;
    public static final C210230178n Companion = new C210230178n();
    public static String TAG = "PkFeedbackDialog";
    public static final String PK = "pk";
    public static final String ANCHOR = "audience_linkmic";
    public static final String MULTI_LINK = "multi_linker";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String scene = PK;

    @JvmStatic
    public static final PkFeedbackDialog newInstance(boolean z, IRoom iRoom, String str, DataCenter dataCenter, IBattleRecord iBattleRecord) {
        Companion.getClass();
        return C210230178n.LIZ(z, iRoom, str, dataCenter, iBattleRecord);
    }

    public final View.OnClickListener getAnotherGameListener() {
        return this.anotherGameListener;
    }

    public final IBattleRecord getBattleRecord() {
        return this.battleRecord;
    }

    public final long getChannelId() {
        return this.channelId;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final C179P getFeedBackCallBack() {
        return this.feedBackCallBack;
    }

    public final View.OnClickListener getPkEndListener() {
        return this.pkEndListener;
    }

    public final InterfaceC210021170m getRematchListener() {
        return this.rematchListener;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getSelectReportEmpty() {
        return this.selectReportEmpty;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public final boolean isFinishPk() {
        return this.isFinishPk;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final String getSceneDesc() {
        if (TextUtils.equals(this.scene, MULTI_LINK)) {
            return "连线";
        }
        return "PK";
    }

    private final boolean isPrecisionMatchPk() {
        C20903816kL c20903816kLLJIIIZ;
        if (!this.isAnchor || (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) == null || c20903816kLLJIIIZ.LJIIIIZZ() != 3 || !this.isFinishPk) {
            return false;
        }
        return true;
    }

    private final boolean isRandomPk() {
        C20903816kL c20903816kLLJIIIZ;
        if (!this.isAnchor || (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) == null || c20903816kLLJIIIZ.LJIIIIZZ() != 1 || !this.isFinishPk) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    public final void submitInfo() throws JSONException {
        boolean z;
        if (TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getPkSelectTag()) && TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectSubTag()) && TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectTag())) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.addAll(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectRandomTags());
        C179P c179p = this.feedBackCallBack;
        if (c179p != null) {
            c179p.vb(arrayList, z);
        }
        submit();
    }

    public final void submit() throws JSONException {
        Long lValueOf;
        Long lValueOf2;
        String rivalSecUserId;
        String secUid;
        String selectSubTag;
        Observable<ExtraResponse<Object, Extra>> observableSubscribeOn;
        Observable<ExtraResponse<Object, Extra>> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        Integer numValueOf;
        LiveMode liveModeMo325getStreamType;
        C20991216yR c20991216yRLJLJLJ;
        IBaseUser owner;
        Long lValueOf3;
        Long lValueOf4;
        Integer numValueOf2;
        String secUid2;
        C20924716ni c20924716niVv;
        IBaseUser iBaseUser;
        boolean zLJJLL = false;
        if (TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getPkSelectTag()) && TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectSubTag()) && TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectTag())) {
            if (!this.isFinishPk) {
                C21198317qk.LIZ(R.string.__res_0x7f11aa77, 0);
                return;
            }
            return;
        }
        if (this.selectReportEmpty) {
            C21198317qk.LIZ(R.string.__res_0x7f11aa78, 0);
            return;
        }
        hideKeyBoard();
        HashMap map = new HashMap();
        String selectTag = ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectTag();
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        IBattleRecord iBattleRecord = this.battleRecord;
        String strLJ = null;
        if (iBattleRecord == null) {
            IRoom iRoom = this.room;
            if (iRoom != null) {
                lValueOf3 = Long.valueOf(iRoom.getId());
            } else {
                lValueOf3 = null;
            }
            map.put("room_id", lValueOf3);
            if (c20903816kLLJIIIZ != null) {
                lValueOf4 = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf4 = null;
            }
            map.put("channel_id", lValueOf4);
            if (c20903816kLLJIIIZ != null) {
                numValueOf2 = Integer.valueOf(c20903816kLLJIIIZ.LJIIIIZZ());
            } else {
                numValueOf2 = null;
            }
            map.put("match_type", numValueOf2);
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
            if (iPKLinkBizDataServiceLJJJI != null && (c20924716niVv = iPKLinkBizDataServiceLJJJI.Vv()) != null && (iBaseUser = c20924716niVv.LIZJ) != null) {
                secUid2 = iBaseUser.getSecUid();
            } else {
                secUid2 = null;
            }
            map.put("sec_to_user_id", secUid2);
        } else {
            map.put("room_id", Long.valueOf(iBattleRecord.getOwnHistoricRoomId()));
            IBattleRecord iBattleRecord2 = this.battleRecord;
            if (iBattleRecord2 != null) {
                lValueOf = Long.valueOf(iBattleRecord2.getChannelId());
            } else {
                lValueOf = null;
            }
            map.put("channel_id", lValueOf);
            IBattleRecord iBattleRecord3 = this.battleRecord;
            if (iBattleRecord3 != null) {
                lValueOf2 = Long.valueOf(iBattleRecord3.getMatchType());
            } else {
                lValueOf2 = null;
            }
            map.put("match_type", lValueOf2);
            IBattleRecord iBattleRecord4 = this.battleRecord;
            if (iBattleRecord4 != null) {
                rivalSecUserId = iBattleRecord4.getRivalSecUserId();
            } else {
                rivalSecUserId = null;
            }
            map.put("sec_to_user_id", rivalSecUserId);
        }
        if (isRandomPk()) {
            map.put("no_auto_match", Boolean.FALSE);
            map.put("dislike_pk_user_reason", ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getPkSelectTag());
        }
        map.put(Scene.SCENE_SERVICE, this.scene);
        IRoom iRoom2 = this.room;
        if (iRoom2 != null && (owner = iRoom2.getOwner()) != null) {
            secUid = owner.getSecUid();
        } else {
            secUid = null;
        }
        map.put("sec_anchor_id", secUid);
        map.put("issue_category", selectTag);
        if (((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).n) {
            selectSubTag = ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectReportTag();
        } else {
            selectSubTag = ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectSubTag();
        }
        map.put("issue_content", selectSubTag);
        map.put("report_serial_id", Integer.valueOf(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectReportSerialId()));
        map.put("feedback_type", ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectTagType());
        JSONObject jSONObject = new JSONObject();
        if (this.isFinishPk) {
            InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
            if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
                zLJJLL = c20991216yRLJLJLJ.LJJLL();
            }
            jSONObject.put("is_client_mixstream", zLJJLL);
            IRoom iRoom3 = this.room;
            if (iRoom3 != null && (liveModeMo325getStreamType = iRoom3.getStreamType()) != null) {
                numValueOf = Integer.valueOf(liveModeMo325getStreamType.getIndex());
            } else {
                numValueOf = null;
            }
            jSONObject.put("room_scene", numValueOf);
            if (c20903816kLLJIIIZ != null) {
                strLJ = c20903816kLLJIIIZ.LJ();
            }
            jSONObject.put("link_mic_str", strLJ);
        }
        map.put("extra_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).n;
        Observable<ExtraResponse<Object, Extra>> observableFeedback = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).feedback(map);
        if (observableFeedback != null && (observableSubscribeOn = observableFeedback.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJ(getActivity()))) != null) {
            interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS67S1200000_43(this, selectTag, booleanRef, 1), 306), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(72), 309));
        }
    }

    public static final Unit submit$lambda$34(Throwable th) {
        return Unit.INSTANCE;
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setAnotherGameListener(View.OnClickListener onClickListener) {
        this.anotherGameListener = onClickListener;
    }

    public final void setBattleRecord(IBattleRecord iBattleRecord) {
        this.battleRecord = iBattleRecord;
    }

    public final void setChannelId(long j) {
        this.channelId = j;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setFeedBackCallBack(C179P c179p) {
        this.feedBackCallBack = c179p;
    }

    public final void setFinishPk(boolean z) {
        this.isFinishPk = z;
    }

    public final void setPkEndListener(View.OnClickListener onClickListener) {
        this.pkEndListener = onClickListener;
    }

    public final void setRematchListener(InterfaceC210021170m interfaceC210021170m) {
        this.rematchListener = interfaceC210021170m;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setSelectReportEmpty(boolean z) {
        this.selectReportEmpty = z;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.1799
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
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
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssz)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
        this.selectReportEmpty = false;
        C179P c179p = this.feedBackCallBack;
        if (c179p != null) {
            c179p.wb(false);
        }
    }

    public static final void onViewCreated$lambda$20(PkFeedbackDialog pkFeedbackDialog, View view) {
        if (pkFeedbackDialog.isShowing()) {
            pkFeedbackDialog.dismiss();
        }
    }

    public static final void onViewCreated$lambda$22(PkFeedbackDialog pkFeedbackDialog, View view) {
        C20901916k2.LJIIIZ();
        C20935716pU.LIZIZ("once_more");
        View.OnClickListener onClickListener = pkFeedbackDialog.anotherGameListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static final void onViewCreated$lambda$23(PkFeedbackDialog pkFeedbackDialog, View view) {
        C20901916k2.LJIIIZ();
        C20935716pU.LIZIZ("once_more");
        View.OnClickListener onClickListener = pkFeedbackDialog.anotherGameListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static final void onViewCreated$lambda$25(PkFeedbackDialog pkFeedbackDialog, View view) {
        if (pkFeedbackDialog.isShowing()) {
            pkFeedbackDialog.dismiss();
        }
    }

    public static final void onViewCreated$lambda$24(PkFeedbackDialog pkFeedbackDialog, View view) throws JSONException {
        C20901916k2.LJIIIZ();
        C20935716pU.LIZIZ("end");
        View.OnClickListener onClickListener = pkFeedbackDialog.pkEndListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        pkFeedbackDialog.submitInfo();
    }

    public static final void onViewCreated$lambda$5(PkFeedbackDialog pkFeedbackDialog, View view) throws JSONException {
        C20901916k2.LJIIIZ();
        C20935716pU.LIZIZ("end");
        InterfaceC210021170m interfaceC210021170m = pkFeedbackDialog.rematchListener;
        if (interfaceC210021170m != null) {
            interfaceC210021170m.LIZ(false);
        }
        View.OnClickListener onClickListener = pkFeedbackDialog.pkEndListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        pkFeedbackDialog.submitInfo();
    }

    public static final Unit onViewCreated$lambda$18$lambda$16(View view, Throwable th) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r3o);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d4_res_0x7f0ab264);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static final void onViewCreated$lambda$19(PkFeedbackDialog pkFeedbackDialog, View view) throws JSONException {
        InterfaceC210021170m interfaceC210021170m;
        C20901916k2.LJIIIZ();
        C20935716pU.LIZIZ("reinvite");
        C173U c173uLJJJ = C20901916k2.LJJJ();
        if (c173uLJJJ != null && c173uLJJJ.LIZJ(-1, 1, null) && (interfaceC210021170m = pkFeedbackDialog.rematchListener) != null) {
            interfaceC210021170m.LIZ(true);
        }
        View.OnClickListener onClickListener = pkFeedbackDialog.pkEndListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        pkFeedbackDialog.submitInfo();
    }

    public static final void onViewCreated$lambda$21(PkFeedbackDialog pkFeedbackDialog, View view) throws JSONException {
        InterfaceC210021170m interfaceC210021170m;
        C20901916k2.LJIIIZ();
        C20935716pU.LIZIZ("reinvite");
        C173U c173uLJJJ = C20901916k2.LJJJ();
        if (c173uLJJJ != null && c173uLJJJ.LIZJ(-1, 1, null) && (interfaceC210021170m = pkFeedbackDialog.rematchListener) != null) {
            interfaceC210021170m.LIZ(true);
        }
        View.OnClickListener onClickListener = pkFeedbackDialog.pkEndListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        pkFeedbackDialog.submitInfo();
    }

    public static final void onViewCreated$lambda$6(PkFeedbackDialog pkFeedbackDialog, View view) throws JSONException {
        InterfaceC210021170m interfaceC210021170m;
        C20901916k2.LJIIIZ();
        C20935716pU.LIZIZ("reinvite");
        C173U c173uLJJJ = C20901916k2.LJJJ();
        if (c173uLJJJ != null && c173uLJJJ.LIZJ(-1, 1, null) && (interfaceC210021170m = pkFeedbackDialog.rematchListener) != null) {
            interfaceC210021170m.LIZ(true);
        }
        View.OnClickListener onClickListener = pkFeedbackDialog.pkEndListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        pkFeedbackDialog.submitInfo();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        long jLJFF;
        String str;
        String str2;
        String userId;
        IBaseUserInfo userInfo;
        C20903816kL c20903816kLLJIIIZ;
        int i;
        String str3;
        String strLIZ;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        long jLJFF2;
        String str4;
        C20903816kL c20903816kLLJIIIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa80, getSceneDesc()));
        }
        boolean z = this.isFinishPk;
        String str5 = ProfileManager.VERSION;
        long jX61 = 0;
        if (z) {
            C20903816kL c20903816kLLJIIIZ3 = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ3 != null && c20903816kLLJIIIZ3.LJIIIIZZ() == 0 && (c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ()) != null) {
                jLJFF2 = c20903816kLLJIIIZ2.LJFF();
            } else {
                jLJFF2 = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
            if (interfaceC20912116lgLJJJJ != null) {
                jX61 = interfaceC20912116lgLJJJJ.x61();
            }
            String strValueOf = String.valueOf((jCurrentTimeMillis - jX61) / 1000);
            HashMap map = new HashMap();
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LJFF()) {
                str4 = "inviter";
            } else {
                str4 = "invitee";
            }
            map.put("anchor_type", str4);
            map.put("action_from", "page");
            if (!this.isAnchor) {
                str5 = "0";
            }
            map.put("is_anchor", str5);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
            C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
            c20935816pV.LIZLLL(jLJFF2);
            c20935816pV.LIZ(strValueOf);
            ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
            C20903916kM.LIZIZ(c20936016pX);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager scopeManager = ScopeManager.LIZ;
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_start_feedback_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa76, getSceneDesc()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0), new ACListenerS80S0100000_43(this, 37));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1), new ACListenerS80S0100000_43(this, 51));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj__res_0x7f0a152c).setVisibility(0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d4_res_0x7f0ab264).setVisibility(8);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        } else {
            C20903816kL c20903816kLLJIIIZ4 = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ4 != null && c20903816kLLJIIIZ4.LJIIIIZZ() == 0 && (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) != null) {
                jLJFF = c20903816kLLJIIIZ.LJFF();
            } else {
                jLJFF = 0;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            InterfaceC20912116lg interfaceC20912116lgLJJJJ2 = C20901916k2.LJJJJ();
            if (interfaceC20912116lgLJJJJ2 != null) {
                jX61 = interfaceC20912116lgLJJJJ2.x61();
            }
            String strValueOf2 = String.valueOf((jCurrentTimeMillis2 - jX61) / 1000);
            HashMap map2 = new HashMap();
            if (this.isAnchor) {
                str = "record";
            } else {
                str = "press";
            }
            map2.put("action_from", str);
            if (!this.isAnchor) {
                str5 = "0";
            }
            map2.put("is_anchor", str5);
            IBattleRecord iBattleRecord = this.battleRecord;
            if (iBattleRecord != null) {
                map2.put("channel_id", String.valueOf(iBattleRecord.getChannelId()));
                map2.put("pk_id", "");
                if (((int) iBattleRecord.getMatchType()) == 0) {
                    str2 = "manual_pk";
                } else if (((int) iBattleRecord.getMatchType()) != 1) {
                    str2 = "";
                } else {
                    str2 = "random_pk";
                }
                map2.put("connection_type", str2);
                map2.put("pk_time", "300");
                IBattleUserInfo battleUserInfo = iBattleRecord.getBattleUserInfo();
                if (battleUserInfo == null || (userInfo = battleUserInfo.getUserInfo()) == null || (userId = userInfo.getUserId()) == null) {
                    userId = "";
                }
                map2.put("right_user_id", userId);
                map2.put("connection_time", "");
                if (((int) iBattleRecord.getMatchType()) == 0) {
                    map2.put("invitee_list", "");
                }
            }
            if (TextUtils.equals(this.scene, MULTI_LINK) && AnonymousClass1701.LIZ.LJIIIZ()) {
                C20921316nA c20921316nALJIL = C20901916k2.LJIL();
                if (c20921316nALJIL != null) {
                    c20921316nALJIL.LJJII();
                }
            } else {
                C1148580fsz c1148580fsz2 = new C1148580fsz();
                new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map2);
                C20936016pX c20936016pX2 = new C20936016pX();
                c20936016pX2.LIZIZ(LogCommon.ROOM);
                c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                C210257179o c210257179oQR2 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
                C20935816pV c20935816pV2 = new C20935816pV(c210257179oQR2);
                c20935816pV2.LIZLLL(jLJFF);
                c20935816pV2.LIZ(strValueOf2);
                ((ArrayList) c20936016pX2.LIZ).add(c210257179oQR2.LIZ);
                C20903916kM.LIZIZ(c20936016pX2);
                ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
                ScopeManager scopeManager2 = ScopeManager.LIZ;
                Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
                if (objLJFF2 != null) {
                    ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_pk_start_feedback_page_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa76, getSceneDesc()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj__res_0x7f0a152c).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d4_res_0x7f0ab264).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d4_res_0x7f0ab264), new ACListenerS80S0100000_43(this, 52));
        }
        IRoom iRoom = this.room;
        AbstractC20930616of abstractC20930616ofLIZ = null;
        if (iRoom != null) {
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            String str6 = this.scene;
            long id = iRoom.getId();
            long j = this.channelId;
            IBaseUser owner = iRoom.getOwner();
            if (owner != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            Observable observableLJIILLIIL = interfaceC20981816wvLIZ.LJIILLIIL(id, j, str6, strLIZ);
            if (observableLJIILLIIL != null && (observableSubscribeOn = observableLJIILLIIL.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(view, this, 24), 327), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(view, 144), 328));
            }
        }
        ImageLoader.LJIIJ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.naf), O.C("https://", C14OD.LIZ, "/obj/live-android/ttlive_bg_pk_feedback_in_penalty.png"));
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null) {
            abstractC20930616ofLIZ = c20905416kbLJJJJL.LIZ();
        }
        C20931116ok c20931116ok = C20931116ok.LIZIZ;
        if (Intrinsics.areEqual(abstractC20930616ofLIZ, c20931116ok) || Intrinsics.areEqual(abstractC20930616ofLIZ, C20931016oj.LIZIZ)) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(R.string.__res_0x7f11aa72);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0);
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f11a790);
            }
            if (isRandomPk()) {
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1);
                if (textView3 != null) {
                    textView3.setText(R.string.__res_0x7f11a25d);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1), new ACListenerS80S0100000_43(this, 58));
            } else {
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1);
                if (textView4 != null) {
                    textView4.setText(R.string.__res_0x7f11a78f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1), new ACListenerS80S0100000_43(this, 60));
            }
        }
        if (isRandomPk()) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0)).setText(R.string.__res_0x7f11aa73);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0), new ACListenerS80S0100000_43(this, 61));
        } else if (isPrecisionMatchPk()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0)).setText(R.string.__res_0x7f11aa70);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0), new ACListenerS80S0100000_43(this, 38));
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0)).setText(R.string.__res_0x7f11aa70);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl0), new ACListenerS80S0100000_43(this, 40));
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1)).setText(R.string.__res_0x7f11aa71);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1).setClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl1), new ACListenerS80S0100000_43(this, 41));
        PkFeedbackView pkFeedbackView = (PkFeedbackView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfc);
        if (pkFeedbackView != null) {
            pkFeedbackView.setListener(new C179O(this) { // from class: X.178q
                public final /* synthetic */ PkFeedbackDialog LIZIZ;

                @Override // X.C179O
                public final void LIZ(CharSequence charSequence) {
                    boolean z2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
                    if (charSequence != null && charSequence.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = null;
                    if (z2 && ((PkFeedbackView) this.LIZIZ._$_findCachedViewById(R.id.tfc)).o) {
                        View view2 = view;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cl1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setClickable(false);
                        View view3 = view;
                        if (view3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cl1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setAlpha(0.5f);
                        View view4 = view;
                        if (view4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._1d4_res_0x7f0ab264);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setClickable(false);
                        View view5 = view;
                        if (view5 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._1d4_res_0x7f0ab264);
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setAlpha(0.5f);
                        return;
                    }
                    View view6 = view;
                    if (view6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.cl1);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setClickable(true);
                    View view7 = view;
                    if (view7 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.cl1);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setAlpha(1.0f);
                    View view8 = view;
                    if (view8 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._1d4_res_0x7f0ab264);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setClickable(true);
                    View view9 = view;
                    if (view9 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._1d4_res_0x7f0ab264);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setAlpha(1.0f);
                }

                @Override // X.C179O
                public final void LIZIZ(boolean z2) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                    boolean z3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
                    String selectReportTag;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = null;
                    if (z2) {
                        View view2 = view;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cl1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = null;
                        }
                        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14).setText(R.string.__res_0x7f11aa74);
                    } else {
                        View view3 = view;
                        if (view3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cl1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                        }
                        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7).setText(R.string.__res_0x7f11aa71);
                    }
                    PkFeedbackDialog pkFeedbackDialog = this.LIZIZ;
                    if (((PkFeedbackView) pkFeedbackDialog._$_findCachedViewById(R.id.tfc)).n && ((selectReportTag = ((PkFeedbackView) this.LIZIZ._$_findCachedViewById(R.id.tfc)).getSelectReportTag()) == null || selectReportTag.length() == 0)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    pkFeedbackDialog.setSelectReportEmpty(z3);
                    C179P feedBackCallBack = this.LIZIZ.getFeedBackCallBack();
                    if (feedBackCallBack != null) {
                        feedBackCallBack.wb(this.LIZIZ.getSelectReportEmpty());
                    }
                    if (((PkFeedbackView) this.LIZIZ._$_findCachedViewById(R.id.tfc)).o) {
                        View view4 = view;
                        if (view4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.cl1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setClickable(false);
                        View view5 = view;
                        if (view5 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.cl1);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setAlpha(0.5f);
                        View view6 = view;
                        if (view6 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._1d4_res_0x7f0ab264);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setClickable(false);
                        View view7 = view;
                        if (view7 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._1d4_res_0x7f0ab264);
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15.setAlpha(0.5f);
                        return;
                    }
                    View view8 = view;
                    if (view8 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.cl1);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setClickable(true);
                    View view9 = view;
                    if (view9 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.cl1);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setAlpha(1.0f);
                    View view10 = view;
                    if (view10 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._1d4_res_0x7f0ab264);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setClickable(true);
                    View view11 = view;
                    if (view11 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._1d4_res_0x7f0ab264);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15.setAlpha(1.0f);
                }

                {
                    this.LIZIZ = this;
                }
            });
        }
        if (!Intrinsics.areEqual(abstractC20930616ofLIZ, c20931116ok) && !Intrinsics.areEqual(abstractC20930616ofLIZ, C20931016oj.LIZIZ)) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.naf)).setVisibility(8);
            i = 0;
        } else {
            i = 0;
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.naf)).setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(i);
        }
        if (this.battleRecord != null) {
            str3 = "#57000000";
        } else {
            str3 = "#00000000";
        }
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS80S0100000_43(this, 42));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a5c, viewGroup, false);
    }

    public static final Unit onViewCreated$lambda$18$lambda$14(View view, PkFeedbackDialog pkFeedbackDialog, ExtraResponse extraResponse) {
        IPkFeedbackIssues iPkFeedbackIssues;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (extraResponse != null && (iPkFeedbackIssues = (IPkFeedbackIssues) extraResponse.LIZJ) != null) {
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfc);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ((PkFeedbackView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LJFF(iPkFeedbackIssues, pkFeedbackDialog.isAnchor, pkFeedbackDialog.isFinishPk);
        }
        return Unit.INSTANCE;
    }

    public static final Unit submit$lambda$32(PkFeedbackDialog pkFeedbackDialog, Ref.BooleanRef booleanRef, String str, ExtraResponse extraResponse) {
        String str2;
        String str3;
        boolean z;
        long jLJFF;
        String str4;
        String userId;
        IBaseUserInfo userInfo;
        C20903816kL c20903816kLLJIIIZ;
        if (pkFeedbackDialog.isShowing()) {
            pkFeedbackDialog.dismiss();
        }
        HashMap map = new HashMap();
        if (pkFeedbackDialog.isFinishPk) {
            str2 = "page";
        } else if (pkFeedbackDialog.isAnchor) {
            str2 = "record";
        } else {
            str2 = "press";
        }
        map.put("action_from", str2);
        boolean z2 = pkFeedbackDialog.isAnchor;
        String str5 = ProfileManager.VERSION;
        if (z2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_anchor", str3);
        if (!booleanRef.element) {
            str5 = "2";
        }
        map.put("toast_content", str5);
        C20903816kL c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ2 != null && c20903816kLLJIIIZ2.LJIIIIZZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        long jX61 = 0;
        if (z && (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) != null) {
            jLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            jLJFF = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null) {
            jX61 = interfaceC20912116lgLJJJJ.x61();
        }
        String strValueOf = String.valueOf((jCurrentTimeMillis - jX61) / 1000);
        IBattleRecord iBattleRecord = pkFeedbackDialog.battleRecord;
        if (iBattleRecord != null) {
            map.put("channel_id", String.valueOf(iBattleRecord.getChannelId()));
            map.put("pk_id", "");
            if (((int) iBattleRecord.getMatchType()) == 0) {
                str4 = "manual_pk";
            } else if (((int) iBattleRecord.getMatchType()) != 1) {
                str4 = "";
            } else {
                str4 = "random_pk";
            }
            map.put("connection_type", str4);
            map.put("pk_time", "300");
            IBattleUserInfo battleUserInfo = iBattleRecord.getBattleUserInfo();
            if (battleUserInfo == null || (userInfo = battleUserInfo.getUserInfo()) == null || (userId = userInfo.getUserId()) == null) {
                userId = "";
            }
            map.put("right_user_id", userId);
            map.put("connection_time", "");
            if (((int) iBattleRecord.getMatchType()) == 0) {
                map.put("invitee_list", "");
            }
        }
        map.put("source", "end_page");
        if (str == null) {
            str = "";
        }
        map.put("contect", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
        c20935816pV.LIZLLL(jLJFF);
        c20935816pV.LIZ(strValueOf);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_start_feedback_submit_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            if (booleanRef.element) {
                C21198317qk.LIZ(R.string.__res_0x7f11aa7c, 0);
            } else {
                C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa7e, pkFeedbackDialog.getSceneDesc()), 0);
            }
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
