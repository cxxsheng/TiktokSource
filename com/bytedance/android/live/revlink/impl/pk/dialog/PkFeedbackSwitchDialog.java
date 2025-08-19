package com.bytedance.android.live.revlink.impl.pk.dialog;

import X.AnonymousClass1701;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1639270seQ;
import X.C179O;
import X.C179X;
import X.C20901916k2;
import X.C20903816kL;
import X.C20903916kM;
import X.C20920816n5;
import X.C20921316nA;
import X.C20924716ni;
import X.C20935816pV;
import X.C20936016pX;
import X.C20954316sU;
import X.C20982016wx;
import X.C210231178o;
import X.C210257179o;
import X.C21198317qk;
import X.C658270Pl8;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC20906416kl;
import X.InterfaceC20912116lg;
import X.InterfaceC20932116ou;
import X.InterfaceC20981816wv;
import X.InterfaceC918970Zue;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackSwitchDialog;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.PkFeedbackView;
import com.bytedance.android.livesdk.link.model.IPkFeedbackIssues;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkFeedbackSwitchDialog extends LinkCommonDialogFragment {
    public static final C210231178o Companion = new C210231178o();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public long channelId;
    public DataCenter dataCenter;
    public C179X feedbackCallBack;
    public boolean isAnchor;
    public final boolean multiAnchorFeedback;
    public IRoom room;
    public final String scene;
    public final String sceneDesc;
    public boolean selectReportEmpty;

    @JvmStatic
    public static final PkFeedbackSwitchDialog newInstance(IRoom iRoom, DataCenter dataCenter) {
        Companion.getClass();
        return C210231178o.LIZ(iRoom, dataCenter);
    }

    public final C179X getFeedbackCallBack() {
        return null;
    }

    public final void setFeedbackCallBack(C179X c179x) {
    }

    public final long getChannelId() {
        return this.channelId;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final boolean getSelectReportEmpty() {
        return this.selectReportEmpty;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final boolean isRandomPk() {
        C20903816kL c20903816kLLJIIIZ;
        if (!this.isAnchor || (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) == null || c20903816kLLJIIIZ.LJIIIIZZ() != 1) {
            return false;
        }
        return true;
    }

    public PkFeedbackSwitchDialog() {
        boolean z;
        String str;
        String str2;
        if (AnonymousClass1701.LIZ.LJIIIZ() && C20982016wx.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        this.multiAnchorFeedback = z;
        if (z) {
            str = "multi_linker";
        } else {
            str = "pk";
        }
        this.scene = str;
        if (z) {
            str2 = "连线";
        } else {
            str2 = "PK";
        }
        this.sceneDesc = str2;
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

    public final void submit() {
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        String secUid;
        String selectSubTag;
        Observable<ExtraResponse<Object, Extra>> observableSubscribeOn;
        Observable<ExtraResponse<Object, Extra>> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        IBaseUser owner;
        C20924716ni c20924716niVv;
        IBaseUser iBaseUser;
        if (TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getPkSelectTag()) && TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectSubTag()) && TextUtils.isEmpty(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectTag())) {
            C21198317qk.LIZ(R.string.__res_0x7f11aa77, 0);
            return;
        }
        if (this.selectReportEmpty) {
            C21198317qk.LIZ(R.string.__res_0x7f11aa78, 0);
            return;
        }
        hideKeyBoard();
        HashMap map = new HashMap();
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        IRoom iRoom = this.room;
        String secUid2 = null;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", lValueOf);
        if (c20903816kLLJIIIZ != null) {
            lValueOf2 = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        } else {
            lValueOf2 = null;
        }
        map.put("channel_id", lValueOf2);
        if (c20903816kLLJIIIZ != null) {
            numValueOf = Integer.valueOf(c20903816kLLJIIIZ.LJIIIIZZ());
        } else {
            numValueOf = null;
        }
        map.put("match_type", numValueOf);
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null && (c20924716niVv = iPKLinkBizDataServiceLJJJI.Vv()) != null && (iBaseUser = c20924716niVv.LIZJ) != null) {
            secUid = iBaseUser.getSecUid();
        } else {
            secUid = null;
        }
        map.put("sec_to_user_id", secUid);
        if (isRandomPk()) {
            map.put("no_auto_match", Boolean.FALSE);
            map.put("dislike_pk_user_reason", ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getPkSelectTag());
        }
        map.put(Scene.SCENE_SERVICE, this.scene);
        IRoom iRoom2 = this.room;
        if (iRoom2 != null && (owner = iRoom2.getOwner()) != null) {
            secUid2 = owner.getSecUid();
        }
        map.put("sec_anchor_id", secUid2);
        map.put("issue_category", ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectTag());
        if (((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).n) {
            selectSubTag = ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectReportTag();
        } else {
            selectSubTag = ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectSubTag();
        }
        map.put("issue_content", selectSubTag);
        map.put("report_serial_id", Integer.valueOf(((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectReportSerialId()));
        map.put("feedback_type", ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).getSelectTagType());
        map.put("extra_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = ((PkFeedbackView) _$_findCachedViewById(R.id.tfc)).n;
        Observable<ExtraResponse<Object, Extra>> observableFeedback = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).feedback(map);
        if (observableFeedback != null && (observableSubscribeOn = observableFeedback.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJ(getActivity()))) != null) {
            interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, booleanRef, 21), 319), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(78), 321));
        }
    }

    public static final Unit submit$lambda$16(Throwable th) {
        return Unit.INSTANCE;
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setChannelId(long j) {
        this.channelId = j;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setSelectReportEmpty(boolean z) {
        this.selectReportEmpty = z;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.selectReportEmpty = false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.1798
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

    public static final void onViewCreated$lambda$8(PkFeedbackSwitchDialog pkFeedbackSwitchDialog, View view) {
        if (pkFeedbackSwitchDialog.isShowing()) {
            pkFeedbackSwitchDialog.dismiss();
        }
    }

    public static final void onViewCreated$lambda$9(PkFeedbackSwitchDialog pkFeedbackSwitchDialog, View view) {
        pkFeedbackSwitchDialog.dismiss();
        if (C20982016wx.LIZJ()) {
            InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
            if (interfaceC20906416klLJJIFFI != null) {
                interfaceC20906416klLJJIFFI.mf(0, -1);
                return;
            }
            return;
        }
        InterfaceC20932116ou interfaceC20932116ouLJJJJJ = C20901916k2.LJJJJJ();
        if (interfaceC20932116ouLJJJJJ != null) {
            interfaceC20932116ouLJJJJJ.finishInteract(null);
        }
    }

    public static final Unit onViewCreated$lambda$7$lambda$5(View view, Throwable th) {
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        int iLJFF;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String strLIZ = null;
        if (this.multiAnchorFeedback) {
            C20921316nA c20921316nALJIL = C20901916k2.LJIL();
            if (c20921316nALJIL != null) {
                c20921316nALJIL.LJJII();
            }
        } else {
            C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C20903816kL c20903816kLLJ = c20920816n5LJJJJJL.LJ();
                if (c20903816kLLJ != null) {
                    iLJFF = c20903816kLLJ.LJFF();
                } else {
                    iLJFF = 0;
                }
                linkedHashMap.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                C20903816kL c20903816kLLJ2 = c20920816n5LJJJJJL.LJ();
                if (c20903816kLLJ2 != null) {
                    c20903816kLLJ2.LJIIL(c20936016pX);
                }
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_feedback_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa76, this.sceneDesc));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d4_res_0x7f0ab264).setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d4_res_0x7f0ab264);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.5f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d4_res_0x7f0ab264), new ACListenerS80S0100000_43(this, 50));
        IRoom iRoom = this.room;
        if (iRoom != null) {
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            String str = this.scene;
            long id = iRoom.getId();
            long j = this.channelId;
            IBaseUser owner = iRoom.getOwner();
            if (owner != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            }
            Observable observableLJIILLIIL = interfaceC20981816wvLIZ.LJIILLIIL(id, j, str, strLIZ);
            if (observableLJIILLIIL != null && (observableSubscribeOn = observableLJIILLIIL.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(view, this, 23), 323), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(view, 142), 325));
            }
        }
        PkFeedbackView pkFeedbackView = (PkFeedbackView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfc);
        if (pkFeedbackView != null) {
            pkFeedbackView.setListener(new C179O() { // from class: X.178t
                @Override // X.C179O
                public final void LIZ(CharSequence charSequence) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                    if (((PkFeedbackView) this.LIZ._$_findCachedViewById(R.id.tfc)).LIZJ()) {
                        View view2 = view;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1d4_res_0x7f0ab264);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setClickable(true);
                        View view3 = view;
                        if (view3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1d4_res_0x7f0ab264);
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setAlpha(1.0f);
                        return;
                    }
                    View view4 = view;
                    if (view4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._1d4_res_0x7f0ab264);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setClickable(false);
                    View view5 = view;
                    if (view5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._1d4_res_0x7f0ab264);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setAlpha(0.5f);
                }

                @Override // X.C179O
                public final void LIZIZ(boolean z) {
                    boolean z2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    String selectReportTag;
                    PkFeedbackSwitchDialog pkFeedbackSwitchDialog = this.LIZ;
                    if (((PkFeedbackView) pkFeedbackSwitchDialog._$_findCachedViewById(R.id.tfc)).n && ((selectReportTag = ((PkFeedbackView) this.LIZ._$_findCachedViewById(R.id.tfc)).getSelectReportTag()) == null || selectReportTag.length() == 0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pkFeedbackSwitchDialog.setSelectReportEmpty(z2);
                    this.LIZ.getFeedbackCallBack();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                    if (!((PkFeedbackView) this.LIZ._$_findCachedViewById(R.id.tfc)).LIZJ()) {
                        View view2 = view;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1d4_res_0x7f0ab264);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setClickable(false);
                        View view3 = view;
                        if (view3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1d4_res_0x7f0ab264);
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setAlpha(0.5f);
                        return;
                    }
                    View view4 = view;
                    if (view4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._1d4_res_0x7f0ab264);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setClickable(true);
                    View view5 = view;
                    if (view5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._1d4_res_0x7f0ab264);
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setAlpha(1.0f);
                }
            });
        }
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS80S0100000_43(this, 53));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.f49), new ACListenerS80S0100000_43(this, 43));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a5d, viewGroup, false);
    }

    public static final Unit onViewCreated$lambda$7$lambda$3(View view, PkFeedbackSwitchDialog pkFeedbackSwitchDialog, ExtraResponse extraResponse) {
        IPkFeedbackIssues iPkFeedbackIssues;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (extraResponse != null && (iPkFeedbackIssues = (IPkFeedbackIssues) extraResponse.LIZJ) != null) {
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfc);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ((PkFeedbackView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LJFF(iPkFeedbackIssues, pkFeedbackSwitchDialog.isAnchor, false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit submit$lambda$14(PkFeedbackSwitchDialog pkFeedbackSwitchDialog, Ref.BooleanRef booleanRef, ExtraResponse extraResponse) {
        String str;
        boolean z;
        long jLJFF;
        C20903816kL c20903816kLLJIIIZ;
        if (pkFeedbackSwitchDialog.isShowing()) {
            pkFeedbackSwitchDialog.dismiss();
            if (C20982016wx.LIZJ()) {
                InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
                if (interfaceC20906416klLJJIFFI != null) {
                    interfaceC20906416klLJJIFFI.mf(0, -1);
                }
            } else {
                InterfaceC20932116ou interfaceC20932116ouLJJJJJ = C20901916k2.LJJJJJ();
                if (interfaceC20932116ouLJJJJJ != null) {
                    interfaceC20932116ouLJJJJJ.finishInteract(null);
                }
            }
        }
        HashMap map = new HashMap();
        map.put("action_from", "page");
        boolean z2 = pkFeedbackSwitchDialog.isAnchor;
        String str2 = ProfileManager.VERSION;
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        if (!booleanRef.element) {
            str2 = "2";
        }
        map.put("toast_content", str2);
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
        map.put("source", "feedback_page");
        String selectTag = ((PkFeedbackView) pkFeedbackSwitchDialog._$_findCachedViewById(R.id.tfc)).getSelectTag();
        if (selectTag == null) {
            selectTag = "";
        }
        map.put("contect", selectTag);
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
                C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa7e, pkFeedbackSwitchDialog.sceneDesc), 0);
            }
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
