package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* renamed from: X.0p9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504850p9c {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final IDLXBridgeMethod.Access LIZ(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -977423767:
                    if (str.equals("public")) {
                        return IDLXBridgeMethod.Access.PUBLIC;
                    }
                    break;
                case -906273929:
                    if (str.equals("secure")) {
                        return IDLXBridgeMethod.Access.SECURE;
                    }
                    break;
                case -608539730:
                    if (str.equals("protected")) {
                        return IDLXBridgeMethod.Access.PROTECT;
                    }
                    break;
                case -314497661:
                    if (str.equals("private")) {
                        return IDLXBridgeMethod.Access.PRIVATE;
                    }
                    break;
                case -309012785:
                    if (str.equals("protect")) {
                        return IDLXBridgeMethod.Access.PROTECT;
                    }
                    break;
            }
        }
        return IDLXBridgeMethod.Access.PUBLIC;
    }
}
