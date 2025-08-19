package X;

import Y.ACListenerS25S0400000_44;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19GV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19GV implements InterfaceC21553719Gq {
    public final C939950aSU LIZ;
    public InterfaceC21553119Gk LIZIZ;
    public View.OnClickListener LIZJ;
    public C19H4 LIZLLL;

    @Override // X.InterfaceC21553719Gq
    public final InterfaceC21553119Gk LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21553719Gq
    public final C939950aSU getView() {
        return this.LIZ;
    }

    public final void LIZIZ(C19GT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    public final void LIZJ(ACListenerS25S0400000_44 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0KsU] */
    public C19GV(Context context, long j) {
        int i;
        int iIntValue;
        InterfaceC21553119Gk c21553519Go;
        List<String> listListOf;
        C1484910odS iconUrl;
        Boolean bool;
        Integer num;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(context, "context");
        final C939950aSU c939950aSU = new C939950aSU(context);
        this.LIZ = c939950aSU;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c939950aSU, new ViewGroup.LayoutParams(-2, -2));
        if (!C902860ZNh.LIZ()) {
            i = R.drawable.__res_0x7f083394;
        } else {
            i = R.drawable.__res_0x7f083396;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool2 = (Boolean) liveService.getLiveSettingValue("live_toolbar_icon_opt", Boolean.FALSE)) != null && bool2.booleanValue()) {
            i = R.drawable.__res_0x7f0843ab;
        }
        c939950aSU.LIZ(R.id.kd5).setBackgroundResource(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c939950aSU, new ACListenerS40S0100000_2(this, 3064));
        c939950aSU.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.19Gg
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC21553119Gk interfaceC21553119Gk = this.a.LIZIZ;
                if (interfaceC21553119Gk != null) {
                    interfaceC21553119Gk.stop();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(v, "v");
                C19H4 c19h4 = this.a.LIZLLL;
                if (c19h4 != null) {
                    c19h4.LIZ(v);
                }
                ViewParent parent = v.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    viewGroup.setClipChildren(false);
                }
                InterfaceC21553119Gk interfaceC21553119Gk = this.a.LIZIZ;
                if (interfaceC21553119Gk != null) {
                    interfaceC21553119Gk.start();
                }
            }
        });
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && (num = (Integer) liveService2.getLiveSettingValue("live_toolbar_animation_control_style", 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= 1) {
            c21553519Go = new InterfaceC21553119Gk(c939950aSU) { // from class: X.19Gn
                public final InterfaceC21553919Gs LIZ;
                public final long LIZIZ;
                public AbstractC535440KsV LIZJ;
                public final boolean LIZLLL;

                @Override // X.InterfaceC21553119Gk
                public final void start() {
                }

                @Override // X.InterfaceC21553119Gk
                public final void stop() {
                }

                @Override // X.InterfaceC21553119Gk
                public final AbstractC535440KsV LIZ() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC21553119Gk
                public final InterfaceC21553119Gk initialize() {
                    this.LIZ.setController(this);
                    return this;
                }

                @Override // X.InterfaceC21553119Gk
                public final void LIZIZ(C535430KsU c535430KsU) {
                    this.LIZJ = c535430KsU;
                }

                {
                    Intrinsics.checkNotNullParameter(c939950aSU, "target");
                    this.LIZ = c939950aSU;
                    this.LIZIZ = 10L;
                    this.LIZLLL = true;
                }

                @Override // X.InterfaceC21553119Gk
                public final boolean onTriggerAnimation(long j2) {
                    if (j2 % this.LIZIZ == 0) {
                        if (this.LIZLLL) {
                            this.LIZ.playAnimation();
                            return true;
                        }
                        return true;
                    }
                    return false;
                }
            };
        } else {
            c21553519Go = new C21553519Go(c939950aSU);
        }
        c21553519Go.initialize();
        InterfaceC21553119Gk controller = c939950aSU.getController();
        this.LIZIZ = controller;
        if (controller != 0) {
            ILiveService liveService3 = TTLiveService.getLiveService();
            if (liveService3 != null && (bool = (Boolean) liveService3.getLiveSettingValue("live_toolbar_icon_opt", Boolean.FALSE)) != null && bool.booleanValue()) {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://p3-webcast.douyinpic.com/obj/webcast/live_toolbar_ic_v2_windmill_effect_guide_4.webp", "https://p6-webcast.douyinpic.com/obj/webcast/live_toolbar_ic_v2_windmill_effect_guide_4.webp", "https://p9-webcast.douyinpic.com/obj/webcast/live_toolbar_ic_v2_windmill_effect_guide_4.webp"});
            } else {
                LiveAdItem liveAdItemLIZIZ = C19FO.LIZ.LIZIZ(j);
                if (liveAdItemLIZIZ == null || (iconUrl = liveAdItemLIZIZ.getIconUrl()) == null || (listListOf = iconUrl.LIZIZ()) == null || !(true ^ listListOf.isEmpty())) {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://p3.douyinpic.com/aweme-client-static-resource/commerce_windmill_icon_motion.webp~tplv-obj.image", "https://p6.douyinpic.com/aweme-client-static-resource/commerce_windmill_icon_motion.webp~tplv-obj.image", "https://p9.douyinpic.com/aweme-client-static-resource/commerce_windmill_icon_motion.webp~tplv-obj.image"});
                }
            }
            controller.LIZIZ(new AbstractC535440KsV(listListOf) { // from class: X.0KsU
                public final List<String> LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC535440KsV
                public final <T> T LIZ() {
                    T t2;
                    List<String> list = this.LIZ;
                    if (list != null && !list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (String str : list) {
                            if (!TextUtils.isEmpty(str)) {
                                ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
                                Intrinsics.checkNotNull(imageRequestBuild);
                                arrayList.add(imageRequestBuild);
                            }
                        }
                        if (arrayList.size() != 0 && (t2 = (T) arrayList.toArray(new ImageRequest[0])) != null) {
                            return t2;
                        }
                    }
                    return null;
                }

                {
                    this.LIZ = listListOf;
                }
            });
        }
    }
}
