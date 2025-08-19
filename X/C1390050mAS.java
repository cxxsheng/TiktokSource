package X;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.EcAssetPreviewScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.VerticalViewPager;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcPhotoItemPreviewScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcVideoItemPreviewScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390050mAS extends ScenePageAdapter {
    public final AbstractC2274651Dts a;
    public final InterfaceC383480Etz b;
    public final long c;
    public AbstractC2201941Azt d;
    public final int e;
    public final List<C528780Khl> f;
    public Function0<Unit> g;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.f).size();
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public final AbstractC1390060mAT getItem(int i) {
        if (((ArrayList) this.f).size() - i <= this.e) {
            this.g.invoke();
        }
        C528780Khl c528780Khl = (C528780Khl) ((ArrayList) this.f).get(i);
        if (c528780Khl.LJII()) {
            return new EcVideoItemPreviewScene(c528780Khl, this.b, this.c);
        }
        return new EcPhotoItemPreviewScene(c528780Khl, this.c);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        AbstractC1390060mAT abstractC1390060mAT = (AbstractC1390060mAT) object;
        int i = 0;
        for (C528780Khl c528780Khl : this.f) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C528780Khl c528780Khl2 = c528780Khl;
            if (Intrinsics.areEqual(c528780Khl2.LIZIZ, abstractC1390060mAT.a.LIZIZ)) {
                abstractC1390060mAT.a = c528780Khl2;
                return i;
            }
            i = i2;
        }
        return -2;
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(container, "container");
        int id = container.getId();
        if (id != -1) {
            String str = ((C528780Khl) ((ArrayList) this.f).get(i)).LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("android:switcher:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            VerticalViewPager verticalViewPager = (VerticalViewPager) container;
            AbstractC1390060mAT abstractC1390060mAT = (AbstractC1390060mAT) this.a.findSceneByTag(strRelease);
            if (abstractC1390060mAT != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EcAssetPreviewSceneAdapter instantiateItem1: viewPager: ");
                sb2.append(verticalViewPager);
                sb2.append(", scene: ");
                sb2.append(abstractC1390060mAT);
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                LJJ(verticalViewPager, abstractC1390060mAT, i);
                this.a.show(abstractC1390060mAT);
                return abstractC1390060mAT;
            }
            AbstractC1390060mAT item = getItem(i);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("EcAssetPreviewSceneAdapter instantiateItem2: viewPager: ");
            sb3.append(verticalViewPager);
            sb3.append(", scene: ");
            sb3.append(item);
            C501180JeL.LIZ(StringBuilderCache.release(sb3));
            LJJ(verticalViewPager, item, i);
            this.a.add(id, item, strRelease);
            return item;
        }
        "ViewPager should have view id before use ScenePageAdapter".toString();
        throw new IllegalArgumentException("ViewPager should have view id before use ScenePageAdapter");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1390050mAS(EcAssetPreviewScene groupScene, InterfaceC383480Etz ecVideoInfoFetcher, long j) {
        super(groupScene);
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(ecVideoInfoFetcher, "ecVideoInfoFetcher");
        this.a = groupScene;
        this.b = ecVideoInfoFetcher;
        this.c = j;
        this.e = 4;
        this.f = new ArrayList();
        this.g = AFLambdaS327S0000000_29.get$arr$(383);
    }

    public final void LJJ(VerticalViewPager verticalViewPager, AbstractC1390060mAT abstractC1390060mAT, int i) {
        if (this.d == null && verticalViewPager.getCurrentItem() == i) {
            this.d = abstractC1390060mAT;
        }
        if (abstractC1390060mAT == this.d) {
            if (abstractC1390060mAT.getUserVisibleHint()) {
                abstractC1390060mAT.setUserVisibleHint(false);
            }
            abstractC1390060mAT.setUserVisibleHint(true);
        } else {
            if (!abstractC1390060mAT.getUserVisibleHint()) {
                return;
            }
            abstractC1390060mAT.setUserVisibleHint(false);
        }
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        AbstractC2201941Azt abstractC2201941Azt;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (object instanceof AbstractC1390060mAT) {
            abstractC2201941Azt = (AbstractC2201941Azt) object;
        } else {
            abstractC2201941Azt = null;
        }
        AbstractC2201941Azt abstractC2201941Azt2 = this.d;
        if (abstractC2201941Azt != abstractC2201941Azt2) {
            if (abstractC2201941Azt2 != null) {
                Intrinsics.checkNotNull(abstractC2201941Azt2);
                abstractC2201941Azt2.setUserVisibleHint(false);
            }
            if (abstractC2201941Azt != null) {
                abstractC2201941Azt.setUserVisibleHint(true);
            }
            this.d = abstractC2201941Azt;
        }
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        try {
            C501180JeL.LIZ("EcAssetPreviewSceneAdapter destroyItem: " + object);
            super.destroyItem(container, i, object);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.pre2.ui.vie4.eca6", "desit", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C501180JeL.LIZIZ("EcAssetPreviewSceneAdapter destroyItem: " + object + ", message: " + e.getMessage());
        }
    }
}
