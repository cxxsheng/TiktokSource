package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.PreviewCardConditionRecord;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zsj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917780Zsj extends FrameLayout {
    public final Room a;
    public final C917800Zsl b;
    public final PreviewCardConditionRecord c;
    public final C920120ZwV d;
    public final String e;
    public final Function0<Unit> f;

    public final C917800Zsl getCardsResponse() {
        return this.b;
    }

    public final Function0<Unit> getOnCardClick() {
        return this.f;
    }

    public final C920120ZwV getPreviewContext() {
        return this.d;
    }

    public final PreviewCardConditionRecord getRecord() {
        return this.c;
    }

    public final Room getRoom() {
        return this.a;
    }

    public final String getScene() {
        return this.e;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.backCard.v.RoomSmallCardView", "com_ss_android_ugc_aweme_feed_widget_backCard_view_RoomSmallCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C917780Zsj(Context context, Room room, C917800Zsl cardsResponse, PreviewCardConditionRecord previewCardConditionRecord, C920120ZwV c920120ZwV, String scene, Function0<Unit> onCardClick) {
        List<String> list;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(cardsResponse, "cardsResponse");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        this.a = room;
        this.b = cardsResponse;
        this.c = previewCardConditionRecord;
        this.d = c920120ZwV;
        this.e = scene;
        this.f = onCardClick;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2217, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c4i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageModel cover = room.getCover();
        if (cover != null) {
            list = cover.mUrls;
        } else {
            list = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        User owner = room.getOwner();
        sb.append(owner != null ? owner.getRealNickName() : null);
        textView.setText(StringBuilderCache.release(sb));
        Pair pairLIZJ = C917770Zsi.LIZJ(context);
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        layoutParams.width = ((Number) pairLIZJ.getFirst()).intValue();
        layoutParams.height = ((Number) pairLIZJ.getFirst()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS35S0200000_22(context, this, 44));
    }
}
