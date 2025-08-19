package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435700nM5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public long LJI;
    public final List<Integer> LJII;
    public final List<C1435850nMK> LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public ILiveEffectComposerManager.EffectInstanceType LJIIL;
    public int LJIILIIL;

    public final List<Integer> LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final ILiveEffectComposerManager.EffectInstanceType LIZJ() {
        return this.LJIIL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<C1435850nMK> LJ() {
        return this.LJIIIIZZ;
    }

    public final long LJFF() {
        return this.LJI;
    }

    public final boolean LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveComposerNode(panel='");
        sb.append(this.LIZ);
        sb.append("', effectId='");
        sb.append(this.LIZIZ);
        sb.append("', resourceId='");
        sb.append(this.LIZJ);
        sb.append("', path='");
        sb.append(this.LIZLLL);
        sb.append("', isWithoutFace=");
        sb.append(this.LJ);
        sb.append(", isHighCost=");
        sb.append(this.LJFF);
        sb.append(", updateTime=");
        sb.append(this.LJI);
        sb.append(", coexistGroup=");
        sb.append(this.LJII);
        sb.append(", tagList=");
        sb.append(this.LJIIIIZZ);
        sb.append(", use=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1435700nM5(C1435700nM5 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        ArrayList arrayList = new ArrayList();
        this.LJII = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.LJIIIIZZ = arrayList2;
        this.LJIIJJI = "";
        this.LJIIL = ILiveEffectComposerManager.EffectInstanceType.DEFAULT;
        this.LIZ = node.LIZ;
        this.LIZIZ = node.LIZIZ;
        this.LIZJ = node.LIZJ;
        this.LIZLLL = node.LIZLLL;
        this.LJ = node.LJ;
        this.LJFF = node.LJFF;
        this.LJI = node.LJI;
        this.LJIIIZ = node.LJIIIZ;
        arrayList.addAll(node.LJII);
        List<C1435850nMK> list = node.LJIIIIZZ;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1435850nMK node2 : list) {
            if (LiveEffectSettings.LIVE_EFFECT_ENABLE_COMPOSER_TAG_NODE_DEEP_COPY.getValue().booleanValue()) {
                Intrinsics.checkNotNullParameter(node2, "node");
                C1435850nMK c1435850nMK = new C1435850nMK(node2.LIZ);
                c1435850nMK.LIZIZ = node2.LIZIZ;
                node2 = c1435850nMK;
            }
            arrayList3.add(node2);
        }
        arrayList2.addAll(arrayList3);
        this.LJIIL = node.LJIIL;
        this.LJIILIIL = node.LJIILIIL;
    }

    public C1435700nM5(String panel, String effectId, long j, String resourceId, String path, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIJJI = "";
        this.LJIIL = ILiveEffectComposerManager.EffectInstanceType.DEFAULT;
        this.LIZ = panel;
        this.LIZIZ = effectId;
        this.LIZJ = resourceId;
        this.LIZLLL = path;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = j;
    }
}
