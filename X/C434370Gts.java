package X;

/* renamed from: X.0Gts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C434370Gts implements InterfaceC434500Gu5 {
    public final int LIZ(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.contains(".m3u8?") || lowerCase.endsWith(".m3u8") || lowerCase.contains(".m3u?") || lowerCase.endsWith(".m3u")) {
            return 1;
        }
        if (!lowerCase.endsWith(".mpd") && !lowerCase.contains(".mpd?")) {
            return 0;
        }
        return 2;
    }
}
