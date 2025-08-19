package X;

import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import kotlin.Deprecated;

/* renamed from: X.0yqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1877440yqZ {
    void onFailure(RuntimeException runtimeException);

    @Deprecated(message = "不保证这个方法返回的bitmap的状态合法性，业务方使用的时候可能已经被回收，详情：https://bytedance.feishu.cn/docs/doccnjh3A1fVC7HQZC6wpmw7Gmd")
    void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource);
}
