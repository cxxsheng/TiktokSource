package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HZ6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZ6 implements InterfaceC447350HZi {
    public final Context LIZ = C0HAY.LIZ;
    public final Boolean LIZIZ;
    public final IPushCommonConfiguration LIZJ;

    public C0HZ6() {
        C0HZB.LIZIZ().getClass();
        Boolean boolValueOf = Boolean.valueOf(C0HZB.LIZLLL().LJIIJ());
        this.LIZIZ = boolValueOf;
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        if (pushCommonConfiguration != null) {
            this.LIZJ = pushCommonConfiguration.mIPushCommonConfiguration;
        } else {
            this.LIZJ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ProfileIdServiceImpl]mAllowProfileId is ");
        sb.append(boolValueOf);
        sb.append(" mIPushCommonConfiguration is ");
        sb.append(this.LIZJ);
        C0HZA.LIZIZ("ProfileIdServiceImpl", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LIZIZ(C0HZS c0hzs) {
        IPushCommonConfiguration iPushCommonConfiguration;
        if (this.LIZIZ.booleanValue() && (c0hzs instanceof C0HVD) && (iPushCommonConfiguration = this.LIZJ) != null) {
            String profileId = iPushCommonConfiguration.getProfileId();
            if (!TextUtils.isEmpty(profileId)) {
                C0HZB.LIZIZ().getClass();
                String strLJJJLL = C0HZB.LIZJ().LJJJLL();
                if (!TextUtils.isEmpty(strLJJJLL)) {
                    if (TextUtils.equals(strLJJJLL, profileId)) {
                        C0HZA.LIZIZ("ProfileIdServiceImpl", "needn't set profile id because lastProfileId==profileIdFromHost");
                        return strLJJJLL;
                    }
                    C0HZA.LIZIZ("ProfileIdServiceImpl", "remove last profile id because lastProfileId!=profileIdFromHost");
                    LIZ(c0hzs, false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setProfileId for ");
                sb.append(c0hzs);
                C0HZA.LIZIZ("ProfileIdServiceImpl", StringBuilderCache.release(sb));
                if (((C0HVD) c0hzs).setProfileId(this.LIZ, profileId)) {
                    C0HZB.LIZIZ().getClass();
                    C0HZB.LIZJ().LLLILZ(profileId);
                    return profileId;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C0HZS c0hzs, boolean z) {
        if (c0hzs instanceof C0HVD) {
            if (this.LIZIZ.booleanValue() || z) {
                C0HZB.LIZIZ().getClass();
                String strLJJJLL = C0HZB.LIZJ().LJJJLL();
                if (!TextUtils.isEmpty(strLJJJLL)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeProfileId for ");
                    sb.append(c0hzs);
                    C0HZA.LIZIZ("ProfileIdServiceImpl", StringBuilderCache.release(sb));
                    if (((C0HVD) c0hzs).deleteProfileId(this.LIZ, strLJJJLL)) {
                        C0HZB.LIZIZ().getClass();
                        C0HZB.LIZJ().LLLILZ("");
                    }
                }
            }
        }
    }
}
