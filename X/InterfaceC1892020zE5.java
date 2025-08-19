package X;

import android.net.Uri;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import java.io.File;

/* renamed from: X.0zE5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1892020zE5 extends InterfaceC1891700zDZ {
    InterfaceC1214770hbk getCache();

    void init(InterfaceC1891670zDW interfaceC1891670zDW);

    void init(LightenConfig lightenConfig);

    void lazyInit();

    void lazyInitOnBootFinish();

    LightenImageRequestBuilder load(int i);

    LightenImageRequestBuilder load(Uri uri);

    LightenImageRequestBuilder load(BaseImageUrlModel baseImageUrlModel);

    LightenImageRequestBuilder load(File file);

    LightenImageRequestBuilder load(Object obj);

    LightenImageRequestBuilder load(String str);
}
