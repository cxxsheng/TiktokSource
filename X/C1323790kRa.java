package X;

import Y.ACListenerS105S0300000_23;
import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.LocationStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323790kRa {
    public static final String LIZIZ(LocationResult locationResult) {
        String strLIZ;
        if (locationResult == null || (strLIZ = C1323800kRb.LIZ(new LocationStruct(locationResult.getCountry(), locationResult.getProvince(), locationResult.getCity(), locationResult.getDistrict()), 3)) == null) {
            return "";
        }
        return strLIZ;
    }

    public static final void LIZ(Activity activity, TokenCert token, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null) {
            return;
        }
        if (!SimpleLocationHelper.Companion.isLocationPermissionsGranted(activity)) {
            DmtDialog.Builder builder = new DmtDialog.Builder(activity);
            builder.setIcon(R.drawable.__res_0x7f0850e3);
            builder.setTitle(R.string.__res_0x7f116f70);
            builder.setMessage(R.string.__res_0x7f116f71);
            builder.setPositiveButton(R.string.__res_0x7f115459, new ACListenerS105S0300000_23(activity, token, callback, 0));
            builder.setNegativeButton(R.string.__res_0x7f116f6f, new DialogInterface.OnClickListener() { // from class: X.0M1y
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                    eventMapBuilderNewBuilder.appendParam("click_position", "close");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("location_obtain_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.location.LocationUtilsKt", "com.ss.android.ugc.aweme.profile.guide.flow.location.LocationUtilsKt$checkoutLocationPermissionAndRequest$dialog$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
                }
            });
            DmtDialog dmtDialogCreate = builder.create();
            Intrinsics.checkNotNullExpressionValue(dmtDialogCreate, "create(...)");
            dmtDialogCreate.showDmtDialog();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("location_obtain_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.location.LocationUtilsKt", "com.ss.android.ugc.aweme.profile.guide.flow.location.LocationUtilsKt", "checkoutLocationPermissionAndRequest", "(Landroid/app/Activity;Lcom/bytedance/bpea/cert/token/TokenCert;Lkotlin/jvm/functions/Function0;)V", ProfileManager.VERSION);
            return;
        }
        callback.invoke();
    }
}
