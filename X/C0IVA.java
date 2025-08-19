package X;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.timonbase.scene.SensesUpdateBroadcastReceiver;
import com.bytedance.timonbase.scene.lifecycle.ForegroundState;
import com.bytedance.timonbase.scene.lifecycle.MultiProcessBackgroundReferee;

/* renamed from: X.0IVA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IVA {
    public static void LIZ(int i, Object obj) {
        String packageName;
        Intent intent = new Intent("com.bytedance.timon.base.APP_SENSE_UPDATE_ACTION");
        Bundle bundle = new Bundle();
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            bundle.putBoolean("sense_value", bool.booleanValue());
        }
        if (obj instanceof ForegroundState) {
            bundle.putParcelable("sense_value", (Parcelable) obj);
        }
        if (obj instanceof Integer) {
            bundle.putInt("sense_value", ((Number) obj).intValue());
        }
        intent.putExtra("sense_type", i);
        intent.putExtras(bundle);
        Application application = SensesUpdateBroadcastReceiver.LIZ;
        if (application != null) {
            packageName = application.getPackageName();
        } else {
            packageName = null;
        }
        intent.setPackage(packageName);
        Application application2 = SensesUpdateBroadcastReceiver.LIZ;
        if (application2 != null) {
            application2.sendBroadcast(intent, MultiProcessBackgroundReferee.f);
        }
    }
}
