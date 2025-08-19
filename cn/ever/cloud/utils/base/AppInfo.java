package cn.ever.cloud.utils.base;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class AppInfo {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final AppInfo INSTANCE;
    public static String did;
    public static String sdkVersion;
    public static String sf;
    public static final ReadWriteProperty uid$delegate;

    public final long getUid() {
        return ((Number) uid$delegate.getValue(this, $$delegatedProperties[0])).longValue();
    }

    public final void setUid(long j) {
        uid$delegate.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    public final String getDid() {
        String str = did;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("did");
        }
        return str;
    }

    public final String getSdkVersion() {
        String str = sdkVersion;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkVersion");
        }
        return str;
    }

    public final String getSf() {
        String str = sf;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sf");
        }
        return str;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AppInfo.class, "uid", "getUid()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        INSTANCE = new AppInfo();
        uid$delegate = Delegates.INSTANCE.notNull();
    }

    public final void setDid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        did = str;
    }

    public final void setSdkVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        sdkVersion = str;
    }

    public final void setSf(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        sf = str;
    }

    public final void setup(long j, String did2, String sdkVersion2, String sf2) {
        Intrinsics.checkNotNullParameter(did2, "did");
        Intrinsics.checkNotNullParameter(sdkVersion2, "sdkVersion");
        Intrinsics.checkNotNullParameter(sf2, "sf");
        setUid(j);
        did = did2;
        sdkVersion = sdkVersion2;
        sf = sf2;
    }
}
