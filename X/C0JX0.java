package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.album.AlbumImportConfig;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0JX0, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0JX0 {
    boolean canEncodeToAlbumLive();

    boolean checkStartChooseMediaPermission(Context context);

    LivePhotoExportModel decodeLivePhoto(String str, String str2, String str3, boolean z);

    LivePhotoExportModel decodeLivePhoto(String str, boolean z);

    LivePhotoExportModel decodeMotionPhoto(String str, String str2, String str3, boolean z);

    LivePhotoExportModel decodeMotionPhoto(String str, boolean z);

    @Deprecated(message = "对厂商的兼容请使用下面的方法代替", replaceWith = @ReplaceWith(expression = "encodeLivePhoto(imagePath: String, videoPath: String, coverPresentTimeStampUS: Long)", imports = {}))
    int encodeLivePhoto(String str, String str2, long j, String str3);

    C515720K4h encodeLivePhoto(String str, String str2, long j);

    int encodeMotionPhoto(String str, String str2, long j, String str3);

    AlbumImportConfig getAlbumImportConfig();

    void getAlbumPhotoMedia(int i, int i2, Function2<? super Boolean, ? super List<MediaModel>, Unit> function2);

    void getAlbumPhotoMedia(int i, int i2, boolean z, Function2<? super Boolean, ? super List<MediaModel>, Unit> function2);

    List<MediaModel> getCameraMediaData(int i, int i2, String str);

    String getMediaCover(MediaModel mediaModel);

    boolean inMainShootWay();

    boolean isDeviceSupportLivePhoto(Boolean bool);

    boolean isLivePhoto(String str);

    boolean isMotionPhoto(String str);

    boolean needSkipOppoIsDeviceSupportLivePhoto();

    void startChooseMediaActivity(Activity activity, Bundle bundle);

    void startChooseMediaActivityForResult(Activity activity, Bundle bundle, int i);

    void startChooseMediaActivityForResult(Fragment fragment, Bundle bundle, int i);
}
