package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.07fD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1959607fD {
    Intent LIZ();

    void LIZIZ(ILiveRecordService.RecordStatus recordStatus);

    void LIZJ(boolean z);

    void LIZLLL(Intent intent);

    String LJFF(Context context, String str);

    C2220611Bou LJII(Activity activity, String str);

    boolean LJIIIIZZ(DataCenter dataCenter);

    boolean isRecording();
}
