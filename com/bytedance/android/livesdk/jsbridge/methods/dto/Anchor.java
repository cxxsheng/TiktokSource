package com.bytedance.android.livesdk.jsbridge.methods.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public class Anchor implements Serializable {

    @SerializedName("anchor_content")
    public String content;

    @SerializedName("anchor_icon")
    public Icon icon;

    @SerializedName("anchor_id")
    public String id;

    @SerializedName("source")
    public int source;

    @SerializedName("anchor_tag")
    public String tag;

    @SerializedName("anchor_title")
    public String title;

    @SerializedName("anchor_business_type")
    public int type;

    /* loaded from: classes17.dex */
    public static class Icon implements Serializable {

        @SerializedName("file_hash")
        public String fileHash;

        @SerializedName("height")
        public int height;

        @SerializedName("data_size")
        public long size;

        @SerializedName("uri")
        public String uri;

        @SerializedName("url_key")
        public String urlKey;

        @SerializedName("url_list")
        public List<String> urls;

        @SerializedName("width")
        public int width;
    }
}
