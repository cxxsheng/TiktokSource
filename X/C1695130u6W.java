package X;

import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695130u6W {
    public final Aweme LIZ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final C1695160u6Z LIZ() {
        boolean zLJIIL;
        boolean zContains;
        boolean zLJIIIZ;
        boolean zLJIILIIL;
        AbstractC1694160u4x c1694190u50;
        SeriesStructV2 seriesStructV2;
        List<Integer> list;
        Aweme aweme = this.LIZ;
        final C1695140u6X c1695140u6X = new C1695140u6X(aweme);
        boolean zLIZ = false;
        if (aweme != null) {
            zLJIIL = C1693080u3D.LJIIL(aweme);
        } else {
            zLJIIL = false;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(FreeBox.TYPE, Boolean.TRUE);
        boolean z = true;
        if (aweme != null && aweme.isSeriesAweme() && (seriesStructV2 = aweme.seriesInfo) != null && (list = seriesStructV2.seriesPaidTypeList) != null) {
            zContains = list.contains(5);
        } else {
            zContains = false;
        }
        pairArr[1] = TuplesKt.to("insert", Boolean.valueOf(zContains));
        if (aweme != null) {
            zLJIIIZ = C1692490u2G.LIZIZ.LJIIIZ(aweme);
        } else {
            zLJIIIZ = false;
        }
        pairArr[2] = TuplesKt.to("play_ahead", Boolean.valueOf(zLJIIIZ));
        if (aweme != null) {
            zLJIILIIL = C1691500u0f.LIZIZ.LJIILIIL(aweme);
        } else {
            zLJIILIIL = false;
        }
        pairArr[3] = TuplesKt.to("vmember", Boolean.valueOf(zLJIILIIL));
        if (zLJIIL || aweme == null || (!C1693080u3D.LIZJ(aweme) && !C1693080u3D.LJIIJ(aweme))) {
            z = false;
        }
        pairArr[4] = TuplesKt.to("iaa", Boolean.valueOf(z));
        pairArr[5] = TuplesKt.to("new_iaa_insert", Boolean.valueOf(zLJIIL));
        if (aweme != null) {
            zLIZ = C1695170u6a.LIZ(aweme);
        }
        pairArr[6] = TuplesKt.to("iap", Boolean.valueOf(zLIZ));
        AbstractC1694160u4x c1695180u6b = null;
        for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) pairArr)) {
            String str = (String) pair.getFirst();
            switch (str.hashCode()) {
                case 104009:
                    if (str.equals("iaa") && ((Boolean) pair.getSecond()).booleanValue()) {
                        c1694190u50 = new C1694190u50(this.LIZ, c1695180u6b);
                        break;
                    }
                    break;
                case 104024:
                    if (str.equals("iap") && ((Boolean) pair.getSecond()).booleanValue()) {
                        c1694190u50 = new C1694200u51(this.LIZ, c1695180u6b);
                        break;
                    }
                    break;
                case 3151468:
                    if (!str.equals(FreeBox.TYPE)) {
                        continue;
                    } else if (((Boolean) pair.getSecond()).booleanValue()) {
                        c1695180u6b = new C1695180u6b(null);
                    }
                case 313564526:
                    if (str.equals("new_iaa_insert") && ((Boolean) pair.getSecond()).booleanValue()) {
                        c1694190u50 = new C1695190u6c(this.LIZ, c1695180u6b);
                        break;
                    }
                    break;
                case 568449680:
                    if (str.equals("vmember") && ((Boolean) pair.getSecond()).booleanValue()) {
                        c1694190u50 = new C1694170u4y(this.LIZ, c1695180u6b);
                        break;
                    }
                    break;
                case 1908960502:
                    if (str.equals("play_ahead") && ((Boolean) pair.getSecond()).booleanValue()) {
                        c1694190u50 = new C1694210u52(this.LIZ, c1695180u6b);
                        break;
                    }
                    break;
            }
            c1695180u6b = c1694190u50;
        }
        final Aweme aweme2 = this.LIZ;
        return new C1695160u6Z(c1695180u6b, new InterfaceC1695210u6e(aweme2, c1695140u6X) { // from class: X.0u6V
            public final Aweme LIZ;
            public AbstractC1694160u4x LIZIZ;

            @Override // X.InterfaceC1695210u6e
            public final Map<String, String> LIZ() {
                String type;
                Map<String, String> map;
                Pair[] pairArr2 = new Pair[1];
                AbstractC1694160u4x abstractC1694160u4x = this.LIZIZ;
                if (abstractC1694160u4x == null || (type = abstractC1694160u4x.getType()) == null) {
                    type = "";
                }
                pairArr2[0] = TuplesKt.to("ce_item_pany_type", type);
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr2);
                AbstractC1694160u4x abstractC1694160u4x2 = this.LIZIZ;
                if (abstractC1694160u4x2 != null) {
                    map = abstractC1694160u4x2.getParamsMap();
                } else {
                    map = new HashMap<>();
                }
                mapHashMapOf.putAll(map);
                return mapHashMapOf;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            {
                Intrinsics.checkNotNullParameter(c1695140u6X, "config");
                this.LIZ = aweme2;
                Iterator<T> it = c1695140u6X.LIZ().iterator();
                while (it.hasNext()) {
                    Pair pair2 = (Pair) it.next();
                    String str2 = (String) pair2.getFirst();
                    switch (str2.hashCode()) {
                        case -1183792455:
                            if (!str2.equals("insert") || !((Boolean) pair2.getSecond()).booleanValue()) {
                                break;
                            } else {
                                final AbstractC1694160u4x abstractC1694160u4x = this.LIZIZ;
                                this.LIZIZ = new C1695180u6b(abstractC1694160u4x) { // from class: X.0u6d
                                    @Override // X.C1695180u6b, X.AbstractC1694160u4x, X.InterfaceC1694180u4z
                                    public final String description() {
                                        return "insert";
                                    }
                                };
                                break;
                            }
                        case 104009:
                            if (!str2.equals("iaa") || !((Boolean) pair2.getSecond()).booleanValue()) {
                                break;
                            } else {
                                this.LIZIZ = new C1694190u50(this.LIZ, this.LIZIZ);
                                break;
                            }
                        case 104024:
                            if (!str2.equals("iap") || !((Boolean) pair2.getSecond()).booleanValue()) {
                                break;
                            } else {
                                this.LIZIZ = new C1694200u51(this.LIZ, this.LIZIZ);
                                break;
                            }
                            break;
                        case 3151468:
                            if (!str2.equals(FreeBox.TYPE) || !((Boolean) pair2.getSecond()).booleanValue()) {
                                break;
                            } else {
                                this.LIZIZ = new C1695180u6b(null);
                                break;
                            }
                            break;
                        case 313564526:
                            if (!str2.equals("new_iaa_insert") || !((Boolean) pair2.getSecond()).booleanValue()) {
                                break;
                            } else {
                                this.LIZIZ = new C1695190u6c(this.LIZ, this.LIZIZ);
                                break;
                            }
                        case 568449680:
                            if (!str2.equals("vmember") || !((Boolean) pair2.getSecond()).booleanValue()) {
                                break;
                            } else {
                                this.LIZIZ = new C1694170u4y(this.LIZ, this.LIZIZ);
                                break;
                            }
                            break;
                        case 1908960502:
                            if (!str2.equals("play_ahead") || !((Boolean) pair2.getSecond()).booleanValue()) {
                                break;
                            } else {
                                this.LIZIZ = new C1694210u52(this.LIZ, this.LIZIZ);
                                break;
                            }
                            break;
                    }
                }
            }
        });
    }

    public C1695130u6W(Aweme aweme) {
        this.LIZ = aweme;
    }
}
