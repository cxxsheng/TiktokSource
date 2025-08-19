package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;
import X.InterfaceC19630111kO;
import android.content.Context;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public interface IGameCpGameService extends C0PEI {
    void openExternalBrowser(Context context, String str, String str2);

    void openLiveMiniPlay(Context context, String str, Map<String, ? extends Object> map, Function0<Unit> function0, Function0<Unit> function02);

    void openMiniApp(int i, String str, boolean z, String str2, String str3, Integer num, InterfaceC19630111kO interfaceC19630111kO, Map<String, String> map);

    void preloadInteractGame(String str, String str2, Function0<Unit> function0, Function0<Unit> function02);

    void preloadMiniGame(String str);

    public static final class DefaultImpls {
        public static /* synthetic */ void openMiniApp$default(IGameCpGameService iGameCpGameService, int i, String str, boolean z, String str2, String str3, Integer num, InterfaceC19630111kO interfaceC19630111kO, Map map, int i2, Object obj) {
            InterfaceC19630111kO interfaceC19630111kO2 = interfaceC19630111kO;
            if (obj == null) {
                Map map2 = null;
                if ((i2 & 64) != 0) {
                    interfaceC19630111kO2 = null;
                }
                if ((i2 & 128) == 0) {
                    map2 = map;
                }
                iGameCpGameService.openMiniApp(i, str, z, str2, str3, num, interfaceC19630111kO2, map2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openMiniApp");
        }
    }
}
