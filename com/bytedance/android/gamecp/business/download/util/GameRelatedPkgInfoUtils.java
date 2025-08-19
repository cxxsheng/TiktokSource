package com.bytedance.android.gamecp.business.download.util;

import X.C1791170wbQ;
import X.C1791180wbR;
import X.C1791200wbT;
import X.C1791220wbV;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class GameRelatedPkgInfoUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, GameRelatePackageSource source, String str, List list, Map map) {
        Intrinsics.checkNotNullParameter(source, "source");
        LIZ(context, str, source, list, new ALambdaS508S0200000_35(map, (Map<String, String>) source, (GameRelatePackageSource) 12));
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [T, io.reactivex.disposables.Disposable] */
    public static void LIZ(final Context context, String str, GameRelatePackageSource source, final List list, Function1 onResult) {
        Pair pair;
        int iIntValue;
        int iIntValue2;
        final String str2;
        Integer numLIZIZ;
        Integer numLIZ;
        int iIntValue3;
        int iIntValue4;
        Integer numLIZIZ2;
        Integer numLIZ2;
        int iIntValue5;
        int iIntValue6;
        Integer numLIZIZ3;
        Integer numLIZ3;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (context != null && str != null && str.length() != 0) {
            C1791180wbR value = new SettingKey<C1791180wbR>() { // from class: X.0wbS
                {
                    new C1791180wbR(false, null, null, null);
                    new C1791180wbR(false, null, null, null);
                }
            }.getValue();
            if (!value.LIZIZ()) {
                onResult.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("if_eqry_bag_success", "fail"), TuplesKt.to("eqry_bag_fail_reason", "eqry_switch_off")));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("game_relate_pkg_");
            sb.append(str);
            final String strRelease = StringBuilderCache.release(sb);
            if (C1791220wbV.LIZIZ(strRelease, CollectionsKt__CollectionsJVMKt.listOf(new Pair(1, 1)))) {
                onResult.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("if_eqry_bag_success", "fail"), TuplesKt.to("eqry_bag_fail_reason", "eqry_many_times")));
                return;
            }
            int i = C1791200wbT.LIZ[source.ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        C1791170wbQ c1791170wbQLIZ = value.LIZ();
                        if (c1791170wbQLIZ != null && (numLIZ3 = c1791170wbQLIZ.LIZ()) != null) {
                            iIntValue5 = numLIZ3.intValue();
                        } else {
                            iIntValue5 = 1;
                        }
                        Integer numValueOf = Integer.valueOf(iIntValue5);
                        C1791170wbQ c1791170wbQLIZ2 = value.LIZ();
                        if (c1791170wbQLIZ2 != null && (numLIZIZ3 = c1791170wbQLIZ2.LIZIZ()) != null) {
                            iIntValue6 = numLIZIZ3.intValue();
                        } else {
                            iIntValue6 = -1;
                        }
                        pair = new Pair(numValueOf, Integer.valueOf(iIntValue6));
                        str2 = "game_relate_pkg_cloud_game";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    C1791170wbQ c1791170wbQLIZJ = value.LIZJ();
                    if (c1791170wbQLIZJ != null && (numLIZ2 = c1791170wbQLIZJ.LIZ()) != null) {
                        iIntValue3 = numLIZ2.intValue();
                    } else {
                        iIntValue3 = 1;
                    }
                    Integer numValueOf2 = Integer.valueOf(iIntValue3);
                    C1791170wbQ c1791170wbQLIZJ2 = value.LIZJ();
                    if (c1791170wbQLIZJ2 != null && (numLIZIZ2 = c1791170wbQLIZJ2.LIZIZ()) != null) {
                        iIntValue4 = numLIZIZ2.intValue();
                    } else {
                        iIntValue4 = 1;
                    }
                    pair = new Pair(numValueOf2, Integer.valueOf(iIntValue4));
                    str2 = "game_relate_pkg_promote_detail";
                }
            } else {
                C1791170wbQ c1791170wbQLIZLLL = value.LIZLLL();
                if (c1791170wbQLIZLLL != null && (numLIZ = c1791170wbQLIZLLL.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 1;
                }
                Integer numValueOf3 = Integer.valueOf(iIntValue);
                C1791170wbQ c1791170wbQLIZLLL2 = value.LIZLLL();
                if (c1791170wbQLIZLLL2 != null && (numLIZIZ = c1791170wbQLIZLLL2.LIZIZ()) != null) {
                    iIntValue2 = numLIZIZ.intValue();
                } else {
                    iIntValue2 = 1;
                }
                pair = new Pair(numValueOf3, Integer.valueOf(iIntValue2));
                str2 = "game_relate_pkg_promote_icon";
            }
            if (((Number) pair.getFirst()).intValue() > 0 && ((Number) pair.getSecond()).intValue() >= 0 && C1791220wbV.LIZIZ(str2, CollectionsKt__CollectionsJVMKt.listOf(pair))) {
                onResult.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("if_eqry_bag_success", "fail"), TuplesKt.to("eqry_bag_fail_reason", "eqry_many_times")));
                return;
            } else if (list != null && !list.isEmpty()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = Observable.create(new ObservableOnSubscribe() { // from class: X.05NU
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<String>> emitter) throws IllegalAccessException, InstantiationException {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        List<String> list2 = list;
                        Context context2 = context;
                        ArrayList arrayList = new ArrayList();
                        for (T t2 : list2) {
                            if (ToolUtils.isInstalledApp(context2, (String) t2)) {
                                arrayList.add(t2);
                            }
                        }
                        C1791220wbV.LIZ(strRelease);
                        C1791220wbV.LIZ(str2);
                        emitter.onNext(arrayList);
                    }
                }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new ALambdaS476S0200000_3(objectRef, (Ref.ObjectRef<Disposable>) onResult, (Function1<? super Map<String, String>, Unit>) 0), 9));
                return;
            } else {
                onResult.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("if_eqry_bag_success", "no_bag_eqry"), TuplesKt.to("if_have_bag", "no_bag_eqry")));
                return;
            }
        }
        onResult.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("if_eqry_bag_success", "fail"), TuplesKt.to("eqry_bag_fail_reason", "other_error")));
    }
}
