package X;

import Y.ARunnableS388S0100000_52;
import android.text.TextUtils;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_DISABLE_GUEST_FACE_GIFT;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.model.GiftStickerSettingConfig;
import com.facebook.common.internal.ImmutableMap;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONObject;

/* renamed from: X.1I4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381641I4x extends C1580330r7M {
    public final /* synthetic */ C2381611I4u LIZ;

    public C2381641I4x(C2381611I4u c2381611I4u) {
        this.LIZ = c2381611I4u;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZJ(boolean z) {
        C2381651I4y c2381651I4y = this.LIZ.q;
        if (c2381651I4y != null) {
            c2381651I4y.W = !z;
        }
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void onFailed(Throwable th) {
        C2381611I4u c2381611I4u = this.LIZ;
        C2381651I4y c2381651I4y = c2381611I4u.q;
        if (c2381651I4y != null) {
            c2381611I4u.b.monitorEffectPlayEvent(c2381651I4y, "resource_check_state", 4, "downloadAssets onFailed", (JSONObject) null);
        }
        this.LIZ.f5016m = false;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZ(long j) {
        C2381611I4u c2381611I4u = this.LIZ;
        C2381651I4y c2381651I4y = c2381611I4u.q;
        if (c2381651I4y != null) {
            c2381611I4u.b.monitorEffectPlayEvent(c2381651I4y, "resource_check_state", 4, "downloadAssets onCancel", C2381611I4u.LJIJ(ImmutableMap.of("resourceId", Long.valueOf(j))));
        }
        this.LIZ.f5016m = false;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZLLL(long j, String str) {
        long j2;
        super.LIZLLL(j, str);
        C2381611I4u c2381611I4u = this.LIZ;
        if (c2381611I4u.q == null) {
            GiftStickerSettingConfig giftStickerSettingConfig = c2381611I4u.g;
            if (giftStickerSettingConfig != null && giftStickerSettingConfig.getPathExceptionReset()) {
                this.LIZ.f5016m = true;
                return;
            }
            return;
        }
        long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
        C2381651I4y c2381651I4y = this.LIZ.q;
        c2381651I4y.f5019Y = jCurrentTimeMillis;
        if (TextUtils.isEmpty(c2381651I4y.d)) {
            GiftStickerSettingConfig giftStickerSettingConfig2 = this.LIZ.g;
            if (giftStickerSettingConfig2 != null && giftStickerSettingConfig2.getAssetPathCheck()) {
                this.LIZ.q.d = str;
            } else {
                this.LIZ.q.d = ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsPath("effects", this.LIZ.q.b);
            }
        }
        if (!str.equals(this.LIZ.q.d)) {
            C2381611I4u c2381611I4u2 = this.LIZ;
            IGiftServiceExternal iGiftServiceExternal = c2381611I4u2.b;
            C2381651I4y c2381651I4y2 = c2381611I4u2.q;
            iGiftServiceExternal.monitorEffectPlayEvent(c2381651I4y2, "resource_check_state", 3, "downloadAssets returns path not match local path", C2381611I4u.LJIJ(ImmutableMap.of(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str, "messageLocalPath", c2381651I4y2.d, "resourceId", Long.valueOf(j))));
            GiftStickerSettingConfig giftStickerSettingConfig3 = this.LIZ.g;
            if (giftStickerSettingConfig3 != null && giftStickerSettingConfig3.getPathExceptionReset()) {
                this.LIZ.f5016m = true;
                return;
            }
            return;
        }
        this.LIZ.LJJ(Long.valueOf(j), "gift_normal_face_gift", str);
        C2381651I4y c2381651I4y3 = this.LIZ.q;
        C1I51 c1i51 = c2381651I4y3.T;
        if (c1i51 != null && c1i51.LJFF() > 0 && c2381651I4y3.T.LIZLLL() > 0 && !TextUtils.isEmpty(this.LIZ.I)) {
            C2381611I4u c2381611I4u3 = this.LIZ;
            if (c2381611I4u3.e) {
                c2381611I4u3.LJFF();
                GiftStickerSettingConfig giftStickerSettingConfig4 = this.LIZ.g;
                if (giftStickerSettingConfig4 != null && giftStickerSettingConfig4.getPathExceptionReset()) {
                    this.LIZ.f5016m = true;
                    return;
                }
                return;
            }
        }
        int i = this.LIZ.c;
        if (i > 0) {
            j2 = i;
        } else {
            j2 = 1000;
        }
        if (!LIVE_DISABLE_GUEST_FACE_GIFT.INSTANCE.getValue().booleanValue()) {
            long j3 = this.LIZ.q.P0;
            if (j3 > jCurrentTimeMillis) {
                j2 += j3 - jCurrentTimeMillis;
            }
        }
        this.LIZ.o.postDelayed(new ARunnableS388S0100000_52(this, 10), j2);
    }
}
