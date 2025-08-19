package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C400701aM {
    /* JADX WARN: Type inference failed for: r0v9, types: [X.01aN] */
    public static C400801aN LIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            final String asString = jsonObject.get("key").getAsString();
            final String asString2 = jsonObject.get("name").getAsString();
            final String asString3 = jsonObject.get("icon").getAsString();
            Intrinsics.checkNotNull(asString);
            Intrinsics.checkNotNull(asString3);
            Intrinsics.checkNotNull(asString2);
            return new InterfaceC2186531Ab2(asString, asString3, asString2) { // from class: X.01aN
                public static final /* synthetic */ int LJ = 0;
                public final String LIZ;
                public final String LIZIZ;
                public final String LIZJ;
                public int LIZLLL;

                @Override // X.InterfaceC2186531Ab2
                public final int LIZIZ() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC2186531Ab2
                public final String getIcon() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC2186531Ab2
                public final String getKey() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC2186531Ab2
                public final String getName() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC2186531Ab2
                public final void LIZ(int i) {
                    this.LIZLLL = i;
                }

                {
                    Intrinsics.checkNotNullParameter(asString, "key");
                    Intrinsics.checkNotNullParameter(asString3, "icon");
                    Intrinsics.checkNotNullParameter(asString2, "name");
                    this.LIZ = asString;
                    this.LIZIZ = asString3;
                    this.LIZJ = asString2;
                }
            };
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro240", "c", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }
}
