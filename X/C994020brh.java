package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0brh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994020brh {
    public final C985910bec LIZ;
    public final BulletContainerView LIZIZ;
    public NearbyC2CardData LIZJ;
    public C976610bPc LIZLLL;
    public boolean LJ;
    public final C993250bqS LJFF;
    public final C993710brC LJI;
    public ViewGroup LJII;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0brC] */
    public C994020brh(C985910bec context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        Context context2 = context.LJFF.getContext();
        Intrinsics.checkNotNull(context2);
        this.LIZIZ = new BulletContainerView(context2, null, 0);
        this.LJFF = new C993250bqS("nearby_load");
        this.LJI = new IBulletLifeCycle.Base() { // from class: X.0brC
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFallback(uri, e);
                C993250bqS c993250bqS = this.a.LJFF;
                c993250bqS.LJFF = true;
                c993250bqS.LJIIIZ("0");
                c993250bqS.LJII(e.getMessage());
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C993250bqS c993250bqS = this.a.LJFF;
                if (c993250bqS.LJFF) {
                    c993250bqS.LJI("0");
                    c993250bqS.LJFF(e.getMessage());
                    c993250bqS.LJ(false);
                } else {
                    c993250bqS.LJIIIZ("0");
                    c993250bqS.LJII(e.getMessage());
                    c993250bqS.LJ(false);
                }
                ViewExtensionsKt.LJIIIZ(this.a.LIZIZ);
                this.a.LJ = false;
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                C993250bqS c993250bqS = this.a.LJFF;
                if (c993250bqS.LJFF) {
                    c993250bqS.LJI(ProfileManager.VERSION);
                    c993250bqS.LJ(false);
                } else {
                    c993250bqS.LJIIIZ(ProfileManager.VERSION);
                    c993250bqS.LJ(false);
                }
                this.a.LJ = true;
            }
        };
    }

    public final void LIZ(boolean z) {
        String uniqueId;
        if (this.LJ && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disMissView: ");
            NearbyC2CardData nearbyC2CardData = this.LIZJ;
            if (nearbyC2CardData != null) {
                uniqueId = nearbyC2CardData.getUniqueId();
            } else {
                uniqueId = null;
            }
            sb.append(uniqueId);
            StringBuilderCache.release(sb);
            this.LIZIZ.onEvent(new IEvent() { // from class: X.0brj
                public final JSONObject LIZ = new JSONObject();

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "c2RemoveFeedbackEvent";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }
            });
        }
        ViewExtensionsKt.LJIIIZ(this.LIZIZ);
    }
}
