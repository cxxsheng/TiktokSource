package X;

import com.ss.android.ugc.aweme.applet.publish.AppletEditInfo;
import com.ss.android.ugc.aweme.applet.publish.AppletPublishModifyApi;
import com.ss.android.ugc.aweme.applet.publish.ExtraParam;
import com.ss.android.ugc.aweme.applet.publish.UploadVideo;
import com.ss.android.ugc.aweme.applet.publish.VideoInfo;
import com.ss.android.ugc.aweme.applet.publish.XiguaEditResponse;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754840TcV {
    public static long LIZJ;
    public static final /* synthetic */ int LIZLLL = 0;
    public final AppletEditInfo LIZ;
    public UploadAuthKeyConfig LIZIZ;

    public C754840TcV(AppletEditInfo appletEditInfo) {
        Intrinsics.checkNotNullParameter(appletEditInfo, "appletEditInfo");
        this.LIZ = appletEditInfo;
    }

    public final void LIZ(AppletXiguaPublishSaveInfo saveInfo, boolean z) {
        UploadVideo uploadVideo;
        String thumbUri;
        String vid;
        UploadVideo uploadVideo2;
        String vname;
        UploadVideo uploadVideo3;
        String strLJJLJ;
        Intrinsics.checkNotNullParameter(saveInfo, "saveInfo");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(MiPushMessage.KEY_TITLE, saveInfo.getTitle());
        String str = "";
        if (z) {
            UploadAuthKeyConfig uploadAuthKeyConfig = this.LIZIZ;
            if (uploadAuthKeyConfig == null || (strLJJLJ = uploadAuthKeyConfig.LJJLJ()) == null) {
                strLJJLJ = "";
            }
            linkedHashMap.put("cover_uri", strLJJLJ);
        } else {
            ExtraParam extra_param = this.LIZ.getExtra_param();
            if (extra_param != null && (uploadVideo = extra_param.getUploadVideo()) != null && (thumbUri = uploadVideo.getThumbUri()) != null) {
                linkedHashMap.put("cover_uri", thumbUri);
            }
        }
        linkedHashMap.put("modify_video_exclusive", String.valueOf(saveInfo.getExclusiveOpen()));
        long j = LIZJ;
        ExtraParam extra_param2 = this.LIZ.getExtra_param();
        if (extra_param2 == null || (uploadVideo3 = extra_param2.getUploadVideo()) == null || (vid = uploadVideo3.getVid()) == null) {
            vid = "";
        }
        ExtraParam extra_param3 = this.LIZ.getExtra_param();
        if (extra_param3 != null && (uploadVideo2 = extra_param3.getUploadVideo()) != null && (vname = uploadVideo2.getVname()) != null) {
            str = vname;
        }
        linkedHashMap.put("upload_video", C2325508x8.LIZJ(new VideoInfo(j, vid, str)));
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((AppletPublishModifyApi) CreativeNetworkFactory.LIZ(strLIZIZ, AppletPublishModifyApi.class, 1303, null)).postEditInfor(linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<XiguaEditResponse>() { // from class: X.08D2
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(XiguaEditResponse config) {
                Intrinsics.checkNotNullParameter(config, "config");
            }
        });
    }
}
