package com.bytedance.android.livehostapi.business;

import android.content.Context;
import android.content.Intent;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface IHostLiveByteCast extends IMiddlewareHostLiveByteCast, IHostLiveByteCastForSaas {

    /* renamed from: com.bytedance.android.livehostapi.business.IHostLiveByteCast$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static List $default$getOrderedLiveStreamList(IHostLiveByteCast iHostLiveByteCast, Room room) {
            Intrinsics.checkNotNullParameter(room, "room");
            return null;
        }

        public static Long $default$getSearchTimeoutPeriodWifiXsg(IHostLiveByteCast iHostLiveByteCast) {
            return null;
        }

        public static Boolean $default$isXsgDeviceShowNotBDLink(IHostLiveByteCast iHostLiveByteCast) {
            return null;
        }

        public static boolean $default$liveCastH265Disable(IHostLiveByteCast iHostLiveByteCast) {
            return false;
        }

        public static boolean $default$liveCastUseStreamData(IHostLiveByteCast iHostLiveByteCast) {
            return false;
        }

        public static boolean $default$liveOnlySupportXsg(IHostLiveByteCast iHostLiveByteCast) {
            return true;
        }

        public static int $default$liveOnlySupportXsgForMatchRoom(IHostLiveByteCast iHostLiveByteCast) {
            return 0;
        }

        public static boolean $default$useNewPortraitUi(IHostLiveByteCast iHostLiveByteCast) {
            return false;
        }
    }

    boolean canShowBtn();

    void clearCompatibleResolution();

    boolean enableCastPreSearch();

    boolean enableCompatible();

    /* synthetic */ int getCurrentCastingSceneId();

    /* synthetic */ long getCurrentPlayPosition();

    List<String> getOrderedLiveStreamList(Room room);

    Long getSearchTimeoutPeriodWifiXsg();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast
    /* bridge */ /* synthetic */ boolean hostEntryEnable();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast
    /* synthetic */ void initCastUI();

    boolean isValid();

    Boolean isXsgDeviceShowNotBDLink();

    boolean liveCastH265Disable();

    boolean liveCastUseStreamData();

    String liveClarityStrategy();

    boolean liveOnlySupportXsg();

    int liveOnlySupportXsgForMatchRoom();

    /* synthetic */ boolean performChangeLiveFlow();

    int startCast(Context context, ILiveCastSourceUIDepend iLiveCastSourceUIDepend, boolean z);

    boolean useNewPortraitUi();

    boolean useRouteOutCertIdToIntent(String str, Context context, Intent intent);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast
    /* bridge */ /* synthetic */ boolean useRouteOutCertIdToIntentReplay(String str, Context context, Intent intent);
}
