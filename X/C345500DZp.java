package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.stream.JsonToken;

/* renamed from: X.0DZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C345500DZp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JsonToken.values().length];
        try {
            iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.NUMBER.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.NULL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.END_DOCUMENT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.NAME.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.END_OBJECT.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsonToken.END_ARRAY.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.sea.gs.OrgJSONTypeAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
