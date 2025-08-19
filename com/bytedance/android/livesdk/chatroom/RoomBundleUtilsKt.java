package com.bytedance.android.livesdk.chatroom;

import X.BinderC280170Ark;
import X.C445490HSe;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RoomBundleUtilsKt {
    public static final Bundle getEnterLiveExtra(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return LiveBundleOptUtils.getBundleBinderData(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
    }

    public static final SparseArray<Bundle> getMoreBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return LiveBundleOptUtils.getSparseArrayBinderData(bundle, "live.intent.extra.MORE_BUNDLE");
    }

    public static final String getPullShareStreamUrl(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return LiveBundleOptUtils.getStringBinderData(bundle, "live.intent.extra.PULL_SHARE_URL");
    }

    public static final String getPullStreamData(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return LiveBundleOptUtils.getStringBinderData(bundle, "live.intent.extra.PULL_STREAM_DATA");
    }

    public static final StreamUrl getPullOriginStreamUrl(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Serializable serializableBinderData = LiveBundleOptUtils.getSerializableBinderData(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL");
        if (serializableBinderData instanceof StreamUrl) {
            return (StreamUrl) serializableBinderData;
        }
        return null;
    }

    public static final void putPullOriginStreamUrl(Bundle bundle, StreamUrl data) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        LiveBundleOptUtils.putSerializableBinderData(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", data);
    }

    public static final void putPullStreamData(Bundle bundle, String data) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        LiveBundleOptUtils.putStringBinderData(bundle, "live.intent.extra.PULL_STREAM_DATA", data);
    }

    public static final void putEnterLiveExtra(Bundle bundle, Bundle bundle2) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(bundle2, "bundle");
        Boolean bool = LiveBundleOptUtils.LIZ;
        if (LiveBundleOptUtils.enableBundleOpt()) {
            C445490HSe.LIZIZ(bundle, "live.intent.extra.ENTER_LIVE_EXTRA", new BinderC280170Ark(bundle2));
        } else {
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        }
    }
}
