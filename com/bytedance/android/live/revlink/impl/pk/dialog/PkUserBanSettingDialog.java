package com.bytedance.android.live.revlink.impl.pk.dialog;

import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1478810oTc;
import X.C1487790oi6;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C179U;
import X.C17PT;
import X.C20936016pX;
import X.C20963016tt;
import X.C210240178x;
import X.C21198317qk;
import X.C658270Pl8;
import X.C945080aal;
import X.InterfaceC20867216eR;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS65S1100000_43;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkUserBanSettingDialog extends LiveDialogFragment implements View.OnClickListener {
    public static final C210240178x Companion = new C210240178x();
    public static String TAG = "PkUserBanSettingDialog";
    public IBattleRecord battleRecord;
    public C179U cache;
    public DataCenter dataCenter;
    public int followType;
    public int increaseOrDecreaseInvite;
    public boolean inviteRejectPermanent;
    public boolean mIsFollowing;
    public IRoom room;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable compositeDisposable = new CompositeDisposable();

    @JvmStatic
    public static final PkUserBanSettingDialog newInstance(IRoom iRoom, DataCenter dataCenter, IBattleRecord iBattleRecord, C179U c179u) {
        Companion.getClass();
        return C210240178x.LIZ(iRoom, dataCenter, iBattleRecord, c179u);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mIsFollowing = false;
        this.compositeDisposable.dispose();
        _$_clearFindViewByIdCache();
    }

    private final HashMap<String, String> getLogMap() {
        IBattleUserInfo battleUserInfo;
        IBaseUserInfo userInfo;
        String userId;
        HashMap<String, String> map = new HashMap<>();
        IBattleRecord iBattleRecord = this.battleRecord;
        if (iBattleRecord != null && (battleUserInfo = iBattleRecord.getBattleUserInfo()) != null && (userInfo = battleUserInfo.getUserInfo()) != null && (userId = userInfo.getUserId()) != null) {
            map.put("feedback_anchor_id", userId);
        }
        int i = this.followType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    map.put("follow_status", "irrelevant");
                    return map;
                }
                map.put("follow_status", "followed");
                return map;
            }
            map.put("follow_status", "mutual");
            return map;
        }
        map.put("follow_status", "follow");
        return map;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c15);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null) {
            dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        }
        return dialogOnCreateDialog;
    }

    public static final Unit onClick$lambda$20(Throwable obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj);
        C21198317qk.LIZ(R.string.__res_0x7f119bf7, 0);
        return Unit.INSTANCE;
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

    private final void setTextFollowStatus(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                _$_findCachedViewById(R.id._1___res_0x7f0ab815).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id._1___res_0x7f0ab815)).setText("已关注");
                _$_findCachedViewById(R.id._20r_res_0x7f0abc42).setVisibility(8);
                return;
            } else if (num.intValue() == 2) {
                _$_findCachedViewById(R.id._1___res_0x7f0ab815).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id._1___res_0x7f0ab815)).setText("好友");
                _$_findCachedViewById(R.id._20r_res_0x7f0abc42).setVisibility(8);
                return;
            } else if (num.intValue() == 3) {
                _$_findCachedViewById(R.id._20r_res_0x7f0abc42).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id._20r_res_0x7f0abc42)).setText("回关");
                return;
            }
        }
        _$_findCachedViewById(R.id._1___res_0x7f0ab815).setVisibility(8);
        _$_findCachedViewById(R.id._20r_res_0x7f0abc42).setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog__onClick$___twin___(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog.com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog__onClick$___twin___(android.view.View):void");
    }

    public static void com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PkUserBanSettingDialog pkUserBanSettingDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pkUserBanSettingDialog, view);
        } else {
            OperateMonitor.onClick(view, pkUserBanSettingDialog.getClass().getName());
            com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pkUserBanSettingDialog, view);
        }
    }

    public static final Unit follow$lambda$6(PkUserBanSettingDialog pkUserBanSettingDialog, IFollowPair iFollowPair) {
        Integer numValueOf;
        int followStatus = 0;
        pkUserBanSettingDialog.mIsFollowing = false;
        if (iFollowPair != null) {
            numValueOf = Integer.valueOf(iFollowPair.getFollowStatus());
        } else {
            numValueOf = null;
        }
        pkUserBanSettingDialog.setTextFollowStatus(numValueOf);
        C179U c179u = pkUserBanSettingDialog.cache;
        if (c179u != null) {
            if (iFollowPair != null) {
                followStatus = iFollowPair.getFollowStatus();
            }
            c179u.LIZJ = followStatus;
        }
        return Unit.INSTANCE;
    }

    public static void com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PkUserBanSettingDialog pkUserBanSettingDialog, View view) {
        String simpleName;
        pkUserBanSettingDialog.com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pkUserBanSettingDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.di.PkUserBanSettingDialog", "com_bytedance_android_live_revlink_impl_pk_dialog_PkUserBanSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void follow(Context context, String str) {
        String str2;
        if (this.mIsFollowing) {
            return;
        }
        this.mIsFollowing = true;
        if (!((C17PT) C658270Pl8.LIZ(C17PT.class)).isLogin()) {
            C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
            C20963016tt c20963016ttUT = ((C17PT) C658270Pl8.LIZ(C17PT.class)).UT();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11946a);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c20963016ttUT.setMessage(strLJJIII);
            c20963016ttUT.LJ = -1;
            c20963016ttUT.LIZIZ = "pk";
            c20963016ttUT.LIZJ = "guest";
            c17pt.rh1(context, c20963016ttUT).subscribe(new LiveEmptyObserver());
            this.mIsFollowing = false;
            return;
        }
        C17PT c17pt2 = (C17PT) C658270Pl8.LIZ(C17PT.class);
        Observable observableUB = c17pt2.UB(new C1487790oi6(new AObjectS65S1100000_43(c17pt2, str, 4)));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(observableUB.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 140), 318), new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, context, 22), 320)));
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(getLogMap());
        if (this.followType == 3) {
            str2 = "2";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1148680ft9.LIZ("click_options", str2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_record_anchor_feedback_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x02d2  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r15, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a59, viewGroup, false);
    }

    public static final Unit follow$lambda$5(String str, C17PT c17pt, C1487790oi6 RevFollowParams) {
        Intrinsics.checkNotNullParameter(RevFollowParams, "$this$RevFollowParams");
        if (str == null) {
            str = "";
        }
        RevFollowParams.getClass();
        RevFollowParams.LIZ = str;
        Map<String, String> mapD20 = c17pt.d20(RevLiveFollowScene.PkBanUserPanel);
        Intrinsics.checkNotNullParameter(mapD20, "<set-?>");
        RevFollowParams.LJFF = mapD20;
        return Unit.INSTANCE;
    }

    public static final Unit follow$lambda$8(PkUserBanSettingDialog pkUserBanSettingDialog, Context context, Throwable th) {
        ApiServerException apiServerException;
        pkUserBanSettingDialog.mIsFollowing = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            C1478810oTc.LIZIZ(context, apiServerException.getPrompt());
        } else {
            C1478810oTc.LIZ(context, R.string.__res_0x7f11a152);
        }
        return Unit.INSTANCE;
    }

    public static final void onViewCreated$lambda$0(PkUserBanSettingDialog pkUserBanSettingDialog, IBattleRecord iBattleRecord, View view) {
        IBattleUserInfo battleUserInfo;
        IBaseUserInfo userInfo;
        String userId;
        Context context = pkUserBanSettingDialog.getContext();
        if (context != null && (battleUserInfo = iBattleRecord.getBattleUserInfo()) != null && (userInfo = battleUserInfo.getUserInfo()) != null && (userId = userInfo.getUserId()) != null) {
            pkUserBanSettingDialog.follow(context, userId);
        }
    }

    public static final Unit onClick$lambda$18(View view, PkUserBanSettingDialog pkUserBanSettingDialog, HashMap map, ExtraResponse extraResponse) {
        Boolean bool;
        Integer num;
        C179U c179u;
        Integer numValueOf = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.pce) {
                ((ImageView) pkUserBanSettingDialog._$_findCachedViewById(R.id.mjg)).setVisibility(0);
            } else if (numValueOf.intValue() == R.id.ps7) {
                ((ImageView) pkUserBanSettingDialog._$_findCachedViewById(R.id.nms)).setVisibility(0);
            } else if (numValueOf.intValue() == R.id.pnb) {
                ((ImageView) pkUserBanSettingDialog._$_findCachedViewById(R.id.m_h_res_0x7f0a5965)).setVisibility(0);
            }
        }
        Object obj = map.get("increase_or_decrease_invite");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            C179U c179u2 = pkUserBanSettingDialog.cache;
            if (c179u2 != null) {
                c179u2.LIZ = num.intValue();
            }
            if (num.intValue() == 1 && (c179u = pkUserBanSettingDialog.cache) != null) {
                c179u.LIZIZ = false;
            }
        } else {
            Object obj2 = map.get("invite_reject_permanent");
            if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                C179U c179u3 = pkUserBanSettingDialog.cache;
                if (c179u3 != null) {
                    c179u3.LIZIZ = bool.booleanValue();
                }
                if (bool.booleanValue()) {
                    C179U c179u4 = pkUserBanSettingDialog.cache;
                    if (c179u4 != null) {
                        c179u4.LIZ = 2;
                    }
                } else {
                    C179U c179u5 = pkUserBanSettingDialog.cache;
                    if (c179u5 != null) {
                        c179u5.LIZ = 0;
                    }
                }
            }
        }
        C21198317qk.LIZ(R.string.__res_0x7f119bf8, 0);
        pkUserBanSettingDialog.dismiss();
        return Unit.INSTANCE;
    }
}
