package X;

import android.net.Uri;
import android.provider.MediaStore;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248860iUj implements InterfaceC1247480iSV {
    public static final Map<String, C1246860iRV> LIZIZ;
    public static final C1248860iUj LIZJ = new C1248860iUj();
    public static final int[] LIZ = {240020, 240021, 240022, 240023, 240024, 240025, 240026, 240027, 240028, 240029, 240030, 240031, 240032, 240033, 240034, 240035, 240036, 240037, 240038, 240039, 240040, 240041};

    @Override // X.InterfaceC1247480iSV
    public final String LIZ() {
        return "ContentProvider";
    }

    @Override // X.InterfaceC1247480iSV
    public final String getResourceId() {
        return "cp";
    }

    @Override // X.InterfaceC1247480iSV
    public final int[] LIZIZ() {
        return LIZ;
    }

    static {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkExpressionValueIsNotNull(uri, "MediaStore.Images.Media.EXTERNAL_CONTENT_URI");
        Uri uri2 = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkExpressionValueIsNotNull(uri2, "MediaStore.Images.Media.INTERNAL_CONTENT_URI");
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("media", new C1246860iRV("Album", 240020, 240021)), TuplesKt.to("call_log", new C1246860iRV("Calls", 240022, 240023)), TuplesKt.to("sms", new C1246860iRV("Messages", 240024, 240025)), TuplesKt.to("mms", new C1246860iRV("Messages", 240026, 240027)), TuplesKt.to("browser", new C1246860iRV("Browser", 240028, 240029)), TuplesKt.to("mms-sms", new C1246860iRV("Messages", 240030, 240031)), TuplesKt.to("com.android.calendar", new C1246860iRV("Calendar", 240032, 240033)), TuplesKt.to("com.android.contacts", new C1246860iRV("Contacts", 240034, 240035)), TuplesKt.to("com.android.chrome.browser", new C1246860iRV("Chrome", 240036, 240037)), TuplesKt.to(uri.getAuthority(), new C1246860iRV("ExternalImages", 240038, 240039)), TuplesKt.to(uri2.getAuthority(), new C1246860iRV("InternalImages", 240040, 240041)));
    }
}
