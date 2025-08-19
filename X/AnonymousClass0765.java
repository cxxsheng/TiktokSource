package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0765, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0765 {
    public long LIZ;

    public AnonymousClass0765(Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullExpressionValue(args.getString("live.intent.extra.VS_FROM_EPISODE_ID", ""), "run(...)");
        Intrinsics.checkNotNullExpressionValue(args.getString("live.intent.extra.VS_FROM_MODULE_NAME", ""), "run(...)");
        Intrinsics.checkNotNullExpressionValue(args.getString("live.intent.extra.VS_EXTENSION_TYPE", ""), "getString(...)");
        args.getLong("live.intent.extra.VS_SHOW_WATCH_RECORD", -1L);
        args.getString("live.intent.extra.VS_HAS_CHASE_RECORD", "");
        args.getInt("live.intent.extra.VS_AUTO_FROM_FIRST_SHOW", -1);
        Bundle bundleBinderData = LiveBundleOptUtils.getBundleBinderData(args, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundleBinderData != null) {
            bundleBinderData.getString("previous_page", "");
        }
        Bundle bundleBinderData2 = LiveBundleOptUtils.getBundleBinderData(args, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundleBinderData2 != null) {
            bundleBinderData2.getString("live.intent.extra.VS_FROM_OTHERS_HOMEPAGE_UID", "");
        }
        Bundle bundleBinderData3 = LiveBundleOptUtils.getBundleBinderData(args, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundleBinderData3 != null) {
            bundleBinderData3.getInt("live.intent.extra.EXTRA_VS_FROM_OTHERS_HOMEPAGE_ACCOUNT_TYPE", 0);
        }
        args.getString("enter_from_ad_type", "");
        if (args.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", null) != null) {
            Intrinsics.checkNotNull(args.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", "default"));
        } else {
            Bundle bundleBinderData4 = LiveBundleOptUtils.getBundleBinderData(args, "live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundleBinderData4 != null) {
                bundleBinderData4.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", "default");
            }
        }
        args.getString("live_reason", "");
        Bundle bundleBinderData5 = LiveBundleOptUtils.getBundleBinderData(args, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundleBinderData5 != null) {
            bundleBinderData5.getString("new_vs_drawer_order", "");
        }
        Bundle bundleBinderData6 = LiveBundleOptUtils.getBundleBinderData(args, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundleBinderData6 != null) {
            bundleBinderData6.getString("drawer_page", "");
        }
        this.LIZ = args.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID", 0L);
    }
}
