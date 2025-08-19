package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Deprecated;

/* renamed from: X.0bia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC988370bia extends InterfaceC989880bl1 {
    void LIZ(C987560bhH c987560bhH);

    void LIZIZ(C981220bX3 c981220bX3);

    void LIZJ(C981220bX3 c981220bX3);

    @Deprecated(message = "Use handleNearbyResume")
    void handlePageResume(boolean z);

    @Deprecated(message = "Use handleNearbyPause")
    void handlePageStop(boolean z);

    void handlePauseP(C1690660tzJ c1690660tzJ);

    void handleResumeP(C1690660tzJ c1690660tzJ);

    void onConfigurationChanged(Configuration configuration);

    void onCreate();

    void onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    void onDestroy();

    void onDestroyView();

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    void onViewCreated(View view, Bundle bundle);
}
