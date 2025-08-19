package com.bytedance.android.ad.sdk.api.image;

import X.C2312151FVq;
import X.InterfaceC21372118dg;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.ad.sdk.model.AdImageParams;

/* loaded from: classes40.dex */
public interface IAdImageView {
    void LIZ(float f, float f2);

    void LIZIZ(C2312151FVq c2312151FVq);

    void LIZJ(InterfaceC21372118dg interfaceC21372118dg, AdImageParams adImageParams);

    void display(AdImageParams adImageParams, IAdImageDisplayListener iAdImageDisplayListener);

    void download(AdImageParams adImageParams, IAdImageDownloadListener iAdImageDownloadListener);

    View getView();

    void setCornersRadius(float f);

    void setScaleType(ImageView.ScaleType scaleType);
}
