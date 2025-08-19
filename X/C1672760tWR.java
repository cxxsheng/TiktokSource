package X;

import android.os.Handler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.QConfigImpl;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672760tWR {
    public static volatile String LIZ;
    public static InterfaceC1672800tWV LIZIZ;
    public static QConfig LIZJ;
    public static Boolean LIZLLL;
    public static Boolean LJ;

    public static QConfig LIZ() {
        QConfig qConfigLJIIJJI;
        if (LIZJ == null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(QConfig.class, false);
            if (serviceFromMap != null) {
                qConfigLJIIJJI = (QConfig) serviceFromMap;
            } else {
                qConfigLJIIJJI = QConfigImpl.LJIIJJI();
            }
            if (qConfigLJIIJJI == null) {
                qConfigLJIIJJI = new QConfig() { // from class: X.01Ro
                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final Handler LIZIZ() {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final boolean LIZLLL() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final boolean LJII() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final int LJIIIIZZ() {
                        return -1;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final boolean LJIIIZ() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final boolean LJIIJ() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final String channel() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final InterfaceC1672800tWV LJFF() {
                        return new InterfaceC1672800tWV() { // from class: X.01Rp
                            @Override // X.InterfaceC1672800tWV
                            public final int LIZ() {
                                return 5000;
                            }

                            @Override // X.InterfaceC1672800tWV
                            public final int LIZIZ() {
                                return 5000;
                            }

                            @Override // X.InterfaceC1672800tWV
                            public final void LIZJ(C1278240jG7 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.InterfaceC1672800tWV
                            public final void openMonitor() {
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final InterfaceC816060Vt3 LJI() {
                        return new InterfaceC816060Vt3() { // from class: X.01Rn
                            @Override // X.InterfaceC816060Vt3
                            public final int LIZ() {
                                return 1;
                            }

                            @Override // X.InterfaceC816060Vt3
                            public final Set<String> LIZIZ() {
                                return new LinkedHashSet();
                            }

                            @Override // X.InterfaceC816060Vt3
                            public final Set<String> LIZJ() {
                                return new LinkedHashSet();
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
                    public final void LJ(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }
                };
            }
            LIZJ = qConfigLJIIJJI;
        }
        return LIZJ;
    }

    public static InterfaceC1672800tWV LIZIZ() {
        InterfaceC1672800tWV interfaceC1672800tWVLJFF;
        if (LIZIZ == null) {
            QConfig qConfigLIZ = LIZ();
            if (qConfigLIZ != null) {
                interfaceC1672800tWVLJFF = qConfigLIZ.LJFF();
            } else {
                interfaceC1672800tWVLJFF = null;
            }
            LIZIZ = interfaceC1672800tWVLJFF;
        }
        return LIZIZ;
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        QConfig qConfigLIZ = LIZ();
        if (qConfigLIZ != null) {
            qConfigLIZ.LJ(msg);
        }
    }
}
