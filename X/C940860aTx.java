package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940860aTx implements InterfaceC18480075n, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18480075n
    public final boolean LJIIIIZZ() {
        if (TTLiveSDKContext.getHostService() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC18480075n
    public final boolean isNeedProtectUnderage() {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().isNeedProtectUnderage();
    }

    @Override // X.InterfaceC18480075n
    public final boolean LJII() {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLIIJI().LIZLLL();
    }

    @Override // X.InterfaceC18480075n
    public final C0ZNX getColorWeakModelEffectInfo() {
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            return iHostAction.getColorWeakModelEffectInfo();
        }
        return null;
    }

    @Override // X.InterfaceC18480075n
    public final void LLIIII(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        C1713006gX.LIZLLL().LIZ().handle(context, uriString);
    }

    @Override // X.InterfaceC18480075n
    public final void handleSchema(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1713006gX.LIZLLL().LIZ().handle(context, uri);
    }

    @Override // X.InterfaceC18480075n
    public final void LJFF(Activity activity, final Function1 bindPhoneListener) {
        Intrinsics.checkNotNullParameter(bindPhoneListener, "bindPhoneListener");
        if (C940880aTz.LIZ.getValue().booleanValue()) {
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LJFF().startBindPhoneDialogFragment(activity, "live_detail", "live_detail", new InterfaceC1034210cuW() { // from class: X.0B1e
                @Override // X.InterfaceC1034210cuW
                public final void LIZ(boolean z) {
                    bindPhoneListener.invoke(Boolean.valueOf(z));
                }
            });
        }
    }

    @Override // X.InterfaceC18480075n
    public final void startLive(Context context, long j, Bundle bundle) {
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startLive(context, j, bundle);
    }

    @Override // X.InterfaceC18480075n
    public final void LIZ(Context context, String userId, Map params) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(params, "params");
        C1713006gX.LIZLLL().LIZ().showUserProfileExt(context, userId, null, params);
    }

    @Override // X.InterfaceC18480075n
    public final void LIZIZ(Context context, Uri uri, Bundle bundle) throws NumberFormatException {
        int i;
        if (uri == null || context == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("room_id");
        long j = 0;
        if (queryParameter != null) {
            long j2 = Long.parseLong(queryParameter);
            if (j2 != 0) {
                String queryParameter2 = uri.getQueryParameter("user_from");
                if (queryParameter2 != null) {
                    j = Long.parseLong(queryParameter2);
                }
                String queryParameter3 = uri.getQueryParameter("orientation");
                if (queryParameter3 != null) {
                    i = Integer.parseInt(queryParameter3);
                } else {
                    i = 0;
                }
                String queryParameter4 = uri.getQueryParameter("log_pb");
                String queryParameter5 = uri.getQueryParameter("requestId");
                ILiveActionHandler iLiveActionHandlerLIZ = C1713006gX.LIZLLL().LIZ();
                C1IE6 c1ie6 = new C1IE6();
                c1ie6.LIZ = j2;
                c1ie6.LJJ = queryParameter5;
                c1ie6.LJFF = "live_end";
                c1ie6.LJIIIIZZ = "live_cover";
                c1ie6.LJJIFFI = queryParameter4;
                c1ie6.LJJII = j;
                c1ie6.LJJIIJZLJL = i;
                c1ie6.LJI = "live_end";
                c1ie6.LJJIIJ = bundle;
                iLiveActionHandlerLIZ.openRoom(context, c1ie6);
            }
        }
    }

    @Override // X.InterfaceC18480075n
    public final void LIZJ(FragmentActivity fragmentActivity, Fragment fragment, boolean z) {
        Bundle bundle;
        Intent intent;
        Bundle extras;
        String string = null;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            bundle = extras.getBundle("live_play_params");
        } else {
            bundle = null;
        }
        Bundle bundleBinderData = LiveBundleOptUtils.getBundleBinderData(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundleBinderData != null) {
            string = bundleBinderData.getString("previous_page", "");
        }
        boolean z2 = false;
        if (bundleBinderData != null && bundleBinderData.getBoolean("pay_success_guide_showed", false)) {
            z2 = true;
        }
        if (TextUtils.equals(string, "bill_detail_page") && !z2) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null) {
                iHostBusiness.showPaySuccessGuide(fragmentActivity, fragment, z);
            }
            if (bundleBinderData != null) {
                bundleBinderData.putBoolean("pay_success_guide_showed", true);
            }
        }
    }

    @Override // X.InterfaceC18480075n
    public final void LIZLLL(Context context, IRoom iRoom, Bundle bundle) {
        long userFrom;
        Room room;
        if (context == null) {
            return;
        }
        ILiveActionHandler iLiveActionHandlerLIZ = C1713006gX.LIZLLL().LIZ();
        C1IE6 c1ie6 = new C1IE6();
        c1ie6.LIZ = iRoom.getId();
        c1ie6.LJJ = iRoom.getRequestId();
        c1ie6.LJFF = "live_end";
        c1ie6.LJIIIIZZ = "live_cover";
        c1ie6.LJJIFFI = iRoom.getLog_pb();
        if ((iRoom instanceof Room) && (room = (Room) iRoom) != null) {
            userFrom = room.getUserFrom();
        } else {
            userFrom = 0;
        }
        c1ie6.LJJII = userFrom;
        c1ie6.LJJIIJZLJL = iRoom.getOrientation();
        c1ie6.LJI = "live_end";
        c1ie6.LJJIIZI = iRoom.getAnchorId();
        c1ie6.LJJIIJ = bundle;
        c1ie6.LJJJJ = (Room) ModelXCastToKt.toModel(iRoom);
        iLiveActionHandlerLIZ.openRoom(context, c1ie6);
    }
}
