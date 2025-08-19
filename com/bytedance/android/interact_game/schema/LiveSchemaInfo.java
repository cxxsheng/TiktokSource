package com.bytedance.android.interact_game.schema;

import X.C2220261BoL;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.LruCache;
import com.bytedance.android.interact_game.schema.LiveSchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LiveSchemaInfo implements Parcelable {
    public final Uri a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 6));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 9));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 7));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 8));
    public static final LruCache<String, LiveSchemaInfo> f = new LruCache<>(50);
    public static final Parcelable.Creator<LiveSchemaInfo> CREATOR = new Parcelable.Creator<LiveSchemaInfo>() { // from class: X.0eYm
        @Override // android.os.Parcelable.Creator
        public final LiveSchemaInfo[] newArray(int i) {
            return new LiveSchemaInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveSchemaInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Parcelable parcelable = parcel.readParcelable(Uri.class.getClassLoader());
            Intrinsics.checkNotNull(parcelable);
            return new LiveSchemaInfo((Uri) parcelable);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Host {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Host[] $VALUES;
        public static final C2220261BoL Companion;
        public static final Host MICROAPP;
        public static final Host MICROGAME;
        public final String value;

        public static EnumEntries<Host> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Host[] values() {
            return (Host[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.1BoL] */
        static {
            Host host = new Host("MICROAPP", 0, "microapp");
            MICROAPP = host;
            Host host2 = new Host("MICROGAME", 1, "microgame");
            MICROGAME = host2;
            Host[] hostArr = {host, host2};
            $VALUES = hostArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hostArr);
            Companion = new Object() { // from class: X.1BoL
            };
        }

        public static Host valueOf(String str) {
            return (Host) Enum.valueOf(Host.class, str);
        }

        public Host(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String string = this.a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean equals(Object obj) {
        if (Intrinsics.areEqual(obj, this)) {
            return true;
        }
        if (obj instanceof LiveSchemaInfo) {
            return Intrinsics.areEqual(this.a, ((LiveSchemaInfo) obj).a);
        }
        return false;
    }

    public LiveSchemaInfo(Uri uri) {
        this.a = uri;
    }

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return this.a.getQueryParameter(key);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.int19.sc.liv257", "gcusfie", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SchemaInfo", e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.a, i);
    }
}
