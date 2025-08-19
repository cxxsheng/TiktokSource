package X;

import Y.ACListenerS553S0100000_29;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383170lzM {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public Function0<Unit> LJ;
    public boolean LJFF;
    public final String LJI;

    public final void LIZ() {
        FragmentActivity fragmentActivity;
        if (SimpleLocationHelper.Companion.isLocationServiceEnabled()) {
            Context context = this.LIZ;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                if (this.LJFF) {
                    C1361130lPo.LIZ(fragmentActivity).a.setValue(Unit.INSTANCE);
                } else {
                    C1361130lPo.LIZ(fragmentActivity).b.setValue(Unit.INSTANCE);
                }
            }
            Function0<Unit> function0 = this.LJ;
            if (function0 != null) {
                function0.invoke();
            }
            Function1<Boolean, Unit> function1 = this.LIZLLL;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        String str = this.LJI;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("in_douyidou", 1);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gps_auth_notification_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "mobGpsDialogShow", "(ZLjava/lang/String;)V", "0");
        int profilePopupLocationDrawable = ProfileServiceImpl.LIZ().getProfilePopupLocationDrawable();
        DmtDialog.Builder builder = new DmtDialog.Builder(this.LIZ);
        builder.setIcon(profilePopupLocationDrawable);
        builder.setTitle(R.string.__res_0x7f112ca8);
        builder.setMessage(R.string.__res_0x7f112ca7);
        builder.setPositiveButton(R.string.__res_0x7f112ca9, new ACListenerS553S0100000_29(this, 19));
        builder.setNegativeButton(R.string.__res_0x7f112cab, new ACListenerS553S0100000_29(this, 20));
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0lzO
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Function1<Boolean, Unit> function12 = this.a.LIZLLL;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        });
        builder.create().showDmtDialog();
    }

    public final void LIZIZ() {
        if (!SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            this.LJFF = true;
            int profilePopupLocationDrawable = ProfileServiceImpl.LIZ().getProfilePopupLocationDrawable();
            String str = this.LJI;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("in_douyidou", 1);
            if (str != null) {
                eventMapBuilderNewBuilder.appendParam("enter_method", str);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("location_auth_notification_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "mobDouyinLocationDialogShow", "(ZLjava/lang/String;)V", "0");
            DmtDialog.Builder builder = new DmtDialog.Builder(this.LIZ);
            builder.setIcon(profilePopupLocationDrawable);
            String string = this.LIZIZ;
            if (string == null || string.length() <= 0) {
                string = this.LIZ.getString(R.string.__res_0x7f112cad);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            builder.setTitle(string);
            String string2 = this.LIZJ;
            if (string2 == null || string2.length() <= 0) {
                string2 = this.LIZ.getString(R.string.__res_0x7f112cac);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            builder.setMessage(string2);
            builder.setPositiveButton(R.string.__res_0x7f112ca9, new ACListenerS553S0100000_29(this, 21));
            builder.setNegativeButton(R.string.__res_0x7f112cab, new ACListenerS553S0100000_29(this, 22));
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0lzP
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Function1<Boolean, Unit> function1 = this.a.LIZLLL;
                    if (function1 != null) {
                        function1.invoke(Boolean.FALSE);
                    }
                }
            });
            builder.create().showDmtDialog();
            return;
        }
        LIZ();
    }

    public /* synthetic */ C1383170lzM(Context context, boolean z) {
        this(context, null, null, null, z);
    }

    public C1383170lzM(Context context, String str, String str2, Function1 function1, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = function1;
        if (z) {
            str3 = "click_button";
        } else {
            str3 = "popup";
        }
        this.LJI = str3;
    }
}
