package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0OUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624490OUq implements InterfaceC624450OUm {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final Set<InterfaceC624530OUu> LIZJ;
    public final C624510OUs LIZLLL;
    public final FragmentManager LJ;

    @Override // X.InterfaceC624450OUm
    public final void clear() {
        ECLogService.INSTANCE.tag("LiveHover").i("Clear fragmentLifecycleCallback");
        FragmentManager fragmentManager = this.LJ;
        if (fragmentManager != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(this.LIZLLL);
        }
        ((ArrayList) this.LIZIZ).clear();
        this.LIZJ.clear();
    }

    public static String LIZIZ(Fragment fragment) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(fragment.getClass()).getSimpleName());
        sb.append('@');
        sb.append(fragment.hashCode());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0OUs, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    public C624490OUq(Context context) {
        List<String> listListOf;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (!eCLiveABUtils.getEC_LIVE_CARD_ADAPTATION_WHITE_LIST().isEmpty()) {
            listListOf = eCLiveABUtils.getEC_LIVE_CARD_ADAPTATION_WHITE_LIST();
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"NewLiveProfileDialogFragment", "AnchorV4Fragment", "LivePromotionListFragment", "SkuFragment", "SkuPanelOptimizeFragment", "SkuYataFragment", "BuyNowFragment", "BuyNowHalfScreenDialogFragment"});
        }
        this.LIZ = listListOf;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new LinkedHashSet();
        ?? r3 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0OUs
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentViewDestroyed(fm, f);
                this.a.getClass();
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveHover");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment ");
                sb.append(f.getClass().getSimpleName());
                sb.append(" view destroyed");
                eCLoggerTag.i(StringBuilderCache.release(sb));
                if (((ArrayList) this.a.LIZIZ).contains(C624490OUq.LIZIZ(f))) {
                    if (((ArrayList) this.a.LIZIZ).size() == 1) {
                        Iterator<InterfaceC624530OUu> it = this.a.LIZJ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZIZ(C624490OUq.LIZ(f));
                        }
                    }
                    if (((ArrayList) this.a.LIZIZ).size() >= 1) {
                        C624490OUq c624490OUq = this.a;
                        Iterator<InterfaceC624530OUu> it2 = c624490OUq.LIZJ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LJIIL(((ArrayList) c624490OUq.LIZIZ).size(), ((ArrayList) c624490OUq.LIZIZ).size() - 1, C624490OUq.LIZ(f));
                        }
                    }
                    ((ArrayList) this.a.LIZIZ).remove(C624490OUq.LIZIZ(f));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentCreated(fm, f, bundle);
                this.a.getClass();
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveHover");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment ");
                sb.append(f.getClass().getSimpleName());
                sb.append(" created");
                eCLoggerTag.i(StringBuilderCache.release(sb));
                List<String> list = this.a.LIZ;
                String simpleName = Reflection.getOrCreateKotlinClass(f.getClass()).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                if (list.contains(simpleName)) {
                    if (((ArrayList) this.a.LIZIZ).isEmpty()) {
                        Iterator<InterfaceC624530OUu> it = this.a.LIZJ.iterator();
                        while (it.hasNext()) {
                            it.next().LJIIIIZZ(C624490OUq.LIZ(f));
                        }
                    }
                    C624490OUq c624490OUq = this.a;
                    Iterator<InterfaceC624530OUu> it2 = c624490OUq.LIZJ.iterator();
                    while (it2.hasNext()) {
                        it2.next().LJIIL(((ArrayList) c624490OUq.LIZIZ).size(), ((ArrayList) c624490OUq.LIZIZ).size() + 1, C624490OUq.LIZ(f));
                    }
                    ((ArrayList) this.a.LIZIZ).add(C624490OUq.LIZIZ(f));
                }
            }
        };
        this.LIZLLL = r3;
        FragmentManager supportFragmentManager = 0;
        supportFragmentManager = 0;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        this.LJ = supportFragmentManager;
        ECLogService.INSTANCE.tag("LiveHover").i("Register fragmentLifecycleCallback");
        if (supportFragmentManager != 0) {
            supportFragmentManager.registerFragmentLifecycleCallbacks(r3, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r1.equals("SkuPanelOptimizeFragment") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r1.equals("SkuFragment") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r1.equals("BuyNowFragment") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r1.equals("BuyNowHalfScreenDialogFragment") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        return com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType.SKU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        return com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType.ORDER;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r1.equals("SkuYataFragment") == false) goto L6;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType LIZ(androidx.fragment.app.Fragment r1) {
        /*
            java.lang.Class r0 = r1.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r1 = r0.getSimpleName()
            if (r1 == 0) goto L15
            int r0 = r1.hashCode()
            switch(r0) {
                case -1807828061: goto L45;
                case -1253443897: goto L3c;
                case -1227194112: goto L33;
                case -979616147: goto L2a;
                case -686543500: goto L21;
                case 601195138: goto L18;
                default: goto L15;
            }
        L15:
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType r0 = com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType.OTHERS
            return r0
        L18:
            java.lang.String r0 = "SkuYataFragment"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L50
            goto L15
        L21:
            java.lang.String r0 = "SkuPanelOptimizeFragment"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L50
            goto L15
        L2a:
            java.lang.String r0 = "SkuFragment"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L50
            goto L15
        L33:
            java.lang.String r0 = "BuyNowFragment"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L53
            goto L15
        L3c:
            java.lang.String r0 = "BuyNowHalfScreenDialogFragment"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L53
            goto L15
        L45:
            java.lang.String r0 = "AnchorV4Fragment"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType r0 = com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType.GOODS_DETAIL
            return r0
        L50:
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType r0 = com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType.SKU
            return r0
        L53:
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType r0 = com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType.ORDER
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C624490OUq.LIZ(androidx.fragment.app.Fragment):com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType");
    }
}
