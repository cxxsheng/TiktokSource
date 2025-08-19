package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740320vHP extends LinearLayout {
    public Map<Integer, View> a;
    public Map<String, String> b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public final void LIZIZ() {
        InterfaceC1740150vH8 interaction = PlatformAbility.LIZIZ.getInteraction();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        User userLIZ = C1857550yKU.LIZ();
        String str = this.b.get("enter_from");
        if (str == null) {
            str = "";
        }
        String str2 = this.b.get("enter_method");
        if (str2 == null) {
            str2 = "";
        }
        interaction.LIZ(context, str, str2, this.b.get("enter_scene"), userLIZ, false);
    }

    public final void setMobParams(Map<String, String> mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.b = mobParams;
    }

    public final void setViewColor(C1740440vHb c1740440vHb) {
        if (c1740440vHb == null) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id.dwk);
        if (textView != null) {
            textView.setTextColor(c1740440vHb.LIZ);
        }
        setBackgroundColor(c1740440vHb.LIZIZ);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.clo4.ui.CloneXEmojiGuideView", "com_ss_android_ugc_aweme_emoji_clonex_ui_CloneXEmojiGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740320vHP(Context context) throws Throwable {
        C1746130vQm c1746130vQmUserFrescoImCache;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.a = new LinkedHashMap();
        this.b = MapsKt__MapsKt.emptyMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0f70, this, true);
        setGravity(17);
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.dwj), new ACListenerS40S0100000_2(this, 4695));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.dwl), new ACListenerS40S0100000_2(this, 4696));
        TouchAnimationUtils.alphaAnimation(LIZ(R.id.dwj));
        TouchAnimationUtils.alphaAnimation(LIZ(R.id.dwl));
        String strLIZIZ = C0LKU.LIZ().LIZIZ();
        strLIZIZ = strLIZIZ == null ? "" : strLIZIZ;
        LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) LIZ(R.id.dwl));
        builder.LIZIZ.LIZLLL = getWidth();
        builder.LIZIZ.LJ = getHeight();
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ));
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZIZ = urlModel;
        loadParams.LJI = true;
        IIMInternalService.Companion.getClass();
        IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
        if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
            z = true;
        }
        builder.LIZIZ(z);
        C1883590z0U.LIZIZ(builder.LIZ());
    }
}
