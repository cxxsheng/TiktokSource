package com.bytedance.android.live.screenrotate.config;

import X.AnonymousClass0307;
import X.C04L5;
import X.C07N6;
import X.C07R0;
import X.C07VR;
import android.content.res.Configuration;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.screenrotation.config.FoldType;
import com.bytedance.android.live.screenrotate.rotate.ScreenRotateContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ConfigChangeHandler implements C04L5 {
    public static final ConfigChangeHandler LIZ = new ConfigChangeHandler();
    public static final Map<C07N6, Disposable> LIZIZ = new ConcurrentHashMap();

    public static void LIZJ(DataCenter dataCenter, C07N6 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ScreenRotateContext.Companion companion = ScreenRotateContext.i;
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(action, 144);
        companion.getClass();
        ScreenRotateContext.Companion.LIZJ(null, dataCenter, aLambdaS887S0100000_3);
    }

    public static Disposable LIZIZ(final DataCenter dataCenter, final C07N6 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ScreenRotateContext.Companion companion = ScreenRotateContext.i;
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(action, 142);
        companion.getClass();
        Disposable disposable = (Disposable) ScreenRotateContext.Companion.LIZJ(null, dataCenter, aLambdaS887S0100000_3);
        if (disposable == null) {
            Disposable disposableLIZ = Disposables.LIZ(new Action() { // from class: com.bytedance.android.live.screenrotate.config.ConfigChangeHandler$registerOnConfigChanged$4
                @Override // io.reactivex.functions.Action
                public final void run() {
                    ScreenRotateContext.Companion companion2 = ScreenRotateContext.i;
                    DataCenter dataCenter2 = dataCenter;
                    ALambdaS887S0100000_3 aLambdaS887S0100000_32 = new ALambdaS887S0100000_3(action, 143);
                    companion2.getClass();
                    ScreenRotateContext.Companion.LIZJ(null, dataCenter2, aLambdaS887S0100000_32);
                }
            });
            Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
            return disposableLIZ;
        }
        return disposable;
    }

    @Override // X.C04L5
    public final void LIZ(DataCenter dataCenter, Configuration newConfig) {
        Collection collectionEmptyList;
        Map<C07N6, Disposable> mapS01;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigChange， newConfig:");
        sb.append(newConfig);
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
        C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
        Set setKeySet = ((ConcurrentHashMap) LIZIZ).keySet();
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZIZ = ScreenRotateContext.Companion.LIZIZ(dataCenter);
        if (c07vrLIZIZ == null || (mapS01 = c07vrLIZIZ.S01()) == null || (collectionEmptyList = mapS01.keySet()) == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (C07N6 c07n6 : SetsKt___SetsKt.plus(setKeySet, (Iterable) collectionEmptyList)) {
            c07n6.LIZ(newConfig);
            FoldType.Companion.getClass();
            Boolean.valueOf(FoldScreenUtils.LJFF()).booleanValue();
            Integer numValueOf = Integer.valueOf(FoldScreenUtils.LIZ());
            int iIntValue = numValueOf.intValue();
            Map<Integer, String> map = AnonymousClass0307.LIZIZ;
            boolean zContains = map.keySet().contains(Integer.valueOf(iIntValue));
            String str = null;
            if (zContains) {
                int iIntValue2 = numValueOf.intValue();
                SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onConfigChange， 折叠屏状态:");
                Integer numValueOf2 = Integer.valueOf(iIntValue2);
                if (numValueOf2 != null) {
                    str = map.get(Integer.valueOf(numValueOf2.intValue()));
                }
                sb2.append(str);
                simpleAlogArgsBuilder2.LIZJ(StringBuilderCache.release(sb2));
                C07R0.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                c07n6.LIZIZ(iIntValue2);
            }
        }
    }
}
