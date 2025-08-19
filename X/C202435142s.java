package X;

import android.text.TextUtils;
import androidx.core.util.Predicate;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.List;

/* renamed from: X.142s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202435142s<T> implements Predicate {
    public final /* synthetic */ C0IS5 LIZ;

    public C202435142s(C0IS5 c0is5) {
        this.LIZ = c0is5;
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate and(Predicate predicate) {
        return Predicate.CC.$default$and(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate negate() {
        return Predicate.CC.$default$negate(this);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate or(Predicate predicate) {
        return Predicate.CC.$default$or(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        SchemaInfo schemaInfo = (SchemaInfo) obj;
        List<String> listLIZ = this.LIZ.LIZ();
        if (listLIZ != null) {
            String location = schemaInfo.getLocation();
            if (!TextUtils.isEmpty(location) && listLIZ.contains(location)) {
                return true;
            }
        }
        List<String> listLIZIZ = this.LIZ.LIZIZ();
        if (listLIZIZ != null) {
            String enterPosition = schemaInfo.getEnterPosition();
            if (!TextUtils.isEmpty(enterPosition) && listLIZIZ.contains(enterPosition)) {
                return true;
            }
        }
        List<String> listLIZJ = this.LIZ.LIZJ();
        if (listLIZJ != null) {
            String scene = schemaInfo.getScene();
            if (!TextUtils.isEmpty(scene) && listLIZJ.contains(scene)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
