package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;

@ABKey("preview_extend_area_no_title")
/* renamed from: X.00zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303900zq {
    public static final C303900zq LIZ = new C303900zq();

    @Group("直播预览流展示扩展区不展示标题list")
    public static final ArrayList<Integer> LIZIZ;
    public static final ArrayList<Integer> LIZJ;

    static {
        ArrayList<Integer> arrayList = new ArrayList<>();
        LIZIZ = arrayList;
        LIZJ = (ArrayList) ABManager.getInstance().getValueSafely(true, "preview_extend_area_no_title", 31744, ArrayList.class, arrayList);
    }
}
