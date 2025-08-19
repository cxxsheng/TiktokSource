package X;

import com.bytedance.android.gamecp.host_api.model.network.NameValuePair;
import com.bytedance.android.gamecp.host_api.service.IBaseHostService;
import java.util.List;

/* renamed from: X.12CM, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12CM extends IBaseHostService {
    InterfaceC19776912Jg<C19776412Jb> get(String str, List<NameValuePair> list);

    String getHostDomain();

    InterfaceC19776912Jg<C19776412Jb> post(String str, List<NameValuePair> list, String str2, byte[] bArr);

    InterfaceC19776912Jg<C19776412Jb> uploadFile(int i, String str, List<NameValuePair> list, String str2, byte[] bArr, long j, String str3);
}
