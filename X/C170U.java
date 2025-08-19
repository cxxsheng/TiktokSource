package X;

import Y.ACListenerS40S0300000_43;
import Y.ACListenerS55S0200000_43;
import Y.ACListenerS563S0100000_43;
import Y.ACListenerS80S0100000_43;
import Y.AObjectS23S2100000_43;
import Y.AObjectS332S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.AnchorRelinkWaitingDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkAnchorMicDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkSelfAnchorMicDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.PkAnchorMicDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorRecordLinkSimpleDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkMuteCheckDialogFragment;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.AlertBizType;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.LiveDialogButtonKey;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.link.model.IBanUser;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.170U, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170U implements InterfaceC20913016lp {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final IRoom LIZJ;
    public final Function0<AnchorUILayoutManager> LIZLLL;
    public CommonBottomDialog LJ;
    public final Map<AlertBizType, LiveAlertDialog> LJFF;
    public PkAnchorMicDialog LJI;
    public PkMuteCheckDialogFragment LJII;
    public LiveDialog LJIIIIZZ;
    public PkFeedbackDialog LJIIIZ;
    public MultiAnchorRecordLinkSimpleDialog LJIIJ;
    public final Lazy LJIIJJI;
    public final NextLiveData<Unit> LJIIL;

    @Override // X.InterfaceC20913016lp
    public final NextLiveData LIZ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC20913016lp
    public final void LJII() {
        PkFeedbackDialog pkFeedbackDialog = this.LJIIIZ;
        if (pkFeedbackDialog != null && pkFeedbackDialog.isShowing()) {
            pkFeedbackDialog.dismiss();
        }
    }

    @Override // X.InterfaceC20913016lp
    public final void LJIIIIZZ() {
        C1408090mdY.LIZ(this.LIZ, new AnchorRelinkWaitingDialog());
    }

    @Override // X.InterfaceC20913016lp
    public final void LJIIIZ() {
        MultiAnchorRecordLinkSimpleDialog multiAnchorRecordLinkSimpleDialog = this.LJIIJ;
        if (multiAnchorRecordLinkSimpleDialog != null && multiAnchorRecordLinkSimpleDialog.isShowing()) {
            return;
        }
        MultiAnchorRecordLinkSimpleDialog multiAnchorRecordLinkSimpleDialog2 = new MultiAnchorRecordLinkSimpleDialog();
        this.LJIIJ = multiAnchorRecordLinkSimpleDialog2;
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null) {
            multiAnchorRecordLinkSimpleDialog2.setDataCenter(dataCenter);
        }
        MultiAnchorRecordLinkSimpleDialog multiAnchorRecordLinkSimpleDialog3 = this.LJIIJ;
        if (multiAnchorRecordLinkSimpleDialog3 != null) {
            C1408090mdY.LIZ(this.LIZ, multiAnchorRecordLinkSimpleDialog3);
        }
    }

    @Override // X.InterfaceC20913016lp
    public final void LIZLLL(AlertBizType alertBizType) {
        Intrinsics.checkNotNullParameter(alertBizType, "alertBizType");
        Dialog dialog = (Dialog) ((LinkedHashMap) this.LJFF).get(alertBizType);
        if (dialog == null) {
            return;
        }
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
        this.LJFF.remove(alertBizType);
    }

    @Override // X.InterfaceC20913016lp
    public final void LIZIZ(AObjectS23S2100000_43 builderScope) {
        LiveDialog liveDialog;
        Intrinsics.checkNotNullParameter(builderScope, "builderScope");
        LiveDialog liveDialog2 = this.LJIIIIZZ;
        if (liveDialog2 != null && liveDialog2.isShowing() && (liveDialog = this.LJIIIIZZ) != null) {
            liveDialog.dismiss();
        }
        C20523815Cn c20523815Cn = new C20523815Cn();
        builderScope.invoke(c20523815Cn);
        C0BVD c0bvdLIZ = C0BVD.LIZ();
        Context context = this.LIZ;
        c0bvdLIZ.getClass();
        LiveDialog.Builder builderLIZIZ = C0BVD.LIZIZ(context);
        builderLIZIZ.LIZ.LIZLLL = c20523815Cn.LIZIZ;
        for (Map.Entry entry : ((LinkedHashMap) c20523815Cn.LIZ).entrySet()) {
            LiveDialogButtonKey liveDialogButtonKey = (LiveDialogButtonKey) entry.getKey();
            Pair pair = (Pair) entry.getValue();
            builderLIZIZ.LIZJ(liveDialogButtonKey.ordinal(), (String) pair.getFirst(), new ACListenerS563S0100000_43((Function1) pair.getSecond(), 10));
        }
        this.LJIIIIZZ = builderLIZIZ.LJII();
    }

    @Override // X.InterfaceC20913016lp
    public final void LJIIJ(Function1<? super C20922616nN, Unit> builderScope) {
        FragmentManager supportFragmentManager;
        PkMuteCheckDialogFragment pkMuteCheckDialogFragment;
        Intrinsics.checkNotNullParameter(builderScope, "builderScope");
        PkMuteCheckDialogFragment pkMuteCheckDialogFragment2 = this.LJII;
        if (pkMuteCheckDialogFragment2 != null && pkMuteCheckDialogFragment2.isShowing()) {
            pkMuteCheckDialogFragment2.dismiss();
        }
        C20922616nN c20922616nN = new C20922616nN();
        builderScope.invoke(c20922616nN);
        PkMuteCheckDialogFragment pkMuteCheckDialogFragment3 = new PkMuteCheckDialogFragment();
        pkMuteCheckDialogFragment3.setCheckMuteListener(new ACListenerS55S0200000_43(c20922616nN, this, 24));
        pkMuteCheckDialogFragment3.setMTargetNickname(c20922616nN.LIZIZ);
        pkMuteCheckDialogFragment3.setMIsToAll(c20922616nN.LIZJ);
        this.LJII = pkMuteCheckDialogFragment3;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.LIZ);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (pkMuteCheckDialogFragment = this.LJII) != null) {
            pkMuteCheckDialogFragment.show(supportFragmentManager, "");
        }
    }

    @Override // X.InterfaceC20913016lp
    public final void LJIIJJI(Function1<? super C20922216nJ, Unit> builderScope) {
        Intrinsics.checkNotNullParameter(builderScope, "builderScope");
        C20922216nJ c20922216nJ = new C20922216nJ();
        builderScope.invoke(c20922216nJ);
        Dialog dialog = (Dialog) ((LinkedHashMap) this.LJFF).get(c20922216nJ.LIZ);
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        Map<AlertBizType, LiveAlertDialog> map = this.LJFF;
        AlertBizType alertBizType = c20922216nJ.LIZ;
        C07KC c07kc = new C07KC(this.LIZ);
        c07kc.LIZLLL = c20922216nJ.LIZIZ;
        c07kc.LIZJ = new ACListenerS563S0100000_43(c20922216nJ, 11);
        c07kc.LJFF = c20922216nJ.LIZLLL;
        c07kc.LJ = new ACListenerS563S0100000_43(c20922216nJ, 12);
        c07kc.LJI = c20922216nJ.LJFF;
        c07kc.LIZIZ = c20922216nJ.LJI;
        map.put(alertBizType, c07kc.LIZJ());
    }

    @Override // X.InterfaceC20913016lp
    public final void LJIIL(Function1<? super C20905616kd, Unit> builderScope) {
        Intrinsics.checkNotNullParameter(builderScope, "builderScope");
        final C20905616kd c20905616kd = new C20905616kd();
        builderScope.invoke(c20905616kd);
        PkFeedbackDialog pkFeedbackDialog = this.LJIIIZ;
        if (pkFeedbackDialog != null && pkFeedbackDialog.isShowing()) {
            pkFeedbackDialog.dismiss();
        }
        C210230178n c210230178n = PkFeedbackDialog.Companion;
        IRoom iRoom = this.LIZJ;
        String str = c20905616kd.LIZ;
        DataCenter dataCenter = this.LIZIZ;
        c210230178n.getClass();
        PkFeedbackDialog pkFeedbackDialogLIZ = C210230178n.LIZ(true, iRoom, str, dataCenter, null);
        pkFeedbackDialogLIZ.setPkEndListener(new ACListenerS80S0100000_43(c20905616kd, 146));
        pkFeedbackDialogLIZ.setAnotherGameListener(new ACListenerS80S0100000_43(c20905616kd, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        pkFeedbackDialogLIZ.setFeedBackCallBack(new C179P() { // from class: X.16ls
            @Override // X.C179P
            public final void wb(boolean z) {
                Function1<? super Boolean, Unit> function1 = c20905616kd.LJ;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
            }

            @Override // X.C179P
            public final void vb(List list, boolean z) {
                Function2<? super Boolean, ? super List<String>, Unit> function2 = c20905616kd.LIZLLL;
                if (function2 != null) {
                    function2.invoke(Boolean.valueOf(z), list);
                }
            }
        });
        pkFeedbackDialogLIZ.setRematchListener(new InterfaceC210021170m() { // from class: X.170a
            @Override // X.InterfaceC210021170m
            public final void LIZ(boolean z) {
                Function1<? super Boolean, Unit> function1 = c20905616kd.LJFF;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
            }
        });
        this.LJIIIZ = pkFeedbackDialogLIZ;
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        pkFeedbackDialogLIZ.show(supportFragmentManager, PkFeedbackDialog.TAG);
    }

    @Override // X.InterfaceC20913016lp
    public final void LJFF(IBanUser banUser) throws Resources.NotFoundException {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(banUser, "banUser");
        SimpleDateFormat simpleDateFormat = C210018170j.LIZ;
        Context context = this.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String string3 = null;
        String schemaUrl = banUser.getSchemaUrl();
        if (schemaUrl != null && schemaUrl.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show new pk ban dialog ");
            sb.append(banUser.getSchemaUrl());
            C21223317um.LIZ("ttlive_anchor_link", StringBuilderCache.release(sb));
            ((InterfaceC1636440sZr) C658270Pl8.LIZ(InterfaceC1636440sZr.class)).LLIIII(context, banUser.getSchemaUrl());
            return;
        }
        String reason = banUser.getReason();
        if (reason == null) {
            return;
        }
        BannedTipsDialog bannedTipsDialog = new BannedTipsDialog(context);
        TextView mTitleText = bannedTipsDialog.getMTitleText();
        if (mTitleText != null) {
            Resources resources = context.getResources();
            if (resources != null) {
                string2 = resources.getString(R.string.__res_0x7f11ae05);
            } else {
                string2 = null;
            }
            mTitleText.setText(string2);
        }
        TextView mContentText = bannedTipsDialog.getMContentText();
        if (mContentText != null) {
            mContentText.setText(reason);
        }
        TextView mContentText2 = bannedTipsDialog.getMContentText();
        if (mContentText2 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(mContentText2, true ^ StringsKt__StringsKt.isBlank(reason));
        }
        if (TextUtils.isEmpty(banUser.getUrl())) {
            TextView mTipsText = bannedTipsDialog.getMTipsText();
            if (mTipsText != null) {
                mTipsText.setVisibility(8);
            }
            View mTipsIcon = bannedTipsDialog.getMTipsIcon();
            if (mTipsIcon != null) {
                mTipsIcon.setVisibility(8);
            }
        } else {
            TextView mTipsText2 = bannedTipsDialog.getMTipsText();
            if (mTipsText2 != null) {
                mTipsText2.setVisibility(0);
            }
            View mTipsIcon2 = bannedTipsDialog.getMTipsIcon();
            if (mTipsIcon2 != null) {
                mTipsIcon2.setVisibility(0);
            }
            TextView mTipsText3 = bannedTipsDialog.getMTipsText();
            if (mTipsText3 != null) {
                Resources resources2 = context.getResources();
                if (resources2 != null) {
                    string = resources2.getString(R.string.__res_0x7f1190ee);
                } else {
                    string = null;
                }
                mTipsText3.setText(string);
            }
            View mTipsContainer = bannedTipsDialog.getMTipsContainer();
            if (mTipsContainer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mTipsContainer, new ACListenerS40S0300000_43(banUser, context, bannedTipsDialog, 0));
            }
        }
        Button mRightButton = bannedTipsDialog.getMRightButton();
        if (mRightButton != null) {
            Resources resources3 = context.getResources();
            if (resources3 != null) {
                string3 = resources3.getString(R.string.__res_0x7f119c09);
            }
            mRightButton.setText(string3);
        }
        Button mLeftButton = bannedTipsDialog.getMLeftButton();
        if (mLeftButton != null) {
            mLeftButton.setVisibility(8);
        }
        TextView mRoomCenterPadding = bannedTipsDialog.getMRoomCenterPadding();
        if (mRoomCenterPadding != null) {
            mRoomCenterPadding.setVisibility(8);
        }
        Button mRightButton2 = bannedTipsDialog.getMRightButton();
        if (mRightButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRightButton2, new ACListenerS80S0100000_43(bannedTipsDialog, 98));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bannedTipsDialog);
    }

    @Override // X.InterfaceC20913016lp
    public final void LJI(String str, String linkerID) {
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        CommonBottomDialog commonBottomDialog = this.LJ;
        if (commonBottomDialog != null && commonBottomDialog.isShowing()) {
            return;
        }
        C210015170g c210015170g = MultiLinkSelfAnchorMicDialog.Companion;
        Context context = this.LIZ;
        C20977016w9 c20977016w9 = new C20977016w9((AnchorUILayoutManager) this.LJIIJJI.getValue());
        c210015170g.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        MultiLinkSelfAnchorMicDialog multiLinkSelfAnchorMicDialog = new MultiLinkSelfAnchorMicDialog(context, str, 7, c20977016w9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(multiLinkSelfAnchorMicDialog);
        this.LJ = multiLinkSelfAnchorMicDialog;
    }

    public C170U(Context context, DataCenter dataCenter, IRoom iRoom, Function0<AnchorUILayoutManager> uiLayoutManagerGetter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiLayoutManagerGetter, "uiLayoutManagerGetter");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = iRoom;
        this.LIZLLL = uiLayoutManagerGetter;
        this.LJFF = new LinkedHashMap();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(uiLayoutManagerGetter);
        this.LJIIL = new NextLiveData<>();
    }

    @Override // X.InterfaceC20913016lp
    public final void LJ(int i, String str, String linkerID, AObjectS332S0100000_43 setMute) {
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(setMute, "setMute");
        PkAnchorMicDialog pkAnchorMicDialog = this.LJI;
        if (pkAnchorMicDialog != null && pkAnchorMicDialog.isShowing()) {
            return;
        }
        C210016170h c210016170h = PkAnchorMicDialog.Companion;
        Context context = this.LIZ;
        IRoom iRoom = this.LIZJ;
        C20977016w9 c20977016w9 = new C20977016w9((AnchorUILayoutManager) this.LJIIJJI.getValue());
        c210016170h.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        PkAnchorMicDialog pkAnchorMicDialog2 = new PkAnchorMicDialog(context, str, linkerID, iRoom, i, setMute, c20977016w9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(pkAnchorMicDialog2);
        this.LJI = pkAnchorMicDialog2;
    }

    @Override // X.InterfaceC20913016lp
    public final void LIZJ(int i, int i2, String str, String linkerID) {
        CommonBottomDialog commonBottomDialog;
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter == null) {
            return;
        }
        CommonBottomDialog commonBottomDialog2 = this.LJ;
        if (commonBottomDialog2 != null && commonBottomDialog2.isShowing() && (commonBottomDialog = this.LJ) != null) {
            commonBottomDialog.dismiss();
        }
        C210014170f c210014170f = MultiLinkAnchorMicDialog.Companion;
        Context context = this.LIZ;
        C20977016w9 c20977016w9 = new C20977016w9((AnchorUILayoutManager) this.LJIIJJI.getValue());
        c210014170f.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        MultiLinkAnchorMicDialog multiLinkAnchorMicDialog = new MultiLinkAnchorMicDialog(context, str, linkerID, dataCenter, i, i2, c20977016w9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(multiLinkAnchorMicDialog);
        this.LJ = multiLinkAnchorMicDialog;
    }
}
