package X;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0maM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406110maM {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_mask_shoot_button", "click_moment_bullet_desc", "click_moment_bullet_comment", "click_moment_bullet_like", "click_moment_bullet_viewer", "click_mask", "double_click_mask", "click_viewer_head", "chat_reply_shoot_icon"}), str)) {
            return "mask";
        }
        if (Intrinsics.areEqual(str, "mask_story")) {
            return "mask_story";
        }
        return "other_mask";
    }
}
