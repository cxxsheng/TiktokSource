package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.aweme.downloader.EnableEffectReadyCheckSkipLruBeauty;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392050mDg {
    public final C0GDR LIZ;
    public final C1391850mDM LIZIZ;
    public final C1391890mDQ LIZJ;
    public final RenamedArrayMap<String, Boolean> LIZLLL;
    public final Map<String, Boolean> LJ;
    public final Map<String, Boolean> LJFF;
    public final Map<String, Boolean> LJI;
    public final Lazy LJII;

    public final PrioritySerialTaskScheduler<C1392120mDn, Void> LIZLLL() {
        return (PrioritySerialTaskScheduler) this.LJII.getValue();
    }

    public final boolean LJ(C1391640mD1 beautyBean) {
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        if (4 == LIZJ(beautyBean)) {
            return true;
        }
        return false;
    }

    public final synchronized void LIZ(C1391640mD1 c1391640mD1) {
        this.LIZLLL.put(c1391640mD1.LIZ.getEffectId(), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(List<C1391640mD1> beautyBeans) {
        Intrinsics.checkNotNullParameter(beautyBeans, "beautyBeans");
        if (!beautyBeans.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(beautyBeans, 10));
            Iterator<T> it = beautyBeans.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1392120mDn((C1391640mD1) it.next()));
            }
            PrioritySerialTaskScheduler<C1392120mDn, Void> prioritySerialTaskSchedulerLIZLLL = LIZLLL();
            prioritySerialTaskSchedulerLIZLLL.getClass();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next != null) {
                    prioritySerialTaskSchedulerLIZLLL.LJIILIIL.add(next);
                }
            }
        }
    }

    public final int LIZJ(C1391640mD1 beautyBean) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        if (C700900RUn.LIZ(beautyBean.LIZ.getEffectId()) >= 0) {
            synchronized (this) {
                zAreEqual = Intrinsics.areEqual(this.LIZLLL.get(beautyBean.LIZ.getEffectId()), Boolean.TRUE);
            }
            if (zAreEqual) {
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreFetchBeautyData-Step already cache，name=");
                sb.append(beautyBean.LIZ.getName());
                sb.append("， uiState=");
                sb.append(beautyBean.LJ.LJIIIIZZ);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                return 4;
            }
            if (((Boolean) EnableEffectReadyCheckSkipLruBeauty.LIZ.getValue()).booleanValue()) {
                this.LIZ.LJIIL(beautyBean.LIZ);
            }
            C700960RUt c700960RUt = C700960RUt.LIZ;
            C0GDR c0gdr = this.LIZ;
            Map<String, Boolean> map = this.LJFF;
            Map<String, Boolean> map2 = this.LJ;
            Map<String, Boolean> map3 = this.LJI;
            Effect effect = beautyBean.LIZ;
            c700960RUt.getClass();
            boolean zLIZ = C700960RUt.LIZ(c0gdr, map, map2, map3, "inner", effect);
            if (zLIZ) {
                LIZ(beautyBean);
            }
            InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PreFetchBeautyData-Step name=");
            sb2.append(beautyBean.LIZ.getName());
            sb2.append(",isReady=");
            sb2.append(zLIZ);
            CKBeautyLog.LIZ(StringBuilderCache.release(sb2));
            if (zLIZ) {
                return 4;
            }
            if (!LIZLLL().LJI(new C1392120mDn(beautyBean)) && !LIZLLL().LJFF(new C1392120mDn(beautyBean))) {
                return 2;
            }
            return 8;
        }
        return 4;
    }

    public static void LIZIZ(C1392050mDg c1392050mDg, C1392120mDn beautyDownload) {
        c1392050mDg.getClass();
        Intrinsics.checkNotNullParameter(beautyDownload, "beautyDownload");
        c1392050mDg.LIZLLL().LIZLLL(beautyDownload, null);
    }

    public final void LJI(C1392120mDn beautyDownload, C1FSY<C1392120mDn, Void> callback) {
        Intrinsics.checkNotNullParameter(beautyDownload, "beautyDownload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PrioritySerialTaskScheduler.LJIIIIZZ(LIZLLL(), beautyDownload, callback);
    }

    public C1392050mDg(C1391850mDM abConfig, C1391890mDQ providerConfig, C0GDR effectDownloader) {
        Intrinsics.checkNotNullParameter(effectDownloader, "effectDownloader");
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        this.LIZ = effectDownloader;
        this.LIZIZ = abConfig;
        this.LIZJ = providerConfig;
        this.LIZLLL = new RenamedArrayMap<>();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 243));
    }
}
