package X;

import com.bytedance.ilasdk.jni.ABSettingManager;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ScanScene;
import com.bytedance.ilasdk.jni.ScanTaskConfig;
import com.bytedance.ilasdk.jni.ShortSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867690yaq extends ScanTaskConfig {
    public final Set<ModelType> LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1867690yaq(ScanScene scanScene) {
        super(scanScene);
        Intrinsics.checkNotNullParameter(scanScene, "scanScene");
        this.LIZ = new LinkedHashSet();
    }

    public final void LIZIZ(boolean z) {
        if (ABSettingManager.instance().EnableABReversal()) {
            z = false;
        }
        setSave_db_(z);
    }

    public final void LIZ(ModelType... modelType) {
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        int length = modelType.length;
        int i = 0;
        while (i < length) {
            ModelType modelType2 = modelType[i];
            i++;
            this.LIZ.add(modelType2);
        }
        Set<ModelType> set = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<ModelType> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(Short.valueOf((short) it.next().swigValue()));
        }
        setModel_type_(new ShortSet(arrayList));
    }
}
