package X;

import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0l83, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350120l83 {
    public static final RenamedLruCache<String, Object> LIZ = new RenamedLruCache<>(6);
    public static final TransmitHandler LIZIZ;

    public static List LIZ() {
        return CollectionsKt__ReversedViewsKt.asReversed(CollectionsKt___CollectionsKt.toList(LIZ.snapshot().keySet()));
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoManageSearchHistoryWordHelper_<clinit>_handler");
        LIZIZ = transmitHandler;
        String strLIZJ = C1345760l11.LIZ().LIZJ();
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                for (String str : ((C1350130l84) new Gson().fromJson(strLIZJ, C1350130l84.class)).LIZ()) {
                    LIZ.put(str, str);
                }
            } catch (Throwable th) {
                ALog.e("VideoManageSearchHistoryWordHelper", "error load commonly used font", th);
            }
        }
    }
}
