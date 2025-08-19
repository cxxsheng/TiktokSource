package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.GrouponBsrSessionManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003320c6h extends LifeCommonHomeTab implements IEnterTabPredict {
    public boolean g;
    public boolean h;

    @Override // com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab
    public final NearbyPageType LJJLI() {
        return NearbyPageType.TAB_GROUP_BUY;
    }

    @Override // X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        return C2401111IsM.LIZIZ.LLJILLL();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET};
    }

    @Override // X.C1BQV
    public final void LJJJZ() {
        super.LJJJZ();
        LJJLIIIIJ("click");
    }

    @Override // com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab, X.C1BQV, X.C1BN7
    public final void LJIIZILJ() {
        super.LJIIZILJ();
        if (this.g) {
            EventBusWrapper.post(new C1001580c3t());
            this.g = false;
        }
    }

    @Override // X.C1BQV
    public final void LJJJLZIJ() {
        super.LJJJLZIJ();
        if (!this.h) {
            Context context = this.a.LIZIZ;
            if (context != null) {
                C2401111IsM.LIZIZ.LJJJJJL(context);
            }
            this.h = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1003320c6h(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab, X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        super.LJIJ(bundle);
        C972830bJW<GrouponBsrSessionManager> c972830bJW = GrouponBsrSessionManager.LIZIZ;
        GrouponBsrSessionManager grouponBsrSessionManagerLIZ = C975710bOA.LIZ(NearbyPageType.TAB_GROUP_BUY);
        if (grouponBsrSessionManagerLIZ != null) {
            grouponBsrSessionManagerLIZ.LIZ(false);
        }
        this.g = false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        int i = C1003330c6i.LIZ[predictScene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJJLIIIIJ("scroll");
                return;
            }
            return;
        }
        LJJJZ();
    }

    @Override // X.C1BQV
    public final void LJJJJLL(float f) {
        super.LJJJJLL(f);
        if (f > 0.0f) {
            LJJLIIIIJ("scroll");
        }
        if (!this.h) {
            Context context = this.a.LIZIZ;
            if (context != null) {
                C2401111IsM.LIZIZ.LJJJJJL(context);
            }
            this.h = true;
        }
    }

    public final void LJJLIIIIJ(String str) {
        FragmentActivity fragmentActivityAsFragmentActivity;
        Context context = this.a.LIZIZ;
        if (context == null || (fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context)) == null) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (!(mainActivity instanceof FragmentActivity) || (fragmentActivityAsFragmentActivity = (FragmentActivity) mainActivity) == null) {
                return;
            }
        }
        C2401111IsM.LIZIZ.LLLLIILLL(fragmentActivityAsFragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab, X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) throws IllegalAccessException, InstantiationException {
        String strLIZ;
        super.LJIILL(bundle);
        C972830bJW<GrouponBsrSessionManager> c972830bJW = GrouponBsrSessionManager.LIZIZ;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        GrouponBsrSessionManager grouponBsrSessionManagerLIZ = C975710bOA.LIZ(nearbyPageType);
        if (grouponBsrSessionManagerLIZ != null && (strLIZ = grouponBsrSessionManagerLIZ.LIZ(true)) != null && C0G0F.LIZ(strLIZ)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page_type", String.valueOf(nearbyPageType.getServerCode()));
            linkedHashMap.put("groupon_bsr_session_id", strLIZ);
            C995490bu4.LIZLLL("onEnterGrouponBusiness", linkedHashMap);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEnter: grouponBsrSessionId = ");
            sb.append(strLIZ);
            sb.append(" , canSendEvent = ");
            sb.append(this.g);
            sb.append(" , ");
            StringBuilderCache.release(sb);
        }
        this.g = true;
    }
}
