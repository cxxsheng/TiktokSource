package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarRecognitionDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314890CFw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentManager fm, DigitAvatarRecognitionDialog.RecognitionType type, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        VideoDigitAvatarRecognitionDialog.Companion.getClass();
        VideoDigitAvatarRecognitionDialog videoDigitAvatarRecognitionDialog = new VideoDigitAvatarRecognitionDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("rec_type", type);
        videoDigitAvatarRecognitionDialog.setArguments(bundle);
        videoDigitAvatarRecognitionDialog.setDataCenter(dataCenter);
        videoDigitAvatarRecognitionDialog.show(fm, "VideoDigitAvatarRecognitionDialog");
    }
}
