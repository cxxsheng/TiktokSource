package com.bytedance.android.livesdk.gecko.offline;

import X.C1098430ea6;
import X.C1098440ea7;
import X.InterfaceC1098420ea5;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import java.io.File;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class OfflineFactory {
    public static final OfflineFactory INSTANCE = new OfflineFactory();
    public static final ArrayList<InterfaceC1098420ea5> LIZ;
    public static final C1098440ea7 LIZIZ;
    public static final C1098430ea6 LIZJ;

    static {
        ArrayList<InterfaceC1098420ea5> arrayList = new ArrayList<>();
        LIZ = arrayList;
        LIZIZ = new C1098440ea7(arrayList);
        LIZJ = new C1098430ea6(arrayList);
        arrayList.add(new InterfaceC1098420ea5() { // from class: X.0g7Y
            @Override // X.InterfaceC1098420ea5
            public final File LIZ(String key) {
                String filePath;
                Intrinsics.checkNotNullParameter(key, "key");
                ResourceInfo resourceInfoLoadSyncOnlyGecko = OfflineResourceClient.INSTANCE.loadSyncOnlyGecko(key);
                if (resourceInfoLoadSyncOnlyGecko != null && (filePath = resourceInfoLoadSyncOnlyGecko.getFilePath()) != null) {
                    return new File(filePath);
                }
                return null;
            }
        });
    }

    public final File getBigFile(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1098440ea7 c1098440ea7 = LIZIZ;
        c1098440ea7.getClass();
        return (File) c1098440ea7.LIZIZ(key);
    }

    public final Pair<String, String> getLottieFile(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1098430ea6 c1098430ea6 = LIZJ;
        c1098430ea6.getClass();
        return (Pair) c1098430ea6.LIZIZ(key);
    }
}
