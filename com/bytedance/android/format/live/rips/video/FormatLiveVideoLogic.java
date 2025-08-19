package com.bytedance.android.format.live.rips.video;

import X.C1681040tjn;
import X.C777140UTt;
import X.InterfaceC1662260tFV;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveVideoLogic extends BasicRipsLogic<C777140UTt> {
    public static InterfaceC1662260tFV innerPlayer;
    public static final C1681040tjn Companion = new C1681040tjn();
    public static final HashMap<String, InterfaceC1662260tFV> playerPool = new HashMap<>();
    public static String curSelectedPlayId = "";
    public static String curSelectedPlayKey = "";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveVideoLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
