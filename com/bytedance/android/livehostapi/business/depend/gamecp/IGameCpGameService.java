package com.bytedance.android.livehostapi.business.depend.gamecp;

import X.InterfaceC1986307jW;
import android.content.Context;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public interface IGameCpGameService {
    void openExternalBrowser(Context context, String str, String str2);

    void openLiveMiniPlay(Context context, String str, Map<String, ? extends Object> map, Function0<Unit> function0, Function0<Unit> function02);

    void openMiniApp(int i, String str, boolean z, String str2, String str3, Integer num, InterfaceC1986307jW interfaceC1986307jW);

    void preloadInteractGame(String str, String str2, Function0<Unit> function0, Function0<Unit> function02);

    void preloadMiniGame(String str);
}
