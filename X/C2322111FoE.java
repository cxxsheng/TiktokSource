package X;

import android.content.Intent;

/* renamed from: X.1FoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322111FoE implements InterfaceC472860IZl {
    @Override // X.InterfaceC472860IZl
    public final /* bridge */ /* synthetic */ String LIZ(Object obj) {
        return LIZIZ((Intent) obj);
    }

    public static String LIZIZ(Intent intent) throws NoSuchMethodException, SecurityException {
        if (intent == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("Intent { ");
        C460170HuO.LIZJ(intent, sb);
        sb.append(" }");
        return sb.toString();
    }
}
