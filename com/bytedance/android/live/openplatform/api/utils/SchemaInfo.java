package com.bytedance.android.live.openplatform.api.utils;

import X.C1469700oEv;
import X.C1469710oEw;
import X.C1469720oEx;
import X.C1469740oEz;
import X.C651402Zh;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class SchemaInfo {
    public static final JSONObject LJIILL = new JSONObject();
    public static final Set<String> LJIILLIIL = SetsKt__SetsKt.setOf((Object[]) new String[]{"start_page", "token", "version_type", "version", Scene.SCENE_SERVICE, Constants.APP_ID, "bdp_log", "bdpsum"});
    public static final C651402Zh<String, SchemaInfo> LJIIZILJ = new C651402Zh<>(50);
    public final Uri LIZ;
    public final Host LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public String LJ;
    public JSONObject LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public final Lazy LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public JSONObject LJIILJJIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Host {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Host[] $VALUES;
        public static final C1469700oEv Companion;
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

        static {
            Host host = new Host("MICROAPP", 0, "microapp");
            MICROAPP = host;
            Host host2 = new Host("MICROGAME", 1, "microgame");
            MICROGAME = host2;
            Host[] hostArr = {host, host2};
            $VALUES = hostArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hostArr);
            Companion = new C1469700oEv();
        }

        public static Host valueOf(String str) {
            return (Host) Enum.valueOf(Host.class, str);
        }

        public Host(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LaunchMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LaunchMode[] $VALUES;
        public static final C1469710oEw Companion;
        public static final LaunchMode HOST_STACK;
        public final String mode = "hostStack";

        public static EnumEntries<LaunchMode> getEntries() {
            return $ENTRIES;
        }

        public final String getMode() {
            return this.mode;
        }

        public static LaunchMode[] values() {
            return (LaunchMode[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [X.0oEw] */
        static {
            LaunchMode launchMode = new LaunchMode();
            HOST_STACK = launchMode;
            LaunchMode[] launchModeArr = {launchMode};
            $VALUES = launchModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(launchModeArr);
            Companion = new Object() { // from class: X.0oEw
            };
        }

        public static LaunchMode valueOf(String str) {
            return (LaunchMode) Enum.valueOf(LaunchMode.class, str);
        }
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VersionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VersionType[] $VALUES;
        public static final C1469720oEx Companion;
        public static final VersionType audit;
        public static final VersionType current;
        public static final VersionType latest;
        public static final VersionType local_dev;
        public static final VersionType preview;

        public static EnumEntries<VersionType> getEntries() {
            return $ENTRIES;
        }

        public static VersionType[] values() {
            return (VersionType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [X.0oEx] */
        static {
            VersionType versionType = new VersionType("current", 0);
            current = versionType;
            VersionType versionType2 = new VersionType("latest", 1);
            latest = versionType2;
            VersionType versionType3 = new VersionType("audit", 2);
            audit = versionType3;
            VersionType versionType4 = new VersionType("preview", 3);
            preview = versionType4;
            VersionType versionType5 = new VersionType("local_dev", 4);
            local_dev = versionType5;
            VersionType[] versionTypeArr = {versionType, versionType2, versionType3, versionType4, versionType5};
            $VALUES = versionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(versionTypeArr);
            Companion = new Object() { // from class: X.0oEx
            };
        }

        public static VersionType valueOf(String str) {
            return (VersionType) Enum.valueOf(VersionType.class, str);
        }

        public VersionType(String str, int i) {
        }
    }

    public final String LJII() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String LIZ() {
        String str = this.LIZJ;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strValueOf = String.valueOf(LIZJ(Constants.APP_ID));
            this.LIZJ = strValueOf;
            return strValueOf;
        }
        return str;
    }

    public final JSONObject LIZIZ() {
        JSONObject jSONObject = this.LJFF;
        if (jSONObject == LJIILL || jSONObject == null) {
            JSONObject jSONObjectLIZIZ = C1469740oEz.LIZIZ(LIZJ("bdp_log"));
            this.LJFF = jSONObjectLIZIZ;
            return jSONObjectLIZIZ;
        }
        return jSONObject;
    }

    public final String LJ() {
        String str = this.LJIIIIZZ;
        if (str == "UNINITIALIZED_STRING" || str == null) {
            String strLIZJ = LIZJ("start_page");
            this.LJIIIIZZ = strLIZJ;
            return strLIZJ;
        }
        return str;
    }

    static {
        SetsKt__SetsKt.hashSetOf("ttc9b5bf08568f9ab2", "tt28f55e48b7ce0cb6");
    }

    public final String LIZLLL() {
        boolean z;
        String strLIZJ = this.LJIILIIL;
        if (strLIZJ != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        if (!z || strLIZJ == null) {
            JSONObject jSONObjectLIZIZ = LIZIZ();
            if ((jSONObjectLIZIZ == null || (strLIZJ = jSONObjectLIZIZ.optString("location")) == null || strLIZJ.length() == 0) && (strLIZJ = LIZJ("location")) == null) {
                strLIZJ = "";
            }
            this.LJIILIIL = strLIZJ;
        }
        return strLIZJ;
    }

    public final String LJFF() {
        boolean z;
        List<String> listSplit;
        String str = this.LJIIIZ;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (!z || str == null) {
            String strLJ = LJ();
            if (strLJ != null && (listSplit = new Regex("\\?").split(strLJ, 0)) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit, 0);
            }
            this.LJIIIZ = str2;
            return str2;
        }
        return str;
    }

    public final String LJI() {
        boolean z;
        List<String> listSplit;
        String str = this.LJIIJJI;
        if (str != "UNINITIALIZED_STRING") {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (!z || str == null) {
            String strLJ = LJ();
            if (strLJ != null && (listSplit = new Regex("\\?").split(strLJ, 0)) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit, 1);
            }
            this.LJIIJJI = str2;
            return str2;
        }
        return str;
    }

    public final String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return this.LIZ.getQueryParameter(key);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.ut.SchemaInfo", "gcusfie", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (Intrinsics.areEqual(obj, this)) {
            return true;
        }
        if (obj instanceof SchemaInfo) {
            return Intrinsics.areEqual(this.LIZ, ((SchemaInfo) obj).LIZ);
        }
        return false;
    }

    public SchemaInfo(Uri uri) {
        this.LIZ = uri;
        if (!TextUtils.isEmpty(uri.getScheme())) {
            Intrinsics.checkNotNull(uri.getScheme());
        }
        C1469700oEv c1469700oEv = Host.Companion;
        String host = uri.getHost();
        c1469700oEv.getClass();
        Host hostLIZ = C1469700oEv.LIZ(host);
        this.LIZIZ = hostLIZ == null ? Host.MICROAPP : hostLIZ;
        this.LIZJ = "UNINITIALIZED_STRING";
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 574);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) aLambdaS861S0100000_30);
        JSONObject jSONObject = LJIILL;
        this.LJ = "UNINITIALIZED_STRING";
        this.LJFF = jSONObject;
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(this, 573));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(this, 571));
        this.LJIIIIZZ = "UNINITIALIZED_STRING";
        this.LJIIIZ = "UNINITIALIZED_STRING";
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(this, 572));
        this.LJIIJJI = "UNINITIALIZED_STRING";
        this.LJIIL = "UNINITIALIZED_STRING";
        this.LJIILIIL = "UNINITIALIZED_STRING";
        this.LJIILJJIL = jSONObject;
    }
}
