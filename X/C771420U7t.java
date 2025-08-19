package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKDefaultApplyGenericTemplateAction;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKProcessorApplyGenericTemplateAction;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771420U7t {
    public final LifecycleOwner LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final CreationData LIZJ;
    public final Map<String, AbstractC771430U7u> LIZLLL;

    public final ArrayList<TrackChangeInfo> LIZIZ(C771070U6k config) {
        ArrayList<TrackChangeInfo> arrayListLIZJ;
        Intrinsics.checkNotNullParameter(config, "config");
        AbstractC771430U7u abstractC771430U7u = (AbstractC771430U7u) ((LinkedHashMap) this.LIZLLL).get(config.LIZJ.LIZIZ.getData().getUuid());
        if (abstractC771430U7u != null && (arrayListLIZJ = abstractC771430U7u.LIZJ()) != null) {
            this.LIZLLL.remove(config.LIZJ.LIZIZ.getData().getUuid());
            return arrayListLIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CKTemplateApplyManager removeTemplate by default, lastApplyAction=");
        sb.append(abstractC771430U7u);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ.LJIIJ(config.LIZIZ, null, config.LIZJ.LIZ);
    }

    public final void LIZ(C771410U7s config, InterfaceC1879230ytS callback) {
        AbstractC771430U7u cKProcessorApplyGenericTemplateAction;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        List<C0U82> list = config.LJI;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0U82) it.next()).LIZIZ);
            }
        }
        C1879050ytA c1879050ytA = new C1879050ytA(config.LIZJ, config.LIZLLL.LIZ, config.LIZ, arrayList);
        if (!((Boolean) config.LJII.getValue()).booleanValue() && !((Boolean) config.LJIIIIZZ.getValue()).booleanValue() && !((Boolean) config.LJIIJ.getValue()).booleanValue()) {
            cKProcessorApplyGenericTemplateAction = new CKDefaultApplyGenericTemplateAction(c1879050ytA, callback, this.LIZJ, config.LIZLLL.LIZJ);
        } else {
            cKProcessorApplyGenericTemplateAction = new CKProcessorApplyGenericTemplateAction(c1879050ytA, callback, this.LIZ, this.LIZIZ, this.LIZJ, config);
        }
        this.LIZLLL.put(config.LIZLLL.LIZIZ.getData().getUuid(), cKProcessorApplyGenericTemplateAction);
        cKProcessorApplyGenericTemplateAction.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CKTemplateApplyManager applyTemplate ");
        sb.append(this.LIZLLL.size());
        C545170LJo.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C771420U7t(LifecycleOwner lifeOwner, Function1<? super String, Unit> toastFun, CreationData creationData) {
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        Intrinsics.checkNotNullParameter(toastFun, "toastFun");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = lifeOwner;
        this.LIZIZ = toastFun;
        this.LIZJ = creationData;
        this.LIZLLL = new LinkedHashMap();
    }
}
