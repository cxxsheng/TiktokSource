package com.alibaba.gaiax.api;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import com.alibaba.gaiax.template.GXDataBinding;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.template.GXTemplate;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXRegisterCenterApi {

    public interface GXIExtensionBizMap {
        void convert(GXTemplateItem gXTemplateItem);
    }

    public interface GXIExtensionColor {
        Integer convert(Context context, String str);
    }

    public interface GXIExtensionDataBinding {
        GXDataBinding create(String str, Object obj);
    }

    public interface GXIExtensionException {
        void exception(Exception exc);
    }

    public interface GXIExtensionExpression {
        GXIExpression create(String str, Object obj);

        boolean isTrue(String str, Object obj);
    }

    public interface GXIExtensionFontFamily {
        Typeface fontFamily(String str);
    }

    public interface GXIExtensionSize {
        Float convert(float f);

        Float create(String str);
    }

    public interface GXIExtensionStaticProperty {
        Object convert(GXParams gXParams);

        public static final class GXParams {
            public final String propertyName;
            public final Object value;

            private Object[] getObjects() {
                return new Object[]{this.propertyName, this.value};
            }

            public final GXParams copy(String propertyName, Object value) {
                Intrinsics.checkNotNullParameter(propertyName, "propertyName");
                Intrinsics.checkNotNullParameter(value, "value");
                return new GXParams(propertyName, value);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof GXParams) {
                    return CheckNpe.checkEqual(((GXParams) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            public String toString() {
                return CheckNpe.toStringFormat("GXRegisterCenterApi$GXIExtensionStaticProperty$GXParams:%s,%s", getObjects());
            }

            public final String getPropertyName() {
                return this.propertyName;
            }

            public final Object getValue() {
                return this.value;
            }

            public GXParams(String propertyName, Object value) {
                Intrinsics.checkNotNullParameter(propertyName, "propertyName");
                Intrinsics.checkNotNullParameter(value, "value");
                this.propertyName = propertyName;
                this.value = value;
            }
        }
    }

    public interface GXIExtensionTemplateSource {
        GXTemplate getTemplate(GXTemplateItem gXTemplateItem);
    }

    public interface GXIExtensionViewClass {
        String convert(String str);
    }

    /* loaded from: classes32.dex */
    public static abstract class GXImageDownloadCallback {
        public void onError() {
        }

        public abstract void onSuccess(Bitmap bitmap);
    }

    /* loaded from: classes32.dex */
    public interface GXImageLoader {
        void loadImage(String str, GXImageDownloadCallback gXImageDownloadCallback);
    }

    /* loaded from: classes44.dex */
    public interface GXMonitor {
        void onImageLoadSuccess(long j, String str);
    }
}
