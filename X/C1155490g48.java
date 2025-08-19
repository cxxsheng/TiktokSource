package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0g48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155490g48 {
    public static volatile boolean LIZ = true;
    public static List<String> LIZIZ = new ArrayList();

    public static List LIZ() {
        ArrayList arrayList;
        if (!C1150310fvm.LIZ().LIZLLL("android_enable_read_common_dimension_white", Boolean.FALSE)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (LIZ) {
            LIZ = false;
            String strLIZJ = C1150310fvm.LIZ().LIZJ("common_dimension_white", "");
            if (TextUtils.isEmpty(strLIZJ)) {
                arrayList = new ArrayList();
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(strLIZJ);
                    if (jSONArray.length() <= 0) {
                        arrayList = new ArrayList();
                    } else {
                        arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String whiteStr = JSONArrayProtectorUtils.getString(jSONArray, i);
                            if (!TextUtils.isEmpty(whiteStr)) {
                                Intrinsics.checkExpressionValueIsNotNull(whiteStr, "whiteStr");
                                arrayList.add(whiteStr);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.CommonDimensionWhiteManager", "getCommonDimensionWhiteFromSP", "java/lang/Exception", ProfileManager.VERSION);
                    C1160410gC4.LIZIZ("CommonDimensionWhiteManager", O.C("Exception: ", e.getMessage()));
                    arrayList = new ArrayList();
                }
            }
            LIZIZ = arrayList;
        }
        return LIZIZ;
    }
}
