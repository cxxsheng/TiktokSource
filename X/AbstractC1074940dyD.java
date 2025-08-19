package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.component.common.RootUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.BasePhotosVH;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0dyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1074940dyD<PageData, ListItem, RealItem> extends AbstractC1078560e43<PageData, ListItem, RealItem> implements InterfaceC1071550dsk {
    public final QUIManager h;

    @Override // X.AbstractC1078560e43
    public final void onUnbind() throws JSONException {
        this.h.unbind(RootUIModule.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1074940dyD(View itemView, C1075010dyK<PageData> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        QUIManager qUIManager = new QUIManager();
        this.h = qUIManager;
        BasePhotosVH basePhotosVH = (BasePhotosVH) this;
        basePhotosVH.k = new C1071570dsm((C1068860doP) basePhotosVH.c.LIZ, basePhotosVH.getCardType());
        try {
            LifecycleOwner lifecycleOwnerLIZIZ = C1076210e0G.LIZIZ(this);
            Intrinsics.checkNotNull(lifecycleOwnerLIZIZ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            qUIManager.setFragment((Fragment) lifecycleOwnerLIZIZ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.com3.vie.qui9", "inuiman", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        QUIManager qUIManager2 = this.h;
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        qUIManager2.init((QUIModule) new RootUIModule(itemView2, this), getContext(), true);
    }
}
