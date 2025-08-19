package X;

import Y.ARunnableS388S0100000_52;
import android.text.TextUtils;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_DISABLE_GUEST_FACE_GIFT;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.facebook.common.internal.ImmutableMap;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONObject;

/* renamed from: X.1I4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381631I4w extends C1580330r7M {
    public final /* synthetic */ C2381611I4u LIZ;

    public C2381631I4w(C2381611I4u c2381611I4u) {
        this.LIZ = c2381611I4u;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void onFailed(Throwable th) {
        C2381611I4u c2381611I4u = this.LIZ;
        C2381651I4y c2381651I4y = c2381611I4u.r;
        if (c2381651I4y != null) {
            c2381611I4u.b.monitorEffectPlayEvent(c2381651I4y, "resource_check_state", 4, "downloadAssets onFailed", (JSONObject) null);
        }
        C2381611I4u c2381611I4u2 = this.LIZ;
        c2381611I4u2.n = false;
        c2381611I4u2.M = -1L;
        c2381611I4u2.L = false;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZ(long j) {
        C2381611I4u c2381611I4u = this.LIZ;
        C2381651I4y c2381651I4y = c2381611I4u.r;
        if (c2381651I4y != null) {
            c2381611I4u.b.monitorEffectPlayEvent(c2381651I4y, "resource_check_state", 4, "downloadAssets onCancel", C2381611I4u.LJIJ(ImmutableMap.of("resourceId", Long.valueOf(j))));
        }
        C2381611I4u c2381611I4u2 = this.LIZ;
        c2381611I4u2.n = false;
        c2381611I4u2.M = -1L;
        c2381611I4u2.L = false;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZLLL(long j, String str) {
        super.LIZLLL(j, str);
        C2381611I4u c2381611I4u = this.LIZ;
        if (c2381611I4u.f5017t == null) {
            return;
        }
        if (TextUtils.isEmpty(c2381611I4u.r.d)) {
            this.LIZ.r.d = ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsPath("effects", this.LIZ.r.b);
        }
        if (!str.equals(this.LIZ.r.d)) {
            C2381611I4u c2381611I4u2 = this.LIZ;
            IGiftServiceExternal iGiftServiceExternal = c2381611I4u2.b;
            C2381651I4y c2381651I4y = c2381611I4u2.r;
            iGiftServiceExternal.monitorEffectPlayEvent(c2381651I4y, "resource_check_state", 3, "downloadAssets returns path not match local path", C2381611I4u.LJIJ(ImmutableMap.of(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str, "messageLocalPath", c2381651I4y.d, "resourceId", Long.valueOf(j))));
            return;
        }
        this.LIZ.LJJ(Long.valueOf(j), "gift_adornment_face_gift", str);
        C2381651I4y c2381651I4y2 = this.LIZ.r;
        C1I51 c1i51 = c2381651I4y2.T;
        if (c1i51 != null && c1i51.LJFF() > 0 && c2381651I4y2.T.LIZLLL() > 0 && !TextUtils.isEmpty(this.LIZ.I)) {
            this.LIZ.LJFF();
            return;
        }
        long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
        long j2 = 1000;
        if (!LIVE_DISABLE_GUEST_FACE_GIFT.INSTANCE.getValue().booleanValue()) {
            long j3 = this.LIZ.r.P0;
            if (j3 > jCurrentTimeMillis) {
                j2 = 1000 + (j3 - jCurrentTimeMillis);
            }
        }
        this.LIZ.p.postDelayed(new ARunnableS388S0100000_52(this, 7), j2);
    }
}
