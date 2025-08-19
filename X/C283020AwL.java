package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283020AwL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        String multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey();
        if (multiStreamDefaultQualitySdkKey == null) {
            return "origin";
        }
        return multiStreamDefaultQualitySdkKey;
    }
}
