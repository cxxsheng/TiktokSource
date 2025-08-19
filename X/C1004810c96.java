package X;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyGeneralBubbleTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyMainActivityResumeTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyMallBubbleTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyRecommendBubbleTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyShopBubbleTrigger;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS118S1000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004810c96 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        String strYE;
        if ((!PopViewManager.LJI(NearbyMainActivityResumeTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(NearbyMallBubbleTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(NearbyShopBubbleTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(NearbyRecommendBubbleTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(NearbyGeneralBubbleTrigger.LIZ).isEmpty())) {
            return true;
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            strYE = mPFHomeTabBubbleAbility.yE();
        } else {
            strYE = null;
        }
        if (Intrinsics.areEqual(strYE, LIZIZ(NearbyPageType.TAB_GROUP_BUY)) || Intrinsics.areEqual(strYE, LIZIZ(NearbyPageType.TAB_NEARBY))) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            return "homepage_groupon";
        }
        return "homepage_nearby";
    }

    @JvmStatic
    public static final void LIZ(NearbyPageType pageType, String closeFrom) {
        Intrinsics.checkNotNullParameter(closeFrom, "closeFrom");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (!LIZJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissNearbyBubble from utils(");
        sb.append(closeFrom);
        sb.append(')');
        CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null && (mainActivity instanceof FragmentActivity)) {
            PopViewManager.LJIIIIZZ((LifecycleOwner) mainActivity, new String[]{"close_from"}, new ALambdaS118S1000000_23(closeFrom, 0));
        }
        PopViewManager.LIZ(NearbyMainActivityResumeTrigger.LIZ);
        PopViewManager.LIZ(NearbyMallBubbleTrigger.LIZ);
        PopViewManager.LIZ(NearbyShopBubbleTrigger.LIZ);
        PopViewManager.LIZ(NearbyRecommendBubbleTrigger.LIZ);
        PopViewManager.LIZ(NearbyGeneralBubbleTrigger.LIZ);
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Bh1(LIZIZ(pageType));
        }
    }

    @JvmStatic
    public static final void LIZLLL(FragmentActivity activity, final String str, final String triggerAction, final int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show recommendBubble(");
        sb.append(str);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(triggerAction);
        sb.append(')');
        CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
        PopViewManager.LJIIIIZZ(activity, new String[]{"NearbyRecommendBubbleTask"}, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.bizmodule.guide.bubble.NearbyBubbleUtils$showRecommendBubble$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Bundle bundle = new Bundle();
                String str2 = str;
                int i2 = i;
                String str3 = triggerAction;
                bundle.putString("HANDLE_AID", str2);
                bundle.putInt("SCENE", i2);
                bundle.putString("TRIGGER_ACTION", str3);
                return bundle;
            }
        });
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, activity, activity), NearbyRecommendBubbleTrigger.LIZ);
    }
}
