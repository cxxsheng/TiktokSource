package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.OneReservationDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.ReservationDataState;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.ReservationUIState;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20584715Zy {
    @JvmStatic
    public static OneReservationDialog LIZ(boolean z, String url, ReservationUIState uiState, ReservationDataState dataState) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(dataState, "dataState");
        OneReservationDialog oneReservationDialog = new OneReservationDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_show_code", z);
        bundle.putString("key_url", url);
        bundle.putSerializable("key_ui_info", uiState);
        bundle.putSerializable("key_data_info", dataState);
        oneReservationDialog.setArguments(bundle);
        return oneReservationDialog;
    }
}
