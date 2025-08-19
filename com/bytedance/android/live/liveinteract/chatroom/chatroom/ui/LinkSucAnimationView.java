package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import X.C0XNL;
import X.InterfaceC663280PtD;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkSucAnimationView extends HSImageView {
    public ImageView a;
    public TextView b;
    public IMatchEffect c;
    public String d;
    public IImageModel e;
    public InterfaceC663280PtD f;
    public Function0<Unit> g;
    public boolean h;
    public boolean i;

    public LinkSucAnimationView() {
        throw null;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = true;
        this.i = false;
        ImageStopLossLanect.clearImage(this);
    }

    public final void setCallback(InterfaceC663280PtD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCallback, callback=");
        sb.append(callback);
        ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb));
        this.f = callback;
    }

    public final void setGuestAvatar(ImageView guestAvatar) {
        Intrinsics.checkNotNullParameter(guestAvatar, "guestAvatar");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setGuestAvatar, avatar=");
        sb.append(guestAvatar);
        ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb));
        this.a = guestAvatar;
    }

    public final void setGuestName(TextView guestName) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setGuestName, guestName=");
        sb.append(guestName);
        ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb));
        this.b = guestName;
    }

    @Override // com.bytedance.android.live.core.widget.HSImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.ui.LinkSucAnimationView", "com_bytedance_android_live_liveinteract_chatroom_chatroom_ui_LinkSucAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkSucAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
