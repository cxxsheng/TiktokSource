package com.bytedance.android.livesdk.interactivity.api;

import X.C078W;
import X.C1621730sC8;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.interactivity.im.IMServiceWidget;
import com.bytedance.android.livesdk.interactivity.im.IMToolbarBehavior;
import com.bytedance.android.livesdk.interactivity.im.IMToolbarMoreBehavior;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class IMService implements IIMService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IIMService
    public Class<? extends LiveRecyclableWidget> getIMServiceWidget() {
        return IMServiceWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IIMService
    public void initServiceProxy() {
        C1621730sC8 c1621730sC8 = C1621730sC8.LIZ;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            iHostBusiness.onUpdateHostIMProxy(c1621730sC8);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IIMService
    public C078W getImBehavior(BitmapDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        return new IMToolbarBehavior(drawable);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IIMService
    public C078W getImBehaviorInMore(BitmapDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        return new IMToolbarMoreBehavior(new BitmapDrawable(drawable.getBitmap().copy(Bitmap.Config.ARGB_8888, true)));
    }
}
