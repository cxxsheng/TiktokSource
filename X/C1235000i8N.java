package X;

import Y.AObjectS318S0100000_27;
import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.feed.netdetector.AwemeNetDetector;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager;
import java.util.ArrayList;

/* renamed from: X.0i8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235000i8N implements InterfaceC773050UEa {
    public final Activity LIZ;
    public final View LIZIZ;
    public int LIZJ = -1;
    public AObjectS318S0100000_27 LIZLLL;

    public C1235000i8N(Activity activity, View view) {
        AObjectS318S0100000_27 aObjectS318S0100000_27 = new AObjectS318S0100000_27(this, 16);
        this.LIZLLL = aObjectS318S0100000_27;
        this.LIZ = activity;
        this.LIZIZ = view;
        AwemeNetDetector.LIZ.getClass();
        FetchFeedDetectorManager fetchFeedDetectorManager = (FetchFeedDetectorManager) AwemeNetDetector.LIZIZ.getValue();
        synchronized (fetchFeedDetectorManager) {
            if (fetchFeedDetectorManager.LJFF.LIZIZ.get()) {
                aObjectS318S0100000_27.invoke(Boolean.TRUE);
            }
            ((ArrayList) fetchFeedDetectorManager.LJI).add(aObjectS318S0100000_27);
        }
    }
}
