package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.qss.common.blackinfodata.BlackInfoData;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0tUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1671830tUw {
    void CheckBlackByPath(String str, String str2, long j, int i);

    void checkBlackBitmap(Bitmap bitmap, int i);

    boolean isBlackDetectorEnable();

    void setBlackDetectorRect(Rect rect);

    void setGetBlackDetectorInfos(Function0<BlackInfoData> function0);

    void setGetSurfaceInfos(Function0<BlackInfoData> function0);
}
