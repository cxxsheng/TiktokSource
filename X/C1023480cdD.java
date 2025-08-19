package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.exp.FTFeedGetFromVMExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FTFeedModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023480cdD extends QViewModel {
    public static final /* synthetic */ int c = 0;
    public FTFeedModel a;
    public final C982203lx<C1023490cdE> b = new C982203lx<>();

    public final List<FamiliarFeed> H60(FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFamiliarFeedItems, scene: ");
        sb.append(scene.getBusiness());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        if (((Boolean) FTFeedGetFromVMExp.LIZ.getValue()).booleanValue()) {
            C1023490cdE value = this.b.getValue();
            if (value != null) {
                return value.LIZ;
            }
            return null;
        }
        FTFeedModel fTFeedModel = this.a;
        if (fTFeedModel != null) {
            return fTFeedModel.getItems();
        }
        return null;
    }

    public final List<Aweme> ct(FTFeedCRUDScene scene) {
        List<FamiliarFeed> items;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAwemeItems, scene: ");
        sb.append(scene.getBusiness());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        if (((Boolean) FTFeedGetFromVMExp.LIZ.getValue()).booleanValue()) {
            C1023490cdE value = this.b.getValue();
            if (value != null) {
                return value.LIZIZ;
            }
            return null;
        }
        FTFeedModel fTFeedModel = this.a;
        if (fTFeedModel != null && (items = fTFeedModel.getItems()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFlowFeed) it.next()).getAweme());
            }
            return arrayList;
        }
        return null;
    }

    public final boolean Nf0(String str, FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByAid, aid: ");
        sb.append(str);
        sb.append(", scene: ");
        sb.append(scene.getBusiness());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FTFeedModel fTFeedModel = this.a;
        if (fTFeedModel != null) {
            return fTFeedModel.LJLL(str);
        }
        return false;
    }

    public final void Zk1(FTFeedCRUDScene scene, List<FamiliarFeed> list) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setItems, scene: ");
        sb.append(scene.getBusiness());
        sb.append(", size = ");
        ArrayList arrayList = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFlowFeed) it.next()).getAweme());
            }
        }
        this.b.LIZ(new C1023490cdE(scene, list, arrayList));
    }

    public final void Yk1(String str, boolean z, boolean z2, FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByUid, uid: ");
        sb.append(str);
        sb.append(", notifyListRefresh: ");
        sb.append(z);
        sb.append(", deleteRecUserBigCard: ");
        sb.append(z2);
        sb.append(", scene: ");
        sb.append(scene.getBusiness());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FTFeedModel fTFeedModel = this.a;
        if (fTFeedModel != null) {
            fTFeedModel.LLD(str, z, z2);
        }
    }

    public final boolean gt0(Aweme aweme, int i, int i2, FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceAweme, position: ");
        sb.append(i);
        sb.append(", feedType: ");
        sb.append(i2);
        sb.append(", scene: ");
        sb.append(scene.getBusiness());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FTFeedModel fTFeedModel = this.a;
        if (fTFeedModel != null) {
            return fTFeedModel.LL(i, i2, aweme);
        }
        return false;
    }

    public final void rN(Aweme aweme, int i, int i2, FTFeedCRUDScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertAweme, position: ");
        sb.append(i);
        sb.append(", feedType: ");
        sb.append(i2);
        sb.append(", scene: ");
        sb.append(scene.getBusiness());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FTFeedModel fTFeedModel = this.a;
        if (fTFeedModel != null) {
            fTFeedModel.LJLZ(i, i2, aweme);
        }
    }
}
