package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.poi.service.IPoiMediaManageService;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.vesdk.VEUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677110QaQ {
    public static final /* synthetic */ int LIZ = 0;

    public static MyMediaModel LIZ(InfiniClipOriginalData packData) {
        Intrinsics.checkNotNullParameter(packData, "packData");
        int i = C430860GoD.LIZ[packData.getType().ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
        } else {
            i2 = 4;
        }
        MyMediaModel myMediaModel = new MyMediaModel(packData.getOriginResourcePath().hashCode());
        myMediaModel.setType(i2);
        myMediaModel.setDuration(packData.getDuration());
        myMediaModel.setWidth(packData.getOriginWidth());
        myMediaModel.setHeight(packData.getOriginHeight());
        myMediaModel.setFileSize(packData.getOriginFileSize());
        myMediaModel.setMimeType(packData.getOriginMimeType());
        myMediaModel.setOrientation(packData.getOriginOrientation());
        VEUtils.VEVideoFileInfo vEVideoFileInfo = new VEUtils.VEVideoFileInfo();
        vEVideoFileInfo.codec = packData.getOriginCodeId();
        vEVideoFileInfo.fps = packData.getOriginFps();
        vEVideoFileInfo.bitrate = packData.getOriginBitrate();
        vEVideoFileInfo.rotation = packData.getOriginRotation();
        vEVideoFileInfo.bHDR = packData.isHDR();
        myMediaModel.i = vEVideoFileInfo;
        String draftDirFilePath = packData.getDraftDirFilePath();
        Intrinsics.checkNotNullParameter(draftDirFilePath, "<set-?>");
        myMediaModel.h = draftDirFilePath;
        myMediaModel.j = packData.getNeedTranscode();
        myMediaModel.setFileLocalUriPath(packData.getOriginResourcePath());
        myMediaModel.k = packData.getRgbaBufferPath();
        myMediaModel.l = packData.getRgbaWidth();
        myMediaModel.f8573m = packData.getRgbaHeight();
        return myMediaModel;
    }

    public static Object LIZIZ(String path, IPoiMediaManageService poiMediaManageService) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(poiMediaManageService, "poiMediaManageService");
        if (C01GL.LIZ()) {
            return null;
        }
        try {
            objCreateFailure = poiMediaManageService.LIZIZ(path);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ut.AlbumWithCameraUtils", "queryCacheModel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
