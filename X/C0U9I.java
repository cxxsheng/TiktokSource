package X;

import com.bef.effectsdk.BuildConfig;
import com.ss.android.ugc.aweme.property.NotePixelImageTemplateUseTestAccessKey;

/* renamed from: X.0U9I, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9I {
    public static final String LIZ;

    public static String LIZ() {
        C2268221DjV.LIZ().LJJZZIII().getEffectSDKVersion();
        return BuildConfig.VERSION_NAME;
    }

    static {
        String str;
        if (((Boolean) NotePixelImageTemplateUseTestAccessKey.LIZ.getValue()).booleanValue()) {
            str = "67669a30531811ebb307fb21494d421b";
        } else {
            str = "142710f02c3a11e8b42429f14557854a";
        }
        LIZ = str;
    }
}
