package X;

import android.text.Spannable;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.revenue.text.RevRenderConfig;
import kotlin.Deprecated;

/* renamed from: X.0se4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1639050se4 extends InterfaceC926170a6G {
    @Deprecated(message = "该方法在加载图片资源时存在异步加载的问题，建议使用loadText方法")
    Spannable JW(IText iText, String str);

    void Oy0(IText iText, RevRenderConfig revRenderConfig, InterfaceC1615550s2A interfaceC1615550s2A);

    CharSequence nG0(IText iText);
}
