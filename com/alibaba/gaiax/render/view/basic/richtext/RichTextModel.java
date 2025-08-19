package com.alibaba.gaiax.render.view.basic.richtext;

import com.alibaba.gaiax.utils.GXExtJsonKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class RichTextModel {
    public static final Companion Companion = new Companion();
    public final List<ImageInfo> images;
    public final List<RangeInfo> ranges;
    public final String text;

    private Object[] getObjects() {
        return new Object[]{this.text, this.images, this.ranges};
    }

    public final RichTextModel copy(String str, List<ImageInfo> images, List<RangeInfo> ranges) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        return new RichTextModel(str, images, ranges);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RichTextModel) {
            return CheckNpe.checkEqual(((RichTextModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RichTextModel:%s,%s,%s", getObjects());
    }

    public final List<ImageInfo> getImages() {
        return this.images;
    }

    public final List<RangeInfo> getRanges() {
        return this.ranges;
    }

    public final String getText() {
        return this.text;
    }

    public RichTextModel() {
        this("", new ArrayList(), new ArrayList());
    }

    public static final class Companion {
        public final RichTextModel createByExtend(JSONObject textModel) {
            Intrinsics.checkNotNullParameter(textModel, "textModel");
            RichTextModel richTextModel = new RichTextModel(textModel.optString("text", null), new ArrayList(), new ArrayList());
            Companion companion = RichTextModel.Companion;
            companion.createImageList(textModel.optJSONArray("images"), richTextModel);
            companion.createRangeList(textModel.optJSONArray("ranges"), richTextModel);
            return richTextModel;
        }

        private final void createImageList(JSONArray jSONArray, RichTextModel richTextModel) {
            if (jSONArray != null) {
                GXExtJsonKt.forEach(jSONArray, new ALambdaS932S0100000_48(richTextModel, 0));
            }
        }

        private final void createRangeList(JSONArray jSONArray, RichTextModel richTextModel) {
            if (jSONArray != null) {
                GXExtJsonKt.forEach(jSONArray, new ALambdaS932S0100000_48(richTextModel, 1));
            }
        }
    }

    public RichTextModel(String str) {
        this(str, new ArrayList(), new ArrayList());
    }

    public RichTextModel(String str, List<ImageInfo> list) {
        this(str, list, new ArrayList());
    }

    public RichTextModel(String str, List<ImageInfo> images, List<RangeInfo> ranges) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        this.text = str;
        this.images = images;
        this.ranges = ranges;
    }
}
