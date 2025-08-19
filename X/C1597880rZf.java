package X;

import Y.ACListenerS3S1200000_6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597880rZf extends FrameLayout {
    public final ViewGroup a;
    public final CombinedTextRenderView b;
    public final View c;
    public final TextView d;
    public long e;
    public int f;
    public boolean g;
    public final List<Long> h;
    public final List<Long> i;
    public Function0<Unit> j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C1597780rZV f3486m;
    public final C1599290rbw n;

    public final C1597780rZV getComboStats() {
        return this.f3486m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
    }

    public final ManyAnimator.Controller getComboAnim() {
        return (ManyAnimator.Controller) this.k.getValue();
    }

    public final Runnable getComboRunnable() {
        return (Runnable) this.l.getValue();
    }

    public final void LIZIZ() {
        this.g = false;
        if (getComboAnim().LIZIZ()) {
            getComboAnim().LIZ();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, getComboRunnable());
        this.c.setVisibility(8);
    }

    public final void setComboStats(C1597780rZV c1597780rZV) {
        this.f3486m = c1597780rZV;
    }

    private final void setContent(ITrayEffectMessage iTrayEffectMessage) {
        CombinedText content = iTrayEffectMessage.getContent();
        if (content == null) {
            return;
        }
        this.b.LIZ(content, this.n);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.com.com357", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_common_CommonTrayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBackground(final ITrayEffectMessage iTrayEffectMessage) {
        IImageModel iImageModel;
        String str;
        GradientDrawable gradientDrawable;
        ITrayEffectMessage.Background background = iTrayEffectMessage.getBackground();
        if (background != null) {
            iImageModel = background.backgroundImage;
        } else {
            iImageModel = null;
        }
        ITrayEffectMessage.Background background2 = iTrayEffectMessage.getBackground();
        if (background2 != null) {
            str = background2.backgroundColor;
        } else {
            str = null;
        }
        if (iImageModel != null) {
            this.b.setBackground(null);
            ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
            CombinedTextRenderView combinedTextRenderView = this.b;
            InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0Bgk
                @Override // X.InterfaceC1606730rnw
                public final void onFail() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load background image failed. msgId=");
                    sb.append(iTrayEffectMessage.getMessageId());
                    ALogger.e("CommonTrayView", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1606730rnw
                public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                    Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                    ALogger.i("CommonTrayView", "load background image success");
                }
            };
            companion.getClass();
            ResizableImageLoader.Companion.LIZ(combinedTextRenderView, iImageModel, interfaceC1606730rnw, 0.0f);
            return;
        }
        Drawable background3 = this.b.getBackground();
        if (!(background3 instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background3) == null) {
            return;
        }
        try {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use bg color ");
            sb.append(str);
            ALogger.i("CommonTrayView", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.com.com357", "seba", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parse color ");
            sb2.append(str);
            sb2.append(" failed");
            ALogger.e("CommonTrayView", StringBuilderCache.release(sb2), e);
        }
    }

    public final void LIZ(final ITrayEffectMessage msg) {
        SchemaInfo schemaInfo;
        String schemaUrl;
        Intrinsics.checkNotNullParameter(msg, "msg");
        setContent(msg);
        setBackground(msg);
        CombinedText content = msg.getContent();
        if (content != null && (schemaInfo = content.getSchemaInfo()) != null && (schemaUrl = schemaInfo.getSchemaUrl()) != null && schemaUrl.length() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS3S1200000_6(this, msg, schemaUrl, 4));
            this.b.setOnSchemaHandleListener(new InterfaceC1599930rcy() { // from class: X.0B47
                @Override // X.InterfaceC1599930rcy
                public final void LIZ(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handle schema ");
                    sb.append(schema);
                    ALogger.i("CommonTrayView", StringBuilderCache.release(sb));
                    ITrayEffectMessage msg2 = msg;
                    Intrinsics.checkNotNullParameter(msg2, "msg");
                    C2594609zR.LIZ("livesdk_common_tray_click", msg2);
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, null);
            this.b.setOnSchemaHandleListener(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1597880rZf(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4222, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.etk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        CombinedTextRenderView combinedTextRenderView = (CombinedTextRenderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = combinedTextRenderView;
        combinedTextRenderView.setGravity(16);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9a), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 327));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 328));
        this.n = new C1599290rbw(new C1599560rcN(UtilityKotlinExtentionsKt.LJIIIZ(14), true, true, 1662), new C1599650rcW(UtilityKotlinExtentionsKt.LJIIJ(22), UtilityKotlinExtentionsKt.LJIIJ(22)));
    }
}
