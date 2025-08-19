package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.shortvideo.model.BehaviorType;
import com.ss.android.ugc.aweme.shortvideo.model.PublishBehaviorModel;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EA {
    public final List<PublishBehaviorModel> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final C18E1 LJI;

    public final C18E5 LIZ(String str, Function1<? super PublishBehaviorModel, Boolean> function1) {
        Object next;
        boolean z;
        Iterator<T> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (function1.invoke(next).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        boolean z2 = true;
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        for (Object obj : this.LIZ) {
            PublishBehaviorModel publishBehaviorModel = (PublishBehaviorModel) obj;
            if (Intrinsics.areEqual(publishBehaviorModel.getStage(), str) && (publishBehaviorModel.getType() == BehaviorType.SUCCESS || publishBehaviorModel.getType() == BehaviorType.FAILED)) {
                if (obj == null) {
                    z2 = false;
                }
                if (z || z2) {
                    return null;
                }
                return new C18E5(str);
            }
        }
        z2 = false;
        if (z) {
        }
        return null;
    }

    public C18EA(String publishId, List<PublishBehaviorModel> source) {
        Object obj;
        Object next;
        boolean z;
        PublishBehaviorModel publishBehaviorModelPrevious;
        C18E1 c18e1LIZ;
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        Iterator<T> it = source.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((PublishBehaviorModel) next).getStage(), "CP")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        boolean zAreEqual = Intrinsics.areEqual(publishId, GeckoXAdapter.INVALID_BUCKET_ID);
        this.LIZJ = zAreEqual;
        this.LIZLLL = Intrinsics.areEqual(publishId, "-2");
        this.LJ = ((PublishBehaviorModel) CollectionsKt___CollectionsKt.first((List) this.LIZ)).getTimeStamp();
        this.LJFF = ((PublishBehaviorModel) CollectionsKt___CollectionsKt.last((List) this.LIZ)).getTimeStamp();
        if (zAreEqual) {
            c18e1LIZ = new C18E3(this.LIZ.get(0).getCode(), this.LIZ.get(0).getStage());
        } else if (!z) {
            c18e1LIZ = C18E6.LIZIZ;
        } else {
            Iterator<T> it2 = this.LIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                PublishBehaviorModel publishBehaviorModel = (PublishBehaviorModel) next2;
                if (Intrinsics.areEqual(publishBehaviorModel.getStage(), "CA") && publishBehaviorModel.getType() == BehaviorType.SUCCESS) {
                    if (next2 != null) {
                        c18e1LIZ = C18E7.LIZIZ;
                    }
                }
            }
            List<PublishBehaviorModel> list = this.LIZ;
            ListIterator<PublishBehaviorModel> listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    publishBehaviorModelPrevious = listIterator.previous();
                    if (publishBehaviorModelPrevious.getType() == BehaviorType.FAILED) {
                        break;
                    }
                } else {
                    publishBehaviorModelPrevious = null;
                    break;
                }
            }
            PublishBehaviorModel publishBehaviorModel2 = publishBehaviorModelPrevious;
            if (publishBehaviorModel2 != null) {
                if (Intrinsics.areEqual(publishBehaviorModel2.getStage(), "UP") && Intrinsics.areEqual(publishBehaviorModel2.getCode(), "-39995")) {
                    Iterator<T> it3 = this.LIZ.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        PublishBehaviorModel publishBehaviorModel3 = (PublishBehaviorModel) next3;
                        if (Intrinsics.areEqual(publishBehaviorModel3.getStage(), "SN") && publishBehaviorModel3.getType() == BehaviorType.FAILED) {
                            obj = next3;
                            break;
                        }
                    }
                    PublishBehaviorModel publishBehaviorModel4 = (PublishBehaviorModel) obj;
                    if (publishBehaviorModel4 == null) {
                        c18e1LIZ = new C18E4("CONFLICT");
                    } else {
                        c18e1LIZ = new C18E3(publishBehaviorModel4.getCode(), publishBehaviorModel4.getStage());
                    }
                } else {
                    c18e1LIZ = new C18E3(publishBehaviorModel2.getCode(), publishBehaviorModel2.getStage());
                }
            } else {
                c18e1LIZ = LIZ("SN", AFLambdaS403S0000000_44.get$arr$(154));
                if (c18e1LIZ == null && (c18e1LIZ = LIZ("AK", AFLambdaS403S0000000_44.get$arr$(155))) == null && (c18e1LIZ = LIZ("UP", AFLambdaS403S0000000_44.get$arr$(156))) == null && (c18e1LIZ = LIZ("CA", AFLambdaS403S0000000_44.get$arr$(157))) == null) {
                    c18e1LIZ = new C18E4("UNKNOW");
                }
            }
        }
        this.LJI = c18e1LIZ;
    }
}
