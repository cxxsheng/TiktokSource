package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.CreateGroupRuleSettings;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity$Companion$checkGroup$1;
import com.ss.android.ugc.aweme.im.sdk.group.model.SceneType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0xh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833110xh4 {
    public static void LIZ(C1833130xh6 c1833130xh6) {
        int iIntValue;
        if (c1833130xh6 != null) {
            Integer numLJ = c1833130xh6.LJ();
            int iIntValue2 = 0;
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLIZLLL = c1833130xh6.LIZLLL();
            if (numLIZLLL != null) {
                iIntValue2 = numLIZLLL.intValue();
            }
            int i = iIntValue - iIntValue2;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(i, "group_cnt");
            c1849320y7D.LJJIFFI("group_type", "creator_fans");
            c1849320y7D.LJIL(C0FQE.LIZIZ().getFansCount(), "notice_fans_cnt");
            C1866710yZG.LJFF("create_fan_group_response", c1849320y7D.builder());
        }
    }

    public static void LIZJ(Context context, C1833130xh6 c1833130xh6, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) CreateGroupRuleSettings.LIZ.getValue()).booleanValue()) {
            SceneType.NO_FANS_GROUP.getType();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AddCreatorFansGroupActivity$Companion$checkGroup$1(i, c1833130xh6, context, true, str, null), 3, null);
        } else {
            LIZIZ(context, c1833130xh6, true, str);
        }
    }

    public static void LIZIZ(Context context, C1833130xh6 c1833130xh6, boolean z, String str) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        LIZ(c1833130xh6);
        Intent intent = new Intent(context, (Class<?>) AddCreatorFansGroupActivity.class);
        if (c1833130xh6 != null) {
            Integer numLIZLLL = c1833130xh6.LIZLLL();
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = -1;
            }
            intent.putExtra("key_remain_fans_group_count", iIntValue);
            Integer numLIZ = c1833130xh6.LIZ();
            int iIntValue7 = 0;
            if (numLIZ != null) {
                iIntValue2 = numLIZ.intValue();
            } else {
                iIntValue2 = 0;
            }
            intent.putExtra("key_entry_need_review_default", iIntValue2);
            String strLJFF = c1833130xh6.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            intent.putExtra("key_legal_url", strLJFF);
            Integer numLJ = c1833130xh6.LJ();
            if (numLJ != null) {
                iIntValue3 = numLJ.intValue();
            } else {
                iIntValue3 = 0;
            }
            intent.putExtra("key_group_max_limt_count", iIntValue3);
            Integer numLIZJ = c1833130xh6.LIZJ();
            if (numLIZJ != null) {
                iIntValue4 = numLIZJ.intValue();
            } else {
                iIntValue4 = 0;
            }
            intent.putExtra("key_live_auto_sync", iIntValue4);
            Integer numLIZIZ = c1833130xh6.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue5 = numLIZIZ.intValue();
            } else {
                iIntValue5 = 0;
            }
            intent.putExtra("key_item_auto_sync", iIntValue5);
            intent.putExtra("key_can_set_on_profile", z);
            intent.putExtra("key_group_type", "fans");
            Integer numLJ2 = c1833130xh6.LJ();
            if (numLJ2 != null) {
                iIntValue6 = numLJ2.intValue();
            } else {
                iIntValue6 = 0;
            }
            Integer numLIZLLL2 = c1833130xh6.LIZLLL();
            if (numLIZLLL2 != null) {
                iIntValue7 = numLIZLLL2.intValue();
            }
            intent.putExtra("key_group_cnt", iIntValue6 - iIntValue7);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the setting detail ");
            sb.append(c1833130xh6);
            IMLog.i("AddCreatorFansGroup", StringBuilderCache.release(sb));
        }
        intent.putExtra("key_enter_from", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
