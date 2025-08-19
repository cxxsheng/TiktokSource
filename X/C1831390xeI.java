package X;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.test.TestMainActivity;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0xeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831390xeI implements IRequestListener<Float> {
    public final /* synthetic */ Ref.ObjectRef<Toast> a;
    public final /* synthetic */ TestMainActivity b;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        if (iMError != null) {
            if (iMError.getStatusMsg().equals("conversation is null")) {
                C1745020vOz.LJIIIIZZ(this.b, "无模板会话构建本地数据, 请先创建一个可见的单聊会话, 再重试!", 0, 12);
            } else if (iMError.getStatusMsg().equals("mode error")) {
                C1745020vOz.LJIIIIZZ(this.b, "模式错误, 无法使用此功能, 请检查!", 0, 12);
            } else {
                C1745020vOz.LJIIIIZZ(this.b, "功能异常, 无法使用此功能, 请检查!", 0, 12);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.widget.Toast] */
    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Float f) {
        if (f != null) {
            Ref.ObjectRef<Toast> objectRef = this.a;
            Toast toast = objectRef.element;
            if (toast != null) {
                Intrinsics.checkNotNull(toast);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当前生成进度: ");
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{f}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append('%');
                toast.setText(StringBuilderCache.release(sb));
            } else {
                TestMainActivity testMainActivity = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("当前生成进度: ");
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{f}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb2.append(str2);
                sb2.append('%');
                objectRef.element = Toast.makeText(testMainActivity, StringBuilderCache.release(sb2), 0);
            }
            Toast toast2 = this.a.element;
            if (toast2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast2);
            }
        }
    }

    public C1831390xeI(Ref.ObjectRef<Toast> objectRef, TestMainActivity testMainActivity) {
        this.a = objectRef;
        this.b = testMainActivity;
    }
}
