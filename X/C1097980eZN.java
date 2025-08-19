package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.davinciresource.DavinciResource;
import com.ss.ugc.android.davinciresource.jni.DAVLogLevel;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerListener;

/* renamed from: X.0eZN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097980eZN {
    public static final /* synthetic */ int LIZ = 0;

    static {
        DavinciResource davinciResource = DavinciResource.INSTANCE;
        davinciResource.setLogLevel(DAVLogLevel.LEVEL_VERBOSE);
        davinciResource.setLogger(new DAVLoggerListener() { // from class: X.0eZM
            @Override // com.ss.ugc.android.davinciresource.jni.DAVLoggerListener
            public final void onLog(DAVLogLevel dAVLogLevel, String str) {
                int i;
                if (dAVLogLevel == null) {
                    i = -1;
                } else {
                    i = C1097940eZJ.LIZ[dAVLogLevel.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    int i2 = C1097980eZN.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("DAVResource:");
                                    sb.append(str);
                                    StringBuilderCache.release(sb);
                                    return;
                                }
                                int i3 = C1097980eZN.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("DAVResource:");
                                sb2.append(str);
                                StringBuilderCache.release(sb2);
                                return;
                            }
                            int i4 = C1097980eZN.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DAVResource:");
                            sb3.append(str);
                            StringBuilderCache.release(sb3);
                            return;
                        }
                        int i5 = C1097980eZN.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DAVResource:");
                        sb4.append(str);
                        StringBuilderCache.release(sb4);
                        return;
                    }
                    int i6 = C1097980eZN.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("DAVResource:");
                    sb5.append(str);
                    StringBuilderCache.release(sb5);
                    return;
                }
                int i7 = C1097980eZN.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("DAVResource:");
                sb6.append(str);
                StringBuilderCache.release(sb6);
            }
        });
    }
}
