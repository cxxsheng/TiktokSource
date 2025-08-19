package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerPopUpStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0qPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553340qPp extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "openPopup";
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Bundle bundleLIZIZ;
        C1554480qRf c1554480qRf;
        IRifleContainerHandler iRifleContainerHandlerLJIJJLI;
        IAdHybridService iAdHybridServiceLIZ;
        C1553870qQg c1553870qQgLIZIZ;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            iReturn.onFailed(0, "no context");
            return;
        }
        String strOptString = params.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            iReturn.onFailed(0, "no url");
            return;
        }
        Intrinsics.checkNotNull(strOptString);
        ?? r6 = 0;
        if (!StringsKt__StringsJVMKt.startsWith$default(strOptString, "aweme://lynxview_popup", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(strOptString, "aweme://webview_popup", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url is invalid, must start with ");
            sb.append("aweme://lynxview_popup");
            sb.append(" or ");
            sb.append("aweme://webview_popup");
            iReturn.onFailed(0, StringBuilderCache.release(sb));
            return;
        }
        final boolean zOptBoolean = params.optBoolean("pauseVideo", true);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Aweme awemeLIZJ = LIZJ();
        if (awemeLIZJ != null && (iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ()) != null && (c1553870qQgLIZIZ = iAdHybridServiceLIZ.LIZIZ(awemeLIZJ)) != null) {
            bundleLIZIZ = c1553870qQgLIZIZ.LIZIZ();
        } else {
            bundleLIZIZ = null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(strOptString, "aweme://lynxview_popup", false, 2, null)) {
            c1554480qRf = new C1554480qRf(new C1554000qQt(null, null, strOptString), (String) null, (String) null);
        } else {
            c1554480qRf = null;
        }
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(strOptString, new ContainerPopUpStrategy() { // from class: X.0qPq
            @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return contextLIZLLL;
            }
        });
        rifleLoaderBuilderWith.params(bundleLIZIZ);
        rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.19KJ
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
            public final void onClosed() {
                IRifleContainerPopUpHandler iRifleContainerPopUpHandler = objectRef.element;
                if (iRifleContainerPopUpHandler != null) {
                    iRifleContainerPopUpHandler.dismiss();
                }
                if (zOptBoolean) {
                    AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", false);
                }
            }
        };
        rifleLoaderBuilderWith.LJJIIJZLJL = "open_popup_scene";
        C1550650qLU c1550650qLU = new C1550650qLU(contextLIZLLL);
        c1550650qLU.LJIIJ = rifleLoaderBuilderWith;
        c1550650qLU.LIZJ = bundleLIZIZ;
        c1550650qLU.LIZIZ = strOptString;
        c1550650qLU.LJ = c1554480qRf;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null) {
            iRifleContainerHandlerLJIJJLI = iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU);
        } else {
            iRifleContainerHandlerLJIJJLI = null;
        }
        if (iRifleContainerHandlerLJIJJLI instanceof IRifleContainerPopUpHandler) {
            r6 = (IRifleContainerPopUpHandler) iRifleContainerHandlerLJIJJLI;
        }
        objectRef.element = r6;
        if (r6 != 0 && r6.show(new AbstractC1080320e6t() { // from class: X.19KF
            @Override // X.AbstractC1080320e6t
            public final BottomSheetBehavior.BottomSheetCallback LIZ() {
                return new BottomSheetBehavior.BottomSheetCallback() { // from class: X.19K1
                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet, int i) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }
                };
            }

            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onClose(IBulletUIComponent component2) {
                Intrinsics.checkNotNullParameter(component2, "component");
                if (zOptBoolean) {
                    AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", false);
                }
            }

            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onOpen(IBulletUIComponent component2) {
                Intrinsics.checkNotNullParameter(component2, "component");
                if (zOptBoolean) {
                    AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
                    AnchorsServiceImpl.LIZ().tryPauseVideo("homepage_hot");
                }
            }
        })) {
            iReturn.onSuccess("success");
        } else {
            iReturn.onFailed(0, "open failed");
        }
    }
}
