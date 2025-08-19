package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06n5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1753606n5 implements InterfaceC1407110mby, C07VH {
    public final InterfaceC1753706n6 a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1407110mby
    public final C072N LIZ() {
        return new C072N();
    }

    @Override // X.InterfaceC1407110mby
    public final boolean LIZIZ() {
        Boolean value = ReplayConfigSettingKeys.REPLAY_ENABLE_VIDEO_DOWNLOAD_ENTRANCE.getValue();
        if (value.booleanValue()) {
            HashMap map = new HashMap();
            map.put("is_vs", ProfileManager.VERSION);
            C1758806nv.LIZJ("vs_my_download_item_show", map);
        }
        Intrinsics.checkNotNull(value);
        return value.booleanValue();
    }

    @Override // X.InterfaceC1407110mby
    public final long getReplayCacheSize() {
        long cacheSize;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getReplayCacheSize db start ");
        sb.append(System.currentTimeMillis());
        ALogger.e("ReplayExternalCacheService", StringBuilderCache.release(sb));
        InterfaceC1753406n3 interfaceC1753406n3LIZIZ = this.a.LIZIZ();
        if (interfaceC1753406n3LIZIZ != null) {
            cacheSize = interfaceC1753406n3LIZIZ.getCacheSize();
        } else {
            cacheSize = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getReplayCacheSize db end ");
        sb2.append(System.currentTimeMillis());
        ALogger.e("ReplayExternalCacheService", StringBuilderCache.release(sb2));
        return cacheSize;
    }

    public C1753606n5(InterfaceC1753706n6 replayExternalCommonService) {
        Intrinsics.checkNotNullParameter(replayExternalCommonService, "replayExternalCommonService");
        this.a = replayExternalCommonService;
    }
}
