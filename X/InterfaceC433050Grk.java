package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;

/* renamed from: X.0Grk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC433050Grk extends InterfaceC2239708jI {
    void onCollectStickerFailed(NewFaceStickerBean newFaceStickerBean, ExceptionResult exceptionResult);

    void onCollectStickerSuccess(NewFaceStickerBean newFaceStickerBean);

    void onLoadMultiPortraitListFailed();

    void onLoadMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse);

    void onLoadProfilePortraitFailed(C433060Grl c433060Grl);

    void onLoadProfilePortraitSuccess(C433060Grl c433060Grl);

    void onLoadStickPropDetailFail(Exception exc);

    void onLoadStickPropDetailSuccess(NewFaceStickerListBean newFaceStickerListBean);
}
