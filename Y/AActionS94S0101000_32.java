package Y;

import X.C1486800ogV;
import X.C1643820sll;
import X.C1643830slm;
import X.C1650010svk;
import X.C1650630swk;
import X.C17ZJ;
import X.C17ZK;
import X.InterfaceC1650740swv;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.RevenueImageUrlService;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AActionS94S0101000_32 implements Action {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS94S0101000_32 aActionS94S0101000_32) {
        GiftListRepo giftListRepo = GiftListRepo.LIZ;
        List list = (List) aActionS94S0101000_32.l0;
        giftListRepo.getClass();
        C1643820sll.LIZIZ(aActionS94S0101000_32.i1, GiftListRepo.LIZJ(list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public static final void run$0(AActionS94S0101000_32 aActionS94S0101000_32) {
        String uri;
        Object next;
        ?? EmptyList;
        List<IGift> gifts;
        Object objLJFF = null;
        if (GiftPreloadSettingsKt.LIZIZ().LIZLLL()) {
            if (aActionS94S0101000_32.i1 == 3) {
                Iterator it = ((List) aActionS94S0101000_32.l0).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((IGiftPage) next).getPageType() == 1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IGiftPage iGiftPage = (IGiftPage) next;
                if (iGiftPage != null && (gifts = iGiftPage.getGifts()) != null) {
                    EmptyList = new ArrayList();
                    for (Object obj : gifts) {
                        if (((IGift) obj).isDisplayedOnPanel()) {
                            EmptyList.add(obj);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C1643820sll.LIZIZ(aActionS94S0101000_32.i1, EmptyList);
            }
        } else {
            GiftListRepo giftListRepo = GiftListRepo.LIZ;
            List list = (List) aActionS94S0101000_32.l0;
            giftListRepo.getClass();
            C1643820sll.LIZIZ(aActionS94S0101000_32.i1, GiftListRepo.LIZJ(list));
        }
        int i = aActionS94S0101000_32.i1;
        if (i == 2 || i == 13) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1650010svk.class);
            }
            C1650010svk c1650010svk = (C1650010svk) objLJFF;
            if (c1650010svk != null) {
                List giftPages = (List) aActionS94S0101000_32.l0;
                Intrinsics.checkNotNullParameter(giftPages, "giftPages");
                RevenueImageUrlService revenueImageUrlService = (RevenueImageUrlService) C1486800ogV.LIZ(RevenueImageUrlService.class);
                if (revenueImageUrlService.a.size() <= 12) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : giftPages) {
                        if (((IGiftPage) obj2).getDisplay()) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((IGiftPage) it2.next()).getGifts());
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        IImageModel image = ((IGift) it3.next()).getImage();
                        if (image != null && (uri = image.getUri()) != null) {
                            arrayList3.add(uri);
                        }
                    }
                    revenueImageUrlService.a.addAll(arrayList3);
                }
                C17ZK.j4.getClass();
                if (C17ZJ.LIZ() == null && !c1650010svk.a.isAnchor()) {
                    HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
                    GiftPreloadManager.LIZIZ(new C1643830slm(giftPages));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS94S0101000_32(int i, int i2, List<? extends IGiftPage> list) {
        this.$t = list;
        this.i1 = i;
        this.l0 = i2;
    }
}
