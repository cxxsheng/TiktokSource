package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739250SsS {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(InteractStickerStruct struct, String key) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap map = (HashMap) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), struct.getAttr(), new TypeToken<HashMap<String, String>>() { // from class: X.08BF
        }.getType());
        if (map != null) {
            return (String) map.get(key);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0235 A[PHI: r3
      0x0235: PHI (r3v1 int) = (r3v0 int), (r3v4 int), (r3v4 int) binds: [B:47:0x0231, B:10:0x002a, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct LIZ(int r14, float r15, float r16, android.graphics.PointF r17, android.graphics.PointF r18, float r19, float r20, java.util.Map r21, int r22, com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r23, android.view.View r24, X.C734710Sl8 r25) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C739250SsS.LIZ(int, float, float, android.graphics.PointF, android.graphics.PointF, float, float, java.util.Map, int, com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate, android.view.View, X.0Sl8):com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct");
    }
}
