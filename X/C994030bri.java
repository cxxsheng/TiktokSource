package X;

import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994030bri {
    public final C991430bnW LIZ;
    public final BulletContainerView LIZIZ;
    public C976610bPc LIZJ;
    public boolean LIZLLL;
    public C992170boi LJ;
    public final C993250bqS LJFF;
    public final C993720brD LJI;
    public ViewGroup LJII;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0brD] */
    public C994030bri(C991430bnW guessLikeContext) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LIZ = guessLikeContext;
        this.LIZIZ = new BulletContainerView(guessLikeContext.a.getContext(), null, 0);
        this.LJFF = new C993250bqS("nearby_load");
        this.LJI = new IBulletLifeCycle.Base() { // from class: X.0brD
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
                this.a.LIZLLL = false;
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
                this.a.LIZLLL = true;
            }
        };
    }

    public final void LIZ(boolean z) {
        String strLJJIFFI;
        if (this.LIZLLL && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disMissView: ");
            C992170boi c992170boi = this.LJ;
            if (c992170boi != null) {
                strLJJIFFI = c992170boi.LJJIFFI();
            } else {
                strLJJIFFI = null;
            }
            sb.append(strLJJIFFI);
            StringBuilderCache.release(sb);
            this.LIZIZ.onEvent(new IEvent() { // from class: X.0brk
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
