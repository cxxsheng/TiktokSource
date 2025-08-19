package X;

import com.bytedance.applog.priority.original.Model$EventType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681219mR {
    public final CopyOnWriteArrayList<C21680919mO> LIZ;
    public boolean LIZIZ;
    public Set<String> LIZJ;
    public Set<Model$EventType> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C21681219mR(CopyOnWriteArrayList<C21680919mO> groups) {
        Model$EventType model$EventType;
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.LIZ = groups;
        if (!groups.isEmpty()) {
            this.LIZJ = new LinkedHashSet();
            this.LIZLLL = new LinkedHashSet();
            Iterator<C21680919mO> it = groups.iterator();
            while (it.hasNext()) {
                C21680919mO next = it.next();
                for (String alias : next.a.LJI) {
                    Model$EventType model$EventType2 = Model$EventType.V3;
                    if (Intrinsics.areEqual(alias, model$EventType2.getAlias())) {
                        Set<Model$EventType> set = this.LIZLLL;
                        if (set != null) {
                            set.add(model$EventType2);
                        }
                        if (!this.LIZIZ) {
                            C02GQ c02gq = next.a.LJFF;
                            if (c02gq != null) {
                                Set<String> set2 = c02gq.LIZ;
                                if (set2.contains("*")) {
                                    this.LIZIZ = true;
                                    Set<String> set3 = this.LIZJ;
                                    if (set3 != null) {
                                        set3.clear();
                                    }
                                } else {
                                    for (String str : set2) {
                                        Set<String> set4 = this.LIZJ;
                                        if (set4 != null) {
                                            set4.add(str);
                                        }
                                    }
                                }
                                HashMap<String, List<List<String>>> map = c02gq.LIZIZ;
                                if (map.containsKey("*")) {
                                    this.LIZIZ = true;
                                    Set<String> set5 = this.LIZJ;
                                    if (set5 != null) {
                                        set5.clear();
                                    }
                                } else {
                                    Set<String> setKeySet = map.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet, "this.keys");
                                    for (Object e : setKeySet) {
                                        Set<String> set6 = this.LIZJ;
                                        if (set6 != 0) {
                                            Intrinsics.checkNotNullExpressionValue(e, "e");
                                            set6.add(e);
                                        }
                                    }
                                }
                                HashMap<String, List<HashMap<String, String>>> map2 = c02gq.LIZJ;
                                if (map2.containsKey("*")) {
                                    this.LIZIZ = true;
                                    Set<String> set7 = this.LIZJ;
                                    if (set7 != null) {
                                        set7.clear();
                                    }
                                } else {
                                    Set<String> setKeySet2 = map2.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet2, "this.keys");
                                    for (Object e2 : setKeySet2) {
                                        Set<String> set8 = this.LIZJ;
                                        if (set8 != 0) {
                                            Intrinsics.checkNotNullExpressionValue(e2, "e");
                                            set8.add(e2);
                                        }
                                    }
                                }
                            } else {
                                this.LIZIZ = true;
                            }
                        }
                    } else {
                        Set<Model$EventType> set9 = this.LIZLLL;
                        if (set9 != null) {
                            Model$EventType.Companion.getClass();
                            Intrinsics.checkNotNullParameter(alias, "alias");
                            Model$EventType[] model$EventTypeArrValues = Model$EventType.values();
                            int length = model$EventTypeArrValues.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    model$EventType = model$EventTypeArrValues[i];
                                    String alias2 = model$EventType.getAlias();
                                    Locale ROOT = Locale.ROOT;
                                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                    String lowerCase = alias.toLowerCase(ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                                    if (Intrinsics.areEqual(alias2, lowerCase)) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                } else {
                                    model$EventType = Model$EventType.Unknown;
                                    break;
                                }
                            }
                            set9.add(model$EventType);
                        }
                    }
                }
            }
        }
    }
}
