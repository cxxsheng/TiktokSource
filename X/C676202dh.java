package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.02dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C676202dh extends SSettingKey<List<? extends String>> {
    public static final C676202dh LIZ = new C676202dh();

    public C676202dh() {
        super("live_drawer_fold_screen_opt_list", "抽屉折叠屏适配白名单", CollectionsKt__CollectionsKt.mutableListOf("HUAWEI", "HONOR", "OPPO", "VIVO"), CollectionsKt__CollectionsKt.mutableListOf("HUAWEI", "HONOR", "OPPO", "VIVO"));
    }
}
