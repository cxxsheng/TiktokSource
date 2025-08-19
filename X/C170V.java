package X;

import Y.ACListenerS35S1100000_25;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.170V, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170V {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final ExtraResponse latestBanRecord) {
        String strLJJIIJ;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(latestBanRecord, "latestBanRecord");
        final Activity currentActivity = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getCurrentActivity();
        SimpleDateFormat simpleDateFormat = C210018170j.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleBan: ");
        sb.append(latestBanRecord.logId);
        sb.append(' ');
        sb.append(C0PH7.LIZ((FlexModel) latestBanRecord.LIZJ));
        C21223317um.LIZLLL("ttlive_anchor_link", StringBuilderCache.release(sb));
        if (currentActivity != null) {
            if (((ILatestBanRecord) latestBanRecord.LIZJ).isBannedForever()) {
                strLJJIIJ = "";
            } else {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119be0, C210018170j.LIZ.format(new Date(1000 * (((ILatestBanRecord) latestBanRecord.LIZJ).getBanTime() + ((ILatestBanRecord) latestBanRecord.LIZJ).getBanDuration()))));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            }
            Intrinsics.areEqual("pk", "pk");
            final BannedTipsDialog bannedTipsDialog = new BannedTipsDialog(currentActivity);
            TextView mTitleText = bannedTipsDialog.getMTitleText();
            String string3 = null;
            if (mTitleText != null) {
                Resources resources = currentActivity.getResources();
                if (resources != null) {
                    string2 = resources.getString(R.string.__res_0x7f11aa95);
                } else {
                    string2 = null;
                }
                mTitleText.setText(string2);
            }
            TextView mContentText = bannedTipsDialog.getMContentText();
            if (mContentText != null) {
                mContentText.setText(strLJJIIJ);
            }
            TextView mContentText2 = bannedTipsDialog.getMContentText();
            if (mContentText2 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(mContentText2, !StringsKt__StringsKt.isBlank(strLJJIIJ));
            }
            TextView mTipsText = bannedTipsDialog.getMTipsText();
            if (mTipsText != null) {
                String banDetailText = ((ILatestBanRecord) latestBanRecord.LIZJ).getBanDetailText();
                if (banDetailText != null && banDetailText.length() != 0) {
                    string = ((ILatestBanRecord) latestBanRecord.LIZJ).getBanDetailText();
                } else {
                    Resources resources2 = currentActivity.getResources();
                    if (resources2 != null) {
                        string = resources2.getString(R.string.__res_0x7f1190ee);
                    } else {
                        string = null;
                    }
                }
                mTipsText.setText(string);
            }
            View mTipsContainer = bannedTipsDialog.getMTipsContainer();
            if (mTipsContainer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mTipsContainer, new View.OnClickListener() { // from class: X.0fuy
                    public final /* synthetic */ String b = "pk";

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ExtraResponse extraResponse = latestBanRecord;
                        String str = this.b;
                        Context context = currentActivity;
                        BannedTipsDialog bannedTipsDialog2 = bannedTipsDialog;
                        String banDetailSchema = ((ILatestBanRecord) extraResponse.LIZJ).getBanDetailSchema();
                        if (banDetailSchema != null) {
                            ((InterfaceC1636440sZr) C658270Pl8.LIZ(InterfaceC1636440sZr.class)).LLIIII(context, banDetailSchema);
                            bannedTipsDialog2.dismiss();
                        }
                        HashMap map = new HashMap();
                        map.put("ban_type", str);
                        map.put("click_position", "ban_detail");
                        C1148580fsz c1148580fsz = new C1148580fsz();
                        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                        if (objLJFF != null) {
                            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("audience_ban_feature_disable_popup_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                });
            }
            Button mRightButton = bannedTipsDialog.getMRightButton();
            if (mRightButton != null) {
                Resources resources3 = currentActivity.getResources();
                if (resources3 != null) {
                    string3 = resources3.getString(R.string.__res_0x7f119c09);
                }
                mRightButton.setText(string3);
            }
            Button mRightButton2 = bannedTipsDialog.getMRightButton();
            if (mRightButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRightButton2, new ACListenerS35S1100000_25(bannedTipsDialog, 1));
            }
            Button mLeftButton = bannedTipsDialog.getMLeftButton();
            if (mLeftButton != null) {
                mLeftButton.setVisibility(8);
            }
            TextView mRoomCenterPadding = bannedTipsDialog.getMRoomCenterPadding();
            if (mRoomCenterPadding != null) {
                mRoomCenterPadding.setVisibility(8);
            }
            String popupWindowUrl = ((ILatestBanRecord) latestBanRecord.LIZJ).getPopupWindowUrl();
            if (popupWindowUrl != null && popupWindowUrl.length() != 0) {
                ((InterfaceC1636440sZr) C658270Pl8.LIZ(InterfaceC1636440sZr.class)).LLIIII(currentActivity, popupWindowUrl);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bannedTipsDialog);
            }
            HashMap map = new HashMap();
            map.put("ban_type", "pk");
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("audience_ban_feature_disable_popup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}
