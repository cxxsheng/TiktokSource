package com.bytedance.android.live.lynx.ui;

import android.content.Context;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxInternalEvent;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.ImageLoaderCallback;
import com.lynx.tasm.ui.image.UIImage;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EcomCustomUIImage extends UIImage<ECCustomFrescoImageView> {
    public EcomCustomUIImage(LynxContext lynxContext) {
        super(lynxContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "fade-duration")
    public final void setFadeDuration(int i) {
        if (getView() != 0) {
            ((FrescoImageView) getView()).setFadeDuration(i);
        }
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ECCustomFrescoImageView createView(Context context) {
        this.mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        Intrinsics.checkNotNull(context);
        ECCustomFrescoImageView eCCustomFrescoImageView = new ECCustomFrescoImageView(context, this.mDraweeControllerBuilder, null, null);
        eCCustomFrescoImageView.setImageLoaderCallback(new ImageLoaderCallback() { // from class: X.0zGU
            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public final void onImageLoadFailed(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.LIZ.getSign(), "error");
                lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, errorMsg);
                this.LIZ.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                this.LIZ.getLynxContext().getEventEmitter().sendInternalEvent(new LynxInternalEvent(this.LIZ.getSign(), 0));
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public final void onImageLoadSuccess(int i, int i2) {
                Map<String, EventsListener> map = this.LIZ.mEvents;
                if (map != null && map.containsKey(TrackLoadSettingsAtom.TYPE)) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.LIZ.getSign(), TrackLoadSettingsAtom.TYPE);
                    lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
                    lynxDetailEvent.addDetail("width", Integer.valueOf(i));
                    this.LIZ.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                }
            }
        });
        eCCustomFrescoImageView.setFadeDuration(300);
        return eCCustomFrescoImageView;
    }
}
