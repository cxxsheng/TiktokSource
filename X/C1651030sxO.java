package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651030sxO extends BaseMVIDataStore<C1651030sxO> implements C07VH {
    public final C1645770sou e;
    public final C1647600srr f;
    public final InterfaceC1642330sjM g;
    public final InterfaceC1614080rzn h;
    public final CompositeDisposable i;
    public final C1651330sxs j;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.i.clear();
    }

    public final JsonObject LJIIIIZZ() {
        boolean z;
        Object obj;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        IImageModel avatarThumb;
        List<String> urls;
        String str;
        InterfaceC1162204Zt<? extends C17X2> profile;
        C17X2 value;
        int i;
        InterfaceC1162204Zt<? extends C17X2> profile2;
        C17X2 value2;
        int i2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            IRoom iRoomK6 = this.g.k6();
            InterfaceC1614080rzn interfaceC1614080rzn = this.h;
            if (interfaceC1614080rzn != null) {
                linkedHashMap.put("fans_club_status", Integer.valueOf(interfaceC1614080rzn.Cp()));
            }
            InterfaceC1614080rzn interfaceC1614080rzn2 = this.h;
            if (interfaceC1614080rzn2 != null && (profile2 = interfaceC1614080rzn2.getProfile()) != null && (value2 = profile2.getValue()) != null) {
                C17X1 c17x1 = value2.LIZ;
                if (c17x1 != null) {
                    i2 = c17x1.LIZIZ;
                } else {
                    i2 = 0;
                }
                linkedHashMap.put("fans_club_status", Integer.valueOf(i2));
            }
            InterfaceC1614080rzn interfaceC1614080rzn3 = this.h;
            if (interfaceC1614080rzn3 != null && (profile = interfaceC1614080rzn3.getProfile()) != null && (value = profile.getValue()) != null) {
                C17X1 c17x12 = value.LIZ;
                if (c17x12 != null) {
                    i = c17x12.LIZIZ;
                } else {
                    i = 0;
                }
                linkedHashMap.put("fans_club_level", Integer.valueOf(i));
            }
            IBaseUser owner = iRoomK6.getOwner();
            if (owner != null && (avatarThumb = owner.getAvatarThumb()) != null && (urls = avatarThumb.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
                linkedHashMap.put("avatar_url", str);
            }
            IRoomAuthStatus roomAuthStatus = iRoomK6.getRoomAuthStatus();
            if (roomAuthStatus != null && roomAuthStatus.isShopFansClubMode()) {
                z = true;
            } else {
                z = false;
            }
            String str2 = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_shop_fans", obj);
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162204ZtKl1 = giftContextLIZIZ.Kl1()) != null && interfaceC1162204ZtKl1.getValue().booleanValue()) {
                str2 = ProfileManager.VERSION;
            }
            Result.m1866constructorimpl(linkedHashMap.put("is_vs", str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.v3.dat17.fan13", "gfanclu1rend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, linkedHashMap).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    public C1651030sxO(C1645770sou giftPanelLogService, C1647600srr openDialogService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.e = giftPanelLogService;
        this.f = openDialogService;
        this.g = roomDataService;
        this.h = C1635900sYz.LIZJ();
        this.i = new CompositeDisposable();
        this.j = (C1651330sxs) C1646450sq0.LJIILLIIL.getValue(null, C1646450sq0.LIZ[15]);
    }
}
