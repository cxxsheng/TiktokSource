package X;

import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0cH3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009740cH3 extends FrameLayout implements InterfaceC1009770cH6 {
    public final C19251410Dd a;
    public final C1009750cH4 b;
    public final BulletContainerView c;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sky.sky_views.PadBulletSkyLightView", "com_ss_android_ugc_aweme_pad_impl_channel_common_skylight_sky_views_PadBulletSkyLightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1009770cH6
    public final void LIZ(final String name, final String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        IEvent iEvent = new IEvent(name, str) { // from class: X.0cH5
            public final Object LIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "notification";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZ;
            }

            {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", name);
                jSONObject.put("previous_page", str);
                this.LIZ = jSONObject;
            }
        };
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(iEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0cH4] */
    public C1009740cH3(Context context, C19251410Dd skyLightConfig) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skyLightConfig, "skyLightConfig");
        this.a = skyLightConfig;
        this.b = new IBulletLifeCycle.Base() { // from class: X.0cH4
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                BulletContainerView bulletContainerView = this.a.c;
                if (bulletContainerView != null) {
                    bulletContainerView.setVisibility(0);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                BulletContainerView bulletContainerView = this.a.c;
                if (bulletContainerView != null) {
                    bulletContainerView.setVisibility(8);
                }
                String str = this.a.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hybridSkylight loadFailed:");
                sb.append(e.getMessage());
                C1021100cZN.LIZ(-2, str, StringBuilderCache.release(sb));
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d207a, this, true);
        }
        this.c = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sxc);
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            Uri uriOldToNew = BulletUriBuilder.oldToNew(skyLightConfig.LIZIZ);
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(Context.class, bulletContainerView.getContext());
            bulletContainerView.loadUri(uriOldToNew, null, contextProviderFactory, this.b);
            Pair<Integer, Integer> pair = skyLightConfig.LJIIIIZZ;
            if (pair != null) {
                if (pair.getFirst().intValue() >= 0 || pair.getSecond().intValue() >= 0) {
                    ViewGroup.LayoutParams layoutParams = bulletContainerView.getLayoutParams();
                    if (pair.getFirst().intValue() > 0) {
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, pair.getFirst().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    if (pair.getSecond().intValue() > 0) {
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, pair.getSecond().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, layoutParams);
                }
            }
        }
    }
}
