package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FUI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FUI implements ISettingsItem<String, String> {
    public final ISettingsStorage LIZ;
    public final Keva LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final ISettingsStorage getStorage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsKey key() {
        return CameraSettingsKey.RecordRatio;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsPage page() {
        return CameraSettingsPage.RECORD;
    }

    public C1FUI(ISettingsStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.LIZ = storage;
        this.LIZIZ = Keva.getRepo("change_ratio_repo");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final String getValue(String str) {
        Pair pair;
        List listSplit$default;
        String str2 = str;
        if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty() && listSplit$default.size() >= 2) {
            pair = TuplesKt.to(listSplit$default.get(0), listSplit$default.get(1));
        } else {
            pair = TuplesKt.to("", "");
        }
        String str3 = (String) pair.getFirst();
        String str4 = (String) pair.getSecond();
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append("_ratio");
        String string = keva.getString(StringBuilderCache.release(sb), str4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final void saveValue(String str, String str2) {
        String ratio = str;
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("_ratio");
        keva.storeString(StringBuilderCache.release(sb), ratio);
    }
}
