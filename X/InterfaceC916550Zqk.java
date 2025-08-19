package X;

import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;

/* renamed from: X.0Zqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC916550Zqk {
    void onFailure(Exception exc);

    void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource);
}
