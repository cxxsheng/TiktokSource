package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895730zK4 {
    public static final WeakHashMap<CKGenericTemplateModel, AVMusic> LIZ = new WeakHashMap<>();
    public static final WeakHashMap<CKGenericTemplateModel, AVMusic> LIZIZ = new WeakHashMap<>();

    public static final AVMusic LIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        AVMusic aVMusic;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        WeakHashMap<CKGenericTemplateModel, AVMusic> weakHashMap = LIZIZ;
        synchronized (weakHashMap) {
            aVMusic = weakHashMap.get(cKGenericTemplateModel);
        }
        return aVMusic;
    }

    public static final AVMusic LIZIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        AVMusic aVMusic;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        WeakHashMap<CKGenericTemplateModel, AVMusic> weakHashMap = LIZ;
        synchronized (weakHashMap) {
            aVMusic = weakHashMap.get(cKGenericTemplateModel);
        }
        return aVMusic;
    }

    public static final void LIZJ(CKGenericTemplateModel cKGenericTemplateModel, AVMusic aVMusic) {
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        WeakHashMap<CKGenericTemplateModel, AVMusic> weakHashMap = LIZIZ;
        synchronized (weakHashMap) {
            weakHashMap.put(cKGenericTemplateModel, aVMusic);
        }
    }
}
