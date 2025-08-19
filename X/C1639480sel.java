package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.0sel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639480sel implements InterfaceC1642820sk9, InterfaceC1642830skA {
    public long a = 0;
    public long b = 0;
    public long c = 0;
    public long d = 0;
    public List<String> e = new ArrayList();
    public long f = 0;
    public String g = "";
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public final String k = "";
    public final long l = this.c;

    /* renamed from: m, reason: collision with root package name */
    public long f3527m = 1;

    @Override // X.InterfaceC1642830skA
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1642820sk9
    public final String LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1642820sk9
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1642820sk9
    public final String LJ() {
        return null;
    }

    @Override // X.InterfaceC1642830skA
    public final String LJFF() {
        return null;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final String getDescription() {
        return null;
    }

    @Override // X.InterfaceC1642830skA
    public final IBaseUser getFromUser() {
        return null;
    }

    @Override // X.InterfaceC1642830skA
    public final String getInteractGiftInfo() {
        return null;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final long getMsgId() {
        return 0L;
    }

    @Override // X.InterfaceC1642830skA
    public final int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final IBaseUser getToUser() {
        return null;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final String getTraceId() {
        return null;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final boolean isLocal() {
        return false;
    }

    @Override // X.InterfaceC1642820sk9
    public final long LIZLLL() {
        return this.h;
    }

    @Override // X.InterfaceC1642820sk9
    public final long getAssetId() {
        return this.l;
    }

    @Override // X.InterfaceC1642830skA
    public final long getEffectId() {
        return this.c;
    }

    @Override // X.InterfaceC1642820sk9
    public final String getFromUserId() {
        return this.k;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final long getGiftId() {
        return this.b;
    }

    @Override // X.InterfaceC1642820sk9
    public final long getGroupCount() {
        return this.i;
    }

    @Override // X.InterfaceC1642820sk9
    public final long getGroupId() {
        return this.j;
    }

    @Override // X.InterfaceC1642820sk9, X.InterfaceC1642830skA
    public final String getLogId() {
        return this.g;
    }

    @Override // X.InterfaceC1642830skA
    public final long getRepeatCount() {
        return this.f3527m;
    }

    public C1639480sel() {
        new LinkedHashMap();
    }

    @Override // X.InterfaceC1642820sk9
    public final String getGiftInfo() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("giftEnd: ");
        sb.append(false);
        sb.append(" ; comboCount: ");
        sb.append(this.h);
        sb.append(" ; groupId: ");
        sb.append(this.j);
        sb.append(" ; groupCount: ");
        sb.append(this.i);
        return StringBuilderCache.release(sb);
    }

    public final String LJI() {
        C1639510seo c1639510seoRa1;
        InterfaceC1162304Zu interfaceC1162304Zu;
        long jLongValue = 0;
        if (this.a == 0) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            C07VH c07vh = null;
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, C1639500sen.class);
            }
            C1639500sen c1639500sen = (C1639500sen) c07vh;
            if (c1639500sen != null && (c1639510seoRa1 = c1639500sen.ra1()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1639510seoRa1.d.LIZ(c1639510seoRa1, C1639510seo.e[2])) != null) {
                jLongValue = ((Number) interfaceC1162304Zu.getValue()).longValue() + 1;
                interfaceC1162304Zu.setValue(Long.valueOf(jLongValue));
            }
            this.a = jLongValue;
        }
        return String.valueOf(this.a);
    }
}
