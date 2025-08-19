package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.PublishDataPrefetchSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758540TiT implements InterfaceC758620Tib {
    public static final C758540TiT LIZ = new C758540TiT();
    public static C758550TiU LIZIZ;
    public static final C758370TiC LIZJ;
    public static String LIZLLL;

    public static boolean LIZLLL() {
        return ((Boolean) PublishDataPrefetchSwitch.LIZ.getValue()).booleanValue();
    }

    static {
        C1783510wP4 c1783510wP4 = C758640Tid.LIZ;
        LIZJ = new C758370TiC("PublishDataPrefetchManager");
        LIZLLL = "";
    }

    public final void LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        C758370TiC c758370TiC = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelPrefetch: ");
        sb.append(creationData.getEditContextModel().getCreationId());
        c758370TiC.LIZ(StringBuilderCache.release(sb));
        C758550TiU c758550TiULIZIZ = LIZIZ(creationData);
        if (c758550TiULIZIZ != null) {
            c758550TiULIZIZ.LIZ(creationData);
        }
    }

    public final synchronized C758550TiU LIZIZ(CreationData targetCreationData) {
        if (!LIZLLL()) {
            return null;
        }
        C758550TiU c758550TiU = LIZIZ;
        if (c758550TiU != null) {
            Intrinsics.checkNotNullParameter(targetCreationData, "targetCreationData");
            if (!c758550TiU.LIZJ.get() && TextUtils.equals(c758550TiU.LIZ.getEditContextModel().getCreationId(), targetCreationData.getEditContextModel().getCreationId())) {
                C758550TiU c758550TiU2 = LIZIZ;
                Intrinsics.checkNotNull(c758550TiU2);
                return c758550TiU2;
            }
        }
        C758550TiU c758550TiU3 = LIZIZ;
        if (c758550TiU3 != null) {
            c758550TiU3.LIZ(targetCreationData);
        }
        C758550TiU c758550TiU4 = new C758550TiU(targetCreationData);
        LIZIZ = c758550TiU4;
        Intrinsics.checkNotNull(c758550TiU4);
        return c758550TiU4;
    }

    public final List<AbstractC758630Tic> LIZJ(CreationData creationData) {
        Object obj;
        if (creationData == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C758370TiC c758370TiC = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPrefetchData: ");
        sb.append(creationData.getEditContextModel().getCreationId());
        c758370TiC.LIZ(StringBuilderCache.release(sb));
        C758550TiU c758550TiULIZIZ = LIZIZ(creationData);
        if (c758550TiULIZIZ != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = c758550TiULIZIZ.LIZIZ.iterator();
            while (it.hasNext()) {
                AbstractC758560TiV abstractC758560TiV = (AbstractC758560TiV) it.next();
                synchronized (abstractC758560TiV.LIZLLL) {
                    obj = abstractC758560TiV.LIZIZ;
                    if (obj == null) {
                        obj = null;
                    }
                }
                if (obj instanceof C758600TiZ) {
                    arrayList.add(((C758600TiZ) obj).LIZ);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC758620Tib
    public void onEditPageEvent(CreationData creationData, AbstractC758520TiR event) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(event, "event");
        C758370TiC c758370TiC = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEditPageEvent: ");
        sb.append(creationData.getEditContextModel().getCreationId());
        sb.append(',');
        sb.append(event);
        c758370TiC.LIZ(StringBuilderCache.release(sb));
        C758550TiU c758550TiULIZIZ = LIZIZ(creationData);
        if (c758550TiULIZIZ != null) {
            c758550TiULIZIZ.onEditPageEvent(creationData, event);
        }
    }
}
