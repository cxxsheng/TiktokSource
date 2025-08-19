package X;

import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.banner.BannerGiftHelperKt;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS60S1300000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0srk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647530srk extends AbstractC1642130sj2 {
    public boolean e;

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJII(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i3, String str2, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1647530srk(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJ(AbsPanel<?> absPanel, IProp iProp, String str, boolean z) {
        int i;
        long id;
        Comparable anchorId;
        long id2;
        IBannerInRoom banner;
        IRoom iRoom = (IRoom) this.c.get("data_room", (String) null);
        HashMap map = new HashMap();
        if (iProp.getCount() <= 0) {
            map.put("has_popularity_card", Boolean.FALSE);
            IBannerInRoom banner2 = iProp.getBanner();
            if (banner2 != null) {
                banner2.setHeight(306);
            }
        } else {
            map.put("has_popularity_card", Boolean.TRUE);
            IBannerInRoom banner3 = iProp.getBanner();
            if (banner3 != null) {
                if (z) {
                    i = 444;
                } else {
                    i = 373;
                }
                banner3.setHeight(i);
            }
        }
        IBannerInRoom banner4 = iProp.getBanner();
        if (banner4 != null) {
            banner4.setWidth(280);
        }
        IBannerInRoom banner5 = iProp.getBanner();
        if (banner5 != null) {
            banner5.setActionType(2);
        }
        map.put("count", 1);
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        map.put("room_id", Long.valueOf(id));
        map.put("prop_def_id", Long.valueOf(absPanel.LIZJ()));
        if (iRoom == null || (anchorId = iRoom.getAnchorId()) == null) {
            anchorId = 0;
        }
        map.put("to_uid", anchorId);
        map.put("is_aweme_free_gift", 0);
        String strLIZ = absPanel.LIZ();
        String str2 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("describe", strLIZ);
        map.put("next_expire", Long.valueOf(iProp.getNextExpire()));
        if (str == null) {
            str = "";
        }
        map.put("city_code", str);
        map.put("has_options", Boolean.valueOf(z));
        if (getContext() != null && (banner = iProp.getBanner()) != null) {
            BannerGiftHelperKt.LIZ(getContext(), banner, map);
        }
        int count = iProp.getCount();
        String description = iProp.getDescription();
        if (iRoom != null) {
            id2 = iRoom.getId();
        } else {
            id2 = 0;
        }
        HashMap map2 = new HashMap();
        map2.put("cards_left", String.valueOf(count));
        if (description != null) {
            str2 = description;
        }
        map2.put("cards_time", str2);
        map2.put("room_id", String.valueOf(id2));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("popular_card_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            C1644670sn8.LJFF(new C1644680sn9(0L, 7));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJIIIZ(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop) {
        T t2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        if (!(absPanel instanceof C1648220ssr) || (t2 = absPanel.LJII) == 0) {
            return false;
        }
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
        IProp iProp = (IProp) t2;
        if (iProp.getPropType() != 4 || iProp.getBanner() == null) {
            return false;
        }
        C962290b2W currentLocation = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getCurrentLocation();
        if (currentLocation != null) {
            str3 = currentLocation.LIZ;
        } else {
            str3 = null;
        }
        if (TextUtils.isEmpty(str3)) {
            LJJ(absPanel, iProp, str3, false);
        } else if (!this.e) {
            this.e = true;
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            c1643180skj.LIZIZ("city_code", str4);
            c1643180skj.LIZ(C21045617Hf.a);
            ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/anchor/popular/status/", TypesJVMKt.getJavaType(Reflection.typeOf(C0AL1.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS60S1300000_32(this, (C1647530srk) absPanel, (AbsPanel<?>) iProp, (IProp) str3, (String) 1), 177), new AConsumerS119S0100000_32((Function1) new ALambdaS60S1300000_32(this, (C1647530srk) absPanel, (AbsPanel<?>) iProp, (IProp) str3, (String) 2), 177));
        }
        return true;
    }
}
