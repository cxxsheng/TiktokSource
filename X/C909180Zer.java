package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;

/* renamed from: X.0Zer, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909180Zer {
    public static C908080Zd5 LIZ(String str) {
        C908080Zd5 c908080Zd5 = new C908080Zd5();
        if (str == null) {
            ALogger.w("PreviewSourcePayLoad", "init PreviewSourcePayLoad,null string,return empty");
            return c908080Zd5;
        }
        List list = (List) GsonProtectorUtils.fromJson(GsonHelper.get(), str, new TypeToken<List<? extends List<? extends Object>>>() { // from class: X.01iy
        }.getType());
        if (list != null) {
            Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(list).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                List list2 = (List) list.get(iNextInt);
                try {
                    c908080Zd5.LIZIZ(list2.get(2), list2.get(0).toString(), list2.get(1).toString());
                } catch (ArrayIndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.api.mo.pre145", "in", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
                    ALogger.e("PreviewSourcePayLoad", "get item error:index[" + iNextInt + "] for " + str);
                }
            }
        }
        return c908080Zd5;
    }
}
