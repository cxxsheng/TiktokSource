package X;

import Y.ACListenerS245S0200000_10;
import Y.ACListenerS562S0100000_42;
import Y.ADListenerS431S0200000_24;
import Y.ADListenerS722S0100000_42;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteExp;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteSetting;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.view.ImBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.16dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20861016dR {
    public static final String LIZ;

    public static boolean LIZIZ() {
        return IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getXPlanService().LIZIZ();
    }

    public static boolean LIZJ() {
        return IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getXPlanService().LIZIZ();
    }

    static {
        new Object() { // from class: X.01GX
            public final int LIZ = 0;
            public final String LIZIZ = "";
            public final int LIZJ = 0;

            public final Object[] LIZ() {
                return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C01GX) {
                    return CheckNpe.checkEqual(((C01GX) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("XPreloadInfo:%s,%s,%s", LIZ());
            }
        };
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        LIZ = "moment_enter_from";
    }

    public static boolean LIZ(Context context) {
        return ToolUtils.isInstalledApp(context, "my.maya.android");
    }

    public static void LJ(SimpleDraweeView simpleDraweeView, int i) {
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setFailureImage(i);
            return;
        }
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(simpleDraweeView.getResources());
        genericDraweeHierarchyBuilderNewInstance.setFailureImage(i);
        simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
    }

    public static void LJFF(Context context, boolean z, DialogInterface.OnClickListener onClickListener) {
        String string = context.getString(R.string.__res_0x7f113bc0);
        if (LIZJ() && z && C1754050vdY.LJ().LIZ.getBoolean("user_x_active", false) && C1754050vdY.LJ().LJJLIIIJLJLI(3)) {
            DmtDialog.Builder builder = new DmtDialog.Builder(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getString(R.string.__res_0x7f114b7d));
            sb.append("，");
            sb.append(string);
            builder.setMessage(StringBuilderCache.release(sb));
            builder.setPositiveButton(R.string.__res_0x7f113d5f, new ACListenerS562S0100000_42(onClickListener, 11));
            builder.setNegativeButton(R.string.__res_0x7f113bee, new ACListenerS562S0100000_42(onClickListener, 10));
            builder.create().showDmtDialog();
            return;
        }
        DmtDialog.Builder builder2 = new DmtDialog.Builder(context);
        builder2.setMessage(string);
        builder2.setPositiveButton(R.string.__res_0x7f113d5f, new ACListenerS562S0100000_42(onClickListener, 8));
        builder2.setNegativeButton(R.string.__res_0x7f113bee, new ACListenerS562S0100000_42(onClickListener, 9));
        builder2.create().showDmtDialog();
    }

    public static void LJI(Context context, SimpleDraweeView simpleDraweeView, int i, boolean z) {
        C1IW3 c1iw3LIZIZ;
        simpleDraweeView.setVisibility(0);
        C2401341Isj c2401341Isj = C1754270vdu.LIZ().getProxy().getIMSetting().LIZJ;
        C1IW3 c1iw3LIZJ = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                    } else {
                        if (c2401341Isj != null) {
                            c1iw3LIZJ = c2401341Isj.LIZJ();
                        }
                        if (c1iw3LIZJ != null && c1iw3LIZJ.LIZIZ() != null) {
                            LJ(simpleDraweeView, R.drawable.im_xplan_share_small_icon);
                            C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                            c555440Ljf.LIZ("cause_XPlanUtils1");
                            c555440Ljf.LIZ.setUrlModel(c1iw3LIZJ.LIZIZ());
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            return;
                        }
                        simpleDraweeView.setImageDrawable(context.getResources().getDrawable(R.drawable.im_xplan_share_small_icon));
                        return;
                    }
                }
            }
            if (c2401341Isj != null) {
                if (z) {
                    LIZIZ();
                }
                C1IW3 c1iw3LIZIZ2 = c2401341Isj.LIZIZ();
                if (c1iw3LIZIZ2 != null && c1iw3LIZIZ2.LIZIZ() != null) {
                    LJ(simpleDraweeView, R.drawable.im_xplan_share_icon);
                    C555440Ljf c555440Ljf2 = new C555440Ljf(simpleDraweeView);
                    c555440Ljf2.LIZ("cause_XPlanUtils2");
                    c555440Ljf2.LIZ.setUrlModel(c1iw3LIZIZ2.LIZIZ());
                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                    return;
                }
            }
            simpleDraweeView.setImageDrawable(context.getResources().getDrawable(R.drawable.im_xplan_share_icon));
            return;
        }
        if (c2401341Isj != null && (c1iw3LIZIZ = c2401341Isj.LIZIZ()) != null && c1iw3LIZIZ.LIZIZ() != null) {
            LJ(simpleDraweeView, R.drawable.im_xplan_share_icon);
            C555440Ljf c555440Ljf3 = new C555440Ljf(simpleDraweeView);
            c555440Ljf3.LIZ("cause_XPlanUtils3");
            c555440Ljf3.LIZ.setUrlModel(c1iw3LIZIZ.LIZIZ());
            ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
            return;
        }
        simpleDraweeView.setImageDrawable(context.getResources().getDrawable(R.drawable.im_xplan_share_icon));
    }

    public static void LIZLLL(Context context, final int i, boolean z, final Runnable runnable, final InterfaceC20861416dV interfaceC20861416dV, Map<String, String> map, Conversation conversation, Message message) {
        String string;
        IMLog iMLog = IMLog.LIZ;
        if ((i != 1 && !z) || (((C20861516dW) ImUserRecommendLightInteractionExperiment.LIZJ.getValue()).LIZ() && i == 2)) {
            runnable.run();
            return;
        }
        if (LIZJ() && C1754050vdY.LJ().LIZ.getBoolean("user_x_active", false) && C1754050vdY.LJ().LJJLIIIJLJLI(i)) {
            String string2 = context.getString(R.string.__res_0x7f114b80);
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string2);
                        sb.append(context.getString(R.string.__res_0x7f114b7d));
                        string2 = StringBuilderCache.release(sb);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(string2);
                    sb2.append(context.getString(R.string.__res_0x7f114b7f));
                    string2 = StringBuilderCache.release(sb2);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(string2);
                sb3.append(context.getString(R.string.__res_0x7f114b7e));
                string2 = StringBuilderCache.release(sb3);
            }
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.16dS
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    int i3 = i;
                    InterfaceC20861416dV interfaceC20861416dV2 = interfaceC20861416dV;
                    Runnable runnable2 = runnable;
                    C1754050vdY.LJ().LJLLILLLL(i3);
                    if (interfaceC20861416dV2 != null) {
                        interfaceC20861416dV2.onClick();
                    }
                    if (runnable2 != null && i2 == -1) {
                        runnable2.run();
                    }
                }
            };
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.Theme_AppCompat_Light_Dialog_Alert);
            builder.setMessage(string2);
            builder.setPositiveButton(R.string.__res_0x7f113d5f, onClickListener);
            builder.setNegativeButton(R.string.__res_0x7f113bee, onClickListener);
            AlertDialog alertDialogCreate = builder.create();
            if (alertDialogCreate != null) {
                if (interfaceC20861416dV != null) {
                    alertDialogCreate.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.16dT
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            interfaceC20861416dV.onCancel();
                        }
                    });
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(alertDialogCreate, new ADListenerS722S0100000_42(interfaceC20861416dV, 9));
                    alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16dU
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            interfaceC20861416dV.onShow();
                        }
                    });
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialogCreate);
                return;
            }
            return;
        }
        if (i == 1) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ACListenerS245S0200000_10 aCListenerS245S0200000_10 = new ACListenerS245S0200000_10(runnable, atomicBoolean, 0);
            if (IMRecoverMsgDeleteExp.LIZ() && conversation != null && !conversation.isStranger() && !conversation.isThreadChat() && message != null && message.getCreatedAt() > System.currentTimeMillis() - (IMRecoverMsgDeleteSetting.LIZ().LIZLLL() * 1000)) {
                string = IMRecoverMsgDeleteSetting.LIZ().LIZ();
                if (string == null) {
                    string = "";
                }
            } else {
                string = context.getResources().getString(R.string.__res_0x7f113d6a);
            }
            ImBottomSheetDeleteDialog imBottomSheetDeleteDialog = new ImBottomSheetDeleteDialog(context);
            imBottomSheetDeleteDialog.setTitleText(string);
            imBottomSheetDeleteDialog.setConfirmText(context.getResources().getString(R.string.__res_0x7f113d63));
            imBottomSheetDeleteDialog.setClickListener(aCListenerS245S0200000_10);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(imBottomSheetDeleteDialog, new ADListenerS431S0200000_24(atomicBoolean, map, 4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog);
            return;
        }
        runnable.run();
    }
}
