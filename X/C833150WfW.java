package X;

import com.bytedance.timon.permission_keeper.utils.PermissionMode;
import com.bytedance.timon.permission_keeper.utils.ReturnType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0WfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833150WfW {
    public static final Map<Integer, C833170WfY> LIZ;

    static {
        ReturnType returnType = ReturnType.NULL;
        PermissionMode permissionMode = PermissionMode.ALL_OF;
        C833170WfY c833170WfY = new C833170WfY(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, returnType, permissionMode);
        PermissionMode permissionMode2 = PermissionMode.ANY_OF;
        C833170WfY c833170WfY2 = new C833170WfY(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, returnType, permissionMode2);
        C833170WfY c833170WfY3 = new C833170WfY(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, ReturnType.EMPTY_ARRAY, permissionMode);
        C833170WfY c833170WfY4 = new C833170WfY(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, ReturnType.FALSE, permissionMode);
        C833170WfY c833170WfY5 = new C833170WfY(new String[]{"android.permission.CAMERA"}, returnType, permissionMode);
        C833170WfY c833170WfY6 = new C833170WfY(new String[]{"android.permission.RECORD_AUDIO"}, returnType, permissionMode);
        C833170WfY c833170WfY7 = new C833170WfY(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, returnType, permissionMode2);
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(100007, c833170WfY), TuplesKt.to(102303, c833170WfY), TuplesKt.to(102311, c833170WfY), TuplesKt.to(100900, c833170WfY), TuplesKt.to(100910, c833170WfY), TuplesKt.to(100005, c833170WfY4), TuplesKt.to(100006, c833170WfY4), TuplesKt.to(100008, c833170WfY4), TuplesKt.to(100009, c833170WfY4), TuplesKt.to(100010, c833170WfY4), TuplesKt.to(100011, c833170WfY4), TuplesKt.to(102302, c833170WfY4), TuplesKt.to(101001, c833170WfY3), TuplesKt.to(102300, c833170WfY3), TuplesKt.to(100909, c833170WfY3), TuplesKt.to(100000, c833170WfY2), TuplesKt.to(100001, c833170WfY2), TuplesKt.to(100002, c833170WfY2), TuplesKt.to(100004, c833170WfY2), TuplesKt.to(100100, c833170WfY5), TuplesKt.to(100101, c833170WfY5), TuplesKt.to(100200, c833170WfY5), TuplesKt.to(100201, c833170WfY5), TuplesKt.to(100206, c833170WfY5), TuplesKt.to(100400, c833170WfY6), TuplesKt.to(100401, c833170WfY6), TuplesKt.to(100403, c833170WfY6), TuplesKt.to(100500, c833170WfY7), TuplesKt.to(100501, c833170WfY7), TuplesKt.to(100502, c833170WfY7), TuplesKt.to(100503, c833170WfY7));
    }
}
