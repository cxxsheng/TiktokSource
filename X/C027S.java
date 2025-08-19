package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("life_service_auto_play_enable")
/* renamed from: X.027S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C027S {

    @Group(isDefault = true, value = "默认生服视频开启")
    public static final List<String> LIZ;

    @Group("实验组")
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    static {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("aweme_lifeservice_video");
        LIZ = arrayListArrayListOf;
        LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("aweme_lifeservice_video", "poi");
        ?? r0 = (List) ABManager.getInstance().getValueSafely(true, "life_service_auto_play_enable", 31744, List.class, arrayListArrayListOf);
        if (r0 != 0) {
            arrayListArrayListOf = r0;
        }
        LIZJ = arrayListArrayListOf;
    }
}
