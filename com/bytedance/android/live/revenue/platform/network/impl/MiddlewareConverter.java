package com.bytedance.android.live.revenue.platform.network.impl;

import X.AbstractC21067417Pp;
import X.C21067617Pr;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MiddlewareConverter {
    public final List<AbstractC21067417Pp> LIZ;
    public final List<AbstractC21067417Pp> LIZIZ;
    public Pair<? extends MiddlewarePriority, Boolean> LIZJ;
    public final C21067617Pr LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes37.dex */
    public static final class MiddlewarePriority {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MiddlewarePriority[] $VALUES;
        public static final MiddlewarePriority Platform;
        public static final MiddlewarePriority Self;

        public static EnumEntries<MiddlewarePriority> getEntries() {
            return $ENTRIES;
        }

        public static MiddlewarePriority[] values() {
            return (MiddlewarePriority[]) $VALUES.clone();
        }

        static {
            MiddlewarePriority middlewarePriority = new MiddlewarePriority("Self", 0);
            Self = middlewarePriority;
            MiddlewarePriority middlewarePriority2 = new MiddlewarePriority("Platform", 1);
            Platform = middlewarePriority2;
            MiddlewarePriority[] middlewarePriorityArr = {middlewarePriority, middlewarePriority2};
            $VALUES = middlewarePriorityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(middlewarePriorityArr);
        }

        public static MiddlewarePriority valueOf(String str) {
            return (MiddlewarePriority) Enum.valueOf(MiddlewarePriority.class, str);
        }

        public MiddlewarePriority(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MiddlewareConverter(List<? extends AbstractC21067417Pp> selfMiddlewareList, List<? extends AbstractC21067417Pp> platformMiddleWareList, C21067617Pr originRequest) {
        MiddlewarePriority first;
        Boolean second;
        MiddlewarePriority first2;
        Intrinsics.checkNotNullParameter(selfMiddlewareList, "selfMiddlewareList");
        Intrinsics.checkNotNullParameter(platformMiddleWareList, "platformMiddleWareList");
        Intrinsics.checkNotNullParameter(originRequest, "originRequest");
        this.LIZ = selfMiddlewareList;
        this.LIZIZ = platformMiddleWareList;
        String str = originRequest.LIZ;
        Iterator it = platformMiddleWareList.iterator();
        while (true) {
            if (it.hasNext()) {
                AbstractC21067417Pp abstractC21067417Pp = (AbstractC21067417Pp) it.next();
                MiddlewarePriority middlewarePriority = MiddlewarePriority.Platform;
                if (abstractC21067417Pp.LJIIJ() != null) {
                    Pair<? extends MiddlewarePriority, Boolean> pair = this.LIZJ;
                    if (pair != null) {
                        first2 = pair.getFirst();
                    } else {
                        first2 = null;
                    }
                    if (first2 == middlewarePriority) {
                        Pair<? extends MiddlewarePriority, Boolean> pair2 = this.LIZJ;
                        if (!Intrinsics.areEqual(pair2 != null ? pair2.getSecond() : null, abstractC21067417Pp.LJIIJ())) {
                            "same priority middleware has more than one [enablePB] values".toString();
                            throw new IllegalStateException("same priority middleware has more than one [enablePB] values");
                        }
                    }
                    Boolean boolLJIIJ = abstractC21067417Pp.LJIIJ();
                    if (boolLJIIJ != null) {
                        this.LIZJ = TuplesKt.to(middlewarePriority, Boolean.valueOf(boolLJIIJ.booleanValue()));
                    }
                }
            } else {
                for (AbstractC21067417Pp abstractC21067417Pp2 : selfMiddlewareList) {
                    MiddlewarePriority middlewarePriority2 = MiddlewarePriority.Self;
                    if (abstractC21067417Pp2.LJIIJ() != null) {
                        Pair<? extends MiddlewarePriority, Boolean> pair3 = this.LIZJ;
                        if (pair3 != null) {
                            first = pair3.getFirst();
                        } else {
                            first = null;
                        }
                        if (first == middlewarePriority2) {
                            Pair<? extends MiddlewarePriority, Boolean> pair4 = this.LIZJ;
                            if (pair4 != null) {
                                second = pair4.getSecond();
                            } else {
                                second = null;
                            }
                            if (!Intrinsics.areEqual(second, abstractC21067417Pp2.LJIIJ())) {
                                "same priority middleware has more than one [enablePB] values".toString();
                                throw new IllegalStateException("same priority middleware has more than one [enablePB] values");
                            }
                        }
                        Boolean boolLJIIJ2 = abstractC21067417Pp2.LJIIJ();
                        if (boolLJIIJ2 != null) {
                            this.LIZJ = TuplesKt.to(middlewarePriority2, Boolean.valueOf(boolLJIIJ2.booleanValue()));
                        }
                    }
                }
                List<AbstractC21067417Pp> list = this.LIZ;
                for (AbstractC21067417Pp abstractC21067417Pp3 : this.LIZIZ) {
                    MiddlewarePriority middlewarePriority3 = MiddlewarePriority.Self;
                    abstractC21067417Pp3.LJIIIZ(str, originRequest.LIZ);
                    abstractC21067417Pp3.LJIILIIL(str, originRequest);
                }
                for (AbstractC21067417Pp abstractC21067417Pp4 : list) {
                    MiddlewarePriority middlewarePriority4 = MiddlewarePriority.Self;
                    abstractC21067417Pp4.LJIIIZ(str, originRequest.LIZ);
                    abstractC21067417Pp4.LJIILIIL(str, originRequest);
                }
                Map mutableMap = MapsKt__MapsKt.toMutableMap(originRequest.LIZIZ);
                Map<String, String> map = originRequest.LIZJ;
                Map<String, String> map2 = originRequest.LIZLLL;
                JsonObject jsonObject = originRequest.LJI;
                Pair<? extends MiddlewarePriority, Boolean> pair5 = this.LIZJ;
                if (pair5 != null && pair5.getSecond().booleanValue()) {
                    mutableMap.put("response-format", "protobuf");
                }
                this.LIZLLL = new C21067617Pr(str, mutableMap, map, map2, originRequest.LJ, originRequest.LJFF, jsonObject);
                if (originRequest.LJI != null && (!originRequest.LIZLLL.isEmpty())) {
                    throw new IllegalArgumentException("cannot add field when contentType is application/json");
                }
                return;
            }
        }
    }
}
