package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.AbsOpenResultCallback;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0WnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837960WnH extends AbsOpenResultCallback {
    public final String LIZ;

    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
    public final void onSuccess() throws JSONException {
        super.onSuccess();
        SideBarMonitorHelper.LJ(0, this.LIZ, LiveAudienceAvatarConfig.DEFAULT, "");
    }

    public C837960WnH(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
    }

    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
    public final void onFail(String str, String str2) throws JSONException {
        super.onFail(str, str2);
        String str3 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(str);
        sb.append(", error:");
        sb.append(str2);
        sb.append('}');
        SideBarMonitorHelper.LJ(1, str3, LiveAudienceAvatarConfig.DEFAULT, StringBuilderCache.release(sb));
    }
}
