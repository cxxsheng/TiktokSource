package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432270GqU<T> implements ServiceLoadSuccessCallback {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ Creation LIZIZ;

    public C432270GqU(Context context, Creation creation) {
        this.LIZ = context;
        this.LIZIZ = creation;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
    public final void onSuccess(Object obj, String str) {
        IComposerService iComposerServiceComposerService;
        IExternalService iExternalService = (IExternalService) obj;
        if (iExternalService != null && (iComposerServiceComposerService = iExternalService.composerService()) != null) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            AlbumComposer album = this.LIZIZ.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum((Activity) context, album, this.LIZIZ.getEditor(), (PublishComposer) null, this.LIZIZ.getBizData(), this.LIZIZ.getFeatureConfig(), this.LIZIZ.getFlowConfig(), (Callback) null);
        }
    }
}
