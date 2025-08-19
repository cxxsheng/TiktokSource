package X;

import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0guR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1187920guR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1187590gtu a;

    public RunnableC1187920guR(C1187590gtu c1187590gtu) {
        this.a = c1187590gtu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        final C1187590gtu c1187590gtu = this.a;
        instance.tryToLocate(c1187590gtu.h, new LocationCallback() { // from class: X.0guS
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                c1187590gtu.LJJIJL();
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(final LocationResult locationResult) throws JSONException {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 < 0) {
                    jCurrentTimeMillis2 = 0;
                } else {
                    if (jCurrentTimeMillis2 > 500) {
                        if (locationResult != null) {
                            c1187590gtu.LJJIJLIJ(locationResult);
                        } else {
                            c1187590gtu.LJJIJL();
                        }
                    }
                    c1187590gtu.LJJIJIL();
                }
                final C1187590gtu c1187590gtu2 = c1187590gtu;
                TimonTransmit.android_view_View_postDelayed(c1187590gtu2.a, new Runnable() { // from class: X.0gux
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LocationResult locationResult2 = locationResult;
                        if (locationResult2 != null) {
                            c1187590gtu2.LJJIJLIJ(locationResult2);
                        } else {
                            c1187590gtu2.LJJIJL();
                        }
                    }
                }, LivePhotoEditExperiments.DEFAULT - jCurrentTimeMillis2);
                c1187590gtu.LJJIJIL();
            }
        });
    }
}
