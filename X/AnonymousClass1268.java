package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.activity.CGLynxActivity;
import com.bytedance.gamecp.cloudgame_impl.activity.CGLynxLandscapeActivity;
import com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxCachePoolUpdateType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerOrientation;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDialog;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDismissReason;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxFallBackType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxUILevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CgLynxLayoutGravity;
import com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGInitProvider;
import com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.1268, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1268 {
    public static final /* synthetic */ int LJFF = 0;
    public final C19758012Bz LIZ;
    public final ConcurrentHashMap<String, C126C> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentLinkedQueue<Triple<String, Integer, JSONObject>> LIZJ = new ConcurrentLinkedQueue<>();
    public final ConcurrentHashMap<String, CGLynxDialog> LIZLLL = new ConcurrentHashMap<>();
    public final Set<Function1<String, Unit>> LJ = new LinkedHashSet();

    public final void LJIILIIL(final int i) {
        final String str = "cg.onGameInstanceLifeCycle";
        CollectionsKt__MutableCollectionsKt.removeAll(this.LIZJ, new Function1<Triple<? extends String, ? extends Integer, ? extends JSONObject>, Boolean>() { // from class: com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxViewManager$removeCacheEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Triple<? extends String, ? extends Integer, ? extends JSONObject> triple) {
                boolean z;
                Triple<? extends String, ? extends Integer, ? extends JSONObject> triple2 = triple;
                if (Intrinsics.areEqual(triple2.getFirst(), str) && triple2.getSecond().intValue() == i) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public AnonymousClass1268(C19758012Bz c19758012Bz) {
        this.LIZ = c19758012Bz;
    }

    public static CGLynxUILevel LJIIL(C126B cgLynxConfig) {
        Intrinsics.checkNotNullParameter(cgLynxConfig, "cgLynxConfig");
        if (cgLynxConfig.LJFF == CGLynxContainerType.FULL_SCREEN_CONTAINER) {
            return CGLynxUILevel.FULLSCREEN;
        }
        int i = C126E.LIZIZ[cgLynxConfig.LJ.ordinal()];
        if (i != 3 && i != 4) {
            return CGLynxUILevel.VIEW;
        }
        return CGLynxUILevel.DIALOG;
    }

    public final C126C LJIIIIZZ(String str) {
        boolean z;
        C126C c126c = this.LIZIZ.get(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get lynx cache, lynx Id： ");
        sb.append(str);
        sb.append(", hit cache: ");
        if (c126c != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C197347123a.LIZLLL("CGLynxCardController", StringBuilderCache.release(sb));
        return c126c;
    }

    public final void LIZIZ(C126C lynxCard) {
        Activity activityLIZ;
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        CGLynxDialog cGLynxDialog = this.LIZLLL.get(lynxCard.getCgLynxId());
        if (cGLynxDialog != null) {
            cGLynxDialog.dismissCGLynxDialog(CGLynxDismissReason.LYNX_CACHE_CLEAR);
        }
        this.LIZLLL.remove(lynxCard.getCgLynxId());
        if (lynxCard.getCgLynxConfig().LJFF == CGLynxContainerType.FULL_SCREEN_CONTAINER && (activityLIZ = C0PLD.LIZ(lynxCard.getContext())) != null) {
            activityLIZ.finish();
        }
        lynxCard.LIZJ(null);
        LJIILJJIL(lynxCard, true);
    }

    public final Context LJIIIZ(C126B cgLynxConfig) {
        InterfaceC197466127p interfaceC197466127p;
        CGInitProvider cGInitProvider;
        WeakReference<C12A2> weakReference;
        C12A2 c12a2;
        InterfaceC197466127p interfaceC197466127p2;
        Intrinsics.checkNotNullParameter(cgLynxConfig, "cgLynxConfig");
        if (cgLynxConfig.LJFF == CGLynxContainerType.FULL_SCREEN_CONTAINER) {
            C19758012Bz c19758012Bz = this.LIZ;
            if (c19758012Bz == null || (interfaceC197466127p2 = c19758012Bz.LIZ) == null) {
                return null;
            }
            return interfaceC197466127p2.getContext();
        }
        int i = C126E.LIZIZ[cgLynxConfig.LJ.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                C197347123a.LIZLLL("CGLynxCardController", "fail to  get dialog Context, containerLevel is not top layer");
            } else {
                C19758012Bz c19758012Bz2 = this.LIZ;
                if (c19758012Bz2 != null && (cGInitProvider = (CGInitProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class))) != null && (weakReference = cGInitProvider.d) != null && (c12a2 = weakReference.get()) != null) {
                    return c12a2.getContext();
                }
            }
        } else {
            C19758012Bz c19758012Bz3 = this.LIZ;
            if (c19758012Bz3 != null && (interfaceC197466127p = c19758012Bz3.LIZ) != null) {
                return interfaceC197466127p.getContext();
            }
        }
        return null;
    }

    public final GameViewContainer LJIIJ(C126B c126b) {
        C126I c126i;
        CGRuntimeProvider cGRuntimeProvider;
        C19758012Bz c19758012Bz = this.LIZ;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            c126i = cGRuntimeProvider.LJJIJL().LJIIIIZZ;
        } else {
            c126i = null;
        }
        int i = C126E.LIZIZ[c126b.LJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                C197347123a.LIZLLL("CGLynxCardController", "fail to  get lynx view container, containerLevel is not support");
                return null;
            }
            if (c126i == null) {
                return null;
            }
            return c126i.LJIIJJI(ViewContainerType.GAME_PLAYER);
        }
        if (c126i == null) {
            return null;
        }
        return c126i.LJIIJJI(ViewContainerType.OVERLAY_VIEW);
    }

    public final void LIZ(Context context) {
        Context context2;
        Activity activityLIZ;
        if (context == null) {
            Enumeration<String> enumerationKeys = this.LIZLLL.keys();
            Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
            Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationKeys);
            while (it.hasNext()) {
                String str = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("close Lynx dialog， key： ");
                sb.append(str);
                C197347123a.LIZLLL("CGLynxCardController", StringBuilderCache.release(sb));
                CGLynxDialog cGLynxDialog = this.LIZLLL.get(str);
                if (cGLynxDialog != null) {
                    cGLynxDialog.dismissCGLynxDialog(CGLynxDismissReason.LYNX_CACHE_CLEAR);
                }
            }
            Enumeration<String> enumerationKeys2 = this.LIZIZ.keys();
            Intrinsics.checkNotNullExpressionValue(enumerationKeys2, "keys(...)");
            Iterator it2 = CollectionsKt__IteratorsJVMKt.iterator(enumerationKeys2);
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("release Lynx resource， key： ");
                sb2.append(str2);
                C197347123a.LIZLLL("CGLynxCardController", StringBuilderCache.release(sb2));
                C126C c126c = this.LIZIZ.get(str2);
                if (c126c != null) {
                    if (c126c.getCgLynxConfig().LJFF == CGLynxContainerType.FULL_SCREEN_CONTAINER && (activityLIZ = C0PLD.LIZ(c126c.getContext())) != null) {
                        activityLIZ.finish();
                    }
                    c126c.LIZJ(null);
                    LJIILJJIL(c126c, true);
                }
            }
            this.LIZLLL.clear();
            this.LIZIZ.clear();
            return;
        }
        Enumeration<String> enumerationKeys3 = this.LIZIZ.keys();
        Intrinsics.checkNotNullExpressionValue(enumerationKeys3, "keys(...)");
        Iterator it3 = CollectionsKt__IteratorsJVMKt.iterator(enumerationKeys3);
        while (it3.hasNext()) {
            String str3 = (String) it3.next();
            C126C c126c2 = this.LIZIZ.get(str3);
            if (c126c2 != null) {
                context2 = c126c2.getContext();
            } else {
                context2 = null;
            }
            if (Intrinsics.areEqual(C0PLD.LIZ(context2), C0PLD.LIZ(context))) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("release Lynx resource， resource key： ");
                sb3.append(str3);
                C197347123a.LIZLLL("CGLynxCardController", StringBuilderCache.release(sb3));
                if (c126c2 != null) {
                    LIZIZ(c126c2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LJII(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "cgLynxId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.126C r3 = r8.LJIIIIZZ(r9)
            r7 = 0
            if (r3 != 0) goto L14
            java.lang.String r1 = "CGLynxCardController"
            java.lang.String r0 = "fail to get Lynx page Visibility , lynxCard is null"
            X.C197347123a.LIZLLL(r1, r0)
            return r7
        L14:
            X.126B r0 = r3.getCgLynxConfig()
            com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxUILevel r0 = LJIIL(r0)
            int[] r1 = X.C126E.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r6 = 0
            r5 = 1
            if (r1 == r5) goto L98
            r4 = 2
            if (r1 == r4) goto L4b
            r0 = 3
            if (r1 != r0) goto L45
            android.content.Context r0 = r3.getContext()
            android.app.Activity r1 = X.C0PLD.LIZ(r0)
            boolean r0 = r1 instanceof com.bytedance.gamecp.cloudgame_impl.activity.CGLynxActivity
            if (r0 == 0) goto L44
            com.bytedance.gamecp.cloudgame_impl.activity.CGLynxActivity r1 = (com.bytedance.gamecp.cloudgame_impl.activity.CGLynxActivity) r1
            if (r1 == 0) goto L44
            boolean r0 = r1.j
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        L44:
            return r7
        L45:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L4b:
            X.12Bz r1 = r8.LIZ
            if (r1 == 0) goto L95
            java.lang.Class<com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider> r0 = com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r0 = r1.LIZIZ(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider r0 = (com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider) r0
            if (r0 == 0) goto L95
            X.1258 r0 = r0.LJJIJL()
            X.126I r2 = r0.LJIIIIZZ
        L63:
            X.126B r0 = r3.getCgLynxConfig()
            com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel r0 = r0.LJ
            int[] r1 = X.C126E.LIZIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r5) goto L8c
            if (r0 != r4) goto L97
            if (r2 == 0) goto L97
            com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType r0 = com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType.GAME_PLAYER
            com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer r0 = r2.LJIIJJI(r0)
        L7d:
            if (r0 == 0) goto L97
            int r1 = r0.indexOfChild(r3)
            r0 = -1
            if (r1 == r0) goto L87
            r6 = 1
        L87:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L8c:
            if (r2 == 0) goto L97
            com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType r0 = com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType.OVERLAY_VIEW
            com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer r0 = r2.LJIIJJI(r0)
            goto L7d
        L95:
            r2 = r7
            goto L63
        L97:
            return r7
        L98:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDialog> r0 = r8.LIZLLL
            java.lang.Object r0 = r0.get(r9)
            android.app.Dialog r0 = (android.app.Dialog) r0
            if (r0 == 0) goto La6
            boolean r6 = r0.isShowing()
        La6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1268.LJII(java.lang.String):java.lang.Boolean");
    }

    public static void LJIILLIIL(C126B cgLynxConfig, AnonymousClass1268 anonymousClass1268) {
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        anonymousClass1268.getClass();
        Intrinsics.checkNotNullParameter(cgLynxConfig, "cgLynxConfig");
        GameViewContainer gameViewContainerLJIIJ = anonymousClass1268.LJIIJ(cgLynxConfig);
        if (gameViewContainerLJIIJ == null) {
            C197347123a.LIZLLL("CGLynxCardController", "fail to  showLynxPage, pageContainer is null");
            return;
        }
        C19758012Bz c19758012Bz = anonymousClass1268.LIZ;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            C126C c126cLIZJ = anonymousClass1268.LIZJ(context, cgLynxConfig, null);
            c126cLIZJ.LIZ(new C126G(anonymousClass1268, c126cLIZJ, null, gameViewContainerLJIIJ));
        } else {
            C197347123a.LIZLLL("CGLynxCardController", "fail to  showLynxPage, context is null");
        }
    }

    public final CGLynxDialog LIZLLL(Context context, final C126C lynxCard) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        if (lynxCard.getCgLynxConfig().LJ == CGLynxContainerLevel.INIT_CONTAINER_TOP_LAYER) {
            i = R.style.__res_0x7f120806;
        } else {
            i = R.style.__res_0x7f120805;
        }
        CGLynxDialog cGLynxDialog = new CGLynxDialog(context, i, lynxCard);
        final C126B cgLynxConfig = lynxCard.getCgLynxConfig();
        cGLynxDialog.setDialogListener(new AnonymousClass1290() { // from class: X.126e
            @Override // X.AnonymousClass1290
            public final void onShow() {
                AnonymousClass1290 anonymousClass1290 = cgLynxConfig.LJIIL;
                if (anonymousClass1290 != null) {
                    anonymousClass1290.onShow();
                }
            }

            @Override // X.AnonymousClass1290
            public final void onDetach() {
                AnonymousClass1290 anonymousClass1290 = cgLynxConfig.LJIIL;
                if (anonymousClass1290 != null) {
                    anonymousClass1290.onDetach();
                }
                this.LIZLLL.remove(lynxCard.getCgLynxId());
                if (!lynxCard.getCgLynxConfig().LJII || lynxCard.getLoadStatus() == LynxLoadStatus.FAILED) {
                    this.LJIILJJIL(lynxCard, true);
                }
            }

            @Override // X.AnonymousClass1290
            public final void LIZ(CGLynxDismissReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                AnonymousClass1290 anonymousClass1290 = cgLynxConfig.LJIIL;
                if (anonymousClass1290 != null) {
                    anonymousClass1290.LIZ(reason);
                }
            }

            @Override // X.AnonymousClass1290
            public final void LIZIZ(CGLynxDialog cGLynxDialog2) {
                AnonymousClass1290 anonymousClass1290 = cgLynxConfig.LJIIL;
                if (anonymousClass1290 != null) {
                    anonymousClass1290.LIZIZ(cGLynxDialog2);
                }
            }
        });
        this.LIZLLL.put(lynxCard.getCgLynxId(), cGLynxDialog);
        return cGLynxDialog;
    }

    public final void LJ(String eventName, JSONObject data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<Map.Entry<String, C126C>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJI(eventName, data);
        }
    }

    public static void LJIILL(AnonymousClass1268 anonymousClass1268, C126B cgLynxConfig) {
        Class cls;
        anonymousClass1268.getClass();
        Intrinsics.checkNotNullParameter(cgLynxConfig, "cgLynxConfig");
        Context contextLJIIIZ = anonymousClass1268.LJIIIZ(cgLynxConfig);
        if (contextLJIIIZ == null) {
            C197347123a.LIZLLL("CGLynxCardController", "fail to  showLynxFullScreenPage, context is null");
            return;
        }
        try {
            Iterator<Function1<String, Unit>> it = anonymousClass1268.LJ.iterator();
            while (it.hasNext()) {
                it.next().invoke(cgLynxConfig.LIZ);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.hy.cgl1", "showLynxFullScreenPage", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cg_lynx_activity_id_");
        sb.append(UUID.randomUUID());
        String strRelease = StringBuilderCache.release(sb);
        CGLynxActivity.l.put(strRelease, cgLynxConfig);
        if (cgLynxConfig.LJI == CGLynxContainerOrientation.LANDSCAPE) {
            cls = CGLynxLandscapeActivity.class;
        } else {
            cls = CGLynxActivity.class;
        }
        Intent intentPutExtra = new Intent(contextLJIIIZ, (Class<?>) cls).putExtra("cg_lynx_activity_id", strRelease);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLJIIIZ, intentPutExtra);
    }

    public final void LJIILJJIL(C126C lynxCard, boolean z) {
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        if (z) {
            lynxCard.LJFF();
        }
        C126C c126cRemove = this.LIZIZ.remove(lynxCard.getCgLynxId());
        if (c126cRemove != null) {
            int value = CGLynxCachePoolUpdateType.CACHE_POOL_DELETE.getValue();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cgLynxId", c126cRemove.getCgLynxId());
                Result.m1866constructorimpl(jSONObject.put("url", c126cRemove.getCgLynxConfig().LIZ));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.hy.cgl1", "remlycarca", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LJFF("cg.onLynxCachePoolUpdate", value, jSONObject, false);
        }
    }

    public static ViewGroup.LayoutParams LJIIJJI(CGLynxContainerLevel cGLynxContainerLevel, C126H c126h) {
        int iIntValue;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = C126E.LIZIZ[cGLynxContainerLevel.ordinal()];
        int iIntValue2 = -1;
        if (i5 != 1) {
            if (i5 != 2) {
                return null;
            }
            if (c126h == null) {
                return new ViewGroup.LayoutParams(-1, -1);
            }
            Integer num = c126h.LIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            Integer num2 = c126h.LIZIZ;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, iIntValue2);
            Integer num3 = c126h.LIZJ;
            if (num3 != null) {
                layoutParams.leftMargin = num3.intValue();
            }
            Integer num4 = c126h.LIZLLL;
            if (num4 != null) {
                layoutParams.rightMargin = num4.intValue();
            }
            Integer num5 = c126h.LJ;
            if (num5 != null) {
                layoutParams.topMargin = num5.intValue();
            }
            Integer num6 = c126h.LJFF;
            if (num6 != null) {
                layoutParams.bottomMargin = num6.intValue();
            }
            CgLynxLayoutGravity cgLynxLayoutGravity = c126h.LJI;
            if (cgLynxLayoutGravity != null && (i4 = C126E.LIZJ[cgLynxLayoutGravity.ordinal()]) != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        i = 8388613;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = 1;
                }
            } else {
                i = 8388611;
            }
            CgLynxLayoutGravity cgLynxLayoutGravity2 = c126h.LJII;
            if (cgLynxLayoutGravity2 != null && (i3 = C126E.LIZJ[cgLynxLayoutGravity2.ordinal()]) != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        i2 = 80;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i2 = 16;
                }
            } else {
                i2 = 48;
            }
            layoutParams.gravity = i2 | i;
            return layoutParams;
        }
        return new ViewGroup.LayoutParams(-1, -1);
    }

    public final C126C LIZJ(Context context, final C126B cgLynxConfig, final InterfaceC197516129n interfaceC197516129n) {
        CloudGameStartParam cloudGameStartParam;
        C197402125d c197402125d;
        String str;
        String str2;
        String str3;
        String string;
        GameOrientation gameOrientation;
        String str4;
        String string2;
        C197397124y c197397124y;
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C124W c124w;
        String str5;
        GameOrientation gameOrientation2;
        CGRuntimeProvider cGRuntimeProvider;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cgLynxConfig, "cgLynxConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load lynx resource, schema： ");
        sb.append(cgLynxConfig.LIZ);
        C197347123a.LIZLLL("CGLynxCardController", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C19758012Bz c19758012Bz = this.LIZ;
        InterfaceC197519129q interfaceC197519129q = null;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            cloudGameStartParam = cGRuntimeContextProvider.b;
        } else {
            cloudGameStartParam = null;
        }
        C19758012Bz c19758012Bz2 = this.LIZ;
        if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            c197402125d = (C197402125d) cGRuntimeProvider.LJJJJIZL(C197402125d.class);
        } else {
            c197402125d = null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str6 = "";
        if (cloudGameStartParam == null || (str = cloudGameStartParam.LIZLLL) == null) {
            str = "";
        }
        linkedHashMap2.put("game_id", str);
        if (cloudGameStartParam == null || (str2 = cloudGameStartParam.LIZJ) == null) {
            str2 = "";
        }
        linkedHashMap2.put("game_icon", str2);
        if (cloudGameStartParam == null || (str3 = cloudGameStartParam.LIZIZ) == null) {
            str3 = "";
        }
        linkedHashMap2.put("game_name", str3);
        if (c197402125d == null || (gameOrientation2 = c197402125d.b) == null || (string = Integer.valueOf(gameOrientation2.getType()).toString()) == null) {
            if (cloudGameStartParam == null || (gameOrientation = cloudGameStartParam.LJIIL) == null) {
                string = "";
            } else {
                string = Integer.valueOf(gameOrientation.getType()).toString();
            }
        }
        linkedHashMap2.put("container_orientation", string);
        if (cloudGameStartParam == null || (str4 = cloudGameStartParam.LJIJJ) == null) {
            str4 = "";
        }
        linkedHashMap2.put("start_type", str4);
        if (cloudGameStartParam == null || (string2 = Integer.valueOf(cloudGameStartParam.LJIIZILJ).toString()) == null) {
            string2 = "";
        }
        linkedHashMap2.put("promote_scene", string2);
        if (cloudGameStartParam != null && (str5 = cloudGameStartParam.LJJ) != null) {
            str6 = str5;
        }
        linkedHashMap2.put("enter_method", str6);
        linkedHashMap.putAll(linkedHashMap2);
        linkedHashMap.putAll(cgLynxConfig.LIZLLL);
        cgLynxConfig.LIZLLL = linkedHashMap;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cg_lynx_id_");
        sb2.append(UUID.randomUUID());
        final C126C c126c = new C126C(context, StringBuilderCache.release(sb2), cgLynxConfig);
        this.LIZIZ.put(c126c.getCgLynxId(), c126c);
        int value = CGLynxCachePoolUpdateType.CACHE_POOL_ADD.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cgLynxId", c126c.getCgLynxId());
            Result.m1866constructorimpl(jSONObject.put("url", c126c.getCgLynxConfig().LIZ));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.hy.cgl1", "acglycarca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJFF("cg.onLynxCachePoolUpdate", value, jSONObject, false);
        Iterator<Triple<String, Integer, JSONObject>> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            Triple<String, Integer, JSONObject> next = it.next();
            String eventName = next.getFirst();
            int iIntValue = next.getSecond().intValue();
            JSONObject third = next.getThird();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("type", iIntValue);
                Result.m1866constructorimpl(jSONObject2.put("data", third));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.g.cl.hy.cgl1", "app1califcyjsbe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            try {
                Result.m1866constructorimpl(jSONObject2.put("cgLynxId", c126c.a));
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.g.cl.hy.cgl", "off4pen1jsbe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
            c126c.i.add(new Pair<>(eventName, jSONObject2));
        }
        C19758012Bz c19758012Bz3 = this.LIZ;
        if (c19758012Bz3 != null && (c124w = (C124W) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
            c197397124y = c124w.p;
        } else {
            c197397124y = null;
        }
        c126c.setLynxTracker(c197397124y);
        C19758012Bz c19758012Bz4 = this.LIZ;
        if (c19758012Bz4 != null && (cGRuntimeProviderDispatcher = c19758012Bz4.LIZJ) != null) {
            interfaceC197519129q = (InterfaceC197519129q) cGRuntimeProviderDispatcher.LJFF.getValue();
        }
        c126c.setLynxLifeCycleDispatcher(interfaceC197519129q);
        c126c.LIZLLL(new InterfaceC197516129n() { // from class: X.127D
            @Override // X.InterfaceC197516129n
            public final String getTag() {
                return null;
            }

            @Override // X.InterfaceC197516129n
            public final void onLoadSuccess() {
                InterfaceC197516129n interfaceC197516129n2 = interfaceC197516129n;
                if (interfaceC197516129n2 != null) {
                    interfaceC197516129n2.onLoadSuccess();
                }
            }

            @Override // X.InterfaceC197516129n
            public final void LIZIZ(Integer num, String str7) {
                InterfaceC197516129n interfaceC197516129n2 = interfaceC197516129n;
                if (interfaceC197516129n2 != null) {
                    interfaceC197516129n2.LIZIZ(num, str7);
                }
                C126B c126b = cgLynxConfig;
                if (c126b.LJIIJ || c126b.LJIIIIZZ != CGLynxFallBackType.SHOW_RETRY_PAGE) {
                    this.LJIILJJIL(c126c, false);
                }
            }
        });
        return c126c;
    }

    public final void LJFF(final String eventName, final int i, JSONObject jSONObject, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Iterator<Map.Entry<String, C126C>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJII(i, eventName, jSONObject);
        }
        if (z) {
            CollectionsKt__MutableCollectionsKt.removeAll(this.LIZJ, new Function1<Triple<? extends String, ? extends Integer, ? extends JSONObject>, Boolean>() { // from class: com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxViewManager$cacheLifeCycleJSBEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Triple<? extends String, ? extends Integer, ? extends JSONObject> triple) {
                    boolean z2;
                    Triple<? extends String, ? extends Integer, ? extends JSONObject> triple2 = triple;
                    if (Intrinsics.areEqual(triple2.getFirst(), eventName) && triple2.getSecond().intValue() == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                }
            });
            this.LIZJ.add(new Triple<>(eventName, Integer.valueOf(i), jSONObject));
        }
    }
}
