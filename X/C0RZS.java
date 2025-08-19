package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0RZS, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RZS {
    void cleanInvalidIntermediateFile(String str);

    boolean closeVideoRecordPage();

    C0GU1 createMvEffectPlatform(Context context);

    Parcelable createShortVideoContextFromIntent(Intent intent);

    ITask createUploaderCacheUploadKeyTask();

    void enableAECAndLoudness(ObjectContainer objectContainer, boolean z, boolean z2);

    void fetchData(Activity activity, Intent intent, Function1<? super List<Bundle>, Unit> function1);

    InterfaceC694490R5w getActivityLogicDelegate();

    C0RRU getEffectService();

    String getJarvisItemShowCid();

    VEVideoEncodeSettings.ENCODE_PROFILE getMappedHardwareProfile();

    C0RQT getMusicService();

    Class<? extends FragmentActivity> getVideoRecordActivityClass();

    boolean isRecordActivity(Activity activity);

    boolean isRecording();

    boolean needLoginBeforeRecord();

    void setActivityLogicDelegate(InterfaceC694490R5w interfaceC694490R5w);

    void showCheckPermissionGuideDialog(Context context);
}
