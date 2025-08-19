package X;

import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.op.api.ISearchSettings;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IQT, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IQT implements ISearchSettings {
    public static final C1IQT LIZIZ = new C1IQT();
    public final /* synthetic */ ISearchSettings LIZ = ISearchService.Companion.LIZ(ISearchService.LIZ).settingsService();

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final <T> InterfaceC637002Tt<T> buildItem(String key, T t2, Type type, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(t2, "default");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.buildItem(key, t2, type, z);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final boolean getBoolean(String str, boolean z) {
        return this.LIZ.getBoolean(str, z);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final double getDouble(String str, double d) {
        return this.LIZ.getDouble(str, d);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final float getFloat(String str, float f) {
        return this.LIZ.getFloat(str, f);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final int getInt(String str, int i) {
        return this.LIZ.getInt(str, i);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final long getLong(String str, long j) {
        return this.LIZ.getLong(str, j);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final Object getRawData(String str) {
        return this.LIZ.getRawData(str);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final String getString(String str, String str2) {
        return this.LIZ.getString(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final <T> T getValue(String str, Type type, T t2) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) this.LIZ.getValue(str, type, t2);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final void register(InterfaceC636602Tp listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.register(listener, z);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final void unregister(InterfaceC636602Tp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.unregister(listener);
    }
}
