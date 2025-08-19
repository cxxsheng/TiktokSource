package X;

import com.ss.android.ugc.aweme.feed.adapter.load.LoadFactoryEnum;

/* renamed from: X.14cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20345614cV {
    public static LoadFactoryEnum LIZ(int i) {
        LoadFactoryEnum loadFactoryEnum = LoadFactoryEnum.factoryArray$delegate.getValue().get(i);
        if (loadFactoryEnum == null) {
            loadFactoryEnum = LoadFactoryEnum.ONLY_VIEW;
        }
        return loadFactoryEnum;
    }
}
