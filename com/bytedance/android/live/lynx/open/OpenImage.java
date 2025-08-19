package com.bytedance.android.live.lynx.open;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class OpenImage extends UIImage<FrescoImageView> {
    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    public final /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenImage(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    public final FrescoImageView createView(Context context) {
        FrescoImageView frescoImageViewCreateView = super.createView(context);
        frescoImageViewCreateView.setFadeDuration(300);
        return frescoImageViewCreateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "fade-duration")
    public final void setFadeDuration(int i) {
        if (getView() != 0) {
            ((FrescoImageView) getView()).setFadeDuration(i);
        }
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.image.AbsUIImage
    public final void setSource(String str) {
        Object objCreateFailure;
        String scheme;
        String scheme2;
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ly.ope1.ope150", "seso", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri != null) {
            scheme = uri.getScheme();
        } else {
            scheme = null;
        }
        if (!Intrinsics.areEqual(scheme, "http")) {
            if (uri != null) {
                scheme2 = uri.getScheme();
            } else {
                scheme2 = null;
            }
            if (!Intrinsics.areEqual(scheme2, "https")) {
                super.setSource(str);
                return;
            }
        }
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "error");
        lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, "WebImage is not allowed.");
        lynxDetailEvent.addDetail("errCode", 40001);
        getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        super.setSource(null);
    }
}
