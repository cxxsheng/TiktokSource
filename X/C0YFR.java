package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.common.applog.GlobalContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0YFR, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YFR {
    public static final float LIZ(Room room) {
        String size;
        int iIndexOf$default;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        UIUtils.getScreenWidth(GlobalContext.getContext());
        if (C860380XiL.LIZ()) {
            C860380XiL.LIZJ();
        }
        if (room != null && (streamUrl = room.getStreamUrl()) != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null) {
            size = liveCoreSDKData.getSize();
        } else {
            size = null;
        }
        int length = -1;
        if (size != null) {
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) size, 'x', 0, false, 6, (Object) null);
            length = size.length();
        } else {
            iIndexOf$default = -1;
        }
        if (TextUtils.isEmpty(size) || iIndexOf$default <= 0 || iIndexOf$default >= length - 1) {
            return 0.5625f;
        }
        Intrinsics.checkNotNull(size);
        float f = Integer.parseInt(size.subSequence(0, iIndexOf$default).toString());
        float f2 = Integer.parseInt(size.subSequence(iIndexOf$default + 1, length).toString());
        if (f == 0.0f || f2 == 0.0f) {
            return 0.5625f;
        }
        float f3 = f2 / f;
        if (f3 > 1.3333334f) {
            return 1.3333334f;
        }
        if (f3 < 0.5625f) {
            return 0.5625f;
        }
        return f3;
    }
}
