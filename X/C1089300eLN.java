package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.sharer.ext.LarkChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089300eLN {
    @JvmStatic
    public static InterfaceC1094210eTI LIZ(String key, Activity activity) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ(key, activity, null, null);
    }

    @JvmStatic
    public static InterfaceC1094210eTI LIZIZ(String key, Activity activity, EnterRelationParams enterRelationParams, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = null;
        if (Intrinsics.areEqual(key, ImChannel.k)) {
            if (enterRelationParams == null) {
                return null;
            }
            return new ImChannel(enterRelationParams);
        }
        if (Intrinsics.areEqual(key, "qq")) {
            return new QQChannel();
        }
        if (Intrinsics.areEqual(key, "qzone")) {
            return new QzoneChannel();
        }
        if (Intrinsics.areEqual(key, "weixin")) {
            return new WechatChannel();
        }
        if (Intrinsics.areEqual(key, "weixin_moments")) {
            return new WechatMomentChannel();
        }
        if (Intrinsics.areEqual(key, "toutiao")) {
            return new ToutiaoChannel();
        }
        if (Intrinsics.areEqual(key, "weibo")) {
            if (activity == null && (activity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
                return null;
            }
            return new WeiboChannel(activity, null, 2, null);
        }
        if (Intrinsics.areEqual(key, "lark")) {
            return new LarkChannel();
        }
        if (Intrinsics.areEqual(key, "share_to_daily") || !Intrinsics.areEqual(key, "share_to_story") || sharePackage == null) {
            return null;
        }
        if (enterRelationParams != null) {
            str = enterRelationParams.F;
        }
        return new ShareToDailyChannel(sharePackage, String.valueOf(str));
    }
}
