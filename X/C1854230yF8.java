package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusConfigSettings;

/* renamed from: X.0yF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854230yF8 {
    public boolean LIZ;
    public boolean LIZIZ;
    public C1854350yFK LIZJ = UserActiveStatusConfigSettings.LIZ();

    public final C1854230yF8 LIZ() {
        C1854230yF8 c1854230yF8 = new C1854230yF8();
        c1854230yF8.LIZ = this.LIZ;
        c1854230yF8.LIZIZ = this.LIZIZ;
        c1854230yF8.LIZJ = C1854350yFK.LIZ(this.LIZJ);
        return c1854230yF8;
    }

    public final boolean LIZIZ() {
        if (PlatformAbility.LIZIZ.getAccount().LJI() || !this.LIZ || !C568800MCl.LJ()) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            return false;
        }
        if ((!this.LIZ && !this.LIZIZ) || !C568800MCl.LJ()) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveStatusGlobalConfig{enabledByPrivacy=");
        sb.append(this.LIZ);
        sb.append(", enableEnterpriseStatus=");
        sb.append(this.LIZIZ);
        sb.append(", reportEnabled=");
        sb.append(LIZJ());
        sb.append(", fetchEnabled=");
        sb.append(LIZIZ());
        sb.append(", parameters=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
