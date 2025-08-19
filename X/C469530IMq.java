package X;

import O.O;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.TTHelper;

/* renamed from: X.0IMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469530IMq {
    public static String LIZ(VideoInfo videoInfo) {
        String valueStr = videoInfo.getValueStr(28);
        String str = "";
        if (valueStr == null) {
            valueStr = "";
        }
        String valueStr2 = videoInfo.getValueStr(29);
        if (valueStr2 != null) {
            str = valueStr2;
        }
        return O.C("fileId=", valueStr, "&bitrate=", Integer.valueOf(videoInfo.getValueInt(44)), "&pcrc=", TTHelper.LJII(str));
    }
}
