package X;

import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import java.util.List;

/* renamed from: X.1Bzx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public interface InterfaceC2227461Bzx {
    void onCensorError(String str);

    void onFail(String str);

    void onServerError(ErrorInfo errorInfo, String str);

    void onSuccess(List<String> list, List<String> list2, String str);
}
