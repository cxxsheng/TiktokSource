package X;

import android.util.Pair;
import java.util.List;
import java.util.Map;

/* renamed from: X.0I9L, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C0I9L {
    List<Pair<String, String>> consumerTicketData(String str, String str2, String str3, boolean z);

    byte[] decryptTicket(byte[] bArr);

    Map<String, Long> getTimestamp();

    List<Map<String, String>> handleProviderResponse(long j, String str, String str2, boolean z, List<Pair<String, String>> list, String str3);

    void init(C0I9O c0i9o);

    List<Pair<String, String>> providerTicketHeader(String str, boolean z, boolean z2, String str2);
}
