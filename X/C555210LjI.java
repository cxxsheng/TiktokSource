package X;

import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555210LjI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(long j, String type, String str, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZ(j, type, str, "pic_or_video", z);
    }

    public static void LIZ(long j, String type, String str, String str2, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        C1849320y7D c1849320y7DLJI = PlatformAbility.LIZIZ.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("type", type);
        c1849320y7DLJI.LJIJJLI(j, "duration");
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c1849320y7DLJI.LJIL(i, "success");
        c1849320y7DLJI.LJJIFFI("error_code", str);
        c1849320y7DLJI.LJJIFFI("content_type", str2);
        C1866710yZG.LJFF("im_friend_album_interface_performance", c1849320y7DLJI.builder());
    }
}
