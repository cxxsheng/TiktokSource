package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.ui.StarView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293010BTs extends MiddlewareRoomWidget {
    public final C269250Aa8 a;
    public C0B15 b;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C0B15 c0b15 = this.b;
        if (c0b15 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.containerView, c0b15);
            this.b = null;
        }
    }

    public C293010BTs() {
        C269250Aa8 value;
        InterfaceC1162704Zy<C269250Aa8> interfaceC1162704ZyZk1;
        C297740Bez.e.getClass();
        C297740Bez c297740BezLIZ = C297750Bf0.LIZ();
        if (c297740BezLIZ != null && (interfaceC1162704ZyZk1 = c297740BezLIZ.Zk1()) != null) {
            value = interfaceC1162704ZyZk1.getValue();
        } else {
            value = null;
        }
        this.a = value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0B15, android.view.View] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C293020BTt c293020BTt;
        String str;
        InterfaceC1162304Zu interfaceC1162304Zu;
        super.onCreate();
        C297740Bez.e.getClass();
        C297740Bez c297740BezLIZ = C297750Bf0.LIZ();
        if (c297740BezLIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c297740BezLIZ.c.LIZ(c297740BezLIZ, C297740Bez.f[1])) == null || (c293020BTt = (C293020BTt) interfaceC1162304Zu.getValue()) == null) {
            c293020BTt = new C293020BTt(0, (int) this.context.getResources().getDimension(R.dimen.__res_0x7f070d10), (int) this.context.getResources().getDimension(R.dimen.__res_0x7f070d0f), 8388693);
        }
        C269250Aa8 c269250Aa8 = this.a;
        if (c269250Aa8 == null) {
            return;
        }
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? r5 = new FrameLayout(context) { // from class: X.0B15
            public Map<Integer, View> a;
            public final Integer[] b;
            public IImageModel c;
            public IImageModel d;
            public long e;
            public float f;
            public View.OnClickListener g;
            public View.OnClickListener h;

            public final IImageModel getAvatar() {
                return this.d;
            }

            public final IImageModel getLabel() {
                return this.c;
            }

            public final long getNumOfLink() {
                return this.e;
            }

            public final View.OnClickListener getOnCloseClickListener() {
                return this.h;
            }

            public final View.OnClickListener getOnConfirmClickListener() {
                return this.g;
            }

            public final float getScore() {
                return this.f;
            }

            public final Integer[] getStarsId() {
                return this.b;
            }

            public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
                this.h = onClickListener;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.lgb), onClickListener);
            }

            public final void setOnConfirmClickListener(View.OnClickListener onClickListener) {
                this.g = onClickListener;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.tv_confirm), onClickListener);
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
                if (Boolean.TRUE != null) {
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                            v2.LIZJ(true, motionEvent, this);
                            return true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.ui.ProfileCard", "com_bytedance_android_live_liveinteract_interact_audience_ui_ProfileCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            public final void setAnchor(boolean z) {
                int i;
                TextView textView = (TextView) LIZ(R.id.tv_confirm);
                Resources resources = getContext().getResources();
                if (z) {
                    i = R.string.__res_0x7f119c9e;
                } else {
                    i = R.string.__res_0x7f119c9b;
                }
                textView.setText(resources.getString(i));
            }

            public final void setAvatar(IImageModel iImageModel) {
                int i;
                this.d = iImageModel;
                ImageView imageView = (ImageView) LIZ(R.id.lf6);
                if (iImageModel != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
                if (iImageModel != null) {
                    TransmitHandler transmitHandler = ImageLoader.LIZ;
                    new C286290B3w(iImageModel).LIZ((HSImageView) LIZ(R.id.lf6));
                }
            }

            public final void setLabel(IImageModel iImageModel) {
                int i;
                this.c = iImageModel;
                ImageView imageView = (ImageView) LIZ(R.id.uy__res_0x7f0a897a);
                if (iImageModel != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
                if (iImageModel != null) {
                    TransmitHandler transmitHandler = ImageLoader.LIZ;
                    new C286290B3w(iImageModel).LIZ((HSImageView) LIZ(R.id.uy__res_0x7f0a897a));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = new LinkedHashMap();
                LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c77, this);
                this.b = new Integer[]{Integer.valueOf(R.id.yxj), Integer.valueOf(R.id.yxk), Integer.valueOf(R.id.yxl), Integer.valueOf(R.id.yxm), Integer.valueOf(R.id.yxn)};
            }

            public final void setNumOfLink(long j) {
                String string;
                if (j < 0) {
                    return;
                }
                this.e = j;
                TextView textView = (TextView) LIZ(R.id.tv_content);
                if (j != 0) {
                    string = getContext().getResources().getString(R.string.__res_0x7f119c9c, Long.valueOf(j));
                } else {
                    string = getContext().getResources().getString(R.string.__res_0x7f119c9d);
                }
                textView.setText(string);
            }

            public final void setScore(float f) {
                if (f >= 0.0f && f <= 5.0f) {
                    this.f = f;
                    for (Integer num : this.b) {
                        int iIntValue = num.intValue();
                        if (f > 0.0f) {
                            if (f < 1.0f) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, iIntValue);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                ((StarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setPercent(f);
                                f = 0.0f;
                            } else {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, iIntValue);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                ((StarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setPercent(1.0f);
                                f -= 1.0f;
                            }
                        } else {
                            return;
                        }
                    }
                    return;
                }
                HashMap map = new HashMap();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("score set not within boundary, score ");
                sb.append(f);
                map.put("log", StringBuilderCache.release(sb));
                C0CF8.LJJIFFI("ProfileCard", map);
            }
        };
        r5.setAnchor(c269250Aa8.LIZ);
        r5.setLabel(c269250Aa8.LIZIZ);
        r5.setAvatar(c269250Aa8.LIZJ);
        r5.setNumOfLink(c269250Aa8.LIZLLL);
        r5.setScore(c269250Aa8.LJ);
        r5.setOnCloseClickListener(new ACListenerS41S0100000_3(this, 69));
        r5.setOnConfirmClickListener(new ACListenerS43S0100000_6(this, 176));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) getContext().getResources().getDimension(R.dimen.__res_0x7f070d11), (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070d0e));
        layoutParams.leftMargin = c293020BTt.LIZ;
        layoutParams.topMargin = c293020BTt.LIZIZ;
        layoutParams.rightMargin = c293020BTt.LIZJ;
        layoutParams.bottomMargin = c293020BTt.LIZLLL;
        layoutParams.gravity = c293020BTt.LJ;
        this.containerView.addView((View) r5, layoutParams);
        this.b = r5;
        HashMap map = new HashMap();
        map.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        if (Intrinsics.areEqual(C309360Bxj.LJIIJJI(this).isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 0) {
                str = "user";
            } else {
                str = "guest";
            }
        }
        map.put("user_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_rechargeable_card_show", map, IRoom.class, C274780Aj3.class);
    }
}
