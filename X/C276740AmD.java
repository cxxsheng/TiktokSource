package X;

import android.content.res.Resources;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0AmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276740AmD implements C07VH, InterfaceC21073017Rt {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21073017Rt
    public final boolean hv0() {
        return LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ();
    }

    @Override // X.InterfaceC21073017Rt
    public final void fo0(Resources resources, int[] iArr) {
        try {
            JatoOptDrawableCache.preloadDrawableCache(resources, iArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.uti1.rev20", "predra1ca", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
