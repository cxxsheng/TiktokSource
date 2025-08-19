package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19LP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19LP extends C09L0 {
    public final C19LQ e;
    public final View f;
    public final Function0<Map<String, Object>> g;
    public String h;
    public String i;
    public boolean j;

    @Override // X.C09L0
    public final void onViewRecycled() {
        BulletCardView bulletCardView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.qa5), 0);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BulletCardView) && (bulletCardView = (BulletCardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            C19LQ c19lq = this.e;
            String str = this.h;
            c19lq.getClass();
            if (str != null) {
                List<BulletCardView> arrayList = c19lq.LIZ.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (arrayList.size() < 5) {
                    arrayList.add(bulletCardView);
                }
                c19lq.LIZ.put(str, arrayList);
            }
            bulletCardView.onEvent(new IEvent() { // from class: X.19LS
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "onViewClearState";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return null;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.qa5));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C19LP(C19LQ cacheManager, View container, Function0<? extends Map<String, ? extends Object>> trackParams) {
        super(container);
        Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        this.e = cacheManager;
        this.f = container;
        this.g = trackParams;
    }
}
