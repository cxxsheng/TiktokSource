package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747190TCo implements InterfaceC747200TCp {
    public final InterfaceC747200TCp LIZ;

    @Override // X.InterfaceC747200TCp
    public final void LIZ(BaseShortVideoContext videoPublishEditModel, CommonItemView videoSyncItem) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(videoSyncItem, "videoSyncItem");
        this.LIZ.LIZ(videoPublishEditModel, videoSyncItem);
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LIZIZ(BaseShortVideoContext baseShortVideoContext) {
        return this.LIZ.LIZIZ(baseShortVideoContext);
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LIZJ(BaseShortVideoContext baseShortVideoContext) {
        return this.LIZ.LIZJ(baseShortVideoContext);
    }

    @Override // X.InterfaceC747200TCp
    public final void LIZLLL(BaseShortVideoContext baseShortVideoContext) {
        this.LIZ.LIZLLL(baseShortVideoContext);
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LJ(BaseShortVideoContext baseShortVideoContext) {
        return this.LIZ.LJ(baseShortVideoContext);
    }

    @Override // X.InterfaceC747200TCp
    public final void LJFF(BaseShortVideoContext videoPublishEditModel, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LIZ.LJFF(videoPublishEditModel, false, z2, str);
    }

    @Override // X.InterfaceC747200TCp
    public final void LJI(BaseShortVideoContext videoPublishEditModel, boolean z) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LIZ.LJI(videoPublishEditModel, z);
    }

    @Override // X.InterfaceC747200TCp
    public final void LJII(BaseShortVideoContext baseShortVideoContext, FragmentActivity context, View advanceSettingItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(advanceSettingItem, "advanceSettingItem");
        this.LIZ.LJII(baseShortVideoContext, context, advanceSettingItem);
    }

    @Override // X.InterfaceC747200TCp
    public final void LJIIIIZZ(BaseShortVideoContext videoPublishEditModel, String str) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LIZ.LJIIIIZZ(videoPublishEditModel, str);
    }

    @Override // X.InterfaceC747200TCp
    public final String LJIIIZ(Context context, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIIZ(context, baseShortVideoContext);
    }

    @Override // X.InterfaceC747200TCp
    public final void LJIIJ(float f, CommonItemView videoSyncItem) {
        Intrinsics.checkNotNullParameter(videoSyncItem, "videoSyncItem");
        this.LIZ.LJIIJ(f, videoSyncItem);
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LJIIJJI(BaseShortVideoContext baseShortVideoContext) {
        return this.LIZ.LJIIJJI(baseShortVideoContext);
    }

    @Override // X.InterfaceC747200TCp
    public final void LJIIL(BaseShortVideoContext videoPublishEditModel, CommonItemView commonItemView, CommonItemView videoSyncItem) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(videoSyncItem, "videoSyncItem");
        this.LIZ.LJIIL(videoPublishEditModel, commonItemView, videoSyncItem);
    }

    @Override // X.InterfaceC747200TCp
    public final String LJIILIIL(Context context, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIILIIL(context, baseShortVideoContext);
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LJIILJJIL(BaseShortVideoContext baseShortVideoContext) {
        return this.LIZ.LJIILJJIL(baseShortVideoContext);
    }

    public C747190TCo(C748020TFt real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }
}
