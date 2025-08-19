package com.bytedance.android.ec.model;

import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class GalleryMediaModel extends GalleryModel {
    public static final Companion Companion = new Companion();
    public String backupUrl;
    public String contentDescription;
    public String coverUrl;
    public View customView;
    public String findSameGoodsSchema;
    public Integer height;
    public Bundle kolVideoExtraInfo;
    public BitmapDrawable placeHolderDrawable;
    public String skuDescTitle;
    public String thumbnail;
    public int type = 1;
    public String url;
    public String vid;
    public Integer width;

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final View getCustomView() {
        return this.customView;
    }

    public final String getFindSameGoodsSchema() {
        return this.findSameGoodsSchema;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Bundle getKolVideoExtraInfo() {
        return this.kolVideoExtraInfo;
    }

    public final BitmapDrawable getPlaceHolderDrawable() {
        return this.placeHolderDrawable;
    }

    public final String getSkuDescTitle() {
        return this.skuDescTitle;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    @Override // com.bytedance.android.ec.model.GalleryModel
    public int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public static final class Companion {
        public final GalleryMediaModel transferToCustomViewModel() {
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setType(9);
            return galleryMediaModel;
        }

        public final GalleryMediaModel transferToImageModel(BitmapDrawable bitmapDrawable) {
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setType(1);
            galleryMediaModel.setPlaceHolderDrawable(bitmapDrawable);
            return galleryMediaModel;
        }

        public final GalleryMediaModel transferToViewModel(View view, String str) {
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setType(3);
            galleryMediaModel.setCustomView(view);
            galleryMediaModel.setContentDescription(str);
            return galleryMediaModel;
        }

        public final GalleryMediaModel transferToImageModel(String str, String str2) {
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setType(1);
            galleryMediaModel.setUrl(str);
            galleryMediaModel.setThumbnail(str2);
            return galleryMediaModel;
        }

        public final GalleryMediaModel fromECUrlModel(ECUrlModel ecUrlModel, boolean z, String str, String str2) {
            int i;
            Intrinsics.checkNotNullParameter(ecUrlModel, "ecUrlModel");
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            if (!z) {
                i = 1;
            } else {
                i = 6;
            }
            galleryMediaModel.setType(i);
            galleryMediaModel.setUrl(ecUrlModel.getFirstUrl());
            galleryMediaModel.setWidth(Integer.valueOf(ecUrlModel.getWidth()));
            galleryMediaModel.setHeight(Integer.valueOf(ecUrlModel.getHeight()));
            galleryMediaModel.setContentDescription(str);
            galleryMediaModel.setSkuDescTitle(str2);
            return galleryMediaModel;
        }

        public final GalleryMediaModel transECUrlToPhoto(ECUrlModel urlModel, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(urlModel, "urlModel");
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setType(4);
            galleryMediaModel.setUrl(urlModel.getFirstUrl());
            galleryMediaModel.setWidth(Integer.valueOf(urlModel.getWidth()));
            galleryMediaModel.setHeight(Integer.valueOf(urlModel.getHeight()));
            galleryMediaModel.setFindSameGoodsSchema(str);
            galleryMediaModel.setContentDescription(str2);
            galleryMediaModel.setSkuDescTitle(str3);
            return galleryMediaModel;
        }

        public final GalleryMediaModel transferToVideoModel(String str, String str2, Integer num, Integer num2, String str3) {
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setType(2);
            galleryMediaModel.setUrl(str);
            galleryMediaModel.setCoverUrl(str2);
            galleryMediaModel.setWidth(num);
            galleryMediaModel.setHeight(num2);
            galleryMediaModel.setContentDescription(str3);
            return galleryMediaModel;
        }
    }

    public final void setBackupUrl(String str) {
        this.backupUrl = str;
    }

    public final void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setCustomView(View view) {
        this.customView = view;
    }

    public final void setFindSameGoodsSchema(String str) {
        this.findSameGoodsSchema = str;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setKolVideoExtraInfo(Bundle bundle) {
        this.kolVideoExtraInfo = bundle;
    }

    public final void setPlaceHolderDrawable(BitmapDrawable bitmapDrawable) {
        this.placeHolderDrawable = bitmapDrawable;
    }

    public final void setSkuDescTitle(String str) {
        this.skuDescTitle = str;
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
    }

    @Override // com.bytedance.android.ec.model.GalleryModel
    public void setType(int i) {
        this.type = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }
}
