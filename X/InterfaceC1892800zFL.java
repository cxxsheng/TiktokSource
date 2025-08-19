package X;

import android.net.Uri;

/* renamed from: X.0zFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1892800zFL {
    void onRequestCancellation(String str);

    void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z);

    void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z);

    void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z);

    void onUltimateProducerReached(String str, String str2, boolean z);
}
