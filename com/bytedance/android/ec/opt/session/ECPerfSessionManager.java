package com.bytedance.android.ec.opt.session;

import X.C592100N4b;
import X.C592110N4c;
import X.C592120N4d;
import com.bytedance.android.ec.opt.session.settings.ECPerfSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import defpackage.AppStateRegister;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPerfSessionManager {
    public static final ECPerfSessionManager LIZ = new ECPerfSessionManager();
    public static final boolean LIZIZ = ((Boolean) ECPerfSettings.LIZIZ.getValue()).booleanValue();
    public static final Map<String, C592100N4b> LIZJ = new LinkedHashMap();

    static {
        AppStateRegister.LIZ((AnonymousClass1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.ec.opt.session.ECPerfSessionManager.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    synchronized (ECPerfSessionManager.LIZ) {
                        Iterator it = ((LinkedHashMap) ECPerfSessionManager.LIZJ).entrySet().iterator();
                        while (it.hasNext()) {
                            ((C592100N4b) ((Map.Entry) it.next()).getValue()).LIZIZ = ProfileManager.VERSION;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final C592110N4c LIZIZ(String id) {
        C592100N4b c592100N4bLIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!LIZIZ || (c592100N4bLIZ = LIZ(id, false)) == null) {
            return null;
        }
        return c592100N4bLIZ.LIZ();
    }

    public final synchronized C592100N4b LIZ(String str, boolean z) {
        C592100N4b c592100N4b;
        Map<String, C592100N4b> map = LIZJ;
        c592100N4b = (C592100N4b) ((LinkedHashMap) map).get(str);
        if (c592100N4b == null) {
            if (z) {
                c592100N4b = new C592100N4b(str);
                map.put(str, c592100N4b);
            } else {
                c592100N4b = null;
            }
        }
        return c592100N4b;
    }

    public final C592110N4c LIZJ(String id, String stage) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(stage, "stage");
        C592110N4c c592110N4cLIZ = null;
        if (!LIZIZ) {
            return null;
        }
        C592100N4b c592100N4bLIZ = LIZ(id, false);
        if (c592100N4bLIZ != null) {
            synchronized (c592100N4bLIZ) {
                c592110N4cLIZ = c592100N4bLIZ.LIZ.LIZ(stage);
            }
        }
        return c592110N4cLIZ;
    }

    public final void LIZLLL(String id, String stage, C592120N4d data) {
        C592100N4b c592100N4bLIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZIZ && (c592100N4bLIZ = LIZ(id, true)) != null) {
            synchronized (c592100N4bLIZ) {
                if (c592100N4bLIZ.LIZ.LIZJ.containsKey(stage)) {
                    C592120N4d c592120N4d = c592100N4bLIZ.LIZ.LIZJ.get(stage);
                    if (c592120N4d != null) {
                        c592120N4d.LIZLLL.putAll(data.LIZLLL);
                        c592100N4bLIZ.LIZJ(stage, c592120N4d);
                    }
                } else {
                    c592100N4bLIZ.LIZ.LIZJ.put(stage, data);
                    c592100N4bLIZ.LIZJ(stage, data);
                    c592100N4bLIZ.LIZIZ();
                }
            }
        }
    }
}
