package X;

import android.os.Parcel;
import com.bytedance.ruler.model.RuleModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C720202kn {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C723602lL LIZ(Parcel parcel, String str, String str2, Map<String, RuleModel> map) {
        boolean z;
        if (parcel.readInt() == 1) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        int i = parcel.readInt();
        if (i != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                String string = parcel.readString();
                if (string == null) {
                    Intrinsics.throwNpe();
                }
                arrayList2.add(string);
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                RuleModel ruleModel = (RuleModel) ((LinkedHashMap) map).get(it.next());
                if (ruleModel != null) {
                    RuleModel ruleModel2 = new RuleModel(null, null, null, null, 0, null, 8191);
                    C719302ke.LIZ(ruleModel2, ruleModel);
                    ruleModel2.j = str;
                    ruleModel2.k = str2;
                    int i3 = ruleModel2.h;
                    if (i3 == 2 || i3 == 1 || i3 == 0) {
                        arrayList.add(ruleModel2);
                    }
                }
            }
        }
        return new C723602lL(str, z, arrayList);
    }
}
