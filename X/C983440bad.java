package X;

import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983440bad {
    public final HashMap<Integer, WeakReference<Fragment>> LIZ = new HashMap<>();

    public final List<Fragment> LIZIZ() {
        Collection<WeakReference<Fragment>> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((Reference) obj).get() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Reference) it.next()).get());
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    public final Fragment LIZ(InterfaceC973680bKt grouponContext, C983450bae c983450bae) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(grouponContext, "grouponContext");
        if (c983450bae != null) {
            WeakReference<Fragment> weakReference = this.LIZ.get(Integer.valueOf(c983450bae.LIZ));
            if (weakReference != null) {
                fragment = weakReference.get();
            } else {
                fragment = null;
            }
            C970840bGJ c970840bGJ = GrouponFeedUsingSaasExperiment.LIZ;
            if (GrouponFeedUsingSaasExperiment.LIZ(c983450bae.LJIIIIZZ)) {
                if (fragment != null && !fragment.isAdded()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("use cache ");
                    sb.append(c983450bae.LIZ);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    return fragment;
                }
                String msg2 = String.valueOf(c983450bae.LIZ);
                Intrinsics.checkNotNullParameter(msg2, "msg");
                C984530bcO c984530bcO = new C984530bcO();
                c984530bcO.AV(grouponContext, c983450bae);
                this.LIZ.put(Integer.valueOf(c983450bae.LIZ), new WeakReference<>(c984530bcO));
                FeedTab.RECOMMEND.getTabId();
                return c984530bcO;
            }
            if (fragment != null && !fragment.isAdded()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("use cache ");
                sb2.append(c983450bae.LIZ);
                String msg3 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg3, "msg");
                return fragment;
            }
            String msg4 = String.valueOf(c983450bae.LIZ);
            Intrinsics.checkNotNullParameter(msg4, "msg");
            C984510bcM c984510bcM = new C984510bcM();
            c984510bcM.xV(grouponContext, c983450bae);
            this.LIZ.put(Integer.valueOf(c983450bae.LIZ), new WeakReference<>(c984510bcM));
            FeedTab.RECOMMEND.getTabId();
            return c984510bcM;
        }
        C970840bGJ c970840bGJ2 = GrouponFeedUsingSaasExperiment.LIZ;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
            C984530bcO c984530bcO2 = new C984530bcO();
            c984530bcO2.AV(grouponContext, new C983450bae(-1, "默认", false, false, nearbyPageType, false, null, null, null, 261884));
            return c984530bcO2;
        }
        C984510bcM c984510bcM2 = new C984510bcM();
        c984510bcM2.xV(grouponContext, new C983450bae(-1, "默认", false, false, nearbyPageType, false, null, null, null, 261884));
        return c984510bcM2;
    }
}
