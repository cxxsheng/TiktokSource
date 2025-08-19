package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.link.sei.ScreenLiveLinkSeiCreator;
import com.bytedance.android.livelinksdk.model.Config;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0PM5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PM5 implements InterfaceC641520OzD {
    public final String LIZ;
    public final ScreenLiveLinkSeiCreator LIZIZ = new ScreenLiveLinkSeiCreator(new C0PM9() { // from class: X.0PM7
        @Override // X.C0PM9
        public final int getVolume(String str) {
            Integer num;
            if (str == null) {
                return 0;
            }
            C0PM5 c0pm5 = this.LIZ;
            if (!c0pm5.LIZJ.contains(str) || (num = c0pm5.LIZJ.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        }
    });
    public final ConcurrentHashMap<String, Integer> LIZJ = new ConcurrentHashMap<>();
    public volatile Config LIZLLL;

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0PM7] */
    public C0PM5(String str) {
        this.LIZ = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb A[Catch: JSONException -> 0x01d8, TryCatch #0 {JSONException -> 0x01d8, blocks: (B:17:0x005f, B:20:0x0080, B:22:0x0088, B:24:0x008e, B:27:0x0099, B:29:0x009f, B:31:0x00b3, B:35:0x00bb, B:37:0x00ca, B:38:0x00de, B:40:0x00e4, B:42:0x00ee, B:44:0x0108, B:46:0x0134, B:47:0x013e, B:55:0x0166, B:59:0x0172, B:50:0x0159, B:52:0x015d, B:60:0x017a, B:63:0x0196, B:65:0x019c, B:67:0x01bd, B:66:0x01b3, B:36:0x00c1), top: B:74:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1 A[Catch: JSONException -> 0x01d8, TryCatch #0 {JSONException -> 0x01d8, blocks: (B:17:0x005f, B:20:0x0080, B:22:0x0088, B:24:0x008e, B:27:0x0099, B:29:0x009f, B:31:0x00b3, B:35:0x00bb, B:37:0x00ca, B:38:0x00de, B:40:0x00e4, B:42:0x00ee, B:44:0x0108, B:46:0x0134, B:47:0x013e, B:55:0x0166, B:59:0x0172, B:50:0x0159, B:52:0x015d, B:60:0x017a, B:63:0x0196, B:65:0x019c, B:67:0x01bd, B:66:0x01b3, B:36:0x00c1), top: B:74:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4 A[Catch: JSONException -> 0x01d8, TryCatch #0 {JSONException -> 0x01d8, blocks: (B:17:0x005f, B:20:0x0080, B:22:0x0088, B:24:0x008e, B:27:0x0099, B:29:0x009f, B:31:0x00b3, B:35:0x00bb, B:37:0x00ca, B:38:0x00de, B:40:0x00e4, B:42:0x00ee, B:44:0x0108, B:46:0x0134, B:47:0x013e, B:55:0x0166, B:59:0x0172, B:50:0x0159, B:52:0x015d, B:60:0x017a, B:63:0x0196, B:65:0x019c, B:67:0x01bd, B:66:0x01b3, B:36:0x00c1), top: B:74:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3 A[Catch: JSONException -> 0x01d8, TryCatch #0 {JSONException -> 0x01d8, blocks: (B:17:0x005f, B:20:0x0080, B:22:0x0088, B:24:0x008e, B:27:0x0099, B:29:0x009f, B:31:0x00b3, B:35:0x00bb, B:37:0x00ca, B:38:0x00de, B:40:0x00e4, B:42:0x00ee, B:44:0x0108, B:46:0x0134, B:47:0x013e, B:55:0x0166, B:59:0x0172, B:50:0x0159, B:52:0x015d, B:60:0x017a, B:63:0x0196, B:65:0x019c, B:67:0x01bd, B:66:0x01b3, B:36:0x00c1), top: B:74:0x005f }] */
    @Override // X.InterfaceC641520OzD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(int r15, int r16, java.util.List<? extends X.C641740OzZ> r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PM5.LIZIZ(int, int, java.util.List):java.lang.String");
    }
}
