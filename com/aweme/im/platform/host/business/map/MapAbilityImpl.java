package com.aweme.im.platform.host.business.map;

import X.C162X;
import X.InterfaceC1727940uxR;
import X.InterfaceC207513162a;
import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedane.aweme.map.api.MapPluginLoadListener;
import com.bytedane.aweme.map.api.service.IMapService;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MapAbilityImpl implements InterfaceC1727940uxR {
    public static final MapAbilityImpl LIZ = new MapAbilityImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(2));

    @Override // X.InterfaceC1727940uxR
    public final boolean LIZ() {
        return SimpleLocationHelper.Companion.isLocationPermissionsGranted();
    }

    @Override // X.InterfaceC1727940uxR
    public final C162X LIZLLL() {
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with("im_location_cache_chat_room_enter_action");
        tokenCertWith.auth("auom");
        LocationResult locationFromCache = instance.getLocationFromCache(tokenCertWith);
        if (locationFromCache != null) {
            return new C162X(locationFromCache.getLatitude(), locationFromCache.getLongitude());
        }
        return null;
    }

    @Override // X.InterfaceC1727940uxR
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IMapService) value).load3DMapPluginAndCheckUpgrade(context, true, new MapPluginLoadListener() { // from class: X.162b
            @Override // com.bytedane.aweme.map.api.MapPluginLoadListener
            public final void onFailed() {
            }

            @Override // com.bytedane.aweme.map.api.MapPluginLoadListener
            public final void onSuccess() {
            }
        });
    }

    @Override // X.InterfaceC1727940uxR
    public final void LIZIZ(String token, final InterfaceC207513162a interfaceC207513162a) {
        Intrinsics.checkNotNullParameter(token, "token");
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with(token);
        tokenCertWith.auth("wwac");
        instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.162Y
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                LocationCallback.DefaultImpls.onLocationError(this, locationException);
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                C162X c162x;
                if (locationResult != null) {
                    c162x = new C162X(locationResult.getLatitude(), locationResult.getLongitude());
                } else {
                    c162x = null;
                }
                InterfaceC207513162a interfaceC207513162a2 = interfaceC207513162a;
                if (interfaceC207513162a2 != null) {
                    interfaceC207513162a2.LIZ(c162x);
                }
            }
        });
    }
}
