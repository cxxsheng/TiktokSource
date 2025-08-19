package X;

import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.normal.utils.GiftImageFormat;
import com.bytedance.android.livesdk.gift.platform.core.keva_store.RevDataStoreKevaUtil;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641850sia implements C07VH, C17W3 {
    public final InterfaceC1642330sjM a;
    public final Map<Long, List<IGiftPage>> b;
    public long c;
    public long d;

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
        C1646440spz.LJIIIIZZ().LIZIZ();
    }

    @Override // X.C17W3
    public final void LIZ() {
        if (C1646440spz.LJIIIIZZ().LJ() && GiftUtilsKt.LJIJJLI()) {
            GiftManagerKt.LIZ.getClass();
            GiftManagerKt.LJJIIJ();
        }
        C1646440spz.LJIIIIZZ().getClass();
    }

    @Override // X.C07VH
    public final void onStart() {
        boolean zBooleanValue = ((Boolean) GiftImageFormat.LIZ.getValue()).booleanValue();
        String giftImageFormat = C21201217rD.LJ().getGiftImageFormat();
        String giftImageTpl = C21201217rD.LJ().getGiftImageTpl();
        C1642750sk2.LIZJ = zBooleanValue;
        if (giftImageFormat != null) {
            C1642750sk2.LJ = giftImageFormat;
        }
        if (giftImageTpl != null) {
            C1642750sk2.LJFF = giftImageTpl;
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        Keva keva;
        Keva keva2;
        if (C1641430shu.LIZ().getEnable()) {
            long j = this.c;
            if (j > 0 && (keva2 = (Keva) RevDataStoreKevaUtil.LIZ.getValue()) != null) {
                keva2.storeLong("last_consume_time", j);
            }
            long j2 = this.d;
            if (j2 > 0 && (keva = (Keva) RevDataStoreKevaUtil.LIZ.getValue()) != null) {
                keva.storeLong("last_consume_fail_time", j2);
            }
        }
    }

    public C1641850sia(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = new HashMap();
        new HashMap();
        new HashMap();
        this.c = -1L;
        this.d = -1L;
        new HashMap();
    }

    public final List<IGiftPage> LIZIZ(Long l) {
        if (l == null) {
            return new ArrayList();
        }
        List list = (List) ((HashMap) this.b).get(l);
        if (list != null && (!list.isEmpty())) {
            return new ArrayList(list);
        }
        return new ArrayList();
    }
}
