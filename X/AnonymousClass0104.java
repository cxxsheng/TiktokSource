package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("async_bind_lynx_forbid_list")
/* renamed from: X.0104, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0104 {

    @Group(isDefault = true, value = "保持线上")
    public static final ArrayList<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("://webview");
        LIZ = arrayListArrayListOf;
        LIZIZ = (List) ABManager.getInstance().getValueSafely(true, "async_bind_lynx_forbid_list", 31744, ArrayList.class, arrayListArrayListOf);
    }
}
