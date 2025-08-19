package X;

import Y.ACListenerS0S1300000_2;
import Y.ACListenerS19S2100000_2;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1472505iq {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String LIZ(int i, C12M5 c12m5) {
        String strLJJIIJ = C1621630sBy.LJJIIJ(i, LIZ.format(new Date(1000 * (((ILatestBanRecord) c12m5.LIZJ).getBanTime() + ((ILatestBanRecord) c12m5.LIZJ).getBanDuration()))));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return strLJJIIJ;
    }

    public static void LIZJ(Context context, IBanUser banUser, boolean z) {
        String string;
        String audienceExplain;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(banUser, "banUser");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAudienceLinkBanDialog ");
        sb.append(banUser);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        BannedTipsDialog bannedTipsDialog = new BannedTipsDialog(context);
        TextView mTitleText = bannedTipsDialog.getMTitleText();
        String string3 = null;
        if (mTitleText != null) {
            Resources resources = context.getResources();
            if (resources != null) {
                string2 = resources.getString(R.string.__res_0x7f119bed);
            } else {
                string2 = null;
            }
            mTitleText.setText(string2);
        }
        TextView mContentText = bannedTipsDialog.getMContentText();
        if (mContentText != null) {
            if (z) {
                audienceExplain = banUser.getAnchorExplain();
            } else {
                audienceExplain = banUser.getAudienceExplain();
            }
            mContentText.setText(audienceExplain);
        }
        if (z && !TextUtils.isEmpty(banUser.getUrl())) {
            TextView mTipsText = bannedTipsDialog.getMTipsText();
            if (mTipsText != null) {
                mTipsText.setVisibility(0);
            }
            View mTipsIcon = bannedTipsDialog.getMTipsIcon();
            if (mTipsIcon != null) {
                mTipsIcon.setVisibility(0);
            }
            TextView mTipsText2 = bannedTipsDialog.getMTipsText();
            if (mTipsText2 != null) {
                Resources resources2 = context.getResources();
                if (resources2 != null) {
                    string = resources2.getString(R.string.__res_0x7f1190ee);
                } else {
                    string = null;
                }
                mTipsText2.setText(string);
            }
            View mTipsContainer = bannedTipsDialog.getMTipsContainer();
            if (mTipsContainer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mTipsContainer, new ACListenerS4S0300000_2(banUser, context, bannedTipsDialog, 15));
            }
        } else {
            TextView mTipsText3 = bannedTipsDialog.getMTipsText();
            if (mTipsText3 != null) {
                mTipsText3.setVisibility(8);
            }
            View mTipsIcon2 = bannedTipsDialog.getMTipsIcon();
            if (mTipsIcon2 != null) {
                mTipsIcon2.setVisibility(8);
            }
        }
        Button mRightButton = bannedTipsDialog.getMRightButton();
        if (mRightButton != null) {
            Resources resources3 = context.getResources();
            if (resources3 != null) {
                string3 = resources3.getString(R.string.__res_0x7f119d62);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRightButton2, new ACListenerS40S0100000_2(bannedTipsDialog, 412));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bannedTipsDialog);
    }

    public static void LIZIZ(Context context, C12M5 latestBanRecord, int i, String banType) {
        String strLIZ;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(latestBanRecord, "latestBanRecord");
        Intrinsics.checkNotNullParameter(banType, "banType");
        if (context == null) {
            return;
        }
        if (((ILatestBanRecord) latestBanRecord.LIZJ).isBannedForever()) {
            strLIZ = "";
        } else {
            strLIZ = LIZ(i, latestBanRecord);
        }
        BannedTipsDialog bannedTipsDialog = new BannedTipsDialog(context);
        TextView mTitleText = bannedTipsDialog.getMTitleText();
        String string3 = null;
        if (mTitleText != null) {
            Resources resources = context.getResources();
            if (resources != null) {
                string2 = resources.getString(R.string.__res_0x7f119a8b);
            } else {
                string2 = null;
            }
            mTitleText.setText(string2);
        }
        TextView mContentText = bannedTipsDialog.getMContentText();
        if (mContentText != null) {
            mContentText.setText(strLIZ);
        }
        TextView mContentText2 = bannedTipsDialog.getMContentText();
        if (mContentText2 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(mContentText2, !StringsKt__StringsKt.isBlank(strLIZ));
        }
        String banDetailText = ((ILatestBanRecord) latestBanRecord.LIZJ).getBanDetailText();
        TextView mTipsText = bannedTipsDialog.getMTipsText();
        if (mTipsText != null) {
            if (TextUtils.isEmpty(banDetailText)) {
                Resources resources2 = context.getResources();
                if (resources2 != null) {
                    banDetailText = resources2.getString(R.string.__res_0x7f1190ee);
                } else {
                    banDetailText = null;
                }
            }
            mTipsText.setText(banDetailText);
        }
        View mTipsContainer = bannedTipsDialog.getMTipsContainer();
        if (mTipsContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mTipsContainer, new ACListenerS0S1300000_2(latestBanRecord, banType, context, bannedTipsDialog, 0));
        }
        Button mRightButton = bannedTipsDialog.getMRightButton();
        if (mRightButton != null) {
            Resources resources3 = context.getResources();
            if (resources3 != null) {
                string = resources3.getString(R.string.__res_0x7f119c09);
            } else {
                string = null;
            }
            mRightButton.setText(string);
        }
        Button mRightButton2 = bannedTipsDialog.getMRightButton();
        if (mRightButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRightButton2, new ACListenerS29S1100000_2(bannedTipsDialog, banType, 5));
        }
        String appealUrl = ((ILatestBanRecord) latestBanRecord.LIZJ).getAppealUrl();
        if (appealUrl != null) {
            String queryParameter = Uri.parse(appealUrl).getQueryParameter("url");
            if (queryParameter != null) {
                String string4 = Uri.parse(queryParameter).buildUpon().appendQueryParameter("enter_from", "link_popup").build().toString();
                Uri uri = Uri.parse(appealUrl);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str : queryParameterNames) {
                    if (!Intrinsics.areEqual(str, "url")) {
                        builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                    }
                }
                builderClearQuery.appendQueryParameter("url", string4);
                Uri uriBuild = builderClearQuery.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                appealUrl = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(appealUrl, "toString(...)");
            }
        } else {
            appealUrl = null;
        }
        if (TextUtils.isEmpty(appealUrl)) {
            Button mLeftButton = bannedTipsDialog.getMLeftButton();
            if (mLeftButton != null) {
                mLeftButton.setVisibility(8);
            }
            TextView mRoomCenterPadding = bannedTipsDialog.getMRoomCenterPadding();
            if (mRoomCenterPadding != null) {
                mRoomCenterPadding.setVisibility(8);
            }
        } else {
            Button mLeftButton2 = bannedTipsDialog.getMLeftButton();
            if (mLeftButton2 != null) {
                Resources resources4 = context.getResources();
                if (resources4 != null) {
                    string3 = resources4.getString(R.string.__res_0x7f119c08);
                }
                mLeftButton2.setText(string3);
            }
            Button mLeftButton3 = bannedTipsDialog.getMLeftButton();
            if (mLeftButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mLeftButton3, new ACListenerS19S2100000_2(bannedTipsDialog, appealUrl, banType, 0));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bannedTipsDialog);
        HashMap map = new HashMap();
        map.put("ban_type", banType);
        MiddlewareLiveLogger.inst().sendLog("audience_ban_feature_disable_popup_show", map, new Object[0]);
    }
}
